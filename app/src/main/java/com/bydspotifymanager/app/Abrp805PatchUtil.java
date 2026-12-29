package com.bydspotifymanager.app;

import java.security.MessageDigest;
import java.util.Arrays;

/** Port of dpatrongomez PR #17 (MIT); exact base APK hash is checked by AbrpSourceValidator. */
final class Abrp805PatchUtil {
    static final int PANEL_WIDTH_DP = 360;
    static final int BYD_BOTTOM_SAFE_AREA_DP = 76;

    private static final long HERMES_MAGIC = 0x1f1903c103bc1fc6L;
    private static final int HERMES_VERSION = 99;
    static final int HERMES_LENGTH = 22_847_428;

    // These offsets are protected by Abrp805SourceValidator's exact base.apk hash and by
    // per-edit old-value assertions below. They refer to ABRP 8.0.5's index.android.bundle.
    // Panel width: 460dp -> 360dp (LoadConstInt immediate)
    private static final int[] PANEL_WIDTH_IMMEDIATE_OFFSETS = {
            0x00a8f117, // BOTTOM_SHEET_MAX_WIDTH (function #2721, rel 0x20f)
            0x00ba4725, // SettingsNavigationView panelWidth (function #6392, rel 0x284)
            0x011f0540, // t16 map-padding leftMap fallback #1 (function #62609, rel 0x133, r11)
            0x011f0787  // t16 map-padding leftMap fallback #2 (function #62609, rel 0x37a, r19)
            // The 4th site from 7.1.7 (Settings largeScreenPanel style literal) no longer exists in 8.0.5
    };

    // Camera padding: ABRP copies left/right overlay width into Mapbox camera padding.
    // In 8.0.5 function #62609 (t16), two Mov instructions copy r25 (460) to camera padding registers.
    // Patch the LEFT Mov source register from r25 to r13 (zero). The RIGHT Mov already reads from r13.
    private static final int CAMERA_LEFT_MOV_SOURCE_OFFSET = 0x011f05f2; // source byte of "Mov r13, r25" at rel 0x1e3
    // CAMERA_RIGHT_MOV_SOURCE_OFFSET not needed - already reads from r13 (zero after left patch)

    // Rotating navigation camera vertical bias: 0.8 -> 0.6
    // In 8.0.5, function #2619 (module init, offset 0x00a81635) stores 0.8 into env slot 40
    // consumed by buildSetCameraOptions (function #25809) via LoadFromEnvironment slot 40.
    // Instruction sequence at 0x00a82843 (rel 0x120e):
    //   8d 03 9a 99 99 99 99 99 e9 3f   LoadConstDouble r3, 0.8
    //   39 0e 28 03                     StoreNPToEnvironment r14, slot 40, r3
    private static final int CAMERA_VERTICAL_BIAS_OPCODE_OFFSET = 0x00a82843;
    private static final int CAMERA_VERTICAL_BIAS_DOUBLE_OFFSET = 0x00a82845;
    private static final int CAMERA_VERTICAL_BIAS_STORE_OFFSET = 0x00a8284d;
    private static final long CAMERA_VERTICAL_BIAS_08_BITS = Double.doubleToRawLongBits(0.8);
    private static final long CAMERA_VERTICAL_BIAS_06_BITS = Double.doubleToRawLongBits(0.6);

    // useCustomSafeAreaInsets (function #30327): two paths (normal Android, Automotive)
    // Normal Android path: Math.max(insets.bottom + xs, r6 ? spacing.md : spacing.lg)
    //   Two GetByIdShort for 'lg' (r9) and 'md' (r9) -> replace with LoadConstUInt8 76
    private static final int ANDROID_BOTTOM_MINIMUM_LG_OFFSET = 0x00dad216; // GetByIdShort r9, r16, 'lg'
    private static final int ANDROID_BOTTOM_MINIMUM_MD_OFFSET = 0x00dad21d; // GetByIdShort r9, r16, 'md'
    // Automotive path: bottom > 0 ? bottom + lg : lg
    //   One GetByIdShort for 'lg' (r12) -> replace with LoadConstUInt8 76
    private static final int AUTOMOTIVE_BOTTOM_FALLBACK_LG_OFFSET = 0x00dad2f9; // GetByIdShort r12, r12, 'lg'

