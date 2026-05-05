package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.o;
import go.a;
import java.util.Map;
import java.util.concurrent.Executor;
import nn.a;
import nn.h;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements l, h.a, o.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f14180i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f14181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f14182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final nn.h f14183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f14184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f14185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f14186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f14187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a f14188h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f14189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n7.d<h<?>> f14190b = go.a.d(150, new C0233a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14191c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0233a implements a.d<h<?>> {
            C0233a() {
            }

            @Override // go.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f14189a, aVar.f14190b);
            }
        }

        a(h.e eVar) {
            this.f14189a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.d dVar, Object obj, m mVar, jn.e eVar, int i11, int i12, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, ln.a aVar, Map<Class<?>, jn.k<?>> map, boolean z11, boolean z12, boolean z13, jn.g gVar2, h.b<R> bVar) {
            h hVar = (h) fo.k.e(this.f14190b.b());
            int i13 = this.f14191c;
            this.f14191c = i13 + 1;
            return hVar.q(dVar, obj, mVar, eVar, i11, i12, cls, cls2, gVar, aVar, map, z11, z12, z13, gVar2, bVar, i13);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final on.a f14193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final on.a f14194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final on.a f14195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final on.a f14196d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l f14197e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final o.a f14198f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final n7.d<k<?>> f14199g = go.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements a.d<k<?>> {
            a() {
            }

            @Override // go.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k<?> a() {
                b bVar = b.this;
                return new k<>(bVar.f14193a, bVar.f14194b, bVar.f14195c, bVar.f14196d, bVar.f14197e, bVar.f14198f, bVar.f14199g);
            }
        }

        b(on.a aVar, on.a aVar2, on.a aVar3, on.a aVar4, l lVar, o.a aVar5) {
            this.f14193a = aVar;
            this.f14194b = aVar2;
            this.f14195c = aVar3;
            this.f14196d = aVar4;
            this.f14197e = lVar;
            this.f14198f = aVar5;
        }

        <R> k<R> a(jn.e eVar, boolean z11, boolean z12, boolean z13, boolean z14) {
            return ((k) fo.k.e(this.f14199g.b())).l(eVar, z11, z12, z13, z14);
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0862a f14201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile nn.a f14202b;

        c(a.InterfaceC0862a interfaceC0862a) {
            this.f14201a = interfaceC0862a;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public nn.a a() {
            if (this.f14202b == null) {
                synchronized (this) {
                    try {
                        if (this.f14202b == null) {
                            this.f14202b = this.f14201a.build();
                        }
                        if (this.f14202b == null) {
                            this.f14202b = new nn.b();
                        }
                    } finally {
                    }
                }
            }
            return this.f14202b;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k<?> f14203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ao.j f14204b;

        d(ao.j jVar, k<?> kVar) {
            this.f14204b = jVar;
            this.f14203a = kVar;
        }

        public void a() {
            synchronized (j.this) {
                this.f14203a.r(this.f14204b);
            }
        }
    }

    public j(nn.h hVar, a.InterfaceC0862a interfaceC0862a, on.a aVar, on.a aVar2, on.a aVar3, on.a aVar4, boolean z11) {
        this(hVar, interfaceC0862a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z11);
    }

    private o<?> e(jn.e eVar) {
        ln.c<?> cVarE = this.f14183c.e(eVar);
        if (cVarE == null) {
            return null;
        }
        return cVarE instanceof o ? (o) cVarE : new o<>(cVarE, true, true, eVar, this);
    }

    private o<?> g(jn.e eVar) {
        o<?> oVarE = this.f14188h.e(eVar);
        if (oVarE != null) {
            oVarE.c();
        }
        return oVarE;
    }

    private o<?> h(jn.e eVar) {
        o<?> oVarE = e(eVar);
        if (oVarE != null) {
            oVarE.c();
            this.f14188h.a(eVar, oVarE);
        }
        return oVarE;
    }

    private o<?> i(m mVar, boolean z11, long j11) {
        if (!z11) {
            return null;
        }
        o<?> oVarG = g(mVar);
        if (oVarG != null) {
            if (f14180i) {
                j("Loaded resource from active resources", j11, mVar);
            }
            return oVarG;
        }
        o<?> oVarH = h(mVar);
        if (oVarH == null) {
            return null;
        }
        if (f14180i) {
            j("Loaded resource from cache", j11, mVar);
        }
        return oVarH;
    }

    private static void j(String str, long j11, jn.e eVar) {
        Log.v("Engine", str + " in " + fo.g.a(j11) + "ms, key: " + eVar);
    }

    private <R> d l(com.bumptech.glide.d dVar, Object obj, jn.e eVar, int i11, int i12, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, ln.a aVar, Map<Class<?>, jn.k<?>> map, boolean z11, boolean z12, jn.g gVar2, boolean z13, boolean z14, boolean z15, boolean z16, ao.j jVar, Executor executor, m mVar, long j11) {
        k<?> kVarA = this.f14181a.a(mVar, z16);
        if (kVarA != null) {
            kVarA.b(jVar, executor);
            if (f14180i) {
                j("Added to existing load", j11, mVar);
            }
            return new d(jVar, kVarA);
        }
        k<R> kVarA2 = this.f14184d.a(mVar, z13, z14, z15, z16);
        h<R> hVarA = this.f14187g.a(dVar, obj, mVar, eVar, i11, i12, cls, cls2, gVar, aVar, map, z11, z12, z16, gVar2, kVarA2);
        this.f14181a.c(mVar, kVarA2);
        kVarA2.b(jVar, executor);
        kVarA2.s(hVarA);
        if (f14180i) {
            j("Started new load", j11, mVar);
        }
        return new d(jVar, kVarA2);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void a(k<?> kVar, jn.e eVar, o<?> oVar) {
        if (oVar != null) {
            try {
                if (oVar.f()) {
                    this.f14188h.a(eVar, oVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f14181a.d(eVar, kVar);
    }

    @Override // com.bumptech.glide.load.engine.o.a
    public void b(jn.e eVar, o<?> oVar) {
        this.f14188h.d(eVar);
        if (oVar.f()) {
            this.f14183c.d(eVar, oVar);
        } else {
            this.f14185e.a(oVar, false);
        }
    }

    @Override // nn.h.a
    public void c(@NonNull ln.c<?> cVar) {
        this.f14185e.a(cVar, true);
    }

    @Override // com.bumptech.glide.load.engine.l
    public synchronized void d(k<?> kVar, jn.e eVar) {
        this.f14181a.d(eVar, kVar);
    }

    public <R> d f(com.bumptech.glide.d dVar, Object obj, jn.e eVar, int i11, int i12, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, ln.a aVar, Map<Class<?>, jn.k<?>> map, boolean z11, boolean z12, jn.g gVar2, boolean z13, boolean z14, boolean z15, boolean z16, ao.j jVar, Executor executor) {
        long jB = f14180i ? fo.g.b() : 0L;
        m mVarA = this.f14182b.a(obj, eVar, i11, i12, map, cls, cls2, gVar2);
        synchronized (this) {
            try {
                o<?> oVarI = i(mVarA, z13, jB);
                if (oVarI == null) {
                    return l(dVar, obj, eVar, i11, i12, cls, cls2, gVar, aVar, map, z11, z12, gVar2, z13, z14, z15, z16, jVar, executor, mVarA, jB);
                }
                jVar.d(oVarI, jn.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(ln.c<?> cVar) {
        if (!(cVar instanceof o)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((o) cVar).g();
    }

    j(nn.h hVar, a.InterfaceC0862a interfaceC0862a, on.a aVar, on.a aVar2, on.a aVar3, on.a aVar4, p pVar, n nVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, u uVar, boolean z11) {
        this.f14183c = hVar;
        c cVar = new c(interfaceC0862a);
        this.f14186f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z11) : aVar5;
        this.f14188h = aVar7;
        aVar7.f(this);
        this.f14182b = nVar == null ? new n() : nVar;
        this.f14181a = pVar == null ? new p() : pVar;
        this.f14184d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f14187g = aVar6 == null ? new a(cVar) : aVar6;
        this.f14185e = uVar == null ? new u() : uVar;
        hVar.c(this);
    }
}
