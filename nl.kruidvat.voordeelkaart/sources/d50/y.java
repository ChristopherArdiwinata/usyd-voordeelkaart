package d50;

import java.util.HashMap;
import java.util.Map;
import p40.w1;

/* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
/* JADX INFO: loaded from: classes5.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p40.u f23228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p40.u f23229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p40.u f23230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<w1, p40.u> f23231d;

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class a extends p40.r {
        a(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "from";
            } else if (i11 == 2) {
                objArr[0] = "fromPackage";
            } else if (i11 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "myPackage";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            if (i11 == 2 || i11 == 3) {
                objArr[2] = "visibleFromPackage";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, p40.q qVar, p40.m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return y.d(qVar, mVar);
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class b extends p40.r {
        b(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, p40.q qVar, p40.m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return y.e(gVar, qVar, mVar);
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class c extends p40.r {
        c(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p40.u
        public boolean e(e60.g gVar, p40.q qVar, p40.m mVar, boolean z11) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return y.e(gVar, qVar, mVar);
        }
    }

    static {
        a aVar = new a(t40.a.f71034c);
        f23228a = aVar;
        b bVar = new b(t40.c.f71036c);
        f23229b = bVar;
        c cVar = new c(t40.b.f71035c);
        f23230c = cVar;
        f23231d = new HashMap();
        f(aVar);
        f(bVar);
        f(cVar);
    }

    private static /* synthetic */ void a(int i11) {
        String str = (i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i11 == 5 || i11 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i11 == 2 || i11 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i11 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i11 != 5 && i11 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(p40.m mVar, p40.m mVar2) {
        if (mVar == null) {
            a(2);
        }
        if (mVar2 == null) {
            a(3);
        }
        p40.n0 n0Var = (p40.n0) w50.i.r(mVar, p40.n0.class, false);
        p40.n0 n0Var2 = (p40.n0) w50.i.r(mVar2, p40.n0.class, false);
        return (n0Var2 == null || n0Var == null || !n0Var.e().equals(n0Var2.e())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(e60.g gVar, p40.q qVar, p40.m mVar) {
        if (qVar == null) {
            a(0);
        }
        if (mVar == null) {
            a(1);
        }
        if (d(w50.i.M(qVar), mVar)) {
            return true;
        }
        return p40.t.f60941c.e(gVar, qVar, mVar, false);
    }

    private static void f(p40.u uVar) {
        f23231d.put(uVar.b(), uVar);
    }

    public static p40.u g(w1 w1Var) {
        if (w1Var == null) {
            a(4);
        }
        p40.u uVar = f23231d.get(w1Var);
        if (uVar != null) {
            return uVar;
        }
        p40.u uVarJ = p40.t.j(w1Var);
        if (uVarJ == null) {
            a(5);
        }
        return uVarJ;
    }
}
