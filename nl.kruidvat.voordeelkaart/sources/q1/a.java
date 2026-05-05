package q1;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<T> f62304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f62305c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b<T> f62306d;

    public a(int i11, b<T> bVar) {
        this.f62303a = i11;
        this.f62304b = new ArrayDeque<>(i11);
        this.f62306d = bVar;
    }

    public T a() {
        T tRemoveLast;
        synchronized (this.f62305c) {
            tRemoveLast = this.f62304b.removeLast();
        }
        return tRemoveLast;
    }

    public void b(T t11) {
        T tA;
        synchronized (this.f62305c) {
            try {
                tA = this.f62304b.size() >= this.f62303a ? a() : null;
                this.f62304b.addFirst(t11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b<T> bVar = this.f62306d;
        if (bVar == null || tA == null) {
            return;
        }
        bVar.a(tA);
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.f62305c) {
            zIsEmpty = this.f62304b.isEmpty();
        }
        return zIsEmpty;
    }
}
