/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_1297
 */
package dev.virel.obf;

import dev.hawk22e.core.client.aaaaady;
import dev.virel.obf.IIlI1;
import dev.virel.obf.il1I;
import dev.virel.obf.liiI;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;

@Environment(value=EnvType.CLIENT)
public final class IliIl {
    static /* bridge */ /* synthetic */ IIlI1 cfr_renamed_0(boolean bl, boolean bl2) {
        if (bl) {
            return IIlI1.I1liIl;
        }
        return bl2 ? IIlI1.il11 : IIlI1.I1lIii;
    }

    private /* synthetic */ IliIl() {
    }

    public static /* bridge */ /* synthetic */ boolean cfr_renamed_1(IIlI1 iIlI1, class_1297 class_12972) {
        aaaaady aaaaady2 = aaaaady.get();
        if (aaaaady2 == null || aaaaady2.modules() == null) {
            return false;
        }
        if (iIlI1 == IIlI1.I1liIl) {
            il1I il1I2 = aaaaady2.modules().cfr_renamed_2();
            return il1I2 != null && il1I2.cfr_renamed_3(class_12972);
        }
        if (iIlI1 == IIlI1.il11) {
            liiI liiI2 = aaaaady2.modules().cfr_renamed_4();
            return liiI2 != null && liiI2.cfr_renamed_5(class_12972);
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ void cfr_renamed_6(IIlI1 iIlI1, float f, float f2, float f3, float f4) {
        liiI liiI2;
        aaaaady aaaaady2 = aaaaady.get();
        if (aaaaady2 == null || aaaaady2.modules() == null) {
            return;
        }
        if (iIlI1 == IIlI1.I1liIl) {
            il1I il1I2 = aaaaady2.modules().cfr_renamed_2();
            if (il1I2 != null) {
                il1I2.cfr_renamed_7(f, f2, f3, f4);
            }
        } else if (iIlI1 == IIlI1.il11 && (liiI2 = aaaaady2.modules().cfr_renamed_4()) != null) {
            liiI2.cfr_renamed_8(f, f2, f3, f4);
        }
    }

    public static /* bridge */ /* synthetic */ float cfr_renamed_9(IIlI1 iIlI1, float f) {
        aaaaady aaaaady2 = aaaaady.get();
        if (aaaaady2 == null || aaaaady2.modules() == null) {
            return 0.0f;
        }
        if (iIlI1 == IIlI1.I1liIl) {
            il1I il1I2 = aaaaady2.modules().cfr_renamed_2();
            return il1I2 != null ? il1I2.cfr_renamed_10(f) : 0.0f;
        }
        if (iIlI1 == IIlI1.il11) {
            liiI liiI2 = aaaaady2.modules().cfr_renamed_4();
            return liiI2 != null ? liiI2.cfr_renamed_11(f) : 0.0f;
        }
        return 0.0f;
    }

    public static /* bridge */ /* synthetic */ float cfr_renamed_12(IIlI1 iIlI1, float f) {
        aaaaady aaaaady2 = aaaaady.get();
        if (aaaaady2 == null || aaaaady2.modules() == null) {
            return 0.0f;
        }
        if (iIlI1 == IIlI1.I1liIl) {
            il1I il1I2 = aaaaady2.modules().cfr_renamed_2();
            return il1I2 != null ? il1I2.cfr_renamed_13(f) : 0.0f;
        }
        if (iIlI1 == IIlI1.il11) {
            liiI liiI2 = aaaaady2.modules().cfr_renamed_4();
            return liiI2 != null ? liiI2.cfr_renamed_14(f) : 0.0f;
        }
        return 0.0f;
    }

    public static /* bridge */ /* synthetic */ IIlI1 cfr_renamed_15() {
        aaaaady aaaaady2 = aaaaady.get();
        if (aaaaady2 == null || aaaaady2.modules() == null) {
            return IIlI1.I1lIii;
        }
        il1I il1I2 = aaaaady2.modules().cfr_renamed_2();
        liiI liiI2 = aaaaady2.modules().cfr_renamed_4();
        return IliIl.cfr_renamed_0(il1I2 != null && il1I2.cfr_renamed_16(), liiI2 != null && liiI2.cfr_renamed_17());
    }
}
