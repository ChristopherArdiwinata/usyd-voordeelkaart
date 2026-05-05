package b1;

/* JADX INFO: compiled from: CameraState.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: compiled from: CameraState.java */
    public static abstract class a {
        public static a a(int i11) {
            return b(i11, null);
        }

        public static a b(int i11, Throwable th2) {
            return new c(i11, th2);
        }

        public abstract Throwable c();

        public abstract int d();
    }

    /* JADX INFO: compiled from: CameraState.java */
    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public static t a(b bVar) {
        return b(bVar, null);
    }

    public static t b(b bVar, a aVar) {
        return new b1.b(bVar, aVar);
    }

    public abstract a c();

    public abstract b d();
}
