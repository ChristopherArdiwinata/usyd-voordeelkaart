package ra;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c f64853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.C1019b f64854b;

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f64855a;

            public a(Throwable th2) {
                this.f64855a = th2;
            }

            public String toString() {
                return "FAILURE (" + this.f64855a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: ra.a0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C1019b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C1019b() {
            }
        }

        /* JADX INFO: compiled from: Operation.java */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f64853a = new b.c();
        f64854b = new b.C1019b();
    }

    com.google.common.util.concurrent.f<b.c> a();
}
