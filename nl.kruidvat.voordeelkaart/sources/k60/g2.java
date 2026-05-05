package k60;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f43189a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f43190b = new a();

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a extends g2 {
        a() {
        }

        @Override // k60.g2
        public /* bridge */ /* synthetic */ d2 e(t0 t0Var) {
            return (d2) i(t0Var);
        }

        @Override // k60.g2
        public boolean f() {
            return true;
        }

        public Void i(t0 key) {
            kotlin.jvm.internal.s.i(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class c extends g2 {
        c() {
        }

        @Override // k60.g2
        public boolean a() {
            return false;
        }

        @Override // k60.g2
        public boolean b() {
            return false;
        }

        @Override // k60.g2
        public q40.h d(q40.h annotations) {
            kotlin.jvm.internal.s.i(annotations, "annotations");
            return g2.this.d(annotations);
        }

        @Override // k60.g2
        public d2 e(t0 key) {
            kotlin.jvm.internal.s.i(key, "key");
            return g2.this.e(key);
        }

        @Override // k60.g2
        public boolean f() {
            return g2.this.f();
        }

        @Override // k60.g2
        public t0 g(t0 topLevelType, p2 position) {
            kotlin.jvm.internal.s.i(topLevelType, "topLevelType");
            kotlin.jvm.internal.s.i(position, "position");
            return g2.this.g(topLevelType, position);
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final i2 c() {
        i2 i2VarH = i2.h(this);
        kotlin.jvm.internal.s.h(i2VarH, "create(...)");
        return i2VarH;
    }

    public q40.h d(q40.h annotations) {
        kotlin.jvm.internal.s.i(annotations, "annotations");
        return annotations;
    }

    public abstract d2 e(t0 t0Var);

    public boolean f() {
        return false;
    }

    public t0 g(t0 topLevelType, p2 position) {
        kotlin.jvm.internal.s.i(topLevelType, "topLevelType");
        kotlin.jvm.internal.s.i(position, "position");
        return topLevelType;
    }

    public final g2 h() {
        return new c();
    }
}
