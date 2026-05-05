package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class rc extends mc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final mc f22373e = new rc(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f22374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f22375d;

    rc(Object[] objArr, int i11) {
        this.f22374c = objArr;
        this.f22375d = i11;
    }

    @Override // cr.mc, cr.la
    final int a(Object[] objArr, int i11) {
        System.arraycopy(this.f22374c, 0, objArr, 0, this.f22375d);
        return this.f22375d;
    }

    @Override // cr.la
    final int b() {
        return this.f22375d;
    }

    @Override // cr.la
    final int c() {
        return 0;
    }

    @Override // cr.la
    final Object[] d() {
        return this.f22374c;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        f4.a(i11, this.f22375d, "index");
        Object obj = this.f22374c[i11];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22375d;
    }
}
