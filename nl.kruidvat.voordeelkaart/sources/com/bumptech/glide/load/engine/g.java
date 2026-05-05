package com.bumptech.glide.load.engine;

import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import pn.o;

/* JADX INFO: compiled from: DecodeHelper.java */
/* JADX INFO: loaded from: classes3.dex */
final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o.a<?>> f14125a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<jn.e> f14126b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.d f14127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f14128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class<?> f14131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f14132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private jn.g f14133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Class<?>, jn.k<?>> f14134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class<Transcode> f14135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f14136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f14137m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private jn.e f14138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.g f14139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ln.a f14140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14141q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14142r;

    g() {
    }

    void a() {
        this.f14127c = null;
        this.f14128d = null;
        this.f14138n = null;
        this.f14131g = null;
        this.f14135k = null;
        this.f14133i = null;
        this.f14139o = null;
        this.f14134j = null;
        this.f14140p = null;
        this.f14125a.clear();
        this.f14136l = false;
        this.f14126b.clear();
        this.f14137m = false;
    }

    mn.b b() {
        return this.f14127c.b();
    }

    List<jn.e> c() {
        if (!this.f14137m) {
            this.f14137m = true;
            this.f14126b.clear();
            List<o.a<?>> listG = g();
            int size = listG.size();
            for (int i11 = 0; i11 < size; i11++) {
                o.a<?> aVar = listG.get(i11);
                if (!this.f14126b.contains(aVar.f61722a)) {
                    this.f14126b.add(aVar.f61722a);
                }
                for (int i12 = 0; i12 < aVar.f61723b.size(); i12++) {
                    if (!this.f14126b.contains(aVar.f61723b.get(i12))) {
                        this.f14126b.add(aVar.f61723b.get(i12));
                    }
                }
            }
        }
        return this.f14126b;
    }

    nn.a d() {
        return this.f14132h.a();
    }

    ln.a e() {
        return this.f14140p;
    }

    int f() {
        return this.f14130f;
    }

    List<o.a<?>> g() {
        if (!this.f14136l) {
            this.f14136l = true;
            this.f14125a.clear();
            List listI = this.f14127c.i().i(this.f14128d);
            int size = listI.size();
            for (int i11 = 0; i11 < size; i11++) {
                o.a<?> aVarB = ((pn.o) listI.get(i11)).b(this.f14128d, this.f14129e, this.f14130f, this.f14133i);
                if (aVarB != null) {
                    this.f14125a.add(aVarB);
                }
            }
        }
        return this.f14125a;
    }

    <Data> q<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f14127c.i().h(cls, this.f14131g, this.f14135k);
    }

    Class<?> i() {
        return this.f14128d.getClass();
    }

    List<pn.o<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f14127c.i().i(file);
    }

    jn.g k() {
        return this.f14133i;
    }

    com.bumptech.glide.g l() {
        return this.f14139o;
    }

    List<Class<?>> m() {
        return this.f14127c.i().j(this.f14128d.getClass(), this.f14131g, this.f14135k);
    }

    <Z> jn.j<Z> n(ln.c<Z> cVar) {
        return this.f14127c.i().k(cVar);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T t11) {
        return this.f14127c.i().l(t11);
    }

    jn.e p() {
        return this.f14138n;
    }

    <X> jn.d<X> q(X x11) throws Registry.NoSourceEncoderAvailableException {
        return this.f14127c.i().m(x11);
    }

    Class<?> r() {
        return this.f14135k;
    }

    <Z> jn.k<Z> s(Class<Z> cls) {
        jn.k<Z> kVar = (jn.k) this.f14134j.get(cls);
        if (kVar == null) {
            Iterator<Map.Entry<Class<?>, jn.k<?>>> it = this.f14134j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, jn.k<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    kVar = (jn.k) next.getValue();
                    break;
                }
            }
        }
        if (kVar != null) {
            return kVar;
        }
        if (!this.f14134j.isEmpty() || !this.f14141q) {
            return rn.c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f14129e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.d dVar, Object obj, jn.e eVar, int i11, int i12, ln.a aVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, jn.g gVar2, Map<Class<?>, jn.k<?>> map, boolean z11, boolean z12, h.e eVar2) {
        this.f14127c = dVar;
        this.f14128d = obj;
        this.f14138n = eVar;
        this.f14129e = i11;
        this.f14130f = i12;
        this.f14140p = aVar;
        this.f14131g = cls;
        this.f14132h = eVar2;
        this.f14135k = cls2;
        this.f14139o = gVar;
        this.f14133i = gVar2;
        this.f14134j = map;
        this.f14141q = z11;
        this.f14142r = z12;
    }

    boolean w(ln.c<?> cVar) {
        return this.f14127c.i().n(cVar);
    }

    boolean x() {
        return this.f14142r;
    }

    boolean y(jn.e eVar) {
        List<o.a<?>> listG = g();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listG.get(i11).f61722a.equals(eVar)) {
                return true;
            }
        }
        return false;
    }
}
