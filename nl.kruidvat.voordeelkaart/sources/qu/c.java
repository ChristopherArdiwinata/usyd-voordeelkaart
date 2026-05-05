package qu;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import pu.g;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f63779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f63780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f63781c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f63783e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f63782d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f63784f = false;

    public c(@NonNull e eVar, int i11, TimeUnit timeUnit) {
        this.f63779a = eVar;
        this.f63780b = i11;
        this.f63781c = timeUnit;
    }

    @Override // qu.a
    public void a(@NonNull String str, Bundle bundle) {
        synchronized (this.f63782d) {
            try {
                g.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f63783e = new CountDownLatch(1);
                this.f63784f = false;
                this.f63779a.a(str, bundle);
                g.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f63783e.await(this.f63780b, this.f63781c)) {
                        this.f63784f = true;
                        g.f().i("App exception callback received from Analytics listener.");
                    } else {
                        g.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    g.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f63783e = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // qu.b
    public void onEvent(@NonNull String str, @NonNull Bundle bundle) {
        CountDownLatch countDownLatch = this.f63783e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
