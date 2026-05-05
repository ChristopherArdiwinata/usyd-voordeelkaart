package j1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MainThreadAsyncHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f40929a;

    private l() {
    }

    public static Handler a() {
        if (f40929a != null) {
            return f40929a;
        }
        synchronized (l.class) {
            try {
                if (f40929a == null) {
                    f40929a = j7.h.a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f40929a;
    }
}
