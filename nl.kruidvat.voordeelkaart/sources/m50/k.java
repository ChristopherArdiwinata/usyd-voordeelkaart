package m50;

import g60.b0;
import g60.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m50.d0;
import o40.k;
import p40.m0;
import r40.a;
import r40.c;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49408b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g60.n f49409a;

    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a {

        /* JADX INFO: renamed from: m50.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
        public static final class C0731a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f49410a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final n f49411b;

            public C0731a(k deserializationComponentsForJava, n deserializedDescriptorResolver) {
                kotlin.jvm.internal.s.i(deserializationComponentsForJava, "deserializationComponentsForJava");
                kotlin.jvm.internal.s.i(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f49410a = deserializationComponentsForJava;
                this.f49411b = deserializedDescriptorResolver;
            }

            public final k a() {
                return this.f49410a;
            }

            public final n b() {
                return this.f49411b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0731a a(v kotlinClassFinder, v jvmBuiltInsKotlinClassFinder, d50.u javaClassFinder, String moduleName, g60.w errorReporter, j50.b javaSourceElementFactory) {
            kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
            kotlin.jvm.internal.s.i(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            kotlin.jvm.internal.s.i(javaClassFinder, "javaClassFinder");
            kotlin.jvm.internal.s.i(moduleName, "moduleName");
            kotlin.jvm.internal.s.i(errorReporter, "errorReporter");
            kotlin.jvm.internal.s.i(javaSourceElementFactory, "javaSourceElementFactory");
            j60.f fVar = new j60.f("DeserializationComponentsForJava.ModuleData");
            o40.k kVar = new o40.k(fVar, k.a.FROM_DEPENDENCIES);
            t50.f fVarL = t50.f.l('<' + moduleName + '>');
            kotlin.jvm.internal.s.h(fVarL, "special(...)");
            s40.f0 f0Var = new s40.f0(fVarL, fVar, kVar, null, null, null, 56, null);
            kVar.F0(f0Var);
            kVar.N0(f0Var, true);
            n nVar = new n();
            g50.o oVar = new g50.o();
            m0 m0Var = new m0(fVar, f0Var);
            g50.j jVarB = l.b(javaClassFinder, f0Var, fVar, m0Var, kotlinClassFinder, nVar, errorReporter, javaSourceElementFactory, oVar, (512 & 512) != 0 ? d0.a.f49346a : null);
            k kVarA = l.a(f0Var, fVar, m0Var, jVarB, kotlinClassFinder, nVar, errorReporter, q50.c.f62502i);
            nVar.p(kVarA);
            e50.j EMPTY = e50.j.f24968a;
            kotlin.jvm.internal.s.h(EMPTY, "EMPTY");
            b60.c cVar = new b60.c(jVarB, EMPTY);
            oVar.c(cVar);
            o40.w wVar = new o40.w(fVar, jvmBuiltInsKotlinClassFinder, f0Var, m0Var, kVar.M0(), kVar.M0(), o.a.f31398a, l60.p.f46364b.a(), new c60.b(fVar, kotlin.collections.u.n()));
            f0Var.V0(f0Var);
            f0Var.N0(new s40.l(kotlin.collections.u.q(cVar.a(), wVar), "CompositeProvider@RuntimeModuleData for " + f0Var));
            return new C0731a(kVarA, nVar);
        }

        private a() {
        }
    }

    public k(j60.n storageManager, p40.h0 moduleDescriptor, g60.o configuration, o classDataFinder, h annotationAndConstantLoader, g50.j packageFragmentProvider, m0 notFoundClasses, g60.w errorReporter, x40.c lookupTracker, g60.m contractDeserializer, l60.p kotlinTypeChecker, n60.a typeAttributeTranslators) {
        r40.c cVarM0;
        r40.a aVarM0;
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(classDataFinder, "classDataFinder");
        kotlin.jvm.internal.s.i(annotationAndConstantLoader, "annotationAndConstantLoader");
        kotlin.jvm.internal.s.i(packageFragmentProvider, "packageFragmentProvider");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(errorReporter, "errorReporter");
        kotlin.jvm.internal.s.i(lookupTracker, "lookupTracker");
        kotlin.jvm.internal.s.i(contractDeserializer, "contractDeserializer");
        kotlin.jvm.internal.s.i(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.s.i(typeAttributeTranslators, "typeAttributeTranslators");
        m40.j jVarF = moduleDescriptor.f();
        o40.k kVar = jVarF instanceof o40.k ? (o40.k) jVarF : null;
        this.f49409a = new g60.n(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, b0.a.f31314a, errorReporter, lookupTracker, p.f49422a, kotlin.collections.u.n(), notFoundClasses, contractDeserializer, (kVar == null || (aVarM0 = kVar.M0()) == null) ? a.C1004a.f64496a : aVarM0, (kVar == null || (cVarM0 = kVar.M0()) == null) ? c.b.f64498a : cVarM0, s50.h.f67334a.a(), kotlinTypeChecker, new c60.b(storageManager, kotlin.collections.u.n()), typeAttributeTranslators.a(), g60.z.f31465a);
    }

    public final g60.n a() {
        return this.f49409a;
    }
}
