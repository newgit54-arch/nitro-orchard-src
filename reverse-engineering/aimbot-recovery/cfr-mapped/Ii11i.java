/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 */
package dev.virel.obf;

import com.google.gson.JsonObject;
import dev.virel.obf.IllIi;
import dev.virel.obf.iIi1;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3675;

@Environment(value=EnvType.CLIENT)
public abstract class Ii11i {
    private final /* synthetic */ String llIi;
    private final /* synthetic */ String cfr_renamed_0;
    private /* synthetic */ boolean ill1Ii;
    private final /* synthetic */ List<iIi1<?>> lIllil;
    private final /* synthetic */ boolean IIl1il;
    private /* synthetic */ boolean IiIl1i;
    private final /* synthetic */ IllIi ilIll1;
    private /* synthetic */ class_3675.class_306 I1iIii;
    private /* synthetic */ JsonObject I1ill;
    private static /* synthetic */ String[] cfr_renamed_1;

    protected /* synthetic */ Ii11i(String string, IllIi illIi, String string2) {
        this(string, illIi, string2, true);
    }

    static {
        cfr_renamed_1 = new String[12];
        Ii11i.cfr_renamed_2();
    }

    protected /* synthetic */ Ii11i(String string, IllIi illIi, String string2, boolean bl) {
        this.lIllil = new ArrayList();
        this.I1iIii = class_3675.field_16237;
        this.cfr_renamed_0 = string;
        this.ilIll1 = illIi;
        this.llIi = string2;
        this.IIl1il = bl;
        this.ill1Ii = !bl;
    }

    private static /* bridge */ /* synthetic */ void cfr_renamed_2() {
        Ii11i.cfr_renamed_1[0] = Ii11i.cfr_renamed_3(new char[]{'\u64e0', '\u0761', '\u8232', '\ud737', '\uc9e5', '\u0476', '\uacea', '\u7437', '\u3aa4', '\uff28', '\ubee9', '\uad4f', '\u4258', '\ubd15', '\uadcc', '\u3555', '\u5c18', '\u92e6', '\u2278', '\u8711', '\uab7d', '\u6e27', '\u6409', '\udcbd', '\udbec', '\ua9ef', '\u84da', '\u9346'}, 78227L, 1068011774);
        Ii11i.cfr_renamed_1[1] = Ii11i.cfr_renamed_3(new char[]{'\u6c74', '\ua365', '\u6303', '\uf13f', '\uab55', '\u86ed', '\u191b', '\uc2f6', '\uc328', '\u3eaf', '\u4582', '\u5eea', '\ud3a4', '\ue326', '\u7177', '\udad5', '\ub63b', '\u8952', '\u8c3a', '\ua9dc', '\uf633', '\ua808', '\ub984', '\ufdc2', '\u42e9', '\u490c', '\u2cd1', '\u8a01'}, 33835L, 964308570);
        Ii11i.cfr_renamed_1[2] = Ii11i.cfr_renamed_3(new char[]{'\uc0cf', '\ubec0', '\u8df7', '\uceb2'}, 43596L, 1734222755);
        Ii11i.cfr_renamed_1[3] = Ii11i.cfr_renamed_3(new char[]{'\u6b19', '\u855d', '\u1a88', '\u7a4b', '\ue09d', '\ub347', '\u936e', '\u46f9', '\u6fca', '\ueead', '\ub4ac', '\u7e7c', '\ubfef', '\ud7d8', '\u5f0f', '\ua6d2'}, 78096L, -1688820388);
        Ii11i.cfr_renamed_1[4] = Ii11i.cfr_renamed_3(new char[]{'\u7a67', '\u9082', '\ub3a4', '\ubbb6', '\u4065', '\ud937', '\u5dd4', '\uecb5', '\u1f9a', '\uaeea', '\ua6d2', '\u5882'}, 76644L, 1002620903);
        Ii11i.cfr_renamed_1[5] = Ii11i.cfr_renamed_3(new char[]{'\u6ace', '\u692b', '\uedba', '\ufd61', '\u25ca', '\u148d', '\ua520', '\u9064', '\ub8ce', '\u372e', '\ufac7', '\uea32'}, 73538L, 973687012);
        Ii11i.cfr_renamed_1[6] = Ii11i.cfr_renamed_3(new char[0], 68846L, -816587815);
        Ii11i.cfr_renamed_1[7] = Ii11i.cfr_renamed_3(new char[]{'\u6067', '\ud38c', '\u4dec', '\u5b91', '\u4902', '\u33d5', '\u077c', '\ud1c5', '\u1799', '\ucc2c', '\u0633', '\ud102'}, 80560L, -1699272750);
        Ii11i.cfr_renamed_1[8] = Ii11i.cfr_renamed_3(new char[]{'\uf652', '\u912a', '\ue14f', '\u76de'}, 69519L, 124952934);
        Ii11i.cfr_renamed_1[9] = Ii11i.cfr_renamed_3(new char[]{'\u946b', '\u3cc8', '\u62e6', '\u5d92'}, 84231L, 1733816787);
        Ii11i.cfr_renamed_1[10] = Ii11i.cfr_renamed_3(new char[]{'\u2142', '\ubd14', '\ufb7e', '\ud2ea'}, 36797L, -1629644491);
        Ii11i.cfr_renamed_1[11] = Ii11i.cfr_renamed_3(new char[]{'\udd0e', '\u9c7c', '\u600a', '\u887e'}, 71721L, -1383127771);
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_3(char[] cArray, long l2, int n) {
        int n2 = 0x475D50A5 ^ n;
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
