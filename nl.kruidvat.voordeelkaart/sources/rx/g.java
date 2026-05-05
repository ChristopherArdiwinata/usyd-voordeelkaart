package rx;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f66367b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f66368c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f66369a;

    private g(Looper looper) {
        this.f66369a = new ar.a(looper);
    }

    @NonNull
    public static g a() {
        g gVar;
        synchronized (f66367b) {
            try {
                if (f66368c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f66368c = new g(handlerThread.getLooper());
                }
                gVar = f66368c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar;
    }

    @NonNull
    public static Executor d() {
        return u.zza;
    }

    @NonNull
    public <ResultT> sr.j<ResultT> b(@NonNull final Callable<ResultT> callable) {
        final sr.k kVar = new sr.k();
        c(new Runnable() { // from class: rx.t
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                sr.k kVar2 = kVar;
                try {
                    kVar2.c(callable2.call());
                } catch (MlKitException e11) {
                    kVar2.b(e11);
                } catch (Exception e12) {
                    kVar2.b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e12));
                }
            }
        });
        return kVar.a();
    }

    public void c(@NonNull Runnable runnable) {
        d().execute(runnable);
    }
}
