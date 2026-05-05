package ao;

/* JADX INFO: compiled from: RequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f {

    /* JADX INFO: compiled from: RequestCoordinator.java */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        a(boolean z11) {
            this.isComplete = z11;
        }

        boolean b() {
            return this.isComplete;
        }
    }

    boolean b();

    boolean d(e eVar);

    boolean e(e eVar);

    void f(e eVar);

    f getRoot();

    boolean h(e eVar);

    void k(e eVar);
}
