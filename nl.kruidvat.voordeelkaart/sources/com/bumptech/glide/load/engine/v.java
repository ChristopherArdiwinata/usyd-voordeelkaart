package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.f;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import pn.o;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
class v implements f, f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<?> f14281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f14282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f14283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f14284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f14285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile o.a<?> f14286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile d f14287g;

    /* JADX INFO: compiled from: SourceGenerator.java */
    class a implements d.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o.a f14288a;

        a(o.a aVar) {
            this.f14288a = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(@NonNull Exception exc) {
            if (v.this.f(this.f14288a)) {
                v.this.i(this.f14288a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void d(Object obj) {
            if (v.this.f(this.f14288a)) {
                v.this.g(this.f14288a, obj);
            }
        }
    }

    v(g<?> gVar, f.a aVar) {
        this.f14281a = gVar;
        this.f14282b = aVar;
    }

    private boolean c(Object obj) throws Throwable {
        Throwable th2;
        long jB = fo.g.b();
        boolean z11 = false;
        try {
            com.bumptech.glide.load.data.e<T> eVarO = this.f14281a.o(obj);
            Object objA = eVarO.a();
            jn.d<X> dVarQ = this.f14281a.q(objA);
            e eVar = new e(dVarQ, objA, this.f14281a.k());
            d dVar = new d(this.f14286f.f61722a, this.f14281a.p());
            nn.a aVarD = this.f14281a.d();
            aVarD.a(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + fo.g.a(jB));
            }
            if (aVarD.b(dVar) != null) {
                this.f14287g = dVar;
                this.f14284d = new c(Collections.singletonList(this.f14286f.f61722a), this.f14281a, this);
                this.f14286f.f61724c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f14287g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f14282b.a(this.f14286f.f61722a, eVarO.a(), this.f14286f.f61724c, this.f14286f.f61724c.e(), this.f14286f.f61722a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z11 = true;
                if (z11) {
                    throw th2;
                }
                this.f14286f.f61724c.b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    private boolean e() {
        return this.f14283c < this.f14281a.g().size();
    }

    private void j(o.a<?> aVar) {
        this.f14286f.f61724c.f(this.f14281a.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(jn.e eVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, jn.a aVar, jn.e eVar2) {
        this.f14282b.a(eVar, obj, dVar, this.f14286f.f61724c.e(), eVar);
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        if (this.f14285e != null) {
            Object obj = this.f14285e;
            this.f14285e = null;
            try {
                if (!c(obj)) {
                    return true;
                }
            } catch (IOException e11) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e11);
                }
            }
        }
        if (this.f14284d != null && this.f14284d.b()) {
            return true;
        }
        this.f14284d = null;
        this.f14286f = null;
        boolean z11 = false;
        while (!z11 && e()) {
            List<o.a<?>> listG = this.f14281a.g();
            int i11 = this.f14283c;
            this.f14283c = i11 + 1;
            this.f14286f = listG.get(i11);
            if (this.f14286f != null && (this.f14281a.e().c(this.f14286f.f61724c.e()) || this.f14281a.u(this.f14286f.f61724c.a()))) {
                j(this.f14286f);
                z11 = true;
            }
        }
        return z11;
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        o.a<?> aVar = this.f14286f;
        if (aVar != null) {
            aVar.f61724c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(jn.e eVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, jn.a aVar) {
        this.f14282b.d(eVar, exc, dVar, this.f14286f.f61724c.e());
    }

    boolean f(o.a<?> aVar) {
        o.a<?> aVar2 = this.f14286f;
        return aVar2 != null && aVar2 == aVar;
    }

    void g(o.a<?> aVar, Object obj) {
        ln.a aVarE = this.f14281a.e();
        if (obj != null && aVarE.c(aVar.f61724c.e())) {
            this.f14285e = obj;
            this.f14282b.h();
        } else {
            f.a aVar2 = this.f14282b;
            jn.e eVar = aVar.f61722a;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f61724c;
            aVar2.a(eVar, obj, dVar, dVar.e(), this.f14287g);
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void h() {
        throw new UnsupportedOperationException();
    }

    void i(o.a<?> aVar, @NonNull Exception exc) {
        f.a aVar2 = this.f14282b;
        d dVar = this.f14287g;
        com.bumptech.glide.load.data.d<?> dVar2 = aVar.f61724c;
        aVar2.d(dVar, exc, dVar2, dVar2.e());
    }
}
