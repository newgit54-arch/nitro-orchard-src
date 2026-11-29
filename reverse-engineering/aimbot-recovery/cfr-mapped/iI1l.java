/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf.iIl;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/*
 * Exception performing whole class analysis ignored.
 */
@Environment(value=EnvType.CLIENT)
public static final class iI1l
extends Enum<iI1l> {
    private final /* synthetic */ double iIilli;
    public static final /* synthetic */ /* enum */ iI1l l1IIi1;
    private final /* synthetic */ double cfr_renamed_0;
    private static /* synthetic */ String[] i1Il1;
    public static final /* synthetic */ /* enum */ iI1l iIII1I;
    private final /* synthetic */ String i1iil1;
    public static final /* synthetic */ /* enum */ iI1l I11iii;
    private final /* synthetic */ double I1Iii;
    private static final /* synthetic */ iI1l[] iIllll;

    private static /* bridge */ /* synthetic */ String cfr_renamed_1(char[] cArray, long l, int n) {
        int n2 = 0x91FB89FA ^ n;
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
        i1Il1 = new String[6];
        iI1l.cfr_renamed_2();
        iIII1I = new iI1l(i1Il1[4], 0, iIl.cfr_renamed_3(i1Il1[5]), 0.88, 0.72, 1.0);
        l1IIi1 = new iI1l(i1Il1[2], 1, iIl.cfr_renamed_3(i1Il1[3]), 0.58, 0.38, 0.72);
        I11iii = new iI1l(i1Il1[1], 2, iIl.cfr_renamed_3(i1Il1[0]), 0.24, 0.0, 0.38);
        iIllll = iI1l.cfr_renamed_4();
    }

    /*
     * WARNING - void declaration
     */
    private /* synthetic */ iI1l(String string22, double string22, double d, double string22) {
        void var8_5;
        void cfr_renamed_5;
        void var3_1;
        void cfr_renamed_6;
        void cfr_renamed_7;
        this.i1iil1 = var3_1;
        this.I1Iii = d;
        this.cfr_renamed_0 = cfr_renamed_5;
        this.iIilli = var8_5;
    }

    public static /* bridge */ /* synthetic */ iI1l cfr_renamed_8(String string) {
        return Enum.valueOf(iI1l.class, string);
    }

    public static /* bridge */ /* synthetic */ iI1l[] values() {
        return (iI1l[])iIllll.clone();
    }

    private static /* bridge */ /* synthetic */ iI1l[] cfr_renamed_4() {
        return new iI1l[]{iIII1I, l1IIi1, I11iii};
    }

    private static /* bridge */ /* synthetic */ void cfr_renamed_2() {
        iI1l.i1Il1[0] = iI1l.cfr_renamed_1(new char[]{'\u7fc2', '\u3eb1', '\uccd9', '\u72cb', '\ue994', '\u4a9a', '\uea63', '\u25aa'}, 29119L, -1170608919);
        iI1l.i1Il1[1] = iI1l.cfr_renamed_1(new char[]{'\u2ae2', '\u7222', '\u1951', '\uc9a4'}, 30999L, 1935991329);
        iI1l.i1Il1[2] = iI1l.cfr_renamed_1(new char[]{'\ue9a3', '\u40a9', '\ub47e', '\u7e08', '\u185a'}, 86319L, -1004430640);
        iI1l.i1Il1[3] = iI1l.cfr_renamed_1(new char[]{'\u1881', '\uce1c', '\u6352', '\uc619', '\uda6e', '\ua01a', '\u019e', '\u9912'}, 47564L, 1901784236);
        iI1l.i1Il1[4] = iI1l.cfr_renamed_1(new char[]{'\u3998', '\u2d64', '\uf05f', '\ua06f'}, 89696L, -363982224);
        iI1l.i1Il1[5] = iI1l.cfr_renamed_1(new char[]{'\ub3a9', '\ue1e3', '\uf9f8', '\u5d81', '\uec01', '\uc5be', '\u30fb', '\u0d7a'}, 28746L, -226562566);
    }
}
