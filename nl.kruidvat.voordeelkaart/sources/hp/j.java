package hp;

/* JADX INFO: compiled from: PlaceholderForType.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final int f35579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected ro.k f35580m;

    public j(int i11) {
        super(Object.class, o.i(), p.P(), null, 1, null, null, false);
        this.f35579l = i11;
    }

    private <T> T c0() {
        throw new UnsupportedOperationException("Operation should not be attempted on " + getClass().getName());
    }

    @Override // ro.k
    public boolean E() {
        return false;
    }

    @Override // ro.k
    public ro.k Q(Class<?> cls, o oVar, ro.k kVar, ro.k[] kVarArr) {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k S(ro.k kVar) {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k T(Object obj) {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k U(Object obj) {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k W() {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k X(Object obj) {
        return (ro.k) c0();
    }

    @Override // ro.k
    public ro.k Y(Object obj) {
        return (ro.k) c0();
    }

    @Override // hp.n
    protected String b0() {
        return toString();
    }

    public ro.k d0() {
        return this.f35580m;
    }

    public void e0(ro.k kVar) {
        this.f35580m = kVar;
    }

    @Override // ro.k
    public StringBuilder l(StringBuilder sb2) {
        sb2.append('$');
        sb2.append(this.f35579l + 1);
        return sb2;
    }

    @Override // ro.k
    public StringBuilder n(StringBuilder sb2) {
        return l(sb2);
    }

    @Override // ro.k
    public String toString() {
        return l(new StringBuilder()).toString();
    }
}
