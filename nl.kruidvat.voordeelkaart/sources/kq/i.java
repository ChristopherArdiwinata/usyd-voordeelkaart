package kq;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f45373a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f45374b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l1 f45375c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static HandlerThread f45376d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Executor f45377e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f45378f = false;

    @NonNull
    public static i a(@NonNull Context context) {
        synchronized (f45373a) {
            try {
                if (f45375c == null) {
                    f45375c = new l1(context.getApplicationContext(), f45378f ? b().getLooper() : context.getMainLooper(), f45377e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f45375c;
    }

    @NonNull
    public static HandlerThread b() {
        synchronized (f45373a) {
            try {
                HandlerThread handlerThread = f45376d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f45374b);
                f45376d = handlerThread2;
                handlerThread2.start();
                return f45376d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected abstract ConnectionResult c(i1 i1Var, ServiceConnection serviceConnection, String str, Executor executor);

    public final void d(@NonNull String str, @NonNull String str2, int i11, @NonNull ServiceConnection serviceConnection, @NonNull String str3, boolean z11) {
        e(new i1(str, str2, 4225, z11), serviceConnection, str3);
    }

    protected abstract void e(i1 i1Var, ServiceConnection serviceConnection, String str);
}
