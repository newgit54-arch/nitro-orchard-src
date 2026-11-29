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
public final class l
extends iIi1<double[]> {
    private final /* synthetic */ double IIiii1;
    private final /* synthetic */ double l1iI1l;
    private static /* synthetic */ String[] IIilli;
    private final /* synthetic */ double I1l1i1;
    private /* synthetic */ String cfr_renamed_0;

    private static /* bridge */ /* synthetic */ void cfr_renamed_1() {
        l.IIilli[0] = l.cfr_renamed_2(new char[0], 41976L, 813776140);
        l.IIilli[1] = l.cfr_renamed_2(new char[]{'\u40ee', '\u3eac', '\u55c4', '\u24f3', '\u5e25', '\u5d77', '\u38a6', '\u682e', '\u8a78', '\u3b88', '\u0e67', '\ue966'}, 87945L, 2109081634);
        l.IIilli[2] = l.cfr_renamed_2(new char[]{'\u2cfb', '\uf170', '\u49f8', '\u7625', '\u10a7', '\ucf07', '\u63a4', '\u4b58', '\u3ac8', '\u5fb5', '\u5cfd', '\ua68d', '\uc83c', '\u3156', '\u203a', '\u217e'}, 65370L, -946125609);
    }

    static {
        IIilli = new String[3];
        l.cfr_renamed_1();
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_2(char[] cArray, long l2, int n) {
        int n2 = 0x54DB804 ^ n;
        for (int i = 0; i < cArray.length; ++i) {
            n2 = n2 ^ (int)l2 ^ ~i;
            n2 ^= n - i * cArray.length;
            n2 = -n2 * n | i;
            cArray[i] = (char)(cArray[i] ^ n2);
            int n3 = i & 0xFF;
            n = n << n3 | n >>> -n3;
            l2 ^= (long)n3;
        }
        return new String(cArray);
    }

    public /* synthetic */ l(String string, double d, double d2, double d3, double d4, double d5) {
        super(string, new double[]{d, d2});
        this.cfr_renamed_0 = IIilli[0];
        this.I1l1i1 = d3;
        this.l1iI1l = d4;
        this.IIiii1 = d5;
    }
}
