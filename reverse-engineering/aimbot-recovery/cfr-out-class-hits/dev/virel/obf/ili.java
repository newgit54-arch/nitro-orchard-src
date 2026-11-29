/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package dev.virel.obf;

import dev.virel.obf.I1Iil;
import dev.virel.obf.Ii11i;
import dev.virel.obf.IlIi;
import dev.virel.obf.Ilii1;
import dev.virel.obf.IllIi;
import dev.virel.obf.i1li;
import dev.virel.obf.iIl;
import dev.virel.obf.iiiI;
import dev.virel.obf.l;
import dev.virel.obf.l11I;
import dev.virel.obf.lIIi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Environment(value=EnvType.CLIENT)
public final class ili
extends Ii11i {
    private final /* synthetic */ Ilii1 Iilii;
    private static final /* synthetic */ long l1ill = 325L;
    private final /* synthetic */ i1li lilII1;
    private /* synthetic */ long lli11i;
    private final /* synthetic */ I1Iil<IlIi> 1lil1I;
    private final /* synthetic */ l IlI1lI;
    private final /* synthetic */ Ilii1 lIiIii;
    private final /* synthetic */ Ilii1 Ili1Ii;
    private /* synthetic */ double i1II;
    private final /* synthetic */ iiiI 1I1lil;
    private /* synthetic */ int I1il1l;
    private final /* synthetic */ l i1i1ii;
    private final /* synthetic */ lIIi lIl1i1;
    private /* synthetic */ Object lll1lI;
    private /* synthetic */ long 1iIlli;
    private final /* synthetic */ l llI1iI;
    private final /* synthetic */ l l1lII;
    private /* synthetic */ boolean 1iII1I;
    private /* synthetic */ long illilI;
    private /* synthetic */ double il1I1;
    private static final /* synthetic */ double 1Il1i = 0.2;
    private final /* synthetic */ Ilii1 IiIi1l;
    private final /* synthetic */ Ilii1 Ii11i1;
    private /* synthetic */ double l1iIII;
    private /* synthetic */ int Ill1iI;
    private final /* synthetic */ Ilii1 1l;
    private final /* synthetic */ Ilii1 1I1l11;
    private /* synthetic */ boolean i111il;
    private /* synthetic */ int li111;
    private final /* synthetic */ Ilii1 Il1i;
    private /* synthetic */ int lii1i1;
    private /* synthetic */ l11I IliiI1;
    private static /* synthetic */ String[] ililiI;
    private /* synthetic */ boolean ililI;

    private static /* bridge */ /* synthetic */ String class I111(char[] cArray, long l2, int n) {
        int n2 = 0x84C0411A ^ n;
        for (int j = 0; j < cArray.length; ++j) {
            n2 = n2 ^ (int)l2 ^ ~j;
            n2 ^= n - j * cArray.length;
            n2 = -n2 * n | j;
            cArray[j] = (char)(cArray[j] ^ n2);
            int n3 = j & 0xFF;
            n = n << n3 | n >>> -n3;
            l2 ^= (long)n3;
        }
        return new String(cArray);
    }

    public /* synthetic */ ili(iiiI iiiI2) {
        super(iIl.interface l11I(ililiI[16]), IllIi.iI1llI, iIl.interface l11I(ililiI[11]));
        this.1lil1I = this.private iI(new I1Iil<IlIi>(iIl.interface l11I(ililiI[10]), IlIi.class, IlIi.I11Il1));
        this.1l = this.private iI(new Ilii1(iIl.interface l11I(ililiI[17]), false));
        this.lilII1 = this.private iI(new i1li(iIl.interface l11I(ililiI[3]), 3.0, 1.0, 3.0, 0.01).return Ii(iIl.interface l11I(ililiI[1])));
        this.llI1iI = this.private iI(new l(iIl.interface l11I(ililiI[17]), 2.7, 3.0, 1.0, 3.0, 0.01).float Ii(iIl.interface l11I(ililiI[1])));
        this.i1i1ii = this.private iI(new l(iIl.interface l11I(ililiI[9]), 0.89, 0.93, 0.8, 1.0, 0.01));
        this.l1lII = this.private iI(new l(iIl.interface l11I(ililiI[7]), 0.89, 0.93, 0.8, 1.0, 0.01));
        this.IlI1lI = this.private iI(new l(iIl.interface l11I(ililiI[5]), 0.0, 0.0, 0.0, 500.0, 1.0).float Ii(iIl.interface l11I(ililiI[14])));
        this.Ili1Ii = this.private iI(new Ilii1(iIl.interface l11I(ililiI[4]), true));
        this.IiIi1l = this.private iI(new Ilii1(iIl.interface l11I(ililiI[13]), false));
        this.1I1l11 = this.private iI(new Ilii1(iIl.interface l11I(ililiI[15]), false));
        this.Il1i = this.private iI(new Ilii1(iIl.interface l11I(ililiI[12]), true));
        this.Iilii = this.private iI(new Ilii1(iIl.interface l11I(ililiI[6]), false));
        this.lIiIii = this.private iI(new Ilii1(iIl.interface l11I(ililiI[8]), false));
        this.Ii11i1 = this.private iI(new Ilii1(iIl.interface l11I(ililiI[18]), false));
        this.lIl1i1 = this.private iI(new lIIi(iIl.interface l11I(ililiI[2])));
        this.IliiI1 = l11I.lII1ll;
        this.I1il1l = Integer.MIN_VALUE;
        this.li111 = -1;
        this.lii1i1 = Integer.MIN_VALUE;
        this.Ill1iI = Integer.MIN_VALUE;
        this.1I1lil = iiiI2;
        this.lilII1.synchronized Ii(() -> (Boolean)this.1l.break Ii() == false);
        this.llI1iI.synchronized Ii(this.1l::break Ii);
        this.lIl1i1.synchronized Ii(this.Ii11i1::break Ii);
    }

    private static /* bridge */ /* synthetic */ void short iII1() {
        ili.ililiI[0] = ili.class I111(new char[]{'\u2ad5', '\ufa81', '\u38c2', '\ude73', '\u764f', '\ufc5a', '\u4262', '\u254b'}, 25178L, 1117504101);
        ili.ililiI[1] = ili.class I111(new char[]{'\uadec', '\u1010', '\u95b6', '\u133a'}, 50483L, -1652167744);
        ili.ililiI[2] = ili.class I111(new char[]{'\ua40a', '\u83c3', '\ufc3e', '\u412e', '\uc4ba', '\u926b', '\u17aa', '\u8ed6', '\u418b', '\u958b', '\uad95', '\uc02f'}, 73072L, -1256195157);
        ili.ililiI[3] = ili.class I111(new char[]{'\u2d67', '\u9d5d', '\u7719', '\ue846', '\ufd19', '\ub25f', '\u7010', '\u79ea'}, 99699L, -40456769);
        ili.ililiI[4] = ili.class I111(new char[]{'\u8c3d', '\u2734', '\uf4f6', '\u6401', '\u0296', '\ubb02', '\ua936', '\uc577', '\u57ba', '\u9c7c', '\u40fc', '\udaae', '\u5224', '\uea44', '\u9f09', '\u0d72'}, 72510L, 973167452);
        ili.ililiI[5] = ili.class I111(new char[]{'\u44a1', '\u5771', '\ub5e4', '\u40f1', '\ude83', '\ub33a', '\u2d5f', '\ue012', '\ud2a5', '\ud693', '\u8c76', '\u6f03', '\uafdc', '\u8497', '\u4084', '\u18ba', '\u41be', '\uff3e', '\uee4b', '\uaa46'}, 20034L, 758718800);
        ili.ililiI[6] = ili.class I111(new char[]{'\u117a', '\u0be3', '\u9d67', '\u6a9e', '\u8974', '\u0a09', '\u062c', '\u0e25', '\ud99a', '\ud581', '\u43c9', '\u166e', '\u474d', '\uee67', '\uea1f', '\u7dc9', '\ufd37', '\ub9e9', '\u244e', '\uec0e', '\ubc94', '\u0a4f', '\u8d93', 'q', '\u818e', '\u78c6', '\u1a2a', '\u5cd0'}, 84148L, -1372547385);
        ili.ililiI[7] = ili.class I111(new char[]{'\uedc9', '\u2f06', '\ue2e7', '\u21e9', '\u96a5', '\u2eb3', '\u9396', '\u8be6', '\uaa96', '\u5da7', '\uaf7d', '\u203b', '\u9d0c', '\u2309', '\uca37', '\u8147'}, 99915L, -1452168530);
        ili.ililiI[8] = ili.class I111(new char[]{'\uaab4', '\u8b10', '\ue40c', '\uaf71', '\uc4fd', '\u4cb5', '\u773c', '\u683d', '\u6dee', '\u2ec9', '\u20e5', '\u7df5', '\udddd', '\ua314', '\ucb27', '\u28d2'}, 67732L, -943715878);
        ili.ililiI[9] = ili.class I111(new char[]{'\u0aab', '\u5b69', '\uc038', '\uc7a5', '\u402e', '\u373d', '\ueeb6', '\u6807', '\ud84f', '\u1e71', '\udcd1', '\u7532', '\u54ce', '\uf547', '\uae9a', '\u32e8', '\u1310', '\u273b', '\ud606', '\u3b6a'}, 61248L, 701229998);
        ili.ililiI[10] = ili.class I111(new char[]{'\uff88', '\uc80f', '\u7724', '\uc258', '\u03bb', '\u45b5', '\u9c6f', '\ud80b', '\uaacd', '\ue79b', '\ufa59', '\u5e62', '\u4a9a', '\u4cd5', '\ud461', '\u0eb2'}, 38783L, 1995958287);
        ili.ililiI[11] = ili.class I111(new char[]{'\u44c5', '\ucb60', '\u6488', '\u4cfe', '\u3ddf', '\uc4dd', '\ucd54', '\uc3b8', '\u3868', '\ub1cf', '\uae3d', '\ubb0a', '\u3eff', '\u5a87', '\u4331', '\ud039', '\u29fa', '\u6f85', '\u590b', '\u6cbd', '\u741d', '\ucff0', '\u984f', '\u6a61', '\u89ce', '\u164e', '\uac99', '\uebaa', '\u6fa9', '\u172b', '\uc41a', '\u7ebc', '\uaa81', '\ua525', '\uab13', '\ub6e7', '\u15a2', '\ue108', '\u3d6f', '\ua768', '\u5d0e', '\u4e64', '\ucb5b', '\u8fb3', '\ue41d', '\uf5ba', '\u0fdd', '\ufaab', '\ucb78', '\uf9f7', '\ua679', '\u94b8', '\ud47b', '\u225b', '\ue3d5', '\ub0b2', '\uca97', '\udb39', '\u9fa3', '\ucf3e', '\u5f0c', '\u9589', '\ufc3d', '\u7fe5', '\u9ed0', '\u6111', '\u97bc', '\u7896'}, 31445L, 1155617959);
        ili.ililiI[12] = ili.class I111(new char[]{'\uff11', '\u1cdb', '\u8ea3', '\u873d', '\u6494', '\u1065', '\uc1be', '\ud5c9', '\u0b39', '\ua50c', '\ude36', '\u6b1b', '\u2c9e', '\u1bff', '\u8ed1', '\u57ee'}, 74683L, -829908816);
        ili.ililiI[13] = ili.class I111(new char[]{'\ua7ca', '\u09e7', '\ucba2', '\udd6b', '\u6998', '\ue1cf', '\u6df5', '\ub50c', '\ud132', '\ud80b', '\uf7e8', '\uc536'}, 69063L, 2114615268);
        ili.ililiI[14] = ili.class I111(new char[]{'\ud08e', '\uec48', '\ufa5c', '\u422a'}, 94375L, -250013521);
        ili.ililiI[15] = ili.class I111(new char[]{'\u7427', '\u30bb', '\ubda4', '\u2f0e', '\u5616', '\u70c2', '\u3922', '\u680c', '\u3f58', '\ua2e8', '\u09a1', '\u8979', '\u80ed', '\u9825', '\u785e', '\u5499', '\u9bb3', '\ubca9', '\u3f97', '\u3b0e'}, 68130L, 604492532);
        ili.ililiI[16] = ili.class I111(new char[]{'\u0aca', '\ueffe', '\ud669', '\u2ac3', '\uadc9', '\u4005', '\uc9aa', '\u1d6c', '\u1099', '\ueb53', '\u9259', '\u1646', '\u57d6', '\uf9de', '\ud913', '\u14b2'}, 30765L, -2094312879);
        ili.ililiI[17] = ili.class I111(new char[]{'\ub445', '\uf513', '\u064d', '\ua4ca', '\u44d3', '\u4fed', '\uec11', '\u272f', '\u5f10', '\ud3d7', '\uf488', '\u423d', '\u4c4d', '\ud117', '\uff6a', '\ua8cd', '\u67dc', '\ud5e7', '\uc899', '\ubb8f', '\u2d57', '\ub2fa', '\ua7db', '\ueee2'}, 76523L, -706623126);
        ili.ililiI[18] = ili.class I111(new char[]{'\ub717', '\u5ebb', '\ub39e', '\u5452', '\ubbe1', '\ua95d', '\u4fc4', '\u878d', '\u188e', '\ub16a', '\u7297', '\uc2be', '\u033c', '\u3a05', '\u4d88', '\u346b', '\u62ec', '\uda7e', '\u7d4c', '\ub4a2', '\u1c9e', '\uc7f2', '\uc93b', '\u9242'}, 38834L, -792056124);
        ili.ililiI[19] = ili.class I111(new char[0], 9343L, 264403752);
    }

    static {
        ililiI = new String[20];
        ili.short iII1();
    }
}

