package v50;

import c40.ObservableProperty;
import java.lang.reflect.Field;
import java.util.Set;
import k60.t0;
import kotlin.collections.a1;
import kotlin.jvm.internal.o0;
import p40.s1;
import v50.b;
import v50.n;
import v50.y;

/* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements y {
    static final /* synthetic */ g40.l<Object>[] Z = {o0.f(new kotlin.jvm.internal.z(b0.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "withDefinedIn", "getWithDefinedIn()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "modifiers", "getModifiers()Ljava/util/Set;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "startFromName", "getStartFromName()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "debugMode", "getDebugMode()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "verbose", "getVerbose()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "unitReturnType", "getUnitReturnType()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "withoutReturnType", "getWithoutReturnType()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "enhancedTypes", "getEnhancedTypes()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "receiverAfterName", "getReceiverAfterName()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0)), o0.f(new kotlin.jvm.internal.z(b0.class, "informativeErrorType", "getInformativeErrorType()Z", 0))};
    private final c40.d A;
    private final c40.d B;
    private final c40.d C;
    private final c40.d D;
    private final c40.d E;
    private final c40.d F;
    private final c40.d G;
    private final c40.d H;
    private final c40.d I;
    private final c40.d J;
    private final c40.d K;
    private final c40.d L;
    private final c40.d M;
    private final c40.d N;
    private final c40.d O;
    private final c40.d P;
    private final c40.d Q;
    private final c40.d R;
    private final c40.d S;
    private final c40.d T;
    private final c40.d U;
    private final c40.d V;
    private final c40.d W;
    private final c40.d X;
    private final c40.d Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f80150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c40.d f80151b = r0(b.c.f80149a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c40.d f80152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c40.d f80153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c40.d f80154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c40.d f80155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c40.d f80156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c40.d f80157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c40.d f80158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c40.d f80159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c40.d f80160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c40.d f80161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c40.d f80162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c40.d f80163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c40.d f80164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c40.d f80165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c40.d f80166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c40.d f80167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c40.d f80168s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c40.d f80169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c40.d f80170u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c40.d f80171v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c40.d f80172w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final c40.d f80173x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c40.d f80174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c40.d f80175z;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class a<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f80176b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, b0 b0Var) {
            super(obj);
            this.f80176b = b0Var;
        }

        @Override // c40.ObservableProperty
        protected boolean c(g40.l<?> property, T t11, T t12) {
            kotlin.jvm.internal.s.i(property, "property");
            if (this.f80176b.p0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    public b0() {
        Boolean bool = Boolean.TRUE;
        this.f80152c = r0(bool);
        this.f80153d = r0(bool);
        this.f80154e = r0(x.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f80155f = r0(bool2);
        this.f80156g = r0(bool2);
        this.f80157h = r0(bool2);
        this.f80158i = r0(bool2);
        this.f80159j = r0(bool2);
        this.f80160k = r0(bool);
        this.f80161l = r0(bool2);
        this.f80162m = r0(bool2);
        this.f80163n = r0(bool2);
        this.f80164o = r0(bool);
        this.f80165p = r0(bool);
        this.f80166q = r0(bool2);
        this.f80167r = r0(bool2);
        this.f80168s = r0(bool2);
        this.f80169t = r0(bool2);
        this.f80170u = r0(bool2);
        this.f80171v = r0(null);
        this.f80172w = r0(bool2);
        this.f80173x = r0(bool2);
        this.f80174y = r0(z.f80222a);
        this.f80175z = r0(a0.f80146a);
        this.A = r0(bool);
        this.B = r0(e0.RENDER_OPEN);
        this.C = r0(n.b.a.f80205a);
        this.D = r0(h0.PLAIN);
        this.E = r0(f0.ALL);
        this.F = r0(bool2);
        this.G = r0(bool2);
        this.H = r0(g0.DEBUG);
        this.I = r0(bool2);
        this.J = r0(bool2);
        this.K = r0(a1.d());
        this.L = r0(c0.f80178a.a());
        this.M = r0(null);
        this.N = r0(v50.a.NO_ARGUMENTS);
        this.O = r0(bool2);
        this.P = r0(bool);
        this.Q = r0(bool);
        this.R = r0(bool2);
        this.S = r0(bool2);
        this.T = r0(bool);
        this.U = r0(bool);
        this.V = r0(bool2);
        this.W = r0(bool2);
        this.X = r0(bool2);
        this.Y = r0(bool);
    }

    private final <T> c40.d<b0, T> r0(T t11) {
        c40.a aVar = c40.a.f12272a;
        return new a(t11, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 s0(t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(s1 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return "...";
    }

    public z30.l<s1, String> A() {
        return (z30.l) this.f80175z.getValue(this, Z[24]);
    }

    public boolean B() {
        return ((Boolean) this.J.getValue(this, Z[34])).booleanValue();
    }

    public Set<t50.c> C() {
        return (Set) this.K.getValue(this, Z[35]);
    }

    public boolean D() {
        return ((Boolean) this.T.getValue(this, Z[44])).booleanValue();
    }

    public /* bridge */ boolean E() {
        return y.a.a(this);
    }

    public /* bridge */ boolean F() {
        return y.a.b(this);
    }

    public boolean G() {
        return ((Boolean) this.f80170u.getValue(this, Z[19])).booleanValue();
    }

    public boolean H() {
        return ((Boolean) this.Y.getValue(this, Z[49])).booleanValue();
    }

    public Set<x> I() {
        return (Set) this.f80154e.getValue(this, Z[3]);
    }

    public boolean J() {
        return ((Boolean) this.f80163n.getValue(this, Z[12])).booleanValue();
    }

    public e0 K() {
        return (e0) this.B.getValue(this, Z[26]);
    }

    public f0 L() {
        return (f0) this.E.getValue(this, Z[29]);
    }

    public boolean M() {
        return ((Boolean) this.U.getValue(this, Z[45])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.W.getValue(this, Z[47])).booleanValue();
    }

    public g0 O() {
        return (g0) this.H.getValue(this, Z[32]);
    }

    public z30.l<y50.g<?>, String> P() {
        return (z30.l) this.f80171v.getValue(this, Z[20]);
    }

    public boolean Q() {
        return ((Boolean) this.F.getValue(this, Z[30])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.S.getValue(this, Z[43])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.G.getValue(this, Z[31])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.f80166q.getValue(this, Z[15])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.P.getValue(this, Z[40])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.I.getValue(this, Z[33])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f80165p.getValue(this, Z[14])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f80164o.getValue(this, Z[13])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.f80167r.getValue(this, Z[16])).booleanValue();
    }

    public boolean Z() {
        return ((Boolean) this.R.getValue(this, Z[42])).booleanValue();
    }

    @Override // v50.y
    public void a(f0 f0Var) {
        kotlin.jvm.internal.s.i(f0Var, "<set-?>");
        this.E.a(this, Z[29], f0Var);
    }

    public boolean a0() {
        return ((Boolean) this.Q.getValue(this, Z[41])).booleanValue();
    }

    @Override // v50.y
    public void b(boolean z11) {
        this.f80155f.a(this, Z[4], Boolean.valueOf(z11));
    }

    public boolean b0() {
        return ((Boolean) this.A.getValue(this, Z[25])).booleanValue();
    }

    @Override // v50.y
    public void c(boolean z11) {
        this.f80152c.a(this, Z[1], Boolean.valueOf(z11));
    }

    public boolean c0() {
        return ((Boolean) this.f80156g.getValue(this, Z[5])).booleanValue();
    }

    @Override // v50.y
    public boolean d() {
        return ((Boolean) this.f80162m.getValue(this, Z[11])).booleanValue();
    }

    public boolean d0() {
        return ((Boolean) this.f80155f.getValue(this, Z[4])).booleanValue();
    }

    @Override // v50.y
    public void e(boolean z11) {
        this.f80173x.a(this, Z[22], Boolean.valueOf(z11));
    }

    public h0 e0() {
        return (h0) this.D.getValue(this, Z[28]);
    }

    @Override // v50.y
    public void f(boolean z11) {
        this.F.a(this, Z[30], Boolean.valueOf(z11));
    }

    public z30.l<t0, t0> f0() {
        return (z30.l) this.f80174y.getValue(this, Z[23]);
    }

    @Override // v50.y
    public void g(h0 h0Var) {
        kotlin.jvm.internal.s.i(h0Var, "<set-?>");
        this.D.a(this, Z[28], h0Var);
    }

    public boolean g0() {
        return ((Boolean) this.f80169t.getValue(this, Z[18])).booleanValue();
    }

    @Override // v50.y
    public Set<t50.c> h() {
        return (Set) this.L.getValue(this, Z[36]);
    }

    public boolean h0() {
        return ((Boolean) this.f80160k.getValue(this, Z[9])).booleanValue();
    }

    @Override // v50.y
    public boolean i() {
        return ((Boolean) this.f80157h.getValue(this, Z[6])).booleanValue();
    }

    public n.b i0() {
        return (n.b) this.C.getValue(this, Z[27]);
    }

    @Override // v50.y
    public v50.a j() {
        return (v50.a) this.N.getValue(this, Z[38]);
    }

    public boolean j0() {
        return ((Boolean) this.f80159j.getValue(this, Z[8])).booleanValue();
    }

    @Override // v50.y
    public void k(Set<t50.c> set) {
        kotlin.jvm.internal.s.i(set, "<set-?>");
        this.L.a(this, Z[36], set);
    }

    public boolean k0() {
        return ((Boolean) this.f80152c.getValue(this, Z[1])).booleanValue();
    }

    @Override // v50.y
    public void l(b bVar) {
        kotlin.jvm.internal.s.i(bVar, "<set-?>");
        this.f80151b.a(this, Z[0], bVar);
    }

    public boolean l0() {
        return ((Boolean) this.f80153d.getValue(this, Z[2])).booleanValue();
    }

    @Override // v50.y
    public void m(Set<? extends x> set) {
        kotlin.jvm.internal.s.i(set, "<set-?>");
        this.f80154e.a(this, Z[3], set);
    }

    public boolean m0() {
        return ((Boolean) this.f80161l.getValue(this, Z[10])).booleanValue();
    }

    @Override // v50.y
    public void n(boolean z11) {
        this.f80157h.a(this, Z[6], Boolean.valueOf(z11));
    }

    public boolean n0() {
        return ((Boolean) this.f80173x.getValue(this, Z[22])).booleanValue();
    }

    @Override // v50.y
    public void o(boolean z11) {
        this.G.a(this, Z[31], Boolean.valueOf(z11));
    }

    public boolean o0() {
        return ((Boolean) this.f80172w.getValue(this, Z[21])).booleanValue();
    }

    @Override // v50.y
    public void p(boolean z11) {
        this.f80172w.a(this, Z[21], Boolean.valueOf(z11));
    }

    public final boolean p0() {
        return this.f80150a;
    }

    public final void q0() {
        this.f80150a = true;
    }

    public final b0 s() {
        b0 b0Var = new b0();
        Field[] declaredFields = b0.class.getDeclaredFields();
        kotlin.jvm.internal.s.h(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    kotlin.jvm.internal.s.h(name, "getName(...)");
                    x60.r.V(name, "is", false, 2, null);
                    g40.d dVarC = o0.c(b0.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name3 = field.getName();
                    kotlin.jvm.internal.s.h(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    field.set(b0Var, b0Var.r0(observableProperty.getValue(this, new kotlin.jvm.internal.f0(dVarC, name2, sb2.toString()))));
                }
            }
        }
        return b0Var;
    }

    public boolean u() {
        return ((Boolean) this.f80168s.getValue(this, Z[17])).booleanValue();
    }

    public boolean v() {
        return ((Boolean) this.O.getValue(this, Z[39])).booleanValue();
    }

    public z30.l<q40.c, Boolean> w() {
        return (z30.l) this.M.getValue(this, Z[37]);
    }

    public boolean x() {
        return ((Boolean) this.X.getValue(this, Z[48])).booleanValue();
    }

    public boolean y() {
        return ((Boolean) this.f80158i.getValue(this, Z[7])).booleanValue();
    }

    public b z() {
        return (b) this.f80151b.getValue(this, Z[0]);
    }
}
