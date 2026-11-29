/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 */
package dev.virel.obf;

import dev.virel.obf.I11l;
import dev.virel.obf.II11i;
import dev.virel.obf.IiiII;
import dev.virel.obf.Ill11;
import dev.virel.obf._1iII;
import dev.virel.obf.lIil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;

@Environment(value=EnvType.CLIENT)
final class _1I {
    private static final /* synthetic */ float iIlll1 = 0.55f;
    private static final /* synthetic */ float llI1li = 0.86f;
    private /* synthetic */ float ill1I1;
    private static final /* synthetic */ float cfr_renamed_0 = 0.4f;
    private static final /* synthetic */ float l1Ill1 = 0.024f;
    private static final /* synthetic */ float lll1II = 0.11f;
    private static final /* synthetic */ float cfr_renamed_1 = 0.7f;
    private static final /* synthetic */ float cfr_renamed_2 = 3.8f;
    private /* synthetic */ float il1iii;
    private /* synthetic */ float cfr_renamed_3;
    private /* synthetic */ float lIIlII;
    private /* synthetic */ int cfr_renamed_4;
    private static final /* synthetic */ float cfr_renamed_5 = 0.18f;
    private /* synthetic */ float lIIii1;
    private /* synthetic */ float il1l;
    private static final /* synthetic */ float Il1iIi = 0.08f;
    private static final /* synthetic */ float ililI1 = 0.005f;
    private static final /* synthetic */ float l1IIIi = 0.1f;
    private static final /* synthetic */ float i111II = 0.42f;
    private static final /* synthetic */ float l1illl = 0.19f;
    private static final /* synthetic */ float I11iIi = 0.18f;
    private static final /* synthetic */ float lii1Ii = 0.016666668f;
    private static final /* synthetic */ float iillil = 1.4f;
    private static final /* synthetic */ float ll1iiI = 0.18f;
    private static final /* synthetic */ float illii1 = 16.0f;
    private static final /* synthetic */ float cfr_renamed_6 = 2.85f;
    private static final /* synthetic */ float cfr_renamed_7 = 3.0f;
    private /* synthetic */ float IIilI;
    private /* synthetic */ float IIIIli;
    private static final /* synthetic */ float cfr_renamed_8 = 0.3f;
    private static final /* synthetic */ float iiII1l = 60.0f;
    private /* synthetic */ boolean l1il1I;
    private static final /* synthetic */ float i1l11l = 90.0f;
    private static final /* synthetic */ float i1I1li = 1.8f;
    private static final /* synthetic */ float ili1I1 = 0.4f;
    private /* synthetic */ II11i IiI1Il;
    private /* synthetic */ float lII111;
    private /* synthetic */ float II1liI;
    private /* synthetic */ float cfr_renamed_9;
    private /* synthetic */ float cfr_renamed_10;
    private static final /* synthetic */ List<_1I> IIIl1i;
    private /* synthetic */ float cfr_renamed_11;
    private /* synthetic */ float liIlIi;
    private /* synthetic */ long i1l1ll;
    private static final /* synthetic */ float II1lI1 = 1.4f;
    private static final /* synthetic */ float li1l1i = 2.05f;
    private static final /* synthetic */ float IIlIIl = 0.88f;
    private static final /* synthetic */ float I1iii1 = 0.58f;
    private static final /* synthetic */ float cfr_renamed_12 = 0.16f;
    private static final /* synthetic */ float Iii1lI = 0.45f;
    private static final /* synthetic */ float Ii1ii1 = 0.016f;
    private static final /* synthetic */ float llIIll = 4.2f;
    private /* synthetic */ float cfr_renamed_13;
    private static final /* synthetic */ float lilI11 = 0.6f;
    private /* synthetic */ float cfr_renamed_14;
    private static final /* synthetic */ float illll = 0.14f;
    private /* synthetic */ boolean cfr_renamed_15;
    private static final /* synthetic */ float iiIlll = 0.82f;
    private static final /* synthetic */ float liIll = 6.5f;
    private static final /* synthetic */ float Iii1 = 6.5f;
    private static final /* synthetic */ float cfr_renamed_16 = 0.26f;
    private /* synthetic */ float cfr_renamed_17;
    private static final /* synthetic */ float l1iIIi = 3.0f;
    private static final /* synthetic */ float i1I1i = 0.22f;
    private static final /* synthetic */ float IiI1li = 0.78f;
    private /* synthetic */ float l1il1l;
    private static final /* synthetic */ float I111I = 0.14f;
    private static final /* synthetic */ float i11 = 1.55f;
    private static final /* synthetic */ float cfr_renamed_18 = 0.78f;
    private /* synthetic */ float li1i1I;
    private /* synthetic */ int iiII11;
    private static final /* synthetic */ float lliIi1 = 1.02f;
    private static final /* synthetic */ float IIli1I = 1.5f;
    private static final /* synthetic */ float IlIi1i = 0.12f;
    private /* synthetic */ float IIii1l;
    private static final /* synthetic */ int cfr_renamed_19 = 2;
    private final /* synthetic */ lIil cfr_renamed_20;
    private /* synthetic */ float lIliil;
    private static final /* synthetic */ float i1lIll = 0.8f;
    private static final /* synthetic */ int l111l = 6;
    private static final /* synthetic */ float II1Ii1 = 500.0f;
    private static final /* synthetic */ float Ill11i = 0.12f;
    private static final /* synthetic */ float ii1iii = 0.32f;
    private static final /* synthetic */ float llI1Ii = 0.02f;
    private /* synthetic */ float ll1lil;
    private static final /* synthetic */ float cfr_renamed_21 = 1.7f;
    private static final /* synthetic */ float l11lI1 = 0.4f;
    private static final /* synthetic */ float cfr_renamed_22 = 0.55f;
    private static final /* synthetic */ float Il1ili = 0.3f;
    private static final /* synthetic */ float i1I1il = 0.018f;
    private static final /* synthetic */ float II1Il1 = 0.46f;
    private /* synthetic */ float I1il;
    private static final /* synthetic */ float l1I1II = 0.9f;
    private static final /* synthetic */ float cfr_renamed_23 = 2.3f;
    private static final /* synthetic */ float cfr_renamed_24 = 0.3f;
    private static final /* synthetic */ float il1ii = 0.075f;
    private /* synthetic */ float lil1I;
    private /* synthetic */ int llil;
    private /* synthetic */ int i1IIll;
    private /* synthetic */ float iIlil;
    private static final /* synthetic */ float lill1i = 0.12f;
    private /* synthetic */ boolean lII11i;
    private static final /* synthetic */ float l1Ili = 1.35f;
    private /* synthetic */ float iIiIi;
    private static final /* synthetic */ float cfr_renamed_25 = 0.35f;
    private static final /* synthetic */ float cfr_renamed_26 = 0.28f;
    private static final /* synthetic */ float IliIl = 0.46f;
    private static final /* synthetic */ float cfr_renamed_27 = 0.035f;
    private static final /* synthetic */ float IlIli = 0.04f;
    private static final /* synthetic */ float Ii1lil = 680.0f;
    private /* synthetic */ float Ill1Ii;
    private /* synthetic */ float i111i1;
    private /* synthetic */ float iii11i;
    private static final /* synthetic */ float iIIil = 0.5f;
    private static final /* synthetic */ float iillI1 = 0.3f;
    private static final /* synthetic */ float Ii11I1 = 0.24f;
    private static final /* synthetic */ float IliI1i = 0.9f;
    private static final /* synthetic */ float i1illl = 1.1f;
    private static final /* synthetic */ float IIIii1 = 0.55f;
    private final /* synthetic */ Ill11 iII1I1;
    private static final /* synthetic */ float lli1lI = 0.35f;
    private static final /* synthetic */ float IiIll1 = 0.82f;
    private /* synthetic */ int lliiI;
    private static final /* synthetic */ float Illl1l = 0.05f;
    private static final /* synthetic */ float Iiliii = 14.0f;
    private static final /* synthetic */ float lilIl1 = 0.25f;
    private static final /* synthetic */ float il1i1l = 10.5f;
    private static final /* synthetic */ float IliI1l = 0.7f;
    private /* synthetic */ float l1lii1;
    private /* synthetic */ float lill1I;
    private /* synthetic */ _1iII iIlli;
    private /* synthetic */ float Il1li1;
    private /* synthetic */ float cfr_renamed_28;
    private /* synthetic */ float il1IIi;
    private /* synthetic */ float cfr_renamed_29;
    private static final /* synthetic */ float lIiII = 0.86f;
    private static final /* synthetic */ float cfr_renamed_30 = 0.68f;
    private static final /* synthetic */ float l11liI = 0.01f;
    private /* synthetic */ boolean lll1ll;
    private /* synthetic */ float iii1Il;
    private /* synthetic */ float II11I1;
    private /* synthetic */ boolean lI11li;
    private static final /* synthetic */ float lII1l1 = 0.92f;
    private /* synthetic */ float ll11;
    private static final /* synthetic */ float I11li = 0.004f;
    private static final /* synthetic */ double liIIii = 1.0E-6;
    private /* synthetic */ float Iii1Ii;
    private static final /* synthetic */ int cfr_renamed_31 = 32;
    private /* synthetic */ float cfr_renamed_32;
    private static final /* synthetic */ float iI1Ii1 = 0.08f;
    private /* synthetic */ float iilll1;
    private static final /* synthetic */ float cfr_renamed_33 = 1.12f;
    private /* synthetic */ float il111l;
    private static final /* synthetic */ float lliIl1 = 0.028f;
    private static final /* synthetic */ float lIili = 0.55f;
    private static final /* synthetic */ float l1i1li = 0.12f;
    private static final /* synthetic */ float iilIIl = 1.7f;
    private static final /* synthetic */ float cfr_renamed_34 = 3.25f;
    private /* synthetic */ double Ili1iI;
    private static final /* synthetic */ float l11iiI = 1.08f;
    private static final /* synthetic */ float iIil = 0.1f;
    private static final /* synthetic */ long cfr_renamed_35 = 150000000L;
    private static final /* synthetic */ float ll1I11 = 1.3f;
    private /* synthetic */ int iIlill;
    private /* synthetic */ float i1IiII;
    private static final /* synthetic */ float illllI = 1.14f;
    private static final /* synthetic */ float Il11I1 = 0.55f;
    private /* synthetic */ float cfr_renamed_36;
    private static final /* synthetic */ float ilI1li = 0.42f;
    private /* synthetic */ float IiilI1;
    private static final /* synthetic */ float cfr_renamed_37 = 0.55f;
    private static final /* synthetic */ float lilii1 = 0.012f;
    private /* synthetic */ int lIlilI;
    private static final /* synthetic */ float I1Ili = 0.48f;
    private static final /* synthetic */ float lliilI = 0.18f;
    private static final /* synthetic */ float llIli1 = 1.35f;
    private static final /* synthetic */ float iiiiii = 1.35f;
    private static final /* synthetic */ float iI1II1 = 0.0015f;
    private static final /* synthetic */ float cfr_renamed_38 = 1.4f;
    private /* synthetic */ float li111i;
    private /* synthetic */ float iilIi;
    private static final /* synthetic */ float IiIi11 = 0.6f;
    private /* synthetic */ class_243 l1l1i;
    private static final /* synthetic */ float l1lIIl = 0.012f;
    private /* synthetic */ float ii1II;
    private /* synthetic */ float IllIIi;
    private /* synthetic */ long IiIIII;
    private static final /* synthetic */ float illliI = 0.7f;
    private static final /* synthetic */ float i1ili1 = 0.0125f;
    private final /* synthetic */ I11l IiiIil;
    private static final /* synthetic */ float llili1 = 1.15f;
    private /* synthetic */ boolean iI1IIi;
    private static final /* synthetic */ float l1iiI1 = 0.07f;
    private static final /* synthetic */ float lilIli = 0.06666667f;
    private /* synthetic */ float lI1iII;
    private final /* synthetic */ Ill11 iI1111;
    private static final /* synthetic */ float IiiIl1 = 0.075f;
    private static final /* synthetic */ float iIi1i1 = 1.35f;
    private /* synthetic */ float i1lll;
    private static final /* synthetic */ float iii1 = 0.36f;
    private /* synthetic */ float cfr_renamed_39;
    private /* synthetic */ float i1iiIi;
    private /* synthetic */ long ill11i;
    private static final /* synthetic */ float iIl1i1 = 0.0015f;
    private static final /* synthetic */ float IillIi = 144.0f;
    private /* synthetic */ float lilil;
    private /* synthetic */ float i11li1;
    private static final /* synthetic */ float ll1ll1 = 0.04f;
    private static final /* synthetic */ float l1iiII = 0.82f;
    private /* synthetic */ float ililil;
    private final /* synthetic */ Ill11 li1l1;
    private static final /* synthetic */ float IlII1i = 0.22f;
    private static final /* synthetic */ float lIl1Ii = 1.45f;
    private static final /* synthetic */ float lIl11l = 0.4f;
    private /* synthetic */ int cfr_renamed_40;
    private /* synthetic */ float I1iil1;
    private static final /* synthetic */ float cfr_renamed_41 = 0.52f;
    private static final /* synthetic */ float lli1il = 0.22f;
    private /* synthetic */ float I1iii;
    private /* synthetic */ float Ili11;
    private static final /* synthetic */ float IlIi1 = 1.3f;
    private /* synthetic */ float IlliII;
    private static final /* synthetic */ float li11Ii = 0.42f;
    private /* synthetic */ float ll1Il1;
    private static final /* synthetic */ float lI1i1i = 1.35f;
    private static final /* synthetic */ float ilI1 = 0.82f;
    private static final /* synthetic */ float IiI1ii = 0.1f;
    private /* synthetic */ float lIIl11;
    private static final /* synthetic */ float IIliil = 0.0014f;
    private static final /* synthetic */ float cfr_renamed_42 = 0.34f;
    private static final /* synthetic */ float l1IIl1 = 0.0f;
    private /* synthetic */ float cfr_renamed_43;
    private static final /* synthetic */ float cfr_renamed_44 = 0.18f;
    private static final /* synthetic */ float I1iiI = 0.35f;
    private static final /* synthetic */ float lIi1Il = 0.14f;
    private /* synthetic */ float I1i;
    private /* synthetic */ float cfr_renamed_45;
    private static final /* synthetic */ float cfr_renamed_46 = 0.22f;
    private /* synthetic */ float lIllIi;
    private static final /* synthetic */ float iIiIli = 0.18f;
    private /* synthetic */ float I1ili1;
    private static final /* synthetic */ float lI1ii = 4.9f;
    private /* synthetic */ float I11ili;
    private static final /* synthetic */ float Il1Ili = 0.06f;
    private static final /* synthetic */ float IiIII1 = 0.18f;
    private static final /* synthetic */ float IiiI1 = 0.82f;
    private static final /* synthetic */ float I1lllI = 1.2f;
    private static final /* synthetic */ float lllili = 0.35f;
    private static final /* synthetic */ float lllI1i = 0.6f;
    private /* synthetic */ int cfr_renamed_47;
    private static final /* synthetic */ float Iiiii1 = 2.5f;
    private /* synthetic */ float i1il1l;
    private static final /* synthetic */ int lIiIIl = 4;
    private static final /* synthetic */ float il11ii = 0.6f;
    private static final /* synthetic */ float cfr_renamed_48 = 0.01f;
    private /* synthetic */ long il1lil;
    private /* synthetic */ float i1ilI;
    private static final /* synthetic */ float cfr_renamed_49 = 0.42f;
    private static final /* synthetic */ float cfr_renamed_50 = 0.25f;
    private static final /* synthetic */ float llll1 = 0.08f;
    private static final /* synthetic */ float iIilI = 24.0f;
    private /* synthetic */ float ilIl1;
    private /* synthetic */ float cfr_renamed_51;
    private static final /* synthetic */ float iIl11l = 1.45f;
    private static final /* synthetic */ float ilIIIl = 36.0f;
    private static final /* synthetic */ float cfr_renamed_52 = 8.0f;
    private /* synthetic */ float IIi11i;
    private /* synthetic */ float lIlIii;
    private static final /* synthetic */ float I11lII = 1.65f;
    private static final /* synthetic */ long I1Ilii = 100000000L;
    private static final /* synthetic */ int IIIlil = 4;
    private /* synthetic */ float l1iI1;
    private static final /* synthetic */ double cfr_renamed_53 = 2.0;
    private static final /* synthetic */ float i11iil = -90.0f;
    private static final /* synthetic */ float cfr_renamed_54 = 2.15f;
    private static final /* synthetic */ float I1I11l = 0.28f;
    private static final /* synthetic */ float IlI1 = 0.016666668f;
    private /* synthetic */ float ill11;
    private static final /* synthetic */ float cfr_renamed_55 = 1.45f;
    private /* synthetic */ float illiIl;
    private static final /* synthetic */ float lIl1 = 0.12f;
    private /* synthetic */ float lI1iI;