    // MapOverlays (function #45467): landscape button stacks use fixed bottom = Math.max(insets.bottom, spacing.lg)
    //   Two objects: {bottom, left} at rel 0x6b1 (shape 3605), {bottom, right} at rel 0x6fb (shape 3603)
    //   Patch only the 'bottom' GetByIdShort in each object
    private static final int MAP_OVERLAYS_LEFT_BOTTOM_OFFSET = 0x0101de0b; // GetByIdShort r32, r32, 'lg'
    private static final int MAP_OVERLAYS_RIGHT_BOTTOM_OFFSET = 0x0101de55; // GetByIdShort r36, r36, 'lg'

    // Fresh device-settings initial Redux state (shape 991, 75 props)
    // displayMode (idx 12): stock string ID 33913 ("system") -> 5964 ("automatic")
    private static final int DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET = 0x0083a973; // 2-byte string ID (little-endian)
    private static final int DISPLAY_MODE_SYSTEM_ID = 33913; // 0x8479
    private static final int DISPLAY_MODE_AUTOMATIC_ID = 5964; // 0x174c

    // TTS tail (18 bytes, 0x83a990..0x83a9a2): releaseNotesVersion Integer 0->Null frees 4 bytes,
    // voiceEngine/voiceId Null run -> ShortString run "native" (32981=0x80d5) / "en" (32729=0x7fd9)
    private static final int DEVICE_SETTINGS_TTS_TAIL_OFFSET = 0x0083a990;
    private static final byte[] DEVICE_SETTINGS_TTS_TAIL_STOCK = {
            0x71, 0x00, 0x00, 0x00, 0x00, // releaseNotesVersion: Integer 0 (5 bytes)
            0x21, 0x01, 0x22, 0x12, 0x23, // booleans: false; null; false x2; true x2; false x3
            0x71, 0x08, 0x00, 0x00, 0x00, // cameraTransitionZoomRate: Integer 8
            0x11, 0x23, 0x02              // true; false x3; Null x2 (voiceEngine, voiceId)
    };
    private static final byte[] DEVICE_SETTINGS_TTS_TAIL_BYD = {
            0x01,                         // releaseNotesVersion: Null (1 byte, -4)
            0x21, 0x01, 0x22, 0x12, 0x23,
            0x71, 0x08, 0x00, 0x00, 0x00,
            0x11, 0x23,
            0x52, (byte)0xd5, (byte)0x80, (byte)0xd9, 0x7f // ShortString len 2: "native", "en" (+4)
    };

    private Abrp805PatchUtil() {}

