package yo;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: VirtualAnnotatedMember.java */
/* JADX INFO: loaded from: classes4.dex */
public class k0 extends k implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Class<?> f91017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.k f91018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f91019e;

    public k0(j0 j0Var, Class<?> cls, String str, ro.k kVar) {
        super(j0Var, null);
        this.f91017c = cls;
        this.f91018d = kVar;
        this.f91019e = str;
    }

    @Override // yo.b
    public String d() {
        return this.f91019e;
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f91018d.q();
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, getClass())) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return k0Var.f91017c == this.f91017c && k0Var.f91019e.equals(this.f91019e);
    }

    @Override // yo.b
    public ro.k f() {
        return this.f91018d;
    }

    @Override // yo.b
    public int hashCode() {
        return this.f91019e.hashCode();
    }

    @Override // yo.k
    public Class<?> k() {
        return this.f91017c;
    }

    @Override // yo.k
    public Member m() {
        return null;
    }

    @Override // yo.k
    public Object n(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot get virtual property '" + this.f91019e + "'");
    }

    @Override // yo.k
    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot set virtual property '" + this.f91019e + "'");
    }

    @Override // yo.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Field b() {
        return null;
    }

    @Override // yo.b
    public String toString() {
        return "[virtual " + l() + "]";
    }

    @Override // yo.k
    public b p(r rVar) {
        return this;
    }
}
