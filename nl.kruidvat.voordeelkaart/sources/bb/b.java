package bb;

import f70.k0;
import f70.t1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    Executor a();

    default k0 b() {
        return t1.b(c());
    }

    a c();

    default void d(Runnable runnable) {
        c().execute(runnable);
    }
}
