package cr;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class vc extends mc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Object[] f22548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f22549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f22550e;

    vc(Object[] objArr, int i11, int i12) {
        this.f22548c = objArr;
        this.f22549d = i11;
        this.f22550e = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        f4.a(i11, this.f22550e, "index");
        Object obj = this.f22548c[i11 + i11 + this.f22549d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22550e;
    }
}
