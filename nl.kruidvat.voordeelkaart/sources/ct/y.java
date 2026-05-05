package ct;

/* JADX INFO: compiled from: Ticker.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f22760a = new a();

    /* JADX INFO: compiled from: Ticker.java */
    class a extends y {
        a() {
        }

        @Override // ct.y
        public long a() {
            return System.nanoTime();
        }
    }

    protected y() {
    }

    public static y b() {
        return f22760a;
    }

    public abstract long a();
}
