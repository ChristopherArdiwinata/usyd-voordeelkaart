package m40;

import java.util.List;
import k60.t0;
import k60.t1;
import k60.w0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import m40.p;
import p40.h0;
import p40.l1;
import p40.m0;
import p40.y;

/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f49222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l30.m f49223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f49224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f49225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f49226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f49227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f49228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f49229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f49230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f49231j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f49221l = {o0.h(new f0(o.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), o0.h(new f0(o.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0))};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f49220k = new b(null);

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f49232a;

        public a(int i11) {
            this.f49232a = i11;
        }

        public final p40.e a(o types, g40.l<?> property) {
            kotlin.jvm.internal.s.i(types, "types");
            kotlin.jvm.internal.s.i(property, "property");
            return types.c(s60.a.a(property.getName()), this.f49232a);
        }
    }

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t0 a(h0 module) {
            kotlin.jvm.internal.s.i(module, "module");
            p40.e eVarB = y.b(module, p.a.f49304w0);
            if (eVarB == null) {
                return null;
            }
            t1 t1VarK = t1.f43260b.k();
            List<l1> parameters = eVarB.j().getParameters();
            kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
            Object objT0 = u.T0(parameters);
            kotlin.jvm.internal.s.h(objT0, "single(...)");
            return w0.h(t1VarK, eVarB, u.e(new k60.l1((l1) objT0)));
        }

        private b() {
        }
    }

    public o(h0 module, m0 notFoundClasses) {
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        this.f49222a = notFoundClasses;
        this.f49223b = l30.n.a(l30.q.PUBLICATION, new n(module));
        this.f49224c = new a(1);
        this.f49225d = new a(1);
        this.f49226e = new a(1);
        this.f49227f = new a(2);
        this.f49228g = new a(3);
        this.f49229h = new a(1);
        this.f49230i = new a(2);
        this.f49231j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p40.e c(String str, int i11) {
        t50.f fVarI = t50.f.i(str);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        p40.h hVarG = e().g(fVarI, x40.d.FROM_REFLECTION);
        p40.e eVar = hVarG instanceof p40.e ? (p40.e) hVarG : null;
        return eVar == null ? this.f49222a.d(new t50.b(p.f49257y, fVarI), u.e(Integer.valueOf(i11))) : eVar;
    }

    private final d60.k e() {
        return (d60.k) this.f49223b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d60.k f(h0 h0Var) {
        return h0Var.p0(p.f49257y).m();
    }

    public final p40.e d() {
        return this.f49224c.a(this, f49221l[0]);
    }
}
