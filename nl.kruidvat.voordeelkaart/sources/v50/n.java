package v50;

import k60.d2;
import k60.t0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.k1;
import p40.s1;
import v50.b;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f80193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f80194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f80195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f80196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f80197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f80198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f80199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f80200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f80201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f80202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f80203l;

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {

        /* JADX INFO: renamed from: v50.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final /* synthetic */ class C1176a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f80204a;

            static {
                int[] iArr = new int[p40.f.values().length];
                try {
                    iArr[p40.f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p40.f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p40.f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p40.f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[p40.f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[p40.f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f80204a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(p40.i classifier) {
            kotlin.jvm.internal.s.i(classifier, "classifier");
            if (classifier instanceof k1) {
                return "typealias";
            }
            if (!(classifier instanceof p40.e)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            p40.e eVar = (p40.e) classifier;
            if (eVar.Y()) {
                return "companion object";
            }
            switch (C1176a.f80204a[eVar.getKind().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final n b(z30.l<? super y, l30.j0> changeOptions) {
            kotlin.jvm.internal.s.i(changeOptions, "changeOptions");
            b0 b0Var = new b0();
            changeOptions.invoke(b0Var);
            b0Var.q0();
            return new w(b0Var);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public interface b {

        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f80205a = new a();

            private a() {
            }

            @Override // v50.n.b
            public void a(s1 parameter, int i11, int i12, StringBuilder builder) {
                kotlin.jvm.internal.s.i(parameter, "parameter");
                kotlin.jvm.internal.s.i(builder, "builder");
            }

            @Override // v50.n.b
            public void b(int i11, StringBuilder builder) {
                kotlin.jvm.internal.s.i(builder, "builder");
                builder.append("(");
            }

            @Override // v50.n.b
            public void c(s1 parameter, int i11, int i12, StringBuilder builder) {
                kotlin.jvm.internal.s.i(parameter, "parameter");
                kotlin.jvm.internal.s.i(builder, "builder");
                if (i11 != i12 - 1) {
                    builder.append(", ");
                }
            }

            @Override // v50.n.b
            public void d(int i11, StringBuilder builder) {
                kotlin.jvm.internal.s.i(builder, "builder");
                builder.append(")");
            }
        }

        void a(s1 s1Var, int i11, int i12, StringBuilder sb2);

        void b(int i11, StringBuilder sb2);

        void c(s1 s1Var, int i11, int i12, StringBuilder sb2);

        void d(int i11, StringBuilder sb2);
    }

    static {
        a aVar = new a(null);
        f80192a = aVar;
        f80193b = aVar.b(c.f80177a);
        f80194c = aVar.b(e.f80182a);
        f80195d = aVar.b(f.f80183a);
        f80196e = aVar.b(g.f80184a);
        f80197f = aVar.b(h.f80185a);
        f80198g = aVar.b(i.f80186a);
        f80199h = aVar.b(j.f80188a);
        f80200i = aVar.b(k.f80189a);
        f80201j = aVar.b(l.f80190a);
        f80202k = aVar.b(m.f80191a);
        f80203l = aVar.b(d.f80180a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.m(a1.d());
        return l30.j0.f45804a;
    }

    public static /* synthetic */ String O(n nVar, q40.c cVar, q40.e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i11 & 2) != 0) {
            eVar = null;
        }
        return nVar.N(cVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.c(false);
        withOptions.m(a1.d());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.c(false);
        withOptions.m(a1.d());
        withOptions.e(true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.c(false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.m(a1.d());
        withOptions.l(b.C1175b.f80148a);
        withOptions.a(f0.ONLY_NON_SYNTHESIZED);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.n(true);
        withOptions.l(b.a.f80147a);
        withOptions.m(x.ALL);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.m(x.ALL_EXCEPT_ANNOTATIONS);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.m(x.ALL);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.g(h0.HTML);
        withOptions.m(x.ALL);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.c(false);
        withOptions.m(a1.d());
        withOptions.l(b.C1175b.f80148a);
        withOptions.p(true);
        withOptions.a(f0.NONE);
        withOptions.f(true);
        withOptions.o(true);
        withOptions.e(true);
        withOptions.b(true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.l(b.C1175b.f80148a);
        withOptions.a(f0.ONLY_NON_SYNTHESIZED);
        return l30.j0.f45804a;
    }

    public abstract String M(p40.m mVar);

    public abstract String N(q40.c cVar, q40.e eVar);

    public abstract String P(String str, String str2, m40.j jVar);

    public abstract String Q(t50.d dVar);

    public abstract String R(t50.f fVar, boolean z11);

    public abstract String S(t0 t0Var);

    public abstract String T(d2 d2Var);

    public final n U(z30.l<? super y, l30.j0> changeOptions) {
        kotlin.jvm.internal.s.i(changeOptions, "changeOptions");
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        b0 b0VarS = ((w) this).N0().s();
        changeOptions.invoke(b0VarS);
        b0VarS.q0();
        return new w(b0VarS);
    }
}
