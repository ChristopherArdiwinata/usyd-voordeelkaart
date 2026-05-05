package bb;

import ab.u;
import android.os.Handler;
import android.os.Looper;
import f70.k0;
import f70.t1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f9937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f9938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f9939c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f9940d = new a();

    /* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.f9939c.post(runnable);
        }
    }

    public c(Executor executor) {
        u uVar = new u(executor);
        this.f9937a = uVar;
        this.f9938b = t1.b(uVar);
    }

    @Override // bb.b
    public Executor a() {
        return this.f9940d;
    }

    @Override // bb.b
    public k0 b() {
        return this.f9938b;
    }

    @Override // bb.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public u c() {
        return this.f9937a;
    }
}