    private static /* bridge */ /* synthetic */ float cfr_renamed_56(float f) {
        float f2 = class_3532.method_15363((float)f, (float)1.0f, (float)500.0f);
        return class_3532.method_15363((float)((f2 - 1.0f) / 499.0f), (float)0.0f, (float)1.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static /* bridge */ /* synthetic */ void cfr_renamed_57(class_310 class_3102) {
        if (class_3102 == null || class_3102.field_1724 == null || class_3102.field_1687 == null) {
            return;
        }
        long l = System.nanoTime();
        List<_1I> list = IIIl1i;
        synchronized (list) {
            for (int i = IIIl1i.size() - 1; i >= 0; --i) {
                IIIl1i.get(i).cfr_renamed_58(class_3102, l);
            }
        }
    }

    private static /* bridge */ /* synthetic */ boolean cfr_renamed_59(double d, double d2) {
        return Math.abs(d - d2) <= 1.0E-7;
    }

    private static /* bridge */ /* synthetic */ float cfr_renamed_60(float f, float f2, float f3) {
        float f4 = class_3532.method_15363((float)((f3 - f) / (f2 - f)), (float)0.0f, (float)1.0f);
        return f4 * f4 * (3.0f - 2.0f * f4);
    }

    private static /* bridge */ /* synthetic */ float cfr_renamed_61(float f) {
        float f2 = class_3532.method_15363((float)f, (float)1.0f, (float)300.0f);
        return class_3532.method_15363((float)((f2 - 1.0f) / 299.0f), (float)0.0f, (float)1.0f);
    }

    private static /* bridge */ /* synthetic */ float cfr_renamed_62(float f, float f2, float f3) {
        return class_3532.method_16439((float)class_3532.method_15363((float)f3, (float)0.0f, (float)1.0f), (float)f, (float)f2);
    }

    private static /* bridge */ /* synthetic */ int cfr_renamed_63(class_243 class_2432) {
        int n = (int)Math.round(class_2432.field_1352);
        int n2 = (int)Math.round(class_2432.field_1351);
        int n3 = (int)Math.round(class_2432.field_1350);
        return n * 73856093 ^ n2 * 19349663 ^ n3 * 83492791;
    }

    private static /* bridge */ /* synthetic */ boolean cfr_renamed_64(class_243 class_2432) {
        return class_2432 != null && Double.isFinite(class_2432.field_1352) && Double.isFinite(class_2432.field_1351) && Double.isFinite(class_2432.field_1350);
    }

    static {
        IIIl1i = new ArrayList<_1I>();
    }

    private static /* bridge */ /* synthetic */ float cfr_renamed_65(ThreadLocalRandom threadLocalRandom) {
        return (threadLocalRandom.nextFloat() + threadLocalRandom.nextFloat() + threadLocalRandom.nextFloat()) / 1.5f - 1.0f;
    }

    static /* bridge */ /* synthetic */ float cfr_renamed_66(_1iII iII) {
        if (iII == null) {
            return 0.0f;
        }
        float f = iII.cfr_renamed_67().cfr_renamed_68();
        float f2 = _1I.cfr_renamed_69(iII);
        return f * (1.0f - f2 * 0.82f);
    }

    static /* bridge */ /* synthetic */ class_238 cfr_renamed_70(class_238 class_2382, double d) {
        if (class_2382 == null) {
            return null;
        }
        double d2 = Math.min(class_2382.method_17939(), Math.min(class_2382.method_17940(), class_2382.method_17941()));
        double d3 = Math.max(0.0, d2 * 0.49);
        double d4 = Double.isFinite(d) ? class_3532.method_15350((double)d, (double)0.0, (double)d3) : 0.0;
        return new class_238(class_2382.field_1323 + d4, class_2382.field_1322 + d4, class_2382.field_1321 + d4, class_2382.field_1320 - d4, class_2382.field_1325 - d4, class_2382.field_1324 - d4);
    }

    private static /* bridge */ /* synthetic */ float cfr_renamed_71(float f, float f2, float f3) {
        if (!Float.isFinite(f)) {
            return f2;
        }
        return class_3532.method_15363((float)f, (float)f2, (float)f3);
    }

    static /* bridge */ /* synthetic */ float cfr_renamed_72(float f, float f2) {
        if (!Float.isFinite(f) || f <= 0.0f) {
            return 1.0f;
        }
        float f3 = class_3532.method_15363((float)f, (float)0.0f, (float)1.0f);
        if (f3 >= 1.0f) {
            return 1.0f;
        }
        float f4 = Float.isFinite(f2) ? class_3532.method_15363((float)f2, (float)0.0f, (float)1.0f) : 0.0f;
        float f5 = 1.0f - f4 * 0.6f;
        return (float)Math.pow(f3, f5) / f3;
    }

    static /* bridge */ /* synthetic */ float cfr_renamed_69(_1iII iII) {
        if (iII == null || iII.cfr_renamed_73() != IiiII.lIli1) {
            return 0.0f;
        }
        float f = class_3532.method_15363((float)(iII.cfr_renamed_74() / 200.0f), (float)0.0f, (float)1.0f);
        float f2 = iII.cfr_renamed_67().cfr_renamed_75();
        float f3 = 0.3f + (1.0f - f2) * 0.7f;
        return class_3532.method_15363((float)(f * f3), (float)0.0f, (float)1.0f);
    }

    /* synthetic */ _1I() {
        this.lIlilI = -1;
        this.iII1I1 = new Ill11();
        this.iI1111 = new Ill11();
        this.li1l1 = new Ill11();
        this.I1ili1 = (float)(Math.random() * 6.2831853);
        this.Ill1Ii = (float)(Math.random() * 6.2831853);
        this.lIllIi = 1.0f;
        this.il1l = 1.0f;
        this.ill1I1 = 1.0f;
        this.i1IiII = (float)(Math.random() * 6.2831853);
        this.il111l = (float)(Math.random() * 6.2831853);
        this.cfr_renamed_36 = (float)(Math.random() * 6.2831853);
        this.iii1Il = 1.0f;
        this.i1il1l = 1.0f;
        this.l1lii1 = 1.0f;
        this.IiilI1 = 1.0f;
        this.lI1iI = (float)(Math.random() * 6.2831853);
        this.ii1II = 1.0f;
        this.ll1Il1 = 1.0f;
        this.I1iii = 1.0f;
        this.il1iii = 0.45f;
        this.cfr_renamed_51 = 0.35f;
        this.IiiIil = new I11l();
        this.cfr_renamed_4 = -1;
        this.lliiI = -1;
        this.llil = -1;
        this.lill1I = Float.NaN;
        this.cfr_renamed_40 = -1;
        this.iiII11 = -1;
        this.Ili1iI = Double.MAX_VALUE;
        this.cfr_renamed_20 = new lIil();
    }
}
