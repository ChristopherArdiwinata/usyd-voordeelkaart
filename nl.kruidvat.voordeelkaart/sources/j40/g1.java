package j40;

import com.adyen.threeds2.R;
import j40.l3;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000 K2\u00020\u0001:\u0004LMNKB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012*\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001a\u001a\u00020\u00192\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00152\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b,\u0010*J\u0019\u0010.\u001a\u0004\u0018\u00010(2\u0006\u0010-\u001a\u00020!H&¢\u0006\u0004\b.\u0010/J)\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040'2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0004¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b<\u0010=J'\u0010?\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bA\u0010BJ\u001b\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bC\u0010BR\u0018\u0010F\u001a\u0006\u0012\u0002\b\u00030\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0'8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006O"}, d2 = {"Lj40/g1;", "Lkotlin/jvm/internal/h;", "<init>", "()V", "Ljava/lang/Class;", "", "name", "", "parameterTypes", "returnType", "", "isStaticDefault", "Ljava/lang/reflect/Method;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "Ljava/lang/reflect/Constructor;", "O", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "valueParameters", "isConstructor", "Ll30/j0;", "p", "(Ljava/util/List;Ljava/util/List;Z)V", "desc", "parseReturnType", "Lj40/g1$c;", "M", "(Ljava/lang/String;Z)Lj40/g1$c;", "", "begin", "end", "N", "(Ljava/lang/String;II)Ljava/lang/Class;", "Lt50/f;", "", "Lp40/y0;", "K", "(Lt50/f;)Ljava/util/Collection;", "Lp40/z;", "G", "index", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(I)Lp40/y0;", "Ld60/k;", "scope", "Lj40/g1$d;", "belonginess", "Lj40/c0;", "I", "(Ld60/k;Lj40/g1$d;)Ljava/util/Collection;", "signature", "B", "(Ljava/lang/String;Ljava/lang/String;)Lp40/y0;", "x", "(Ljava/lang/String;Ljava/lang/String;)Lp40/z;", "A", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "isMember", "w", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "q", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "v", "J", "()Ljava/lang/Class;", "methodOwner", "Lp40/l;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "a", "b", "d", "c", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class g1 implements kotlin.jvm.internal.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f41233b = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x60.o f41234c = new x60.o("<v#(\\d+)>");

    /* JADX INFO: renamed from: j40.g1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lj40/g1$a;", "", "<init>", "()V", "Lx60/o;", "LOCAL_PROPERTY_SIGNATURE", "Lx60/o;", "a", "()Lx60/o;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x60.o a() {
            return g1.f41234c;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lj40/g1$b;", "", "<init>", "(Lj40/g1;)V", "Lu40/k;", "a", "Lj40/l3$a;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f41235c = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l3.a moduleData;

        public b() {
            this.moduleData = l3.c(new h1(g1.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u40.k c(g1 g1Var) {
            return k3.a(g1Var.f());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final u40.k b() {
            T tB = this.moduleData.b(this, f41235c[0]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (u40.k) tB;
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lj40/g1$c;", "", "", "Ljava/lang/Class;", "parameters", "returnType", "<init>", "(Ljava/util/List;Ljava/lang/Class;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/Class;", "()Ljava/lang/Class;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<Class<?>> parameters;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Class<?> returnType;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends Class<?>> parameters, Class<?> cls) {
            kotlin.jvm.internal.s.i(parameters, "parameters");
            this.parameters = parameters;
            this.returnType = cls;
        }

        public final List<Class<?>> a() {
            return this.parameters;
        }

        public final Class<?> b() {
            return this.returnType;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lj40/g1$d;", "", "<init>", "(Ljava/lang/String;I)V", "Lp40/b;", "member", "", "b", "(Lp40/b;)Z", "DECLARED", "INHERITED", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    protected static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d DECLARED = new d("DECLARED", 0);
        public static final d INHERITED = new d("INHERITED", 1);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{DECLARED, INHERITED};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        public final boolean b(p40.b member) {
            kotlin.jvm.internal.s.i(member, "member");
            return member.getKind().a() == (this == DECLARED);
        }
    }

    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"j40/g1$e", "Lj40/k;", "Lp40/l;", "descriptor", "Ll30/j0;", "data", "Lj40/c0;", "visitConstructorDescriptor", "(Lorg/jetbrains/kotlin/descriptors/ConstructorDescriptor;Ll30/j0;)Lj40/c0;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends k {
        e(g1 g1Var) {
            super(g1Var);
        }

        @Override // s40.o, p40.o
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c0<?> k(p40.l descriptor, l30.j0 data) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(p40.u uVar, p40.u uVar2) {
        Integer numD = p40.t.d(uVar, uVar2);
        if (numD != null) {
            return numD.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(z30.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence E(p40.y0 descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return v50.n.f80202k.M(descriptor) + " | " + u3.f41371a.f(descriptor).getString();
    }

    private final Method L(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z11) {
        String str2;
        Class<?>[] clsArr2;
        Class<?> cls3;
        boolean z12;
        if (z11) {
            clsArr[0] = cls;
        }
        Method methodP = P(cls, str, clsArr, cls2);
        if (methodP != null) {
            return methodP;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodL = L(superclass, str, clsArr, cls2, z11);
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z12 = z11;
            if (methodL != null) {
                return methodL;
            }
        } else {
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z12 = z11;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.s.h(interfaces, "getInterfaces(...)");
        for (Class<?> cls4 : interfaces) {
            kotlin.jvm.internal.s.f(cls4);
            Method methodL2 = L(cls4, str2, clsArr2, cls3, z12);
            if (methodL2 != null) {
                return methodL2;
            }
            if (z12) {
                Class<?> clsA = u40.e.a(v40.f.j(cls4), cls4.getName() + "$DefaultImpls");
                if (clsA != null) {
                    clsArr2[0] = cls4;
                    Method methodP2 = P(clsA, str2, clsArr2, cls3);
                    if (methodP2 != null) {
                        return methodP2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final c M(String desc, boolean parseReturnType) {
        String str;
        int iN0;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (true) {
            if (desc.charAt(i11) == ')') {
                String str2 = desc;
                return new c(arrayList, parseReturnType ? N(str2, i11 + 1, str2.length()) : null);
            }
            int i12 = i11;
            while (desc.charAt(i12) == '[') {
                i12++;
            }
            char cCharAt = desc.charAt(i12);
            if (x60.r.a0("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i13 = i12 + 1;
                str = desc;
                iN0 = i13;
            } else {
                if (cCharAt != 'L') {
                    throw new i3("Unknown type prefix in the method signature: " + desc);
                }
                str = desc;
                iN0 = x60.r.n0(str, ';', i11, false, 4, null) + 1;
            }
            arrayList.add(N(str, i11, iN0));
            i11 = iN0;
            desc = str;
        }
    }

    private final Class<?> N(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderJ = v40.f.j(f());
            String strSubstring = desc.substring(begin + 1, end - 1);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderJ.loadClass(x60.r.O(strSubstring, '/', com.modiface.mfecommon.utils.h.f20778d, false, 4, null));
            kotlin.jvm.internal.s.h(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            kotlin.jvm.internal.s.h(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return y3.f(N(desc, begin + 1, end));
        }
        switch (cCharAt) {
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                return Byte.TYPE;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new i3("Unknown type prefix in the method signature: " + desc);
        }
    }

    private final Constructor<?> O(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method P(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.s.e(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.s.h(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.s.e(method.getName(), str) && kotlin.jvm.internal.s.e(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    private final void p(List<Class<?>> result, List<? extends Class<?>> valueParameters, boolean isConstructor) {
        if (kotlin.jvm.internal.s.e(kotlin.collections.u.G0(valueParameters), f41233b)) {
            valueParameters = valueParameters.subList(0, valueParameters.size() - 1);
        }
        result.addAll(valueParameters);
        int size = (valueParameters.size() + 31) / 32;
        for (int i11 = 0; i11 < size; i11++) {
            Class<?> TYPE = Integer.TYPE;
            kotlin.jvm.internal.s.h(TYPE, "TYPE");
            result.add(TYPE);
        }
        Class cls = isConstructor ? f41233b : Object.class;
        kotlin.jvm.internal.s.f(cls);
        result.add(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence y(p40.z descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return v50.n.f80202k.M(descriptor) + " | " + u3.f41371a.g(descriptor).get_signature();
    }

    public final Method A(String name, String desc) {
        Method methodL;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(desc, "desc");
        if (kotlin.jvm.internal.s.e(name, "<init>")) {
            return null;
        }
        c cVarM = M(desc, true);
        Class<?>[] clsArr = (Class[]) cVarM.a().toArray(new Class[0]);
        Class<?> clsB = cVarM.b();
        kotlin.jvm.internal.s.f(clsB);
        Method methodL2 = L(J(), name, clsArr, clsB, false);
        if (methodL2 != null) {
            return methodL2;
        }
        if (!J().isInterface() || (methodL = L(Object.class, name, clsArr, clsB, false)) == null) {
            return null;
        }
        return methodL;
    }

    public final p40.y0 B(String name, String signature) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
        x60.k kVarI = f41234c.i(signature);
        if (kVarI != null) {
            String str = kVarI.a().getMatch().b().get(1);
            p40.y0 y0VarH = H(Integer.parseInt(str));
            if (y0VarH != null) {
                return y0VarH;
            }
            throw new i3("Local property #" + str + " not found in " + f());
        }
        t50.f fVarI = t50.f.i(name);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        Collection<p40.y0> collectionK = K(fVarI);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionK) {
            if (kotlin.jvm.internal.s.e(u3.f41371a.f((p40.y0) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new i3("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (p40.y0) kotlin.collections.u.T0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            p40.u visibility = ((p40.y0) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = kotlin.collections.r0.h(linkedHashMap, new d1(c1.f41171a)).values();
        kotlin.jvm.internal.s.h(collectionValues, "<get-values>(...)");
        List list = (List) kotlin.collections.u.D0(collectionValues);
        if (list.size() == 1) {
            kotlin.jvm.internal.s.f(list);
            return (p40.y0) kotlin.collections.u.s0(list);
        }
        t50.f fVarI2 = t50.f.i(name);
        kotlin.jvm.internal.s.h(fVarI2, "identifier(...)");
        String strC0 = kotlin.collections.u.C0(K(fVarI2), "\n", null, null, 0, null, e1.f41189a, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strC0.length() == 0 ? " no members found" : '\n' + strC0);
        throw new i3(sb2.toString());
    }

    public abstract Collection<p40.l> F();

    public abstract Collection<p40.z> G(t50.f name);

    public abstract p40.y0 H(int index);

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.util.Collection<j40.c0<?>> I(d60.k r8, j40.g1.d r9) {
        /*
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.s.i(r8, r0)
            java.lang.String r0 = "belonginess"
            kotlin.jvm.internal.s.i(r9, r0)
            j40.g1$e r0 = new j40.g1$e
            r0.<init>(r7)
            r1 = 3
            r2 = 0
            java.util.Collection r8 = d60.n.a.a(r8, r2, r2, r1, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r8.iterator()
        L20:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r8.next()
            p40.m r3 = (p40.m) r3
            boolean r4 = r3 instanceof p40.b
            if (r4 == 0) goto L4e
            r4 = r3
            p40.b r4 = (p40.b) r4
            p40.u r5 = r4.getVisibility()
            p40.u r6 = p40.t.f60946h
            boolean r5 = kotlin.jvm.internal.s.e(r5, r6)
            if (r5 != 0) goto L4e
            boolean r4 = r9.b(r4)
            if (r4 == 0) goto L4e
            l30.j0 r4 = l30.j0.f45804a
            java.lang.Object r3 = r3.r0(r0, r4)
            j40.c0 r3 = (j40.c0) r3
            goto L4f
        L4e:
            r3 = r2
        L4f:
            if (r3 == 0) goto L20
            r1.add(r3)
            goto L20
        L55:
            java.util.List r8 = kotlin.collections.u.k1(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.g1.I(d60.k, j40.g1$d):java.util.Collection");
    }

    protected Class<?> J() {
        Class<?> clsK = v40.f.k(f());
        return clsK == null ? f() : clsK;
    }

    public abstract Collection<p40.y0> K(t50.f name);

    public final Constructor<?> q(String desc) {
        kotlin.jvm.internal.s.i(desc, "desc");
        return O(f(), M(desc, false).a());
    }

    public final Constructor<?> v(String desc) {
        kotlin.jvm.internal.s.i(desc, "desc");
        Class<?> clsF = f();
        ArrayList arrayList = new ArrayList();
        p(arrayList, M(desc, false).a(), true);
        l30.j0 j0Var = l30.j0.f45804a;
        return O(clsF, arrayList);
    }

    public final Method w(String name, String desc, boolean isMember) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(desc, "desc");
        if (kotlin.jvm.internal.s.e(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(f());
        }
        c cVarM = M(desc, true);
        p(arrayList, cVarM.a(), false);
        Class<?> clsJ = J();
        String str = name + "$default";
        Class<?>[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> clsB = cVarM.b();
        kotlin.jvm.internal.s.f(clsB);
        return L(clsJ, str, clsArr, clsB, isMember);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p40.z x(java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.g1.x(java.lang.String, java.lang.String):p40.z");
    }
}
