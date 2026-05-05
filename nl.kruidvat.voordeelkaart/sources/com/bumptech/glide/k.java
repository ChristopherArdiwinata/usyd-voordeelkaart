package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xn.b;
import xn.p;
import xn.q;
import xn.s;

/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements ComponentCallbacks2, xn.l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ao.i f14022m = ao.i.v0(Bitmap.class).S();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ao.i f14023n = ao.i.v0(vn.c.class).S();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ao.i f14024o = ao.i.w0(ln.a.f48708c).c0(g.LOW).l0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bumptech.glide.b f14025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f14026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final xn.j f14027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f14028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f14029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f14030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f14031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final xn.b f14032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList<ao.h<Object>> f14033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ao.i f14034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f14036l;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.f14027c.a(kVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class b implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f14038a;

        b(@NonNull q qVar) {
            this.f14038a = qVar;
        }

        @Override // xn.b.a
        public void a(boolean z11) {
            if (z11) {
                synchronized (k.this) {
                    this.f14038a.e();
                }
            }
        }
    }

    public k(@NonNull com.bumptech.glide.b bVar, @NonNull xn.j jVar, @NonNull p pVar, @NonNull Context context) {
        this(bVar, jVar, pVar, new q(), bVar.g(), context);
    }

    private void A(@NonNull bo.h<?> hVar) {
        boolean z11 = z(hVar);
        ao.e eVarB = hVar.b();
        if (z11 || this.f14025a.p(hVar) || eVarB == null) {
            return;
        }
        hVar.m(null);
        eVarB.clear();
    }

    private synchronized void o() {
        try {
            Iterator<bo.h<?>> it = this.f14030f.h().iterator();
            while (it.hasNext()) {
                n(it.next());
            }
            this.f14030f.a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NonNull
    public <ResourceType> j<ResourceType> a(@NonNull Class<ResourceType> cls) {
        return new j<>(this.f14025a, this, cls, this.f14026b);
    }

    @NonNull
    public j<Bitmap> h() {
        return a(Bitmap.class).a(f14022m);
    }

    @NonNull
    public j<Drawable> j() {
        return a(Drawable.class);
    }

    @Override // xn.l
    public synchronized void k() {
        try {
            this.f14030f.k();
            if (this.f14036l) {
                o();
            } else {
                v();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // xn.l
    public synchronized void l() {
        w();
        this.f14030f.l();
    }

    public void n(bo.h<?> hVar) {
        if (hVar == null) {
            return;
        }
        A(hVar);
    }

    @Override // xn.l
    public synchronized void onDestroy() {
        this.f14030f.onDestroy();
        o();
        this.f14028d.b();
        this.f14027c.b(this);
        this.f14027c.b(this.f14032h);
        fo.l.y(this.f14031g);
        this.f14025a.s(this);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        if (i11 == 60 && this.f14035k) {
            u();
        }
    }

    List<ao.h<Object>> p() {
        return this.f14033i;
    }

    synchronized ao.i q() {
        return this.f14034j;
    }

    @NonNull
    <T> l<?, T> r(Class<T> cls) {
        return this.f14025a.i().e(cls);
    }

    @NonNull
    public j<Drawable> s(String str) {
        return j().M0(str);
    }

    public synchronized void t() {
        this.f14028d.c();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f14028d + ", treeNode=" + this.f14029e + "}";
    }

    public synchronized void u() {
        t();
        Iterator<k> it = this.f14029e.a().iterator();
        while (it.hasNext()) {
            it.next().t();
        }
    }

    public synchronized void v() {
        this.f14028d.d();
    }

    public synchronized void w() {
        this.f14028d.f();
    }

    protected synchronized void x(@NonNull ao.i iVar) {
        this.f14034j = iVar.clone().b();
    }

    synchronized void y(@NonNull bo.h<?> hVar, @NonNull ao.e eVar) {
        this.f14030f.j(hVar);
        this.f14028d.g(eVar);
    }

    synchronized boolean z(@NonNull bo.h<?> hVar) {
        ao.e eVarB = hVar.b();
        if (eVarB == null) {
            return true;
        }
        if (!this.f14028d.a(eVarB)) {
            return false;
        }
        this.f14030f.n(hVar);
        hVar.m(null);
        return true;
    }

    k(com.bumptech.glide.b bVar, xn.j jVar, p pVar, q qVar, xn.c cVar, Context context) {
        this.f14030f = new s();
        a aVar = new a();
        this.f14031g = aVar;
        this.f14025a = bVar;
        this.f14027c = jVar;
        this.f14029e = pVar;
        this.f14028d = qVar;
        this.f14026b = context;
        xn.b bVarA = cVar.a(context.getApplicationContext(), new b(qVar));
        this.f14032h = bVarA;
        bVar.o(this);
        if (fo.l.s()) {
            fo.l.x(aVar);
        } else {
            jVar.a(this);
        }
        jVar.a(bVarA);
        this.f14033i = new CopyOnWriteArrayList<>(bVar.i().c());
        x(bVar.i().d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
