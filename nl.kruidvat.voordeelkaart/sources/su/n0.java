package su;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: OnDemandCounter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f69521a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f69522b = new AtomicInteger();

    public void a() {
        this.f69522b.getAndIncrement();
    }

    public void b() {
        this.f69521a.getAndIncrement();
    }

    public void c() {
        this.f69522b.set(0);
    }
}
