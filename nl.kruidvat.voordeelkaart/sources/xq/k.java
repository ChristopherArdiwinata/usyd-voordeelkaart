package xq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final i f87807f = new k(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f87808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f87809e;

    k(Object[] objArr, int i11) {
        this.f87808d = objArr;
        this.f87809e = i11;
    }

    @Override // xq.d
    final Object[] a() {
        return this.f87808d;
    }

    @Override // xq.d
    final int b() {
        return 0;
    }

    @Override // xq.d
    final int c() {
        return this.f87809e;
    }

    @Override // xq.i, xq.d
    final int d(Object[] objArr, int i11) {
        Object[] objArr2 = this.f87808d;
        int i12 = this.f87809e;
        System.arraycopy(objArr2, 0, objArr, 0, i12);
        return i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t.b(i11, this.f87809e, "index");
        Object obj = this.f87808d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f87809e;
    }
}
