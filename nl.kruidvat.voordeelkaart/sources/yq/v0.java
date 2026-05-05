package yq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v0 extends u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final u0 f91143e = new v0(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f91144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f91145d;

    v0(Object[] objArr, int i11) {
        this.f91144c = objArr;
        this.f91145d = i11;
    }

    @Override // yq.r0
    final Object[] a() {
        return this.f91144c;
    }

    @Override // yq.r0
    final int b() {
        return 0;
    }

    @Override // yq.r0
    final int c() {
        return this.f91145d;
    }

    @Override // yq.r0
    final boolean f() {
        return false;
    }

    @Override // yq.u0, yq.r0
    final int g(Object[] objArr, int i11) {
        System.arraycopy(this.f91144c, 0, objArr, 0, this.f91145d);
        return this.f91145d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        o0.a(i11, this.f91145d, "index");
        Object obj = this.f91144c[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f91145d;
    }
}
