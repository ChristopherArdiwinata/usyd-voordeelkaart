package fo;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Executors.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor f30545a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f30546b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Executor f30547c = new c();

    /* JADX INFO: compiled from: Executors.java */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            l.x(runnable);
        }
    }

    /* JADX INFO: compiled from: Executors.java */
    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            l.w(runnable);
        }
    }

    /* JADX INFO: compiled from: Executors.java */
    class c implements Executor {
        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor a() {
        return f30547c;
    }

    public static Executor b() {
        return f30545a;
    }
}
