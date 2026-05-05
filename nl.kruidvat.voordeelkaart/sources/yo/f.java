package yo;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: AnnotatedConstructor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Constructor<?> f90952d;

    public f(j0 j0Var, Constructor<?> constructor, r rVar, r[] rVarArr) {
        super(j0Var, rVar, rVarArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.f90952d = constructor;
    }

    @Override // yo.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Constructor<?> b() {
        return this.f90952d;
    }

    @Override // yo.k
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public f p(r rVar) {
        return new f(this.f91015a, this.f90952d, rVar, this.f91038c);
    }

    @Override // yo.b
    public String d() {
        return this.f90952d.getName();
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f90952d.getDeclaringClass();
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, f.class)) {
            return false;
        }
        Constructor<?> constructor = ((f) obj).f90952d;
        return constructor == null ? this.f90952d == null : constructor.equals(this.f90952d);
    }

    @Override // yo.b
    public ro.k f() {
        return this.f91015a.a(e());
    }

    @Override // yo.b
    public int hashCode() {
        return this.f90952d.getName().hashCode();
    }

    @Override // yo.k
    public Class<?> k() {
        return this.f90952d.getDeclaringClass();
    }

    @Override // yo.k
    public Member m() {
        return this.f90952d;
    }

    @Override // yo.k
    public Object n(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + k().getName());
    }

    @Override // yo.k
    public void o(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + k().getName());
    }

    @Override // yo.p
    public final Object q() throws Exception {
        return this.f90952d.newInstance(null);
    }

    @Override // yo.p
    public final Object r(Object[] objArr) throws Exception {
        return this.f90952d.newInstance(objArr);
    }

    @Override // yo.p
    public final Object s(Object obj) throws Exception {
        return this.f90952d.newInstance(obj);
    }

    @Override // yo.b
    public String toString() {
        int parameterCount = this.f90952d.getParameterCount();
        return String.format("[constructor for %s (%d arg%s), annotations: %s", ip.h.Y(this.f90952d.getDeclaringClass()), Integer.valueOf(parameterCount), parameterCount == 1 ? "" : "s", this.f91016b);
    }

    @Override // yo.p
    public int v() {
        return this.f90952d.getParameterCount();
    }

    @Override // yo.p
    public ro.k x(int i11) {
        Type[] genericParameterTypes = this.f90952d.getGenericParameterTypes();
        if (i11 >= genericParameterTypes.length) {
            return null;
        }
        return this.f91015a.a(genericParameterTypes[i11]);
    }

    @Override // yo.p
    public Class<?> y(int i11) {
        Class<?>[] parameterTypes = this.f90952d.getParameterTypes();
        if (i11 >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i11];
    }
}
