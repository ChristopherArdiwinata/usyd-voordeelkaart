package sr;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o<T> implements p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f69346a = new CountDownLatch(1);

    /* synthetic */ o(byte[] bArr) {
    }

    @Override // sr.g
    public final void a(T t11) {
        this.f69346a.countDown();
    }

    @Override // sr.d
    public final void b() {
        this.f69346a.countDown();
    }

    public final void c() throws InterruptedException {
        this.f69346a.await();
    }

    @Override // sr.f
    public final void d(@NonNull Exception exc) {
        this.f69346a.countDown();
    }

    public final boolean e(long j11, TimeUnit timeUnit) throws InterruptedException {
        return this.f69346a.await(j11, timeUnit);
    }
}
