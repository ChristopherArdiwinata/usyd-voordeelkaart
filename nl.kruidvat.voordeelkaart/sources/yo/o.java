package yo;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: AnnotatedParameter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final p f91035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f91036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f91037e;

    public o(p pVar, ro.k kVar, j0 j0Var, r rVar, int i11) {
        super(j0Var, rVar);
        this.f91035c = pVar;
        this.f91036d = kVar;
        this.f91037e = i11;
    }

    @Override // yo.b
    public AnnotatedElement b() {
        return null;
    }

    @Override // yo.b
    public String d() {
        return "";
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f91036d.q();
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, o.class)) {
            return false;
        }
        o oVar = (o) obj;
        return oVar.f91035c.equals(this.f91035c) && oVar.f91037e == this.f91037e;
    }

    @Override // yo.b
    public ro.k f() {
        return this.f91036d;
    }

    @Override // yo.b
    public int hashCode() {
        return this.f91035c.hashCode() + this.f91037e;
    }

    @Override // yo.k
    public Class<?> k() {
        return this.f91035c.k();
    }

    @Override // yo.k
    public Member m() {
        return this.f91035c.m();
    }

    @Override // yo.k
    public Object n(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of " + k().getName());
    }

    @Override // yo.k
    public void o(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor parameter of " + k().getName());
    }

    public int q() {
        return this.f91037e;
    }

    public p r() {
        return this.f91035c;
    }

    @Override // yo.k
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public o p(r rVar) {
        return rVar == this.f91016b ? this : this.f91035c.z(this.f91037e, rVar);
    }

    @Override // yo.b
    public String toString() {
        return "[parameter #" + q() + ", annotations: " + this.f91016b + "]";
    }
}
