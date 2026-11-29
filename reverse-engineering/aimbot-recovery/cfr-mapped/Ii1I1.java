/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_1309
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 */
package dev.virel.obf;

import dev.virel.obf.iI1l;
import dev.virel.obf.iIl;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

@Environment(value=EnvType.CLIENT)
public interface Ii1I1 {
    public static final /* synthetic */ String Iil;
    public static final /* synthetic */ String Ii1l1i;
    public static final /* synthetic */ String i1l1ii;
    public static final /* synthetic */ String IIlIli;
    public static final /* synthetic */ String[] lIIlii;

    public static /* bridge */ /* synthetic */ void ANLV4czskYaC911F() {
        Ii1I1.lIIlii[0] = Ii1I1.DlDLgLNnFWWWiKYd(new char[]{'\ua8a5', '\u3644', '\u5144', '\u1857', '\ua607', '\u2f20', '\u664b', '\ueab2', '\uf4b8', '\u413e', '\u4722', '\ud137', '\u7e15', '\u4b35', '\uc1ef', '\u7926', '\u207f', '\uade0', '\u99cf', '\uc382'}, 84233L, 1648780339);
        Ii1I1.lIIlii[1] = Ii1I1.DlDLgLNnFWWWiKYd(new char[]{'\uef08', '\u3770', '\ubf54', '\uc807', '\u18ec', '\u5f9a', '\u33da', '\ub4b2', '\ua509', '\uba2a', '\ub6b6', '\u2ed3', '\u8384', '\ud8ea', '\u61fa', '\u437c', '\ub5bc', '\u1a74', '\u373d', '\ue946'}, 72756L, 2122049183);
        Ii1I1.lIIlii[2] = Ii1I1.DlDLgLNnFWWWiKYd(new char[]{'\u1dbb', '\u2a84', '\u234c', '\u1d5f', '\uddb4', '\u1528', '\u1da2', '\udb62', '\u124d', '\u524a', '\u52d6', '\ub447', '\ud0f6', '\u6067', '\u774e', '\uaa4a', '\u43d4', '\u2178', '\u7ccb', '\uc90e'}, 66808L, -1377331618);
        Ii1I1.lIIlii[3] = Ii1I1.DlDLgLNnFWWWiKYd(new char[]{'\ua9ed', '\u9343', '\ud4df', '\u80a5', '\u83b5', '\u131c', '\u753b', '\ufa28', '\ub759', '\u94bc', '\ue2d8', '\uea72'}, 63221L, 1809509847);
    }

    private static /* bridge */ /* synthetic */ void addPriority(List<iI1l> list, iI1l iI1l2, boolean bl) {
        if (bl && !list.contains((Object)iI1l2)) {
            list.add(iI1l2);
        }
    }

    static {
        lIIlii = new String[4];
        Ii1I1.ANLV4czskYaC911F();
        Iil = iIl.cfr_renamed_0(lIIlii[3]);
        i1l1ii = iIl.cfr_renamed_0(lIIlii[0]);
        Ii1l1i = iIl.cfr_renamed_0(lIIlii[1]);
        IIlIli = iIl.cfr_renamed_0(lIIlii[2]);
    }

    public static /* bridge */ /* synthetic */ List<iI1l> orderedParts(iI1l iI1l2, boolean bl, boolean bl2, boolean bl3) {
        iI1l iI1l3 = iI1l2 == null ? iI1l.l1IIi1 : iI1l2;
        ArrayList<iI1l> arrayList = new ArrayList<iI1l>(3);
        arrayList.add(iI1l3);
        Ii1I1.addPriority(arrayList, iI1l.iIII1I, bl);
        Ii1I1.addPriority(arrayList, iI1l.l1IIi1, bl2);
        Ii1I1.addPriority(arrayList, iI1l.I11iii, bl3);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ String DlDLgLNnFWWWiKYd(char[] cArray, long l, int n) {
        int n2 = 0xA55F76D2 ^ n;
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

    public static /* bridge */ /* synthetic */ class_238 bandFor(class_1309 class_13092, iI1l iI1l2) {
        if (class_13092 == null) {
            return null;
        }
        class_238 class_2382 = class_13092.method_5829();
        iI1l iI1l3 = iI1l2 == null ? iI1l.l1IIi1 : iI1l2;
        double d = class_2382.field_1325 - class_2382.field_1322;
        double d2 = class_2382.field_1322 + d * iI1l3.cfr_renamed_1();
        double d3 = class_2382.field_1322 + d * iI1l3.cfr_renamed_2();
        return new class_238(class_2382.field_1323, d2, class_2382.field_1321, class_2382.field_1320, Math.max(d2 + 0.01, d3), class_2382.field_1324);
    }

    public static /* bridge */ /* synthetic */ boolean isPartEnabled(iI1l iI1l2, boolean bl, boolean bl2, boolean bl3) {
        if (!(bl || bl2 || bl3)) {
            return true;
        }
        return switch ((iI1l2 == null ? iI1l.l1IIi1 : iI1l2).ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> bl;
            case 1 -> bl2;
            case 2 -> bl3;
        };
    }

    public static /* bridge */ /* synthetic */ iI1l partForHit(class_1309 class_13092, class_243 class_2432) {
        if (class_13092 == null || class_2432 == null) {
            return iI1l.l1IIi1;
        }
        class_238 class_2382 = class_13092.method_5829();
        double d = Math.max(class_2382.field_1325 - class_2382.field_1322, 0.01);
        double d2 = class_3532.method_15350((double)((class_2432.field_1351 - class_2382.field_1322) / d), (double)0.0, (double)1.0);
        if (d2 >= iI1l.iIII1I.cfr_renamed_1()) {
            return iI1l.iIII1I;
        }
        if (d2 >= iI1l.l1IIi1.cfr_renamed_1()) {
            return iI1l.l1IIi1;
        }
        return iI1l.I11iii;
    }

    public static /* bridge */ /* synthetic */ List<iI1l> activeParts(boolean bl, boolean bl2, boolean bl3) {
        ArrayList<iI1l> arrayList = new ArrayList<iI1l>(3);
        Ii1I1.addPriority(arrayList, iI1l.iIII1I, bl);
        Ii1I1.addPriority(arrayList, iI1l.l1IIi1, bl2);
        Ii1I1.addPriority(arrayList, iI1l.I11iii, bl3);
        if (arrayList.isEmpty()) {
            arrayList.add(iI1l.iIII1I);
            arrayList.add(iI1l.l1IIi1);
            arrayList.add(iI1l.I11iii);
        }
        return arrayList;
    }

    public /* synthetic */ iI1l getBodyAimPart();

    public /* synthetic */ boolean isBodyPartPriority(iI1l var1);

    public static /* bridge */ /* synthetic */ class_243 pointFor(class_1309 class_13092, iI1l iI1l2) {
        if (class_13092 == null) {
            return null;
        }
        class_238 class_2382 = class_13092.method_5829();
        class_243 class_2432 = class_2382.method_1005();
        iI1l iI1l3 = iI1l2 == null ? iI1l.l1IIi1 : iI1l2;
        double d = class_2382.field_1325 - class_2382.field_1322;
        double d2 = class_2382.field_1322 + d * iI1l3.cfr_renamed_3();
        return new class_243(class_2432.field_1352, d2, class_2432.field_1350);
    }
}
