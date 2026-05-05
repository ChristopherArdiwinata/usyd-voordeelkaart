package tr;

import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f74054a = TimeUnit.MINUTES.toMillis(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f74055b = SystemClock.elapsedRealtime();

    public static Status a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Status) intent.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
    }

    public static void b(@NonNull Status status, Object obj, @NonNull sr.k kVar) {
        if (status.A()) {
            kVar.c(obj);
        } else {
            kVar.b(kq.b.a(status));
        }
    }
}
