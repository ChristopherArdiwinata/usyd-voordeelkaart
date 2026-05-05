package j60;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes5.dex */
public class d implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f41429b;

    public d(Lock lock) {
        s.i(lock, "lock");
        this.f41429b = lock;
    }

    protected final Lock a() {
        return this.f41429b;
    }

    @Override // j60.k
    public void lock() {
        this.f41429b.lock();
    }

    @Override // j60.k
    public void unlock() {
        this.f41429b.unlock();
    }

    public /* synthetic */ d(Lock lock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
