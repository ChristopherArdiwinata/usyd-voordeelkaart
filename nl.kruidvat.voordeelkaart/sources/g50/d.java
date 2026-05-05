package g50;

import d50.a0;
import d50.e0;
import d50.u;
import g60.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l50.m1;
import m50.d0;
import m50.v;
import p40.h0;
import p40.j1;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j60.n f31262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f31263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f31264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m50.n f31265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e50.o f31266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f31267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e50.j f31268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e50.i f31269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c60.a f31270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j50.b f31271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f31272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d0 f31273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j1 f31274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x40.c f31275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final h0 f31276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m40.o f31277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d50.d f31278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m1 f31279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d50.v f31280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f31281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l60.p f31282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final e0 f31283v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a0 f31284w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b60.f f31285x;

    public d(j60.n storageManager, u finder, v kotlinClassFinder, m50.n deserializedDescriptorResolver, e50.o signaturePropagator, w errorReporter, e50.j javaResolverCache, e50.i javaPropertyInitializerEvaluator, c60.a samConversionResolver, j50.b sourceElementFactory, n moduleClassResolver, d0 packagePartProvider, j1 supertypeLoopChecker, x40.c lookupTracker, h0 module, m40.o reflectionTypes, d50.d annotationTypeQualifierResolver, m1 signatureEnhancement, d50.v javaClassesTracker, e settings, l60.p kotlinTypeChecker, e0 javaTypeEnhancementState, a0 javaModuleResolver, b60.f syntheticPartsProvider) {
        s.i(storageManager, "storageManager");
        s.i(finder, "finder");
        s.i(kotlinClassFinder, "kotlinClassFinder");
        s.i(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        s.i(signaturePropagator, "signaturePropagator");
        s.i(errorReporter, "errorReporter");
        s.i(javaResolverCache, "javaResolverCache");
        s.i(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        s.i(samConversionResolver, "samConversionResolver");
        s.i(sourceElementFactory, "sourceElementFactory");
        s.i(moduleClassResolver, "moduleClassResolver");
        s.i(packagePartProvider, "packagePartProvider");
        s.i(supertypeLoopChecker, "supertypeLoopChecker");
        s.i(lookupTracker, "lookupTracker");
        s.i(module, "module");
        s.i(reflectionTypes, "reflectionTypes");
        s.i(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        s.i(signatureEnhancement, "signatureEnhancement");
        s.i(javaClassesTracker, "javaClassesTracker");
        s.i(settings, "settings");
        s.i(kotlinTypeChecker, "kotlinTypeChecker");
        s.i(javaTypeEnhancementState, "javaTypeEnhancementState");
        s.i(javaModuleResolver, "javaModuleResolver");
        s.i(syntheticPartsProvider, "syntheticPartsProvider");
        this.f31262a = storageManager;
        this.f31263b = finder;
        this.f31264c = kotlinClassFinder;
        this.f31265d = deserializedDescriptorResolver;
        this.f31266e = signaturePropagator;
        this.f31267f = errorReporter;
        this.f31268g = javaResolverCache;
        this.f31269h = javaPropertyInitializerEvaluator;
        this.f31270i = samConversionResolver;
        this.f31271j = sourceElementFactory;
        this.f31272k = moduleClassResolver;
        this.f31273l = packagePartProvider;
        this.f31274m = supertypeLoopChecker;
        this.f31275n = lookupTracker;
        this.f31276o = module;
        this.f31277p = reflectionTypes;
        this.f31278q = annotationTypeQualifierResolver;
        this.f31279r = signatureEnhancement;
        this.f31280s = javaClassesTracker;
        this.f31281t = settings;
        this.f31282u = kotlinTypeChecker;
        this.f31283v = javaTypeEnhancementState;
        this.f31284w = javaModuleResolver;
        this.f31285x = syntheticPartsProvider;
    }

    public final d50.d a() {
        return this.f31278q;
    }

    public final m50.n b() {
        return this.f31265d;
    }

    public final w c() {
        return this.f31267f;
    }

    public final u d() {
        return this.f31263b;
    }

    public final d50.v e() {
        return this.f31280s;
    }

    public final a0 f() {
        return this.f31284w;
    }

    public final e50.i g() {
        return this.f31269h;
    }

    public final e50.j h() {
        return this.f31268g;
    }

    public final e0 i() {
        return this.f31283v;
    }

    public final v j() {
        return this.f31264c;
    }

    public final l60.p k() {
        return this.f31282u;
    }

    public final x40.c l() {
        return this.f31275n;
    }

    public final h0 m() {
        return this.f31276o;
    }

    public final n n() {
        return this.f31272k;
    }

    public final d0 o() {
        return this.f31273l;
    }

    public final m40.o p() {
        return this.f31277p;
    }

    public final e q() {
        return this.f31281t;
    }

    public final m1 r() {
        return this.f31279r;
    }

    public final e50.o s() {
        return this.f31266e;
    }

    public final j50.b t() {
        return this.f31271j;
    }

    public final j60.n u() {
        return this.f31262a;
    }

    public final j1 v() {
        return this.f31274m;
    }

    public final b60.f w() {
        return this.f31285x;
    }

    public final d x(e50.j javaResolverCache) {
        s.i(javaResolverCache, "javaResolverCache");
        return new d(this.f31262a, this.f31263b, this.f31264c, this.f31265d, this.f31266e, this.f31267f, javaResolverCache, this.f31269h, this.f31270i, this.f31271j, this.f31272k, this.f31273l, this.f31274m, this.f31275n, this.f31276o, this.f31277p, this.f31278q, this.f31279r, this.f31280s, this.f31281t, this.f31282u, this.f31283v, this.f31284w, null, 8388608, null);
    }

    public /* synthetic */ d(j60.n nVar, u uVar, v vVar, m50.n nVar2, e50.o oVar, w wVar, e50.j jVar, e50.i iVar, c60.a aVar, j50.b bVar, n nVar3, d0 d0Var, j1 j1Var, x40.c cVar, h0 h0Var, m40.o oVar2, d50.d dVar, m1 m1Var, d50.v vVar2, e eVar, l60.p pVar, e0 e0Var, a0 a0Var, b60.f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, uVar, vVar, nVar2, oVar, wVar, jVar, iVar, aVar, bVar, nVar3, d0Var, j1Var, cVar, h0Var, oVar2, dVar, m1Var, vVar2, eVar, pVar, e0Var, a0Var, (i11 & 8388608) != 0 ? b60.f.f9820a.a() : fVar);
    }
}