    static byte[] patchHermesBundle(byte[] input, boolean autoDayNightDefault, boolean nativeBydTts) throws Exception {
        if (input == null || input.length != HERMES_LENGTH) {
            throw new IllegalArgumentException("Unexpected ABRP Hermes bundle length");
        }
        if (readLongLe(input, 0) != HERMES_MAGIC || readIntLe(input, 8) != HERMES_VERSION || readIntLe(input, 32) != HERMES_LENGTH) {
            throw new IllegalArgumentException("Expected ABRP Hermes bytecode v99");
        }
        verifyFooter(input);

        byte[] out = input.clone();

        // Fresh device-settings: appearance default (only affects first run before user preference)
        requireByte(out, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET,
                (DISPLAY_MODE_SYSTEM_ID & 0xff), "stock appearance default string ID low byte");
        requireByte(out, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET + 1,
                ((DISPLAY_MODE_SYSTEM_ID >> 8) & 0xff), "stock appearance default string ID high byte");
        if (autoDayNightDefault) {
            putByte(out, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET, DISPLAY_MODE_AUTOMATIC_ID & 0xff);
            putByte(out, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET + 1, (DISPLAY_MODE_AUTOMATIC_ID >> 8) & 0xff);
        }

        requireBytes(out, DEVICE_SETTINGS_TTS_TAIL_OFFSET, DEVICE_SETTINGS_TTS_TAIL_STOCK);
        if (nativeBydTts) {
            putBytes(out, DEVICE_SETTINGS_TTS_TAIL_OFFSET, DEVICE_SETTINGS_TTS_TAIL_BYD);
        }

        // Panel width: 460 -> 360 (LoadConstInt immediate at offset+2..+5)
        for (int offset : PANEL_WIDTH_IMMEDIATE_OFFSETS) {
            requireInt(out, offset + 2, 460, "460dp large-screen panel width");
            putIntLe(out, offset + 2, PANEL_WIDTH_DP);
        }

        // Camera padding: change left Mov source from r25 (460) to r13 (zero)
        // Instruction: Mov r13, r25 (opcode 0x10, dst=13, src=25) at 0x11f05f0, source byte at 0x11f05f2
        requireByte(out, CAMERA_LEFT_MOV_SOURCE_OFFSET, 25, "left camera-padding source register");
        out[CAMERA_LEFT_MOV_SOURCE_OFFSET] = 13; // r13 holds zero (LoadConstZero earlier in function)
        // Right Mov at 0x11f05f3: Mov r19, r13 (source byte at 0x11f05f5 = 13) - already reads from r13

        // Camera vertical bias: 0.8 -> 0.6 (LoadConstDouble immediate in function #2619)
        requireBytes(out, CAMERA_VERTICAL_BIAS_OPCODE_OFFSET, 0x8d, 0x03);
        requireLong(out, CAMERA_VERTICAL_BIAS_DOUBLE_OFFSET, CAMERA_VERTICAL_BIAS_08_BITS, "camera vertical bias 0.8");
        requireBytes(out, CAMERA_VERTICAL_BIAS_STORE_OFFSET, 0x39, 0x0e, 0x28, 0x03);
        putLongLe(out, CAMERA_VERTICAL_BIAS_DOUBLE_OFFSET, CAMERA_VERTICAL_BIAS_06_BITS);

        // useCustomSafeAreaInsets: replace GetByIdShort for spacing.lg/md with LoadConstUInt8 76
        // Pattern: GetByIdShort (5 bytes: 0x44 dst obj idx cache) -> LoadConstUInt8 dst, 76 (0x8b dst 0x4c) + LoadConstUndefined unused (0x93 reg)
        // Frame size 28 -> regs 0-27 available, use r27 as unused

        // Normal Android path: 'lg' at 0xdad216 (r9), 'md' at 0xdad21d (r9)
        requireBytes(out, ANDROID_BOTTOM_MINIMUM_LG_OFFSET,
                0x44, 0x09, 0x10, 0x0d, (byte)0xab); // GetByIdShort r9, r16, 'lg'
        putBytes(out, ANDROID_BOTTOM_MINIMUM_LG_OFFSET,
                0x8b, 0x09, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b); // LoadConstUInt8 r9, 76 + LoadConstUndefined r27

        requireBytes(out, ANDROID_BOTTOM_MINIMUM_MD_OFFSET,
                0x44, 0x09, 0x10, 0x0b, (byte)0xb3); // GetByIdShort r9, r16, 'md'
        putBytes(out, ANDROID_BOTTOM_MINIMUM_MD_OFFSET,
                0x8b, 0x09, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b); // LoadConstUInt8 r9, 76 + LoadConstUndefined r27

        // Automotive path: 'lg' at 0xdad2f9 (r12)
        requireBytes(out, AUTOMOTIVE_BOTTOM_FALLBACK_LG_OFFSET,
                0x44, 0x0c, 0x0c, 0x0d, (byte)0xab); // GetByIdShort r12, r12, 'lg'
        putBytes(out, AUTOMOTIVE_BOTTOM_FALLBACK_LG_OFFSET,
                0x8b, 0x0c, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b); // LoadConstUInt8 r12, 76 + LoadConstUndefined r27

        // MapOverlays: replace GetByIdShort for 'lg' with LoadConstUInt8 76
        // Frame size 68 -> regs 0-67 available, use r67 as unused
        requireBytes(out, MAP_OVERLAYS_LEFT_BOTTOM_OFFSET,
                0x44, 0x20, 0x20, 0x16, (byte)0xab); // GetByIdShort r32, r32, 'lg'
        putBytes(out, MAP_OVERLAYS_LEFT_BOTTOM_OFFSET,
                0x8b, 0x20, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x43); // LoadConstUInt8 r32, 76 + LoadConstUndefined r67

        requireBytes(out, MAP_OVERLAYS_RIGHT_BOTTOM_OFFSET,
                0x44, 0x24, 0x24, 0x16, (byte)0xab); // GetByIdShort r36, r36, 'lg'
        putBytes(out, MAP_OVERLAYS_RIGHT_BOTTOM_OFFSET,
                0x8b, 0x24, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x43); // LoadConstUInt8 r36, 76 + LoadConstUndefined r67

        repairFooter(out);
        verifyPatchedHermes(out, autoDayNightDefault, nativeBydTts);
        return out;
    }

