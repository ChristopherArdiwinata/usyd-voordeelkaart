package y50;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.f2;
import k60.h2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import k60.x1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.h0;
import p40.l1;

/* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements x1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f90030f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f90031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f90032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<t0> f90033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e1 f90034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l30.m f90035e;

    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class a {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: y50.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        private static final class EnumC1314a {
            private static final /* synthetic */ r30.a $ENTRIES;
            private static final /* synthetic */ EnumC1314a[] $VALUES;
            public static final EnumC1314a COMMON_SUPER_TYPE = new EnumC1314a("COMMON_SUPER_TYPE", 0);
            public static final EnumC1314a INTERSECTION_TYPE = new EnumC1314a("INTERSECTION_TYPE", 1);

            static {
                EnumC1314a[] enumC1314aArrA = a();
                $VALUES = enumC1314aArrA;
                $ENTRIES = r30.b.a(enumC1314aArrA);
            }

            private EnumC1314a(String str, int i11) {
            }

            private static final /* synthetic */ EnumC1314a[] a() {
                return new EnumC1314a[]{COMMON_SUPER_TYPE, INTERSECTION_TYPE};
            }

            public static EnumC1314a valueOf(String str) {
                return (EnumC1314a) Enum.valueOf(EnumC1314a.class, str);
            }

            public static EnumC1314a[] values() {
                return (EnumC1314a[]) $VALUES.clone();
            }
        }

        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f90036a;

            static {
                int[] iArr = new int[EnumC1314a.values().length];
                try {
                    iArr[EnumC1314a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1314a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f90036a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final e1 a(Collection<? extends e1> collection, EnumC1314a enumC1314a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                e1 e1Var = (e1) it.next();
                next = q.f90030f.c((e1) next, e1Var, enumC1314a);
            }
            return (e1) next;
        }

        private final e1 c(e1 e1Var, e1 e1Var2, EnumC1314a enumC1314a) {
            if (e1Var != null && e1Var2 != null) {
                x1 x1VarM0 = e1Var.M0();
                x1 x1VarM02 = e1Var2.M0();
                boolean z11 = x1VarM0 instanceof q;
                if (z11 && (x1VarM02 instanceof q)) {
                    return e((q) x1VarM0, (q) x1VarM02, enumC1314a);
                }
                if (z11) {
                    return d((q) x1VarM0, e1Var2);
                }
                if (x1VarM02 instanceof q) {
                    return d((q) x1VarM02, e1Var);
                }
            }
            return null;
        }

        private final e1 d(q qVar, e1 e1Var) {
            if (qVar.j().contains(e1Var)) {
                return e1Var;
            }
            return null;
        }

        private final e1 e(q qVar, q qVar2, EnumC1314a enumC1314a) {
            Set setY0;
            int i11 = b.f90036a[enumC1314a.ordinal()];
            if (i11 == 1) {
                setY0 = kotlin.collections.u.y0(qVar.j(), qVar2.j());
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setY0 = kotlin.collections.u.q1(qVar.j(), qVar2.j());
            }
            return w0.f(t1.f43260b.k(), new q(qVar.f90031a, qVar.f90032b, setY0, null), false);
        }

        public final e1 b(Collection<? extends e1> types) {
            kotlin.jvm.internal.s.i(types, "types");
            return a(types, EnumC1314a.INTERSECTION_TYPE);
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j11, h0 h0Var, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, h0Var, set);
    }

    private final List<t0> k() {
        return (List) this.f90035e.getValue();
    }

    private final boolean l() {
        Collection<t0> collectionA = w.a(this.f90032b);
        if ((collectionA instanceof Collection) && collectionA.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionA.iterator();
        while (it.hasNext()) {
            if (this.f90033c.contains((t0) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(q qVar) {
        e1 e1VarO = qVar.f().y().o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        List listT = kotlin.collections.u.t(h2.f(e1VarO, kotlin.collections.u.e(new f2(p2.IN_VARIANCE, qVar.f90034d)), null, 2, null));
        if (!qVar.l()) {
            listT.add(qVar.f().M());
        }
        return listT;
    }

    private final String o() {
        return '[' + kotlin.collections.u.C0(this.f90033c, ",", null, null, 0, null, p.f90029a, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence p(t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.toString();
    }

    @Override // k60.x1
    public m40.j f() {
        return this.f90032b.f();
    }

    @Override // k60.x1
    public x1 g(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // k60.x1
    public List<l1> getParameters() {
        return kotlin.collections.u.n();
    }

    @Override // k60.x1
    public p40.h h() {
        return null;
    }

    @Override // k60.x1
    public boolean i() {
        return false;
    }

    public final Set<t0> j() {
        return this.f90033c;
    }

    @Override // k60.x1
    public Collection<t0> m() {
        return k();
    }

    public String toString() {
        return "IntegerLiteralType" + o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q(long j11, h0 h0Var, Set<? extends t0> set) {
        this.f90034d = w0.f(t1.f43260b.k(), this, false);
        this.f90035e = l30.n.b(new o(this));
        this.f90031a = j11;
        this.f90032b = h0Var;
        this.f90033c = set;
    }
}
