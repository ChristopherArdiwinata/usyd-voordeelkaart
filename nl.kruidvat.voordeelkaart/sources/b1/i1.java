package b1;

import androidx.camera.core.impl.h;
import b1.i1;
import i1.f2;
import i1.q2;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public interface i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f9439a = new i1() { // from class: b1.h1
        @Override // b1.i1
        public final i1.c a(i1.b bVar) {
            return i1.c.f9444d;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f9440b = new h.b(e());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f9441c = new androidx.camera.core.impl.h(e());

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i1 f9442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9443b;

        public a(i1 i1Var) {
            this.f9442a = i1Var;
            this.f9443b = i1Var.b();
        }

        public i1 a() {
            i1 i1Var = this.f9442a;
            return i1Var instanceof f2 ? ((f2) i1Var).d(this.f9443b) : new q2(this.f9443b, this.f9442a);
        }
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public interface b {
        int a();

        Throwable b();

        long c();
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f9444d = new c(false, 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f9445e = new c(true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f9446f = new c(true, 100);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static c f9447g = new c(false, 0, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9450c;

        private c(boolean z11) {
            this(z11, a());
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f9448a;
        }

        public boolean c() {
            return this.f9450c;
        }

        public boolean d() {
            return this.f9449b;
        }

        private c(boolean z11, long j11) {
            this(z11, j11, false);
        }

        private c(boolean z11, long j11, boolean z12) {
            this.f9449b = z11;
            this.f9448a = j11;
            if (z12) {
                n7.g.b(!z11, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f9450c = z12;
        }
    }

    static long e() {
        return 6000L;
    }

    c a(b bVar);

    default long b() {
        return 0L;
    }
}
