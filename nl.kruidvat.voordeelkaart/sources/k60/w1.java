package k60;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f43282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f43283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f43285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o60.s f43286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f43287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f43288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayDeque<o60.j> f43291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set<o60.j> f43292k;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public interface a {

        /* JADX INFO: renamed from: k60.w1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0616a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f43293a;

            @Override // k60.w1.a
            public void a(z30.a<Boolean> block) {
                kotlin.jvm.internal.s.i(block, "block");
                if (this.f43293a) {
                    return;
                }
                this.f43293a = block.invoke().booleanValue();
            }

            public final boolean b() {
                return this.f43293a;
            }
        }

        void a(z30.a<Boolean> aVar);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CHECK_ONLY_LOWER = new b("CHECK_ONLY_LOWER", 0);
        public static final b CHECK_SUBTYPE_AND_LOWER = new b("CHECK_SUBTYPE_AND_LOWER", 1);
        public static final b SKIP_LOWER = new b("SKIP_LOWER", 2);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{CHECK_ONLY_LOWER, CHECK_SUBTYPE_AND_LOWER, SKIP_LOWER};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static abstract class c {

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f43294a = new b();

            private b() {
                super(null);
            }

            @Override // k60.w1.c
            public o60.j a(w1 state, o60.i type) {
                kotlin.jvm.internal.s.i(state, "state");
                kotlin.jvm.internal.s.i(type, "type");
                return state.j().x0(type);
            }
        }

        /* JADX INFO: renamed from: k60.w1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0617c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0617c f43295a = new C0617c();

            private C0617c() {
                super(null);
            }

            @Override // k60.w1.c
            public /* bridge */ /* synthetic */ o60.j a(w1 w1Var, o60.i iVar) {
                return (o60.j) b(w1Var, iVar);
            }

            public Void b(w1 state, o60.i type) {
                kotlin.jvm.internal.s.i(state, "state");
                kotlin.jvm.internal.s.i(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f43296a = new d();

            private d() {
                super(null);
            }

            @Override // k60.w1.c
            public o60.j a(w1 state, o60.i type) {
                kotlin.jvm.internal.s.i(state, "state");
                kotlin.jvm.internal.s.i(type, "type");
                return state.j().X(type);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract o60.j a(w1 w1Var, o60.i iVar);

        private c() {
        }
    }

    public w1(boolean z11, boolean z12, boolean z13, boolean z14, o60.s typeSystemContext, r kotlinTypePreparator, s kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.s.i(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f43282a = z11;
        this.f43283b = z12;
        this.f43284c = z13;
        this.f43285d = z14;
        this.f43286e = typeSystemContext;
        this.f43287f = kotlinTypePreparator;
        this.f43288g = kotlinTypeRefiner;
    }

    public static /* synthetic */ Boolean d(w1 w1Var, o60.i iVar, o60.i iVar2, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return w1Var.c(iVar, iVar2, z11);
    }

    public Boolean c(o60.i subType, o60.i superType, boolean z11) {
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return null;
    }

    public final void e() {
        ArrayDeque<o60.j> arrayDeque = this.f43291j;
        kotlin.jvm.internal.s.f(arrayDeque);
        arrayDeque.clear();
        Set<o60.j> set = this.f43292k;
        kotlin.jvm.internal.s.f(set);
        set.clear();
        this.f43290i = false;
    }

    public boolean f(o60.i subType, o60.i superType) {
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return true;
    }

    public b g(o60.j subType, o60.d superType) {
        kotlin.jvm.internal.s.i(subType, "subType");
        kotlin.jvm.internal.s.i(superType, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque<o60.j> h() {
        return this.f43291j;
    }

    public final Set<o60.j> i() {
        return this.f43292k;
    }

    public final o60.s j() {
        return this.f43286e;
    }

    public final void k() {
        this.f43290i = true;
        if (this.f43291j == null) {
            this.f43291j = new ArrayDeque<>(4);
        }
        if (this.f43292k == null) {
            this.f43292k = u60.k.f75322c.a();
        }
    }

    public final boolean l(o60.i type) {
        kotlin.jvm.internal.s.i(type, "type");
        return this.f43285d && this.f43286e.W(type);
    }

    public final boolean m() {
        return this.f43284c;
    }

    public final boolean n() {
        return this.f43282a;
    }

    public final boolean o() {
        return this.f43283b;
    }

    public final o60.i p(o60.i type) {
        kotlin.jvm.internal.s.i(type, "type");
        return this.f43287f.a(type);
    }

    public final o60.i q(o60.i type) {
        kotlin.jvm.internal.s.i(type, "type");
        return this.f43288g.a(type);
    }

    public boolean r(z30.l<? super a, l30.j0> block) {
        kotlin.jvm.internal.s.i(block, "block");
        a.C0616a c0616a = new a.C0616a();
        block.invoke(c0616a);
        return c0616a.b();
    }
}
