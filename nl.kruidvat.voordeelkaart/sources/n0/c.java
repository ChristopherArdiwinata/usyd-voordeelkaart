package n0;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f50249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private static final Executor f50250d = new Executor() { // from class: n0.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private static final Executor f50251e = new Executor() { // from class: n0.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private e f50252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final e f50253b;

    private c() {
        d dVar = new d();
        this.f50253b = dVar;
        this.f50252a = dVar;
    }

    @NonNull
    public static Executor f() {
        return f50251e;
    }

    @NonNull
    public static c g() {
        if (f50249c != null) {
            return f50249c;
        }
        synchronized (c.class) {
            try {
                if (f50249c == null) {
                    f50249c = new c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f50249c;
    }

    @Override // n0.e
    public void a(@NonNull Runnable runnable) {
        this.f50252a.a(runnable);
    }

    @Override // n0.e
    public boolean b() {
        return this.f50252a.b();
    }

    @Override // n0.e
    public void c(@NonNull Runnable runnable) {
        this.f50252a.c(runnable);
    }
}
