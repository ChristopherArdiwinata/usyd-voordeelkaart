package yo;

/* JADX INFO: compiled from: AnnotatedWithParams.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final r[] f91038c;

    protected p(j0 j0Var, r rVar, r[] rVarArr) {
        super(j0Var, rVar);
        this.f91038c = rVarArr;
    }

    public abstract Object q() throws Exception;

    public abstract Object r(Object[] objArr) throws Exception;

    public abstract Object s(Object obj) throws Exception;

    public final o t(int i11) {
        return new o(this, x(i11), this.f91015a, u(i11), i11);
    }

    public final r u(int i11) {
        r[] rVarArr = this.f91038c;
        if (rVarArr == null || i11 < 0 || i11 >= rVarArr.length) {
            return null;
        }
        return rVarArr[i11];
    }

    public abstract int v();

    public abstract ro.k x(int i11);

    public abstract Class<?> y(int i11);

    protected o z(int i11, r rVar) {
        this.f91038c[i11] = rVar;
        return t(i11);
    }
}
