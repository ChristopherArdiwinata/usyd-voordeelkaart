package m1;

import androidx.camera.core.impl.k;
import androidx.camera.core.impl.v;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface o extends v {
    public static final k.a<Executor> O = k.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor d0(Executor executor) {
        return (Executor) g(O, executor);
    }
}
