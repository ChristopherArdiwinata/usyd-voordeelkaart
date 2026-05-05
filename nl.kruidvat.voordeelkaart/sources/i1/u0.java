package i1;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {
    public static u0 a(Executor executor, Handler handler) {
        return new f(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
