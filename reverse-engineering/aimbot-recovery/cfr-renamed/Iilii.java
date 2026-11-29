/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf._1iIi;
import dev.virel.obf.iIl;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/*
 * Exception performing whole class analysis ignored.
 */
@Environment(value=EnvType.CLIENT)
public static final class Iilii
extends Enum<Iilii>
implements _1iIi {
    public static final /* synthetic */ /* enum */ Iilii cfr_renamed_0;
    public static final /* synthetic */ /* enum */ Iilii l11lIi;
    private final /* synthetic */ boolean IIlll;
    private final /* synthetic */ String lilIIi;
    private final /* synthetic */ Iilii ll1IiI;
    private static /* synthetic */ String[] Iii1I;
    public static final /* synthetic */ /* enum */ Iilii I1iiil;
    public static final /* synthetic */ /* enum */ Iilii iIi11I;
    public static final /* synthetic */ /* enum */ Iilii llI111;
    private static final /* synthetic */ Iilii[] IIiIIl;

    private static /* bridge */ /* synthetic */ void cfr_renamed_1() {
        Iilii.Iii1I[0] = Iilii.cfr_renamed_2(new char[]{'\u062a', '\u3893', '\ub9bd', '\ub80e', '\ub152', '\u3c95', '\ue353', '\u564a', '\uf05c', '\u8edd', '\udded', '\ua732'}, 21897L, -193799367);
        Iilii.Iii1I[1] = Iilii.cfr_renamed_2(new char[]{'\u9556', '\u5463', '\u26e4', '\u7657', '\ub599', '\u9afb', '\u1bda', '\uab2b', '\u8d1d', '\u1be8', '\u39d9', '\udd56'}, 39600L, -1981998210);
        Iilii.Iii1I[2] = Iilii.cfr_renamed_2(new char[]{'\u0011', '\ufe2e', '\ua2e4', '\u3d42', '\u9307', '\u90c7'}, 28605L, 2093218879);
        Iilii.Iii1I[3] = Iilii.cfr_renamed_2(new char[]{'\u9ae0', '\u1626', '\uf985', '\u016e', '\u150f', '\u2e9d', '\uf881', '\u29c4'}, 73449L, -1966164710);
        Iilii.Iii1I[4] = Iilii.cfr_renamed_2(new char[]{'\u1d67', '\u1c78', '\u2846', '\u4e21', '\ue0f7', '\ue99a', '\ua58f', '\ufa01'}, 96898L, -225678619);
        Iilii.Iii1I[5] = Iilii.cfr_renamed_2(new char[]{'\uf3cf', '\ud360', '\uee39', '\ucc9e', '\uf680'}, 43731L, 1400498895);
        Iilii.Iii1I[6] = Iilii.cfr_renamed_2(new char[]{'\ufdd6', '\ue4fd', '\udcf6', '\u74e6', '\u7be9', '\u3815', '\ubaa6', '\ubf11'}, 56625L, -239584130);
        Iilii.Iii1I[7] = Iilii.cfr_renamed_2(new char[]{'\u9ba9', '\u4e48', '\ueb81', '\ub25e', '\u5180', '\u6a62', '\u5473', '\u9bd3'}, 8996L, 108288581);
        Iilii.Iii1I[8] = Iilii.cfr_renamed_2(new char[]{'\uf6a1', '\u9b80', '\ubec5', '\u03d2', '\udd77', '\u5f51'}, 40439L, -1234485417);
        Iilii.Iii1I[9] = Iilii.cfr_renamed_2(new char[]{'\u0bc3', '\ucd3c', '\u62bd', '\u42dc', '\u8f91', '\uc0fd'}, 84650L, 1290868952);
    }

    static {
        Iii1I = new String[10];
        Iilii.cfr_renamed_1();
        l11lIi = new Iilii(Iii1I[8], 0, iIl.cfr_renamed_3(Iii1I[0]), true, null);
        llI111 = new Iilii(Iii1I[5], 1, iIl.cfr_renamed_3(Iii1I[3]), true, null);
        cfr_renamed_0 = new Iilii(Iii1I[2], 2, iIl.cfr_renamed_3(Iii1I[6]), true, null);
        I1iiil = new Iilii(Iii1I[9], 3, iIl.cfr_renamed_3(Iii1I[4]), true, null);
        iIi11I = new Iilii(Iii1I[7], 4, iIl.cfr_renamed_3(Iii1I[1]), true, null);
        IIiIIl = Iilii.cfr_renamed_4();
    }

    public static /* bridge */ /* synthetic */ Iilii[] values() {
        return (Iilii[])IIiIIl.clone();
    }

    private static /* bridge */ /* synthetic */ Iilii[] cfr_renamed_4() {
        return new Iilii[]{l11lIi, llI111, cfr_renamed_0, I1iiil, iIi11I};
    }

    public static /* bridge */ /* synthetic */ Iilii cfr_renamed_5(String string) {
        return Enum.valueOf(Iilii.class, string);
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_2(char[] cArray, long l2, int n) {
        int n2 = 0xD2B1E3DF ^ n;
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
    private /* synthetic */ Iilii(String string2, boolean string2, Iilii iilii) {
        void var5_3;
        void var4_2;
        void cfr_renamed_6;
        void cfr_renamed_7;
        this.lilIIi = iilii;
        this.IIlll = var4_2;
        this.ll1IiI = var5_3;
    }
}
