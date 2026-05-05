package ro;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: JavaType.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends po.a implements Serializable, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<?> f66130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f66131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Object f66132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Object f66133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f66134e;

    protected k(Class<?> cls, int i11, Object obj, Object obj2, boolean z11) {
        this.f66130a = cls;
        this.f66131b = (i11 * 31) + cls.hashCode();
        this.f66132c = obj;
        this.f66133d = obj2;
        this.f66134e = z11;
    }

    public boolean A() {
        return Modifier.isAbstract(this.f66130a.getModifiers());
    }

    public boolean B() {
        return false;
    }

    public boolean C() {
        return false;
    }

    public boolean D() {
        if ((this.f66130a.getModifiers() & 1536) == 0) {
            return true;
        }
        return this.f66130a.isPrimitive();
    }

    public abstract boolean E();

    public final boolean F() {
        return ip.h.M(this.f66130a) && this.f66130a != Enum.class;
    }

    public final boolean G() {
        return ip.h.M(this.f66130a);
    }

    public final boolean H() {
        return Modifier.isFinal(this.f66130a.getModifiers());
    }

    public final boolean I() {
        return this.f66130a.isInterface();
    }

    public final boolean J() {
        return this.f66130a == Object.class;
    }

    public boolean K() {
        return false;
    }

    public final boolean L() {
        return this.f66130a.isPrimitive();
    }

    public final boolean M() {
        return ip.h.U(this.f66130a);
    }

    public boolean N() {
        return Throwable.class.isAssignableFrom(this.f66130a);
    }

    public final boolean O(Class<?> cls) {
        Class<?> cls2 = this.f66130a;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    public final boolean P(Class<?> cls) {
        Class<?> cls2 = this.f66130a;
        return cls2 == cls || cls2.isAssignableFrom(cls);
    }

    public abstract k Q(Class<?> cls, hp.o oVar, k kVar, k[] kVarArr);

    public final boolean R() {
        return this.f66134e;
    }

    public abstract k S(k kVar);

    public abstract k T(Object obj);

    public abstract k U(Object obj);

    public k V(k kVar) {
        Object objT = kVar.t();
        k kVarX = objT != this.f66133d ? X(objT) : this;
        Object objU = kVar.u();
        return objU != this.f66132c ? kVarX.Y(objU) : kVarX;
    }

    public abstract k W();

    public abstract k X(Object obj);

    public abstract k Y(Object obj);

    public abstract boolean equals(Object obj);

    public abstract k f(int i11);

    public abstract int g();

    public k h(int i11) {
        k kVarF = f(i11);
        return kVarF == null ? hp.p.P() : kVarF;
    }

    public int hashCode() {
        return this.f66131b;
    }

    public abstract k i(Class<?> cls);

    public abstract hp.o j();

    public k k() {
        return null;
    }

    public abstract StringBuilder l(StringBuilder sb2);

    public String m() {
        StringBuilder sb2 = new StringBuilder(40);
        n(sb2);
        return sb2.toString();
    }

    public abstract StringBuilder n(StringBuilder sb2);

    public abstract List<k> o();

    public k p() {
        return null;
    }

    public final Class<?> q() {
        return this.f66130a;
    }

    @Override // po.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public k c() {
        return null;
    }

    public abstract k s();

    public <T> T t() {
        return (T) this.f66133d;
    }

    public abstract String toString();

    public <T> T u() {
        return (T) this.f66132c;
    }

    public boolean v() {
        return true;
    }

    public boolean x() {
        return g() > 0;
    }

    public boolean y() {
        return (this.f66133d == null && this.f66132c == null) ? false : true;
    }

    public final boolean z(Class<?> cls) {
        return this.f66130a == cls;
    }
}
