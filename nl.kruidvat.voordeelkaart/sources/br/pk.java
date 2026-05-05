package br;

import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class pk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kq.w f11108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f11109b = new AtomicLong(-1);

    pk(Context context, String str) {
        this.f11108a = kq.v.b(context, kq.x.c().b("mlkit:vision").a());
    }

    public static pk a(Context context) {
        return new pk(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j11, Exception exc) {
        this.f11109b.set(j11);
    }

    public final synchronized void c(int i11, int i12, long j11, long j12) {
        AtomicLong atomicLong = this.f11109b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.f11109b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f11108a.h(new kq.u(0, Arrays.asList(new kq.o(i11, i12, 0, j11, j12, null, null, 0, -1)))).f(new sr.f() { // from class: br.ok
            @Override // sr.f
            public final void d(Exception exc) {
                this.f11077a.b(jElapsedRealtime, exc);
            }
        });
    }
}
