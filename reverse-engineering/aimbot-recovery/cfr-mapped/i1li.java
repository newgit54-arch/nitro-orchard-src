/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf.iIi1;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(value=EnvType.CLIENT)
public final class i1li
extends iIi1<Double> {
    private /* synthetic */ String Il1Iil;
    private /* synthetic */ double i1iII;
    private static /* synthetic */ String[] liii1i;
    private /* synthetic */ double II1l;
    private final /* synthetic */ double Illiii;

    private static /* bridge */ /* synthetic */ String cfr_renamed_0(char[] cArray, long l, int n) {
        int n2 = 0xCE983CE8 ^ n;
        for (int i = 0; i < cArray.length; ++i) {
            n2 = n2 ^ (int)l ^ ~i;
            n2 ^= n - i * cArray.length;
            n2 = -n2 * n | i;
            cArray[i] = (char)(cArray[i] ^ n2);
            int n3 = i & 0xFF;
            n = n << n3 | n >>> -n3;
            l ^= (long)n3;
        }
        return new String(cArray);
    }

    static {
        liii1i = new String[1];
        i1li.liii1i[0] = i1li.cfr_renamed_0(new char[0], 15322L, -1965485100);
    }

    public /* synthetic */ i1li(String string, double d, double d2, double d3, double d4) {
        super(string, d);
        this.Il1Iil = liii1i[0];
        this.II1l = d2;
        this.i1iII = d3;
        this.Illiii = d4;
    }
}
