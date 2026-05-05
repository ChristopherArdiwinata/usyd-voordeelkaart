package fx;

import ex.b;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: AbstractAlgorithm.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T extends ex.b> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f30752a = new ReentrantReadWriteLock();

    @Override // fx.b
    public void lock() {
        this.f30752a.writeLock().lock();
    }

    @Override // fx.b
    public void unlock() {
        this.f30752a.writeLock().unlock();
    }
}
