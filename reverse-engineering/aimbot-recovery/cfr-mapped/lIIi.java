/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 */
package dev.virel.obf;

import dev.virel.obf.iIi1;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3675;

@Environment(value=EnvType.CLIENT)
public final class lIIi
extends iIi1<class_3675.class_306> {
    private static /* synthetic */ String[] i1II1l;

    private static /* bridge */ /* synthetic */ void cfr_renamed_0() {
        lIIi.i1II1l[0] = lIIi.cfr_renamed_1(new char[]{'\u2714', '\ua10a', '\u5e32', '\u62ea', '\uc1f1', '\uc7ce', '\ud1bb', '\ud972'}, 40926L, 290142927);
        lIIi.i1II1l[1] = lIIi.cfr_renamed_1(new char[]{'\uaf45', '\u220a', '\u9bbb', '\u933e', '\u28a1', '\ucd84', '\u814b', '\ubd72'}, 25310L, 1907307209);
    }

    public /* synthetic */ lIIi(String string) {
        this(string, class_3675.field_16237);
    }

    public /* synthetic */ lIIi(String string, class_3675.class_306 class_3062) {
        super(string, class_3062);
    }

    private static /* bridge */ /* synthetic */ String cfr_renamed_1(char[] cArray, long l, int n) {
        int n2 = 0xEA85F4E8 ^ n;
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
        i1II1l = new String[2];
        lIIi.cfr_renamed_0();
    }
}
