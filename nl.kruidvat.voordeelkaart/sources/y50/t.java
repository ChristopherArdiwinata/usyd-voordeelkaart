package y50;

import k60.d2;
import k60.e1;
import k60.f2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import k60.x0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m40.p;
import p40.h0;
import p40.l1;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends g<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f90037b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g<?> a(t0 argumentType) {
            kotlin.jvm.internal.s.i(argumentType, "argumentType");
            if (x0.a(argumentType)) {
                return null;
            }
            t0 type = argumentType;
            int i11 = 0;
            while (m40.j.d0(type)) {
                type = ((d2) kotlin.collections.u.T0(type.K0())).getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                i11++;
            }
            p40.h hVarH = type.M0().h();
            if (hVarH instanceof p40.e) {
                t50.b bVarN = a60.e.n(hVarH);
                return bVarN == null ? new t(new b.a(argumentType)) : new t(bVarN, i11);
            }
            if (hVarH instanceof l1) {
                return new t(t50.b.f71088d.c(p.a.f49261b.m()), 0);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static abstract class b {

        /* JADX INFO: compiled from: constantValues.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final t0 f90038a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(t0 type) {
                super(null);
                kotlin.jvm.internal.s.i(type, "type");
                this.f90038a = type;
            }

            public final t0 a() {
                return this.f90038a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && kotlin.jvm.internal.s.e(this.f90038a, ((a) obj).f90038a);
            }

            public int hashCode() {
                return this.f90038a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f90038a + ')';
            }
        }

        /* JADX INFO: renamed from: y50.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class C1315b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f90039a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1315b(f value) {
                super(null);
                kotlin.jvm.internal.s.i(value, "value");
                this.f90039a = value;
            }

            public final int a() {
                return this.f90039a.c();
            }

            public final t50.b b() {
                return this.f90039a.d();
            }

            public final f c() {
                return this.f90039a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1315b) && kotlin.jvm.internal.s.e(this.f90039a, ((C1315b) obj).f90039a);
            }

            public int hashCode() {
                return this.f90039a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f90039a + ')';
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b value) {
        super(value);
        kotlin.jvm.internal.s.i(value, "value");
    }

    @Override // y50.g
    public t0 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        t1 t1VarK = t1.f43260b.k();
        p40.e eVarF = module.f().F();
        kotlin.jvm.internal.s.h(eVarF, "getKClass(...)");
        return w0.h(t1VarK, eVarF, kotlin.collections.u.e(new f2(c(module))));
    }

    public final t0 c(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        b bVarB = b();
        if (bVarB instanceof b.a) {
            return ((b.a) b()).a();
        }
        if (!(bVarB instanceof b.C1315b)) {
            throw new NoWhenBranchMatchedException();
        }
        f fVarC = ((b.C1315b) b()).c();
        t50.b bVarA = fVarC.a();
        int iB = fVarC.b();
        p40.e eVarB = p40.y.b(module, bVarA);
        if (eVarB == null) {
            return m60.l.d(m60.k.UNRESOLVED_KCLASS_CONSTANT_VALUE, bVarA.toString(), String.valueOf(iB));
        }
        e1 e1VarO = eVarB.o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        t0 t0VarD = p60.d.D(e1VarO);
        for (int i11 = 0; i11 < iB; i11++) {
            t0VarD = module.f().m(p2.INVARIANT, t0VarD);
            kotlin.jvm.internal.s.h(t0VarD, "getArrayType(...)");
        }
        return t0VarD;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(f value) {
        this(new b.C1315b(value));
        kotlin.jvm.internal.s.i(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(t50.b classId, int i11) {
        this(new f(classId, i11));
        kotlin.jvm.internal.s.i(classId, "classId");
    }
}
