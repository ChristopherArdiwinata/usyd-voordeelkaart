package ip;

/* JADX INFO: compiled from: TypeKey.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f39909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Class<?> f39910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ro.k f39911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f39912d;

    public d0() {
    }

    public static final int d(Class<?> cls) {
        return cls.getName().hashCode() + 1;
    }

    public static final int e(ro.k kVar) {
        return kVar.hashCode() - 2;
    }

    public static final int f(Class<?> cls) {
        return cls.getName().hashCode();
    }

    public static final int g(ro.k kVar) {
        return kVar.hashCode() - 1;
    }

    public Class<?> a() {
        return this.f39910b;
    }

    public ro.k b() {
        return this.f39911c;
    }

    public boolean c() {
        return this.f39912d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (d0Var.f39912d != this.f39912d) {
            return false;
        }
        Class<?> cls = this.f39910b;
        return cls != null ? d0Var.f39910b == cls : this.f39911c.equals(d0Var.f39911c);
    }

    public final int hashCode() {
        return this.f39909a;
    }

    public final String toString() {
        if (this.f39910b != null) {
            return "{class: " + this.f39910b.getName() + ", typed? " + this.f39912d + "}";
        }
        return "{type: " + this.f39911c + ", typed? " + this.f39912d + "}";
    }

    public d0(Class<?> cls, boolean z11) {
        this.f39910b = cls;
        this.f39911c = null;
        this.f39912d = z11;
        this.f39909a = z11 ? d(cls) : f(cls);
    }

    public d0(ro.k kVar, boolean z11) {
        this.f39911c = kVar;
        this.f39910b = null;
        this.f39912d = z11;
        this.f39909a = z11 ? e(kVar) : g(kVar);
    }
}
