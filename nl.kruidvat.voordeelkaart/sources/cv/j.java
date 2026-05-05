package cv;

import cv.h;
import java.util.Comparator;

/* JADX INFO: compiled from: LLRBValueNode.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<K, V> implements h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K f22797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f22798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h<K, V> f22799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h<K, V> f22800d;

    j(K k11, V v11, h<K, V> hVar, h<K, V> hVar2) {
        this.f22797a = k11;
        this.f22798b = v11;
        this.f22799c = hVar == null ? g.b() : hVar;
        this.f22800d = hVar2 == null ? g.b() : hVar2;
    }

    private j<K, V> b() {
        h<K, V> hVar = this.f22799c;
        h<K, V> hVarD = hVar.d(null, null, o(hVar), null, null);
        h<K, V> hVar2 = this.f22800d;
        return d(null, null, o(this), hVarD, hVar2.d(null, null, o(hVar2), null, null));
    }

    private j<K, V> k() {
        j<K, V> jVarQ = (!this.f22800d.e() || this.f22799c.e()) ? this : q();
        if (jVarQ.f22799c.e() && ((j) jVarQ.f22799c).f22799c.e()) {
            jVarQ = jVarQ.r();
        }
        return (jVarQ.f22799c.e() && jVarQ.f22800d.e()) ? jVarQ.b() : jVarQ;
    }

    private j<K, V> m() {
        j<K, V> jVarB = b();
        return jVarB.c().a().e() ? jVarB.j(null, null, null, ((j) jVarB.c()).r()).q().b() : jVarB;
    }

    private j<K, V> n() {
        j<K, V> jVarB = b();
        return jVarB.a().a().e() ? jVarB.r().b() : jVarB;
    }

    private static h.a o(h hVar) {
        return hVar.e() ? h.a.BLACK : h.a.RED;
    }

    private h<K, V> p() {
        if (this.f22799c.isEmpty()) {
            return g.b();
        }
        j<K, V> jVarM = (a().e() || a().a().e()) ? this : m();
        return jVarM.j(null, null, ((j) jVarM.f22799c).p(), null).k();
    }

    private j<K, V> q() {
        return (j) this.f22800d.d(null, null, l(), d(null, null, h.a.RED, null, ((j) this.f22800d).f22799c), null);
    }

    private j<K, V> r() {
        return (j) this.f22799c.d(null, null, l(), null, d(null, null, h.a.RED, ((j) this.f22799c).f22800d, null));
    }

    @Override // cv.h
    public h<K, V> a() {
        return this.f22799c;
    }

    @Override // cv.h
    public h<K, V> c() {
        return this.f22800d;
    }

    @Override // cv.h
    public h<K, V> f(K k11, V v11, Comparator<K> comparator) {
        int iCompare = comparator.compare(k11, this.f22797a);
        return (iCompare < 0 ? j(null, null, this.f22799c.f(k11, v11, comparator), null) : iCompare == 0 ? j(k11, v11, null, null) : j(null, null, null, this.f22800d.f(k11, v11, comparator))).k();
    }

    @Override // cv.h
    public h<K, V> g(K k11, Comparator<K> comparator) {
        j<K, V> jVarJ;
        if (comparator.compare(k11, this.f22797a) < 0) {
            j<K, V> jVarM = (this.f22799c.isEmpty() || this.f22799c.e() || ((j) this.f22799c).f22799c.e()) ? this : m();
            jVarJ = jVarM.j(null, null, jVarM.f22799c.g(k11, comparator), null);
        } else {
            j<K, V> jVarR = this.f22799c.e() ? r() : this;
            if (!jVarR.f22800d.isEmpty() && !jVarR.f22800d.e() && !((j) jVarR.f22800d).f22799c.e()) {
                jVarR = jVarR.n();
            }
            if (comparator.compare(k11, jVarR.f22797a) == 0) {
                if (jVarR.f22800d.isEmpty()) {
                    return g.b();
                }
                h<K, V> hVarH = jVarR.f22800d.h();
                jVarR = jVarR.j(hVarH.getKey(), hVarH.getValue(), null, ((j) jVarR.f22800d).p());
            }
            jVarJ = jVarR.j(null, null, null, jVarR.f22800d.g(k11, comparator));
        }
        return jVarJ.k();
    }

    @Override // cv.h
    public K getKey() {
        return this.f22797a;
    }

    @Override // cv.h
    public V getValue() {
        return this.f22798b;
    }

    @Override // cv.h
    public h<K, V> h() {
        return this.f22799c.isEmpty() ? this : this.f22799c.h();
    }

    @Override // cv.h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public j<K, V> d(K k11, V v11, h.a aVar, h<K, V> hVar, h<K, V> hVar2) {
        if (k11 == null) {
            k11 = this.f22797a;
        }
        if (v11 == null) {
            v11 = this.f22798b;
        }
        if (hVar == null) {
            hVar = this.f22799c;
        }
        if (hVar2 == null) {
            hVar2 = this.f22800d;
        }
        return aVar == h.a.RED ? new i(k11, v11, hVar, hVar2) : new f(k11, v11, hVar, hVar2);
    }

    @Override // cv.h
    public boolean isEmpty() {
        return false;
    }

    protected abstract j<K, V> j(K k11, V v11, h<K, V> hVar, h<K, V> hVar2);

    protected abstract h.a l();

    void s(h<K, V> hVar) {
        this.f22799c = hVar;
    }
}
