package yo;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: AnnotatedMethod.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends p implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final transient Method f91020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Class<?>[] f91021e;

    public l(j0 j0Var, Method method, r rVar, r[] rVarArr) {
        super(j0Var, rVar, rVarArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.f91020d = method;
    }

    public final Object A(Object obj, Object... objArr) throws Exception {
        return this.f91020d.invoke(obj, objArr);
    }

    @Override // yo.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Method b() {
        return this.f91020d;
    }

    @Override // yo.k
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Method m() {
        return this.f91020d;
    }

    public Class<?>[] D() {
        if (this.f91021e == null) {
            this.f91021e = this.f91020d.getParameterTypes();
        }
        return this.f91021e;
    }

    public Class<?> E() {
        return this.f91020d.getReturnType();
    }

    @Override // yo.k
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public l p(r rVar) {
        return new l(this.f91015a, this.f91020d, rVar, this.f91038c);
    }

    @Override // yo.b
    public String d() {
        return this.f91020d.getName();
    }

    @Override // yo.b
    public Class<?> e() {
        return this.f91020d.getReturnType();
    }

    @Override // yo.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ip.h.H(obj, l.class)) {
            return false;
        }
        Method method = ((l) obj).f91020d;
        return method == null ? this.f91020d == null : method.equals(this.f91020d);
    }

    @Override // yo.b
    public ro.k f() {
        return this.f91015a.a(this.f91020d.getGenericReturnType());
    }

    @Override // yo.b
    public int hashCode() {
        return this.f91020d.getName().hashCode();
    }

    @Override // yo.k
    public Class<?> k() {
        return this.f91020d.getDeclaringClass();
    }

    @Override // yo.k
    public String l() {
        String strL = super.l();
        int iV = v();
        if (iV == 0) {
            return strL + "()";
        }
        if (iV != 1) {
            return String.format("%s(%d params)", super.l(), Integer.valueOf(v()));
        }
        return strL + "(" + y(0).getName() + ")";
    }

    @Override // yo.k
    public Object n(Object obj) throws IllegalArgumentException {
        try {
            return this.f91020d.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e11) {
            throw new IllegalArgumentException("Failed to getValue() with method " + l() + ": " + ip.h.o(e11), e11);
        }
    }

    @Override // yo.k
    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        try {
            this.f91020d.invoke(obj, obj2);
        } catch (IllegalAccessException | InvocationTargetException e11) {
            throw new IllegalArgumentException("Failed to setValue() with method " + l() + ": " + ip.h.o(e11), e11);
        }
    }

    @Override // yo.p
    public final Object q() throws Exception {
        return this.f91020d.invoke(null, null);
    }

    @Override // yo.p
    public final Object r(Object[] objArr) throws Exception {
        return this.f91020d.invoke(null, objArr);
    }

    @Override // yo.p
    public final Object s(Object obj) throws Exception {
        return this.f91020d.invoke(null, obj);
    }

    @Override // yo.b
    public String toString() {
        return "[method " + l() + "]";
    }

    @Override // yo.p
    public int v() {
        return g.a(this.f91020d);
    }

    @Override // yo.p
    public ro.k x(int i11) {
        Type[] genericParameterTypes = this.f91020d.getGenericParameterTypes();
        if (i11 >= genericParameterTypes.length) {
            return null;
        }
        return this.f91015a.a(genericParameterTypes[i11]);
    }

    @Override // yo.p
    public Class<?> y(int i11) {
        Class<?>[] clsArrD = D();
        if (i11 >= clsArrD.length) {
            return null;
        }
        return clsArrD[i11];
    }
}
