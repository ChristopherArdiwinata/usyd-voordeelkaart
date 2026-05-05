package fx;

import ex.b;
import f2.c0;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
/* JADX INFO: loaded from: classes4.dex */
public class e<T extends ex.b> extends fx.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f30765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c0<Integer, Set<? extends ex.a<T>>> f30766c = new c0<>(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReadWriteLock f30767d = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f30768e = Executors.newCachedThreadPool();

    /* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30769a;

        public a(int i11) {
            this.f30769a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            e.this.j(this.f30769a);
        }
    }

    public e(b<T> bVar) {
        this.f30765b = bVar;
    }

    private void i() {
        this.f30766c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends ex.a<T>> j(int i11) {
        this.f30767d.readLock().lock();
        Set<? extends ex.a<T>> setD = this.f30766c.d(Integer.valueOf(i11));
        this.f30767d.readLock().unlock();
        if (setD == null) {
            this.f30767d.writeLock().lock();
            setD = this.f30766c.d(Integer.valueOf(i11));
            if (setD == null) {
                setD = this.f30765b.f(i11);
                this.f30766c.e(Integer.valueOf(i11), setD);
            }
            this.f30767d.writeLock().unlock();
        }
        return setD;
    }

    @Override // fx.b
    public Collection<T> b() {
        return this.f30765b.b();
    }

    @Override // fx.b
    public boolean c(Collection<T> collection) {
        boolean zC = this.f30765b.c(collection);
        if (zC) {
            i();
        }
        return zC;
    }

    @Override // fx.b
    public void d() {
        this.f30765b.d();
        i();
    }

    @Override // fx.b
    public Set<? extends ex.a<T>> f(float f11) {
        int i11 = (int) f11;
        Set<? extends ex.a<T>> setJ = j(i11);
        int i12 = i11 + 1;
        if (this.f30766c.d(Integer.valueOf(i12)) == null) {
            this.f30768e.execute(new a(i12));
        }
        int i13 = i11 - 1;
        if (this.f30766c.d(Integer.valueOf(i13)) == null) {
            this.f30768e.execute(new a(i13));
        }
        return setJ;
    }

    @Override // fx.b
    public int g() {
        return this.f30765b.g();
    }
}
