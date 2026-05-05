package k60;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends g2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f43169e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2 f43170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f43171d;

    /* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g2 a(g2 first, g2 second) {
            kotlin.jvm.internal.s.i(first, "first");
            kotlin.jvm.internal.s.i(second, "second");
            return first.f() ? second : second.f() ? first : new e0(first, second, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e0(g2 g2Var, g2 g2Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(g2Var, g2Var2);
    }

    public static final g2 i(g2 g2Var, g2 g2Var2) {
        return f43169e.a(g2Var, g2Var2);
    }

    @Override // k60.g2
    public boolean a() {
        return this.f43170c.a() || this.f43171d.a();
    }

    @Override // k60.g2
    public boolean b() {
        return this.f43170c.b() || this.f43171d.b();
    }

    @Override // k60.g2
    public q40.h d(q40.h annotations) {
        kotlin.jvm.internal.s.i(annotations, "annotations");
        return this.f43171d.d(this.f43170c.d(annotations));
    }

    @Override // k60.g2
    public d2 e(t0 key) {
        kotlin.jvm.internal.s.i(key, "key");
        d2 d2VarE = this.f43170c.e(key);
        return d2VarE == null ? this.f43171d.e(key) : d2VarE;
    }

    @Override // k60.g2
    public boolean f() {
        return false;
    }

    @Override // k60.g2
    public t0 g(t0 topLevelType, p2 position) {
        kotlin.jvm.internal.s.i(topLevelType, "topLevelType");
        kotlin.jvm.internal.s.i(position, "position");
        return this.f43171d.g(this.f43170c.g(topLevelType, position), position);
    }

    private e0(g2 g2Var, g2 g2Var2) {
        this.f43170c = g2Var;
        this.f43171d = g2Var2;
    }
}
