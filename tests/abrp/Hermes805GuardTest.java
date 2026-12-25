package com.bydspotifymanager.app;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.Arrays;

/** Synthetic guard test only; independent real APKM validation is still required. */
public final class Hermes805GuardTest {
    private static void at(byte[] bytes, int offset, int... data) {
        for (int i = 0; i < data.length; i++) bytes[offset + i] = (byte)data[i];
    }
    private static void footer(byte[] bytes) throws Exception {
        byte[] sha = MessageDigest.getInstance("SHA-1").digest(Arrays.copyOf(bytes, bytes.length - 20));
        System.arraycopy(sha, 0, bytes, bytes.length - 20, 20);
    }
    public static void main(String[] args) throws Exception {
        byte[] stock = new byte[Abrp805PatchUtil.HERMES_LENGTH];
        ByteBuffer b = ByteBuffer.wrap(stock).order(ByteOrder.LITTLE_ENDIAN);
        b.putLong(0, 0x1f1903c103bc1fc6L).putInt(8, 99).putInt(32, stock.length);
        at(stock, 0x0083a973, 0x79, 0x84);
        at(stock, 0x0083a990, 0x71,0,0,0,0,0x21,1,0x22,0x12,0x23,0x71,8,0,0,0,0x11,0x23,2);
        for (int offset : new int[]{0xa8f117,0xba4725,0x11f0540,0x11f0787}) b.putInt(offset + 2,460);
        at(stock,0x11f05f2,25);
        at(stock,0xa82843,0x8d,3);
        b.putLong(0xa82845,Double.doubleToRawLongBits(0.8));
        at(stock,0xa8284d,0x39,0x0e,0x28,3);
        at(stock,0xdad216,0x44,9,0x10,0x0d,0xab);
        at(stock,0xdad21d,0x44,9,0x10,0x0b,0xb3);
        at(stock,0xdad2f9,0x44,0x0c,0x0c,0x0d,0xab);
        at(stock,0x101de0b,0x44,0x20,0x20,0x16,0xab);
        at(stock,0x101de55,0x44,0x24,0x24,0x16,0xab);
        footer(stock);
        for(boolean automatic:new boolean[]{false,true}) for(boolean tts:new boolean[]{false,true}) {
            byte[] patched=Abrp805PatchUtil.patchHermesBundle(stock,automatic,tts);
            Abrp805PatchUtil.verifyPatchedHermes(patched,automatic,tts);
            if(Arrays.equals(stock,patched)) throw new AssertionError("Layout was not patched");
        }
        byte[] corrupted=stock.clone();
        corrupted[0x0083a973]=0;
        footer(corrupted);
        try {
            Abrp805PatchUtil.patchHermesBundle(corrupted,true,true);
            throw new AssertionError("Unexpected original literal accepted");
        } catch(IllegalArgumentException expected) {}
        System.out.println("ABRP 8.0.5 synthetic guard tests passed");
    }
}