    // ... (patchManifestForByd, verifyPatchedManifest, inspectManifest, verifyApplication, addRootStringElements,
    //      addPackageVisibility, rebuildWithStringPool, firstXmlNodeOffset, makeStringElement,
    //      readStringAttribute, verifyDirectManifestExtras, verifyFooter, repairFooter,
    //      requireBytes, putBytes, requireInt, requireLong, requireByte,
    //      readIntLe, readLongLe, putIntLe, putLongLe, putByte, verifyPatchedHermes)
    // These methods remain largely the same but with updated offset constants and verification values.
    // The manifest patching logic is version-agnostic.

    static void verifyPatchedHermes(byte[] bundle, boolean autoDayNightDefault, boolean nativeBydTts) throws Exception {
        if (bundle == null || bundle.length != HERMES_LENGTH || readLongLe(bundle, 0) != HERMES_MAGIC
                || readIntLe(bundle, 8) != HERMES_VERSION || readIntLe(bundle, 32) != HERMES_LENGTH) {
            throw new IllegalArgumentException("Invalid ABRP 8.0.5 Hermes header");
        }
        int expectedDisplayModeLo = autoDayNightDefault ? (DISPLAY_MODE_AUTOMATIC_ID & 0xff) : (DISPLAY_MODE_SYSTEM_ID & 0xff);
        int expectedDisplayModeHi = autoDayNightDefault ? ((DISPLAY_MODE_AUTOMATIC_ID >> 8) & 0xff) : ((DISPLAY_MODE_SYSTEM_ID >> 8) & 0xff);
        requireByte(bundle, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET, expectedDisplayModeLo, "patched appearance default string ID low byte");
        requireByte(bundle, DISPLAY_MODE_DEFAULT_STRING_ID_OFFSET + 1, expectedDisplayModeHi, "patched appearance default string ID high byte");
        requireBytes(bundle, DEVICE_SETTINGS_TTS_TAIL_OFFSET, nativeBydTts ? DEVICE_SETTINGS_TTS_TAIL_BYD : DEVICE_SETTINGS_TTS_TAIL_STOCK);

        for (int offset : PANEL_WIDTH_IMMEDIATE_OFFSETS) {
            requireInt(bundle, offset + 2, PANEL_WIDTH_DP, "patched 360dp panel width");
        }
        requireByte(bundle, CAMERA_LEFT_MOV_SOURCE_OFFSET, 13, "centred left camera padding");
        requireBytes(bundle, CAMERA_VERTICAL_BIAS_OPCODE_OFFSET, 0x8d, 0x03);
        requireLong(bundle, CAMERA_VERTICAL_BIAS_DOUBLE_OFFSET, CAMERA_VERTICAL_BIAS_06_BITS, "patched camera vertical bias 0.6");
        requireBytes(bundle, CAMERA_VERTICAL_BIAS_STORE_OFFSET, 0x39, 0x0e, 0x28, 0x03);

        requireBytes(bundle, ANDROID_BOTTOM_MINIMUM_LG_OFFSET, 0x8b, 0x09, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b);
        requireBytes(bundle, ANDROID_BOTTOM_MINIMUM_MD_OFFSET, 0x8b, 0x09, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b);
        requireBytes(bundle, AUTOMOTIVE_BOTTOM_FALLBACK_LG_OFFSET, 0x8b, 0x0c, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x1b);
        requireBytes(bundle, MAP_OVERLAYS_LEFT_BOTTOM_OFFSET, 0x8b, 0x20, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x43);
        requireBytes(bundle, MAP_OVERLAYS_RIGHT_BOTTOM_OFFSET, 0x8b, 0x24, BYD_BOTTOM_SAFE_AREA_DP, 0x93, 0x43);
        verifyFooter(bundle);
    }

