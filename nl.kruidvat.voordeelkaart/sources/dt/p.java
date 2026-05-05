package dt;

import ct.i;
import dt.q;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: MapMaker.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f24485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f24486b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f24487c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    q.m f24488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    q.m f24489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ct.e<Object> f24490f;

    int a() {
        int i11 = this.f24487c;
        if (i11 == -1) {
            return 4;
        }
        return i11;
    }

    int b() {
        int i11 = this.f24486b;
        if (i11 == -1) {
            return 16;
        }
        return i11;
    }

    ct.e<Object> c() {
        return (ct.e) ct.i.a(this.f24490f, d().b());
    }

    q.m d() {
        return (q.m) ct.i.a(this.f24488d, q.m.STRONG);
    }

    q.m e() {
        return (q.m) ct.i.a(this.f24489e, q.m.STRONG);
    }

    public <K, V> ConcurrentMap<K, V> f() {
        return !this.f24485a ? new ConcurrentHashMap(b(), 0.75f, a()) : q.b(this);
    }

    p g(q.m mVar) {
        q.m mVar2 = this.f24488d;
        ct.o.w(mVar2 == null, "Key strength was already set to %s", mVar2);
        this.f24488d = (q.m) ct.o.n(mVar);
        if (mVar != q.m.STRONG) {
            this.f24485a = true;
        }
        return this;
    }

    public p h() {
        return g(q.m.WEAK);
    }

    public String toString() {
        i.b bVarC = ct.i.c(this);
        int i11 = this.f24486b;
        if (i11 != -1) {
            bVarC.b("initialCapacity", i11);
        }
        int i12 = this.f24487c;
        if (i12 != -1) {
            bVarC.b("concurrencyLevel", i12);
        }
        q.m mVar = this.f24488d;
        if (mVar != null) {
            bVarC.d("keyStrength", ct.b.b(mVar.toString()));
        }
        q.m mVar2 = this.f24489e;
        if (mVar2 != null) {
            bVarC.d("valueStrength", ct.b.b(mVar2.toString()));
        }
        if (this.f24490f != null) {
            bVarC.k("keyEquivalence");
        }
        return bVarC.toString();
    }
}
