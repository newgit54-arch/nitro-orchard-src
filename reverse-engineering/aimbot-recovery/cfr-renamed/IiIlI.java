/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf.iI1l;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/*
 * Exception performing whole class analysis ignored.
 */
@Environment(value=EnvType.CLIENT)
private static final class IiIlI
extends Enum<IiIlI> {
    public static final /* synthetic */ /* enum */ IiIlI il1lIi;
    public static final /* synthetic */ /* enum */ IiIlI ll1lI;
    public static final /* synthetic */ /* enum */ IiIlI ll111i;
    private static /* synthetic */ String[] li1lIl;
    private static final /* synthetic */ IiIlI[] l11lil;
    private final /* synthetic */ iI1l il1I1l;

    public static /* bridge */ /* synthetic */ IiIlI[] values() {
        return (IiIlI[])l11lil.clone();
    }

    private static /* bridge */ /* synthetic */ IiIlI[] cfr_renamed_0() {
        return new IiIlI[]{ll111i, il1lIi, ll1lI};
    }

    static {
        li1lIl = new String[3];
        IiIlI.cfr_renamed_1();
        ll111i = new IiIlI(li1lIl[1], 0, iI1l.iIII1I);
        il1lIi = new IiIlI(li1lIl[0], 1, iI1l.l1IIi1);
        ll1lI = new IiIlI(li1lIl[2], 2, iI1l.I11iii);
        l11lil = IiIlI.cfr_renamed_0();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private /* synthetic */ IiIlI(iI1l iI1l2) {
        void var3_2;
        void cfr_renamed_2;
        void cfr_renamed_3;
        this.il1I1l = var3_2;
    }

    private static /* bridge */ /* synthetic */ void cfr_renamed_1() {
        IiIlI.li1lIl[0] = IiIlI.cfr_renamed_4(new char[]{'\uf769', '\u16b3', '\u311b', '\ud880', '\u9b70'}, 94914L, 1084383373);
        IiIlI.li1lIl[1] = IiIlI.cfr_renamed_4(new char[]{'\uc9e4', '\u87d0', '\ueecf', '\ua80f'}, 77762L, 978529254);
        IiIlI.li1lIl[2] = IiIlI.cfr_renamed_4(new char[]{'\u47e4', '\u5124', '\u780d', '\uad88'}, 58868L, 54187625);
    }

    public static /* bridge */ /* synthetic */ IiIlI cfr_renamed_5(String string) {
        return Enum.valueOf(IiIlI.class, string);
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_4(char[] cArray, long l2, int n) {
        int n2 = 0x22A3C093 ^ n;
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
}
