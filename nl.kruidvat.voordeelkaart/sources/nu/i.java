package nu;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FirebaseExecutors.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: compiled from: FirebaseExecutors.java */
    private enum a implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor a() {
        return a.INSTANCE;
    }

    public static Executor b(Executor executor) {
        return new j(executor);
    }
}
