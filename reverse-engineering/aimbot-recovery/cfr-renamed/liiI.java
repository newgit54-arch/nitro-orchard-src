/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_1309
 */
package dev.virel.obf;

import dev.virel.obf.I1I1l;
import dev.virel.obf.I1Iil;
import dev.virel.obf.Ii11i;
import dev.virel.obf.Iil1i;
import dev.virel.obf.Ilii1;
import dev.virel.obf.Ilil;
import dev.virel.obf.IlilI;
import dev.virel.obf.IllIi;
import dev.virel.obf._1I;
import dev.virel.obf._1II;
import dev.virel.obf.i1li;
import dev.virel.obf.iI1l;
import dev.virel.obf.iIl;
import dev.virel.obf.l;
import dev.virel.obf.lIIi;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1309;

@Environment(value=EnvType.CLIENT)
public final class liiI
extends Ii11i {
    private /* synthetic */ float iill1l;
    private final /* synthetic */ I1Iil<IlilI> liIili;
    private static final /* synthetic */ float cfr_renamed_0 = 620.0f;
    private /* synthetic */ float IIil1i;
    private static final /* synthetic */ float i111li = 55.0f;
    private final /* synthetic */ Ilii1 I1i1ii;
    private final /* synthetic */ Ilii1 Iliiil;
    private /* synthetic */ float Ililii;
    private static final /* synthetic */ float il1iII = 0.9f;
    private static final /* synthetic */ float cfr_renamed_1 = 1.35f;
    private final /* synthetic */ I1Iil<Ilil> l11ll1;
    private final /* synthetic */ i1li IiIill;
    private static final /* synthetic */ float iIiliI = 120.0f;
    private static final /* synthetic */ float cfr_renamed_2 = -90.0f;
    private /* synthetic */ int cfr_renamed_3;
    private final /* synthetic */ _1I Il11li;
    private final /* synthetic */ i1li lIiii1;
    private final /* synthetic */ i1li Il1Il;
    private static final /* synthetic */ float llI1l1 = 15.0f;
    private /* synthetic */ boolean cfr_renamed_4;
    private final /* synthetic */ l IiIii;
    private /* synthetic */ class_1309 lIil1i;
    private static final /* synthetic */ List<Iil1i> liII1l;
    private final /* synthetic */ _1II IlIlil;
    private static final /* synthetic */ float l1iIl = 0.13f;
    private static final /* synthetic */ double ilIII1 = 8.0;
    private final /* synthetic */ l il1l1;
    private /* synthetic */ double iIIlI1;
    private /* synthetic */ int lllIlI;
    private final /* synthetic */ i1li Illll1;
    private /* synthetic */ boolean ii1Iii;
    private static final /* synthetic */ String cfr_renamed_5;
    private /* synthetic */ float I1IiIl;
    private final /* synthetic */ Ilii1 cfr_renamed_6;
    private final /* synthetic */ l l1IIil;
    private static final /* synthetic */ float Iii1i1 = 420.0f;
    private static final /* synthetic */ float IIii1 = 35.0f;
    private static final /* synthetic */ int l1il = 1;
    private static final /* synthetic */ String lI1iiI;
    private final /* synthetic */ Ilii1 Ill111;
    private final /* synthetic */ i1li cfr_renamed_7;
    private final /* synthetic */ Ilii1 cfr_renamed_8;
    private final /* synthetic */ Ilii1 l11iI1;
    private static final /* synthetic */ float cfr_renamed_9 = 200.0f;
    private static /* synthetic */ String[] lI1III;
    private /* synthetic */ double illl11;
    private static final /* synthetic */ double lIi1lI = 1.0;
    private static final /* synthetic */ float lIlil = 490.0f;
    private /* synthetic */ double Ii1iIl;
    private /* synthetic */ float l1IIII;
    private static final /* synthetic */ double I11iIl = 10.0;
    private final /* synthetic */ i1li iill;
    private /* synthetic */ long IlIili;
    private /* synthetic */ double iilili;
    private final /* synthetic */ i1li I1iI1;
    private static final /* synthetic */ float cfr_renamed_10 = 10.0f;
    private final /* synthetic */ lIIi cfr_renamed_11;
    private final /* synthetic */ l lIill;
    private final /* synthetic */ Ilii1 il11Ii;
    private static final /* synthetic */ float cfr_renamed_12 = 90.0f;
    private final /* synthetic */ I1Iil<I1I1l> lIll;
    private final /* synthetic */ i1li Ii1li;
    private final /* synthetic */ l iIl1li;
    private static final /* synthetic */ float Ilii = 0.17f;
    private static final /* synthetic */ float lii1II = 0.018f;
    private /* synthetic */ float lI11I1;
    private /* synthetic */ double IIIli1;
    private static final /* synthetic */ String ili1il;
    private final /* synthetic */ Ilii1 llIIii;
    private static final /* synthetic */ float li1I1I = 1.0f;

    private static /* bridge */ /* synthetic */ String cfr_renamed_13(char[] cArray, long l2, int n) {
        int n2 = 0x7095B12E ^ n;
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

    public /* synthetic */ liiI() {
        super(iIl.cfr_renamed_14(lI1III[21]), IllIi.iI1llI, iIl.cfr_renamed_14(lI1III[6]));
        this.liIili = this.cfr_renamed_15(new I1Iil<IlilI>(iIl.cfr_renamed_14(lI1III[16]), IlilI.class, IlilI.IlIllI));
        this.lIll = this.cfr_renamed_15(new I1Iil<I1I1l>(iIl.cfr_renamed_14(lI1III[31]), I1I1l.class, I1I1l.i11i1i));
        this.iIl1li = this.cfr_renamed_15(new l(iIl.cfr_renamed_14(lI1III[20]), 1.0, 8.0, 1.0, 10.0, 0.1));
        this.lIill = this.cfr_renamed_15(new l(iIl.cfr_renamed_14(lI1III[33]), 1.0, 8.0, 1.0, 10.0, 0.1));
        this.l1IIil = this.cfr_renamed_15(new l(iIl.cfr_renamed_14(lI1III[18]), 0.89, 0.93, 0.8, 1.0, 0.01));
        this.il1l1 = this.cfr_renamed_15(new l(iIl.cfr_renamed_14(lI1III[37]), 0.89, 0.93, 0.8, 1.0, 0.01));
        this.Iliiil = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[12]), false));
        this.IiIill = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[27]), 22.0, 0.0, 100.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[17])));
        this.Illll1 = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[8]), 0.0, 0.0, 500.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[7])));
        this.I1iI1 = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[35]), 26.0, 0.0, 100.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[17])));
        this.cfr_renamed_7 = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[30]), 39.0, 0.0, 100.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[17])));
        this.iill = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[29]), 65.0, 0.0, 100.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[17])));
        this.IlIlil = this.cfr_renamed_15(new _1II(iIl.cfr_renamed_14(lI1III[32]), liII1l, Set.of(cfr_renamed_5, lI1iiI, ili1il)));
        this.l11ll1 = this.cfr_renamed_15(new I1Iil<Ilil>(iIl.cfr_renamed_14(lI1III[25]), Ilil.class, Ilil.i1i1II));
        this.l11iI1 = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[34]), false));
        this.Ii1li = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[26]), 3.0, 1.0, 3.0, 0.01).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[9])));
        this.IiIii = this.cfr_renamed_15(new l(iIl.cfr_renamed_14(lI1III[19]), 2.7, 3.0, 2.0, 3.0, 0.01).cfr_renamed_17(iIl.cfr_renamed_14(lI1III[9])));
        this.Il1Il = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[13]), 3.0, 1.0, 8.0, 0.01).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[9])));
        this.lIiii1 = this.cfr_renamed_15(new i1li(iIl.cfr_renamed_14(lI1III[23]), 180.0, 2.0, 360.0, 1.0).cfr_renamed_16(iIl.cfr_renamed_14(lI1III[15])));
        this.Ill111 = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[36]), true));
        this.I1i1ii = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[24]), true));
        this.llIIii = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[11]), true));
        this.cfr_renamed_6 = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[14]), false));
        this.il11Ii = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[10]), false));
        this.cfr_renamed_8 = this.cfr_renamed_15(new Ilii1(iIl.cfr_renamed_14(lI1III[22]), false));
        this.cfr_renamed_11 = this.cfr_renamed_15(new lIIi(iIl.cfr_renamed_14(lI1III[28])));
        this.IlIili = Long.MIN_VALUE;
        this.Il11li = new _1I();
        this.lllIlI = -1;
        this.cfr_renamed_11.cfr_renamed_18(this.cfr_renamed_8::cfr_renamed_19);
        this.Ii1li.cfr_renamed_18(() -> (Boolean)this.l11iI1.cfr_renamed_19() == false);
        this.IiIii.cfr_renamed_18(this.l11iI1::cfr_renamed_19);
    }

    static {
        lI1III = new String[38];
        liiI.cfr_renamed_20();
        cfr_renamed_5 = iIl.cfr_renamed_14(lI1III[3]);
        lI1iiI = iIl.cfr_renamed_14(lI1III[2]);
        ili1il = iIl.cfr_renamed_14(lI1III[1]);
        liII1l = List.of(new Iil1i(cfr_renamed_5, iI1l.iIII1I.toString()), new Iil1i(lI1iiI, iI1l.l1IIi1.toString()), new Iil1i(ili1il, iI1l.I11iii.toString()));
    }

    private static /* bridge */ /* synthetic */ void cfr_renamed_20() {
        liiI.lI1III[0] = liiI.cfr_renamed_13(new char[]{'\u9820', '\u0b15', '\u8b46', '\uc23f', '\ufc7f', '\ue1fa', '\uefe2', '\u31b3'}, 50228L, 1798856176);
        liiI.lI1III[1] = liiI.cfr_renamed_13(new char[]{'\u8313', '\u067b', '\ueddc', '\u17fb', '\ubb56', '\ue6fa', '\uda0b', '\u8452'}, 64338L, -1819317589);
        liiI.lI1III[2] = liiI.cfr_renamed_13(new char[]{'\u97ca', '\u99f4', '\u4892', '\u04fd', '\ud2f6', '\u9318', '\uf1b6', '\uca4a'}, 30954L, 1752723067);
        liiI.lI1III[3] = liiI.cfr_renamed_13(new char[]{'\u4357', '\u73fb', '\ubc94', '\u0b6d', '\u71f1', '\ud55c', '\ua30b', '\ucd8a'}, 68250L, -241806388);
        liiI.lI1III[4] = liiI.cfr_renamed_13(new char[0], 99303L, -730649541);
        liiI.lI1III[5] = liiI.cfr_renamed_13(new char[]{'\ucb8a', '\u6097', '\uaa2e', '\ua3fb', '\u3614', '\u8d1d', '\u50e4', '\u0687', '\u746a', '\ub93a', '\u0717', '\u97ac', '\udf4c', '\u696d', '\u46e0', '\u252c', '\u378b', '\u6382', '\u914d', '\uef29', '\ue31a', '\u7530', '\ue2ac', '\ue90e', '\u6049', '\u0880', '\u6f82', '\ufc82'}, 54696L, -14554241);
        liiI.lI1III[6] = liiI.cfr_renamed_13(new char[]{'\uad29', '\u8a61', '\u4b0e', '\u1c85', '\u2b3f', '\uab39', '\ud77c', '\ud2ff', '\udc2b', '\ub55f', '\ua339', '\u7cab'}, 19997L, -944411243);
        liiI.lI1III[7] = liiI.cfr_renamed_13(new char[]{'\u3e01', '\u9e4c', '\u3351', '\uedf2'}, 96674L, -1621392031);
        liiI.lI1III[8] = liiI.cfr_renamed_13(new char[]{'\u5869', '\ufa63', '\u6211', '\u79c9', '\u0f70', '\ub8fa', '\u6c37', '\u0c9a', '\u04e6', '\ufcc1', '\u59c6', '\u8a33', '\u528e', '\ud377', '\ucc45', '\uc60a', '\u7db7', '\uc0da', '\ua02b', '\u2142'}, 33149L, -1623142034);
        liiI.lI1III[9] = liiI.cfr_renamed_13(new char[]{'\u8812', '\uf1a8', '\u2c27', '\u898e'}, 28743L, 503319971);
        liiI.lI1III[10] = liiI.cfr_renamed_13(new char[]{'\u8124', '\ud9d6', '\uc3e0', '\ua9b1', '\ud8ce', '\u466d', '\u9105', '\uae25', '\uf899', '\ub58f', '\uc124', '\ubac1', '\u26fe', '\ub016', '\uc237', '\u2fc2'}, 75139L, 771452877);
        liiI.lI1III[11] = liiI.cfr_renamed_13(new char[]{'\ufb75', '\u1408', '\u9067', '\u0909', '\ubcec', '\ua9ea', '\u632f', '\u9a17', '\u7329', '\u1c08', '\u53dd', '\u7cca', '\uae76', '\u19c6', '\uada8', '\ua472'}, 12293L, -296784477);
        liiI.lI1III[12] = liiI.cfr_renamed_13(new char[]{'\u4fd3', '\u092b', '\u418c', '\u35c2', '\u0165', '\u7ce2', '\u8f12', '\uc93c', '\ud56b', '\u86ee', '\ua9b1', '\uac7d', '\u4c0f', '\ude37', '\u010e', '\u4779', '\u9e39', '\u9de7', '\u947a', '\u9686'}, 15759L, 1965139664);
        liiI.lI1III[13] = liiI.cfr_renamed_13(new char[]{'\u89e9', '\u08b5', '\ub8c6', '\u1d22', '\u520a', '\uca9c', '\u9b06', '\udcb4', '\u1f59', '\ue66a', '\u85ec', '\uc90c', '\u97ac', '\u125d', '\ue0e6', '\u0b4c'}, 70447L, 1599322316);
        liiI.lI1III[14] = liiI.cfr_renamed_13(new char[]{'\u7b21', '\ubdaf', '\u3c1a', '\udb17', '\ud459', '\u542f', '\ub85c', '\u2b8c', '\u3d21', '\u5a59', '\ue3dd', '\u3ba6'}, 46286L, 2002468787);
        liiI.lI1III[15] = liiI.cfr_renamed_13(new char[]{'\u1344', '\u370b', '\u6fd0', '\ue073'}, 9258L, 1366855330);
        liiI.lI1III[16] = liiI.cfr_renamed_13(new char[]{'\uf1d8', '\ud173', '\u187a', '\ud332', '\ua251', '\u60ac', '\u2b82', 'b'}, 42429L, 319254095);
        liiI.lI1III[17] = liiI.cfr_renamed_13(new char[]{'\u8f63', '\u0844', '\u951e', '\uedc2'}, 17501L, -1002806812);
        liiI.lI1III[18] = liiI.cfr_renamed_13(new char[]{'\u053f', '\udaf5', '\u3480', '\uccc9', '\u4ab7', '\uf6d7', '\u2b3e', '\u39ff', '\u0d2b', '\ub667', '\u4001', '\u00b6', '\ufb0f', '\ud3a7', '\u88ca', '\u3c88', '\u605f', '\ua699', '\u5306', '\uc0c2'}, 12194L, -38468090);
        liiI.lI1III[19] = liiI.cfr_renamed_13(new char[]{'\uabf7', '\uf059', '\ue868', '\u6412', '\u24f8', '\u840d', '\u3ab9', '\uae67', '\u3687', '\ua935', '\ud6d9', '\u09f1', '\ubd09', '\u8427', '\uf3fc', '\u53e0'}, 60194L, -1005447650);
        liiI.lI1III[20] = liiI.cfr_renamed_13(new char[]{'\u3473', '\u0ed1', '\u59a7', '\uc56c', '\ubbba', '\u1676', '\u4f29', '\ud15e', '\uaf82', '\u890c', '\ue002', '\u2a4c', '\u8c0c', '\u7f91', '\u0eb6', '\u3b0e', '\ua4f8', '\u3bca', '\u1a91', '\u1fbd', '\ucc91', '\u7570', '\u226a', '\u6062'}, 66257L, -1365286751);
        liiI.lI1III[21] = liiI.cfr_renamed_13(new char[]{'\ude71', '\u2c0a', '\u76b2', '\uacae', '\u05ad', '\ub621', '\u9ee6', '\u6544', '\uc29b', '\u7a65', '\u73cb', '\uda82'}, 29255L, -1226287203);
        liiI.lI1III[22] = liiI.cfr_renamed_13(new char[]{'\u3c94', '\uc4a3', '\ub5a6', '\udf92', '\ua6c2', '\u0c21', '\u56ca', '\u7acd', '\ub564', '\u0e58', '\uac87', '\u9e56', '\ue7c8', '\u1898', '\ue3d1', '\u2e02'}, 64884L, 1726146405);
        liiI.lI1III[23] = liiI.cfr_renamed_13(new char[]{'\u73a6', '\uadd7', '\ua996', '\ud512'}, 493L, 723194676);
        liiI.lI1III[24] = liiI.cfr_renamed_13(new char[]{'\u1839', '\uad5b', '\u66be', '\u7b89', '\u85fe', '\u9a67', '\u7077', '\u7301', '\u106d', '\ud9cc', '\u8786', '\ud66f', '\uc42e', '\u91af', '\ud6f0', '\u446e'}, 93209L, 1328177615);
        liiI.lI1III[25] = liiI.cfr_renamed_13(new char[]{'\ud14d', '\u17d9', '\uacab', '\uffd9', '\u6e77', '\u2406', '\u5a33', '\ucd99', '\u688f', '\uf26d', '\u62b5', '\u16cd', '\u4b4d', '\u7824', '\u0eaa', '\u127e'}, 25597L, 365113814);
        liiI.lI1III[26] = liiI.cfr_renamed_13(new char[]{'\ua933', '\ue8a1', '\u5774', '\uc4ba', '\u3801', '\ua3cf', '\u65f1', '\u53b2'}, 87715L, 1019257943);
        liiI.lI1III[27] = liiI.cfr_renamed_13(new char[]{'\uccfa', '\u3954', '\ua79e', '\ue66d', '\u94ee', '\u9670', '\ud5bf', '\u58f1', '\u3a90', '\u69c1', '\ucf17', '\u54ae', '\u4b6a', '\ucd78', '\u7fa3', '\ufc22'}, 58410L, 1166889039);
        liiI.lI1III[28] = liiI.cfr_renamed_13(new char[]{'\u84d3', '\ue193', '\u3733', '\uddd6', '\uea53', '\uff6b', '\u2b3a', '\ua746', '\u8b2b', '\u327b', '\ua9c4', '\ue86b'}, 28981L, -1971782760);
        liiI.lI1III[29] = liiI.cfr_renamed_13(new char[]{'\u611f', '\ua73f', '\ua783', '\ufa36', '\u2600', '\uce55', '\udfb3', '\u1baf', '\ucab5', '\ua0b7', '\u651c', '\uaa9f', '\u119f', '\u2d37', '\u96be', '\u9692'}, 89079L, 1741814835);
        liiI.lI1III[30] = liiI.cfr_renamed_13(new char[]{'\udd66', '\ua76b', '\ud398', '\ua98a', '\ub2c2', '\ud50b', '\u8552', '\u3b05', '\ude9d', '\ub201', '\u5e67', '\u9d5a', '\ud2ce', '\uf709', '\u611e', '\u5c82'}, 87188L, 219165551);
        liiI.lI1III[31] = liiI.cfr_renamed_13(new char[]{'\u66df', '\u398b', '\ufce8', '\u3ed4', '\u3ab9', '\ue6c5', '\u1cbe', '\u521b', '\ue8de', '\ubc6b', '\uba1d', '\uf4e6', '\u682b', '\u5465', '\u3311', '\uf712'}, 96028L, -369197153);
        liiI.lI1III[32] = liiI.cfr_renamed_13(new char[]{'\ud108', '\u2467', '\u1563', '\u5955', '\ueb67', '\uc366', '\u257a', '\u8ee8', '\u044c', '\udb3a', '\u7423', '\u8d1a'}, 46218L, -1711028999);
        liiI.lI1III[33] = liiI.cfr_renamed_13(new char[]{'\u24f5', '\u4e65', '\u4f6c', '\u6a80', '\u76cd', '\u6c57', '\u745c', '\ubc22', '\u798a', '\ue17f', '\u58fa', '\ud9a7', '\u1ec3', '\ufb09', '\u2e67', '\uea5c', '\ue133', '\ud565', '\u2435', '\u718a'}, 12080L, -1841963879);
        liiI.lI1III[34] = liiI.cfr_renamed_13(new char[]{'\ufb66', '\udae9', '\u082c', '\ua3ea', '\ueed8', '\u84d5', '\u2e61', '\ud457', '\ue8a2', '\uafd7', '\u3788', '\ud07d', '\udaec', '\u65d7', '\uc88b', 'M', '\ue83a', '\u3289', '\u7cb5', '\u396b', '\ucf74', '\u5952', '\uadb3', '\ub9e2'}, 66462L, 2115316807);
        liiI.lI1III[35] = liiI.cfr_renamed_13(new char[]{'\u7d7e', '\u0d47', '\u934b', '\udbbd', '\ud247', '\uee13', '\ubb8f', '\u8cb1', '\u5bea', '\u6f6b', '\udbab', '\ub75f'}, 52194L, 1523025719);
        liiI.lI1III[36] = liiI.cfr_renamed_13(new char[]{'\u2f3b', '\udfec', '\u86ee', '\u1485', '\u5034', '\u4372', '\u1a0e', '\u402f', '\ubf12', '\u653b', '\uf1f4', '\ub382', '\u149f', '\uc1c8', '\u6643', '\u38e2'}, 53227L, 2076823383);
        liiI.lI1III[37] = liiI.cfr_renamed_13(new char[]{'\u3533', '\u9f14', '\u9f1b', '\u681d', '\u0395', '\u5cc3', '\u8dbf', '\u2796', '\ue452', '\u73f3', '\u5b7c', '\u630f', '\u72fe', '\u2a7b', '\u0cc7', '\uf887'}, 44927L, -378588949);
    }
}
