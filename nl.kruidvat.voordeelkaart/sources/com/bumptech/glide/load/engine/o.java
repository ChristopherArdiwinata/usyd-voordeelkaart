package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: classes3.dex */
class o<Z> implements ln.c<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ln.c<Z> f14244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f14245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final jn.e f14246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14248g;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void b(jn.e eVar, o<?> oVar);
    }

    o(ln.c<Z> cVar, boolean z11, boolean z12, jn.e eVar, a aVar) {
        this.f14244c = (ln.c) fo.k.e(cVar);
        this.f14242a = z11;
        this.f14243b = z12;
        this.f14246e = eVar;
        this.f14245d = (a) fo.k.e(aVar);
    }

    @Override // ln.c
    public int a() {
        return this.f14244c.a();
    }

    @Override // ln.c
    public synchronized void b() {
        if (this.f14247f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f14248g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f14248g = true;
        if (this.f14243b) {
            this.f14244c.b();
        }
    }

    synchronized void c() {
        if (this.f14248g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f14247f++;
    }

    @Override // ln.c
    @NonNull
    public Class<Z> d() {
        return this.f14244c.d();
    }

    ln.c<Z> e() {
        return this.f14244c;
    }

    boolean f() {
        return this.f14242a;
    }

    void g() {
        boolean z11;
        synchronized (this) {
            int i11 = this.f14247f;
            if (i11 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z11 = true;
            int i12 = i11 - 1;
            this.f14247f = i12;
            if (i12 != 0) {
                z11 = false;
            }
        }
        if (z11) {
            this.f14245d.b(this.f14246e, this);
        }
    }

    @Override // ln.c
    @NonNull
    public Z get() {
        return this.f14244c.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f14242a + ", listener=" + this.f14245d + ", key=" + this.f14246e + ", acquired=" + this.f14247f + ", isRecycled=" + this.f14248g + ", resource=" + this.f14244c + '}';
    }
}