    // Include all the helper methods from the original file...
    private static void requireBytes(byte[] data, int offset, int... expected) {
        for (int i = 0; i < expected.length; i++) {
            requireByte(data, offset + i, expected[i], "BYD patch verification");
        }
    }

    private static void requireBytes(byte[] data, int offset, byte[] expected) {
        for (int i = 0; i < expected.length; i++) {
            requireByte(data, offset + i, expected[i] & 0xff, "BYD patch verification");
        }
    }

    private static void putBytes(byte[] data, int offset, int... values) {
        for (int i = 0; i < values.length; i++) data[offset + i] = (byte) values[i];
    }

    private static void putBytes(byte[] data, int offset, byte[] values) {
        System.arraycopy(values, 0, data, offset, values.length);
    }

    private static void putByte(byte[] data, int offset, int value) {
        data[offset] = (byte) value;
    }

    private static void verifyFooter(byte[] data) throws Exception {
        int footer = data.length - 20;
        byte[] expected = MessageDigest.getInstance("SHA-1").digest(Arrays.copyOf(data, footer));
        for (int i = 0; i < expected.length; i++) {
            if (data[footer + i] != expected[i]) {
                throw new IllegalArgumentException("ABRP Hermes bytecode checksum mismatch");
            }
        }
    }

    private static void repairFooter(byte[] data) throws Exception {
        int footer = data.length - 20;
        byte[] digest = MessageDigest.getInstance("SHA-1").digest(Arrays.copyOf(data, footer));
        System.arraycopy(digest, 0, data, footer, digest.length);
    }

    private static void requireInt(byte[] data, int offset, int expected, String label) {
        int found = readIntLe(data, offset);
        if (found != expected) {
            throw new IllegalArgumentException("ABRP patch profile mismatch at " + label + ": expected " + expected + ", found " + found);
        }
    }

    private static void requireLong(byte[] data, int offset, long expected, String label) {
        if (readLongLe(data, offset) != expected) {
            throw new IllegalArgumentException("ABRP patch profile mismatch at " + label);
        }
    }

    private static void requireByte(byte[] data, int offset, int expected, String label) {
        int found = data[offset] & 0xff;
        int expectedByte = expected & 0xff;
        if (found != expectedByte) {
            throw new IllegalArgumentException("ABRP patch profile mismatch at " + label + ": expected " + expectedByte + ", found " + found);
        }
    }

    private static int readIntLe(byte[] data, int offset) {
        return (data[offset] & 0xff) | ((data[offset + 1] & 0xff) << 8) | ((data[offset + 2] & 0xff) << 16) | (data[offset + 3] << 24);
    }

    private static long readLongLe(byte[] data, int offset) {
        long value = 0;
        for (int i = 7; i >= 0; i--) value = (value << 8) | (data[offset + i] & 0xffL);
        return value;
    }

    private static void putIntLe(byte[] data, int offset, int value) {
        data[offset] = (byte) value;
        data[offset + 1] = (byte) (value >>> 8);
        data[offset + 2] = (byte) (value >>> 16);
        data[offset + 3] = (byte) (value >>> 24);
    }

    private static void putLongLe(byte[] data, int offset, long value) {
        for (int i = 0; i < 8; i++) data[offset + i] = (byte) (value >>> (8 * i));
    }

}
