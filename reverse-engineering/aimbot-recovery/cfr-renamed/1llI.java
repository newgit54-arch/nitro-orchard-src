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
public static final class _1llI
extends Enum<_1llI> {
    public static final /* synthetic */ /* enum */ _1llI l1lI1l;
    private static /* synthetic */ String[] l1III1;
    public static final /* synthetic */ /* enum */ _1llI IllIiI;
    private static final /* synthetic */ _1llI[] il1li1;
    private final /* synthetic */ String ililIl;
    public static final /* synthetic */ /* enum */ _1llI i1lil1;

    private static /* bridge */ /* synthetic */ void cfr_renamed_0() {
        _1llI.l1III1[0] = _1llI.cfr_renamed_1(new char[]{'\ub266', '\u6e8b', '\ubfbc', '\u0467', '\u6929', '\u3a54', '\ua8c3', '\ue6fa'}, 28724L, 1076164330);
        _1llI.l1III1[1] = _1llI.cfr_renamed_1(new char[]{'\ue61b', '\u5d8e', '\u4ab4', '\u08ae', '\ufab5', '\ucf85', '\u6e7e', '\u7281'}, 4631L, 2139154838);
        _1llI.l1III1[2] = _1llI.cfr_renamed_1(new char[]{'\u1b82', '\udcd2', '\ube42', '\u2b0a', '\u3d00', '\u944d', '\u544f', '\u6fb5', '\u073c'}, 63292L, -1885768316);
        _1llI.l1III1[3] = _1llI.cfr_renamed_1(new char[]{'\ubebe', '\uc02b', '\u77e6', '\u69d6', '\u2d7c', '\u3703', '\ue58b', '\ud279', '\u646b', '\uf90c', '\u74bc', '\ued6f'}, 7341L, 1155735221);
        _1llI.l1III1[4] = _1llI.cfr_renamed_1(new char[]{'\u5ead', '\u4e75', '\ua245', '\u6faa'}, 46804L, 688870077);
        _1llI.l1III1[5] = _1llI.cfr_renamed_1(new char[]{'\u2757', '\ucc4a', '\u9318', '\ue103', '\u9091', '\u9a2d'}, 69888L, -1421786927);
    }

    public static /* bridge */ /* synthetic */ _1llI[] values() {
        return (_1llI[])il1li1.clone();
    }

    static {
        l1III1 = new String[6];
        _1llI.cfr_renamed_0();
        l1lI1l = new _1llI(l1III1[5], 0, iIl.cfr_renamed_2(l1III1[1]));
        i1lil1 = new _1llI(l1III1[2], 1, iIl.cfr_renamed_2(l1III1[3]));
        IllIiI = new _1llI(l1III1[4], 2, iIl.cfr_renamed_2(l1III1[0]));
        il1li1 = _1llI.cfr_renamed_3();
    }

    public static /* bridge */ /* synthetic */ _1llI cfr_renamed_4(String string) {
        return Enum.valueOf(_1llI.class, string);
    }

    private static /* bridge */ /* synthetic */ _1llI[] cfr_renamed_3() {
        return new _1llI[]{l1lI1l, i1lil1, IllIiI};
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_1(char[] cArray, long l2, int n) {
        int n2 = 0xB7C24BD3 ^ n;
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

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private /* synthetic */ _1llI(String string) {
        void var3_2;
        void cfr_renamed_5;
        void cfr_renamed_6;
        this.ililIl = var3_2;
    }
}
