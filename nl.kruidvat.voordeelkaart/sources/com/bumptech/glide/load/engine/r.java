package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import go.a;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes3.dex */
final class r<Z> implements ln.c<Z>, a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n7.d<r<?>> f14255e = go.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final go.c f14256a = go.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ln.c<Z> f14257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14259d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements a.d<r<?>> {
        a() {
        }

        @Override // go.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r<?> a() {
            return new r<>();
        }
    }

    r() {
    }

    private void e(ln.c<Z> cVar) {
        this.f14259d = false;
        this.f14258c = true;
        this.f14257b = cVar;
    }

    @NonNull
    static <Z> r<Z> f(ln.c<Z> cVar) {
        r<Z> rVar = (r) fo.k.e(f14255e.b());
        rVar.e(cVar);
        return rVar;
    }

    private void g() {
        this.f14257b = null;
        f14255e.a(this);
    }

    @Override // ln.c
    public int a() {
        return this.f14257b.a();
    }

    @Override // ln.c
    public synchronized void b() {
        this.f14256a.c();
        this.f14259d = true;
        if (!this.f14258c) {
            this.f14257b.b();
            g();
        }
    }

    @Override // go.a.f
    @NonNull
    public go.c c() {
        return this.f14256a;
    }

    @Override // ln.c
    @NonNull
    public Class<Z> d() {
        return this.f14257b.d();
    }

    @Override // ln.c
    @NonNull
    public Z get() {
        return this.f14257b.get();
    }

    synchronized void h() {
        this.f14256a.c();
        if (!this.f14258c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f14258c = false;
        if (this.f14259d) {
            b();
        }
    }
}
