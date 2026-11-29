/*
 * Decompiled with CFR 0.152.
 */
package dev.virel.obf;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

public final class iIl {
    private static final /* synthetic */ byte[] i1ilIi;
    private static final /* synthetic */ ConcurrentHashMap<String, String> iiIIl1;

    static {
        i1ilIi = iIl.cfr_renamed_0();
        iiIIl1 = new ConcurrentHashMap();
    }

    private static /* bridge */ /* synthetic */ byte[] cfr_renamed_0() {
        int n = 1513827357;
        byte[] byArray = new byte[16];
        for (int i = 0; i < 16; ++i) {
            n = n * 22695477 + 1;
            byArray[i] = (byte)(n >> 8);
        }
        return byArray;
    }

    public static /* bridge */ /* synthetic */ String cfr_renamed_1(String string2) {
        if (string2 == null || string2.isEmpty()) {
            return "";
        }
        return iiIIl1.computeIfAbsent(string2, string -> {
            byte[] byArray = Base64.getDecoder().decode((String)string);
            for (int i = 0; i < byArray.length; ++i) {
                int n = i;
                byArray[n] = (byte)(byArray[n] ^ i1ilIi[i & 0xF]);
            }
            return new String(byArray, StandardCharsets.UTF_8);
        });
    }

    private /* synthetic */ iIl() {
    }
}
