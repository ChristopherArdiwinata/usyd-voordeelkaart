package dq;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import kq.o;
import kq.u;
import kq.v;
import kq.w;
import kq.x;
import sr.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile b f24433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f24434d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f24435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f24436b = new AtomicLong(-1);

    private b(Context context, String str) {
        this.f24435a = v.b(context, x.c().b("ads_identifier:api").a());
    }

    public static b a(Context context) {
        if (f24433c == null) {
            synchronized (f24434d) {
                try {
                    if (f24433c == null) {
                        f24433c = new b(context, "ads_identifier:api");
                    }
                } finally {
                }
            }
        }
        return f24433c;
    }

    public final synchronized void b(int i11, int i12, long j11, long j12, int i13) {
        AtomicLong atomicLong = this.f24436b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j13 = atomicLong.get();
        StringBuilder sb2 = new StringBuilder(String.valueOf(j13).length() + 14);
        sb2.append("shouldSendLog ");
        sb2.append(j13);
        Log.i("AdvertisingIdClient", sb2.toString());
        if (atomicLong.get() == -1 || jElapsedRealtime - atomicLong.get() > 1800000) {
            w wVar = this.f24435a;
            if (wVar != null) {
                wVar.h(new u(0, Arrays.asList(new o(35401, i12, 0, j11, j12, null, null, 0, i13)))).f(new f() { // from class: dq.a
                    @Override // sr.f
                    public final /* synthetic */ void d(Exception exc) {
                        this.f24431a.c(jElapsedRealtime, exc);
                    }
                });
            }
        }
    }

    final /* synthetic */ void c(long j11, Exception exc) {
        ConnectionResult connectionResultF;
        Log.i("AdvertisingIdClient", "getting error as ".concat(String.valueOf(exc.getMessage())));
        if ((exc instanceof ApiException) && (connectionResultF = ((ApiException) exc).a().f()) != null && connectionResultF.g() == 24) {
            this.f24436b.set(j11);
        }
    }
}
