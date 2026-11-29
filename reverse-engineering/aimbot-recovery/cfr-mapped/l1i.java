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
public static final class l1i
extends Enum<l1i> {
    public static final /* synthetic */ /* enum */ l1i cfr_renamed_0;
    private static final /* synthetic */ l1i[] l11llI;
    private final /* synthetic */ String IliII1;
    public static final /* synthetic */ /* enum */ l1i Ilii1i;
    public static final /* synthetic */ /* enum */ l1i cfr_renamed_1;
    private static /* synthetic */ String[] lii11l;
    public static final /* synthetic */ /* enum */ l1i l1I1;

    public static /* bridge */ /* synthetic */ l1i cfr_renamed_2(String string) {
        return Enum.valueOf(l1i.class, string);
    }

    private static /* bridge */ /* synthetic */ l1i[] cfr_renamed_3() {
        return new l1i[]{cfr_renamed_1, cfr_renamed_0, Ilii1i, l1I1};
    }

    private static /* bridge */ /* synthetic */ void cfr_renamed_4() {
        l1i.lii11l[0] = l1i.cfr_renamed_5(new char[]{'\u8380', '\ubf87', '\u531c', '\u563b', '\ub07f', '\uf529', '\u0e12', '\u5d61', '\u37c9', '\ud8ec', '\ub45c', '\u36f2'}, 35999L, 2038262109);
        l1i.lii11l[1] = l1i.cfr_renamed_5(new char[]{'\u4409', '\u422f', '\uc508', '\u8c8d', '\u4224', '\uafbe', '\u4ee7', '\u0599'}, 34928L, 1152271906);
        l1i.lii11l[2] = l1i.cfr_renamed_5(new char[]{'\u7096', '\ub503', '\u3ca2', '\u7498'}, 48259L, 1336859931);
        l1i.lii11l[3] = l1i.cfr_renamed_5(new char[]{'\u37b8', '\u4c10', '\u3773', '\ubb53', '\u9f68', '\u2927'}, 9975L, 1665241140);
        l1i.lii11l[4] = l1i.cfr_renamed_5(new char[]{'\ub025', '\ufc1b', '\ud35d', '\u770c', '\u6361', '\ue016', '\ua382'}, 53594L, -1040644246);
        l1i.lii11l[5] = l1i.cfr_renamed_5(new char[]{'\ub114', '\u789e', '\u4f8d'}, 58173L, -184771687);
        l1i.lii11l[6] = l1i.cfr_renamed_5(new char[]{'\uf616', '\u7434', '\ua625', '\uc147', '\u44d3', '\u9297', '\u5ef7', '\ua20b'}, 6621L, 1637440973);
        l1i.lii11l[7] = l1i.cfr_renamed_5(new char[]{'\u8925', '\u113c', '\u1daf', '\udba5', '\u6c3c', '\u1f45', '\u9ee7', '\u6d42', '\ue28e', '\u00ec', '\ud726', '\ue772'}, 69029L, -853919544);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private /* synthetic */ l1i(String string) {
        void var3_2;
        void cfr_renamed_6;
        void cfr_renamed_7;
        this.IliII1 = var3_2;
    }

    static {
        lii11l = new String[8];
        l1i.cfr_renamed_4();
        cfr_renamed_1 = new l1i(lii11l[5], 0, iIl.cfr_renamed_8(lii11l[2]));
        cfr_renamed_0 = new l1i(lii11l[4], 1, iIl.cfr_renamed_8(lii11l[7]));
        Ilii1i = new l1i(lii11l[3], 2, iIl.cfr_renamed_8(lii11l[1]));
        l1I1 = new l1i(lii11l[6], 3, iIl.cfr_renamed_8(lii11l[0]));
        l11llI = l1i.cfr_renamed_3();
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_5(char[] cArray, long l2, int n) {
        int n2 = 0x44B67C1C ^ n;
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

    public static /* bridge */ /* synthetic */ l1i[] values() {
        return (l1i[])l11llI.clone();
    }
}
