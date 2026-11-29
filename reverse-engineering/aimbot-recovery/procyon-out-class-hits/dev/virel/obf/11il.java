// 
// Decompiled by Procyon v0.6.0
// 

package dev.virel.obf;

import java.lang.runtime.ObjectMethods;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import net.minecraft.class_2583;
import net.minecraft.class_7417;
import net.minecraft.class_5250;
import net.minecraft.class_8828;
import java.util.Optional;
import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_1060;
import net.minecraft.class_8685;
import net.minecraft.class_7920;
import net.minecraft.class_12079;
import net.minecraft.class_1044;
import net.minecraft.class_1043;
import java.util.Objects;
import net.minecraft.class_2960;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.class_1011;
import java.io.ByteArrayInputStream;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.CompletionStage;
import java.time.Duration;
import java.net.http.HttpRequest;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import net.minecraft.class_742;
import java.util.ArrayList;
import net.minecraft.class_640;
import java.util.LinkedHashMap;
import java.util.List;
import com.google.gson.JsonObject;
import com.mojang.authlib.properties.Property;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.net.http.HttpResponse;
import java.util.Iterator;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import com.mojang.authlib.GameProfile;
import java.util.concurrent.atomic.AtomicInteger;
import java.net.http.HttpClient;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import java.util.Map;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class 11il extends Ii11i
{
    private static /* synthetic */ String[] iilll;
    
    @Environment(EnvType.CLIENT)
    private enum TargetMode
    {
        private static /* synthetic */ String[] ilil11;
        
        l1Iill(iIl.interface l11I(TargetMode.ilil11[5])), 
        IIIil1(iIl.interface l11I(TargetMode.ilil11[1])), 
        l1i1iI(iIl.interface l11I(TargetMode.ilil11[2]));
    }
    
    @Environment(EnvType.CLIENT)
    private enum OpponentFilter
    {
        1ilIl1(iIl.interface l11I(OpponentFilter.IIIlIl[1]));
        
        private static /* synthetic */ String[] IIIlIl;
        
        illIil(iIl.interface l11I(OpponentFilter.IIIlIl[3]));
    }
    
    @Environment(EnvType.CLIENT)
    public enum Tier
    {
        iilii(iIl.interface l11I(Tier.il11li[9])), 
        l1lI11(iIl.interface l11I(Tier.il11li[17])), 
        I1iill(iIl.interface l11I(Tier.il11li[16])), 
        1Iilii(iIl.interface l11I(Tier.il11li[12])), 
        I11i1I(iIl.interface l11I(Tier.il11li[20])), 
        ll111(iIl.interface l11I(Tier.il11li[5])), 
        1l1I(iIl.interface l11I(Tier.il11li[21])), 
        illII(iIl.interface l11I(Tier.il11li[13])), 
        l1iIi1(iIl.interface l11I(Tier.il11li[7])), 
        I111Ii(iIl.interface l11I(Tier.il11li[2])), 
        1ii1Il(iIl.interface l11I(Tier.il11li[4]));
        
        private static /* synthetic */ String[] il11li;
    }
    
    @Environment(EnvType.CLIENT)
    public enum Mode
    {
        1ill1l(iIl.interface l11I(Mode.II1llI[38])), 
        lI1ilI(iIl.interface l11I(Mode.II1llI[12])), 
        1iilI(iIl.interface l11I(Mode.II1llI[2])), 
        lll1l1(iIl.interface l11I(Mode.II1llI[41])), 
        i11iI1(iIl.interface l11I(Mode.II1llI[18])), 
        Ilill1(iIl.interface l11I(Mode.II1llI[32])), 
        II1ii(iIl.interface l11I(Mode.II1llI[9])), 
        iIl1(iIl.interface l11I(Mode.II1llI[17])), 
        1i11l(iIl.interface l11I(Mode.II1llI[7])), 
        iIII1i(iIl.interface l11I(Mode.II1llI[19])), 
        I1Il(iIl.interface l11I(Mode.II1llI[43])), 
        Il1l1i(iIl.interface l11I(Mode.II1llI[25])), 
        1Ili1I(iIl.interface l11I(Mode.II1llI[13])), 
        1liiIl(iIl.interface l11I(Mode.II1llI[35])), 
        Ii1111(iIl.interface l11I(Mode.II1llI[33])), 
        llliii(iIl.interface l11I(Mode.II1llI[21])), 
        lIlII1(iIl.interface l11I(Mode.II1llI[30])), 
        ll11Il(iIl.interface l11I(Mode.II1llI[3]));
        
        private static /* synthetic */ String[] II1llI;
        
        iiiiII(iIl.interface l11I(Mode.II1llI[15])), 
        lllI11(iIl.interface l11I(Mode.II1llI[29])), 
        lIlI(iIl.interface l11I(Mode.II1llI[42])), 
        li1I(iIl.interface l11I(Mode.II1llI[4]));
    }
    
    @Environment(EnvType.CLIENT)
    public enum TierTaggerStyle
    {
        private static /* synthetic */ String[] I1li11;
        
        iI11II(iIl.interface l11I(TierTaggerStyle.I1li11[3])), 
        1iIl1l(iIl.interface l11I(TierTaggerStyle.I1li11[2]));
    }
    
    @Environment(EnvType.CLIENT)
    public enum IconStyle
    {
        private static /* synthetic */ String[] Iiliil;
        
        iiliil(iIl.interface l11I(IconStyle.Iiliil[2])), 
        1II1Ii(iIl.interface l11I(IconStyle.Iiliil[5])), 
        1Ili1(iIl.interface l11I(IconStyle.Iiliil[3]));
    }
    
    @Environment(EnvType.CLIENT)
    public enum TierColorStyle
    {
        private static /* synthetic */ String[] llIli;
        
        II1i(iIl.interface l11I(TierColorStyle.llIli[0])), 
        ilIii1(iIl.interface l11I(TierColorStyle.llIli[4])), 
        iilIli(iIl.interface l11I(TierColorStyle.llIli[2]));
    }
    
    @Environment(EnvType.CLIENT)
    public enum DividerStyle
    {
        l1llI1(iIl.interface l11I(DividerStyle.1iIll[3]));
        
        private static /* synthetic */ String[] 1iIll;
        
        I11II(iIl.interface l11I(DividerStyle.1iIll[1]));
    }
    
    @Environment(EnvType.CLIENT)
    private static final class TextReplacement extends Record
    {
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_96
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_96.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_96.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_96.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_96.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_96.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, TextReplacement.class), TextReplacement.class, "text;changed", lookup.findGetter(TextReplacement.class, "1Illii", class_2561.class), lookup.findGetter(TextReplacement.class, "Iilll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_96.fence = 1;
                    ProcyonInvokeDynamicHelper_96.handle = handle;
                    ProcyonInvokeDynamicHelper_96.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(TextReplacement p0) {
                try {
                    return ProcyonInvokeDynamicHelper_96.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_97
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_97.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_97.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_97.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_97.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_97.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, TextReplacement.class, Object.class), TextReplacement.class, "text;changed", lookup.findGetter(TextReplacement.class, "1Illii", class_2561.class), lookup.findGetter(TextReplacement.class, "Iilll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_97.fence = 1;
                    ProcyonInvokeDynamicHelper_97.handle = handle;
                    ProcyonInvokeDynamicHelper_97.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(TextReplacement p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_97.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_98
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_98.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_98.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_98.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_98.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_98.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, TextReplacement.class), TextReplacement.class, "text;changed", lookup.findGetter(TextReplacement.class, "1Illii", class_2561.class), lookup.findGetter(TextReplacement.class, "Iilll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_98.fence = 1;
                    ProcyonInvokeDynamicHelper_98.handle = handle;
                    ProcyonInvokeDynamicHelper_98.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(TextReplacement p0) {
                try {
                    return ProcyonInvokeDynamicHelper_98.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    @Environment(EnvType.CLIENT)
    private static final class EveryoneReplacement extends Record
    {
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_99
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_99.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_99.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_99.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_99.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_99.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, EveryoneReplacement.class), EveryoneReplacement.class, "original;replacement", lookup.findGetter(EveryoneReplacement.class, "llill1", String.class), lookup.findGetter(EveryoneReplacement.class, "i1lIIi", String.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_99.fence = 1;
                    ProcyonInvokeDynamicHelper_99.handle = handle;
                    ProcyonInvokeDynamicHelper_99.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(EveryoneReplacement p0) {
                try {
                    return ProcyonInvokeDynamicHelper_99.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_100
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_100.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_100.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_100.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_100.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_100.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, EveryoneReplacement.class), EveryoneReplacement.class, "original;replacement", lookup.findGetter(EveryoneReplacement.class, "llill1", String.class), lookup.findGetter(EveryoneReplacement.class, "i1lIIi", String.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_100.fence = 1;
                    ProcyonInvokeDynamicHelper_100.handle = handle;
                    ProcyonInvokeDynamicHelper_100.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(EveryoneReplacement p0) {
                try {
                    return ProcyonInvokeDynamicHelper_100.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that it doesn't know how to interpret.
        private static final class ProcyonInvokeDynamicHelper_101
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_101.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_101.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_101.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_101.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_101.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, EveryoneReplacement.class, Object.class), EveryoneReplacement.class, "original;replacement", lookup.findGetter(EveryoneReplacement.class, "llill1", String.class), lookup.findGetter(EveryoneReplacement.class, "i1lIIi", String.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_101.fence = 1;
                    ProcyonInvokeDynamicHelper_101.handle = handle;
                    ProcyonInvokeDynamicHelper_101.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(EveryoneReplacement p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_101.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_94
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_94.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_94.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_94.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_94.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_94.LOOKUP;
                try {
                    handle = ((CallSite)11il.volatile iI(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0001\u0002")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_94.fence = 1;
                ProcyonInvokeDynamicHelper_94.handle = handle;
                ProcyonInvokeDynamicHelper_94.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_94.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_95
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_95.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_95.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_95.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_95.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_95.LOOKUP;
                try {
                    handle = ((CallSite)11il.long IIiI(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0001\u0002")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_95.fence = 1;
                ProcyonInvokeDynamicHelper_95.handle = handle;
                ProcyonInvokeDynamicHelper_95.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_95.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
