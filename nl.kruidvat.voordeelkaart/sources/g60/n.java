package g60;

import g60.v;
import java.util.List;
import k60.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r40.a;
import r40.c;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j60.n f31373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.h0 f31374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f31375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f31376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e<q40.c, y50.g<?>> f31377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p40.o0 f31378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b0 f31379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f31380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x40.c f31381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x f31382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Iterable<r40.b> f31383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p40.m0 f31384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m f31385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final r40.a f31386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final r40.c f31387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.f f31388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l60.p f31389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c60.a f31390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<s1> f31391s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final v f31392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l f31393u;

    /* JADX WARN: Multi-variable type inference failed */
    public n(j60.n storageManager, p40.h0 moduleDescriptor, o configuration, j classDataFinder, e<? extends q40.c, ? extends y50.g<?>> annotationAndConstantLoader, p40.o0 packageFragmentProvider, b0 localClassifierTypeSettings, w errorReporter, x40.c lookupTracker, x flexibleTypeDeserializer, Iterable<? extends r40.b> fictitiousClassDescriptorFactories, p40.m0 notFoundClasses, m contractDeserializer, r40.a additionalClassPartsProvider, r40.c platformDependentDeclarationFilter, kotlin.reflect.jvm.internal.impl.protobuf.f extensionRegistryLite, l60.p kotlinTypeChecker, c60.a samConversionResolver, List<? extends s1> typeAttributeTranslators, v enumEntriesDeserializationSupport) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(classDataFinder, "classDataFinder");
        kotlin.jvm.internal.s.i(annotationAndConstantLoader, "annotationAndConstantLoader");
        kotlin.jvm.internal.s.i(packageFragmentProvider, "packageFragmentProvider");
        kotlin.jvm.internal.s.i(localClassifierTypeSettings, "localClassifierTypeSettings");
        kotlin.jvm.internal.s.i(errorReporter, "errorReporter");
        kotlin.jvm.internal.s.i(lookupTracker, "lookupTracker");
        kotlin.jvm.internal.s.i(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        kotlin.jvm.internal.s.i(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(contractDeserializer, "contractDeserializer");
        kotlin.jvm.internal.s.i(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.s.i(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.s.i(extensionRegistryLite, "extensionRegistryLite");
        kotlin.jvm.internal.s.i(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.s.i(samConversionResolver, "samConversionResolver");
        kotlin.jvm.internal.s.i(typeAttributeTranslators, "typeAttributeTranslators");
        kotlin.jvm.internal.s.i(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f31373a = storageManager;
        this.f31374b = moduleDescriptor;
        this.f31375c = configuration;
        this.f31376d = classDataFinder;
        this.f31377e = annotationAndConstantLoader;
        this.f31378f = packageFragmentProvider;
        this.f31379g = localClassifierTypeSettings;
        this.f31380h = errorReporter;
        this.f31381i = lookupTracker;
        this.f31382j = flexibleTypeDeserializer;
        this.f31383k = fictitiousClassDescriptorFactories;
        this.f31384l = notFoundClasses;
        this.f31385m = contractDeserializer;
        this.f31386n = additionalClassPartsProvider;
        this.f31387o = platformDependentDeclarationFilter;
        this.f31388p = extensionRegistryLite;
        this.f31389q = kotlinTypeChecker;
        this.f31390r = samConversionResolver;
        this.f31391s = typeAttributeTranslators;
        this.f31392t = enumEntriesDeserializationSupport;
        this.f31393u = new l(this);
    }

    public final p a(p40.n0 descriptor, q50.d nameResolver, q50.h typeTable, q50.j versionRequirementTable, q50.a metadataVersion, i60.s sVar) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        return new p(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, sVar, null, kotlin.collections.u.n());
    }

    public final p40.e b(t50.b classId) {
        kotlin.jvm.internal.s.i(classId, "classId");
        return l.f(this.f31393u, classId, null, 2, null);
    }

    public final r40.a c() {
        return this.f31386n;
    }

    public final e<q40.c, y50.g<?>> d() {
        return this.f31377e;
    }

    public final j e() {
        return this.f31376d;
    }

    public final l f() {
        return this.f31393u;
    }

    public final o g() {
        return this.f31375c;
    }

    public final m h() {
        return this.f31385m;
    }

    public final v i() {
        return this.f31392t;
    }

    public final w j() {
        return this.f31380h;
    }

    public final kotlin.reflect.jvm.internal.impl.protobuf.f k() {
        return this.f31388p;
    }

    public final Iterable<r40.b> l() {
        return this.f31383k;
    }

    public final x m() {
        return this.f31382j;
    }

    public final l60.p n() {
        return this.f31389q;
    }

    public final b0 o() {
        return this.f31379g;
    }

    public final x40.c p() {
        return this.f31381i;
    }

    public final p40.h0 q() {
        return this.f31374b;
    }

    public final p40.m0 r() {
        return this.f31384l;
    }

    public final p40.o0 s() {
        return this.f31378f;
    }

    public final r40.c t() {
        return this.f31387o;
    }

    public final j60.n u() {
        return this.f31373a;
    }

    public final List<s1> v() {
        return this.f31391s;
    }

    public /* synthetic */ n(j60.n nVar, p40.h0 h0Var, o oVar, j jVar, e eVar, p40.o0 o0Var, b0 b0Var, w wVar, x40.c cVar, x xVar, Iterable iterable, p40.m0 m0Var, m mVar, r40.a aVar, r40.c cVar2, kotlin.reflect.jvm.internal.impl.protobuf.f fVar, l60.p pVar, c60.a aVar2, List list, v vVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, h0Var, oVar, jVar, eVar, o0Var, b0Var, wVar, cVar, xVar, iterable, m0Var, mVar, (i11 & 8192) != 0 ? a.C1004a.f64496a : aVar, (i11 & 16384) != 0 ? c.a.f64497a : cVar2, fVar, (65536 & i11) != 0 ? l60.p.f46364b.a() : pVar, aVar2, (262144 & i11) != 0 ? kotlin.collections.u.e(k60.y.f43297a) : list, (i11 & 524288) != 0 ? v.a.f31446a : vVar);
    }
}
