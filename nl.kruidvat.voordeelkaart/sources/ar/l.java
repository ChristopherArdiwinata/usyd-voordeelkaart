package ar;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final f f9031f = new l(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f9032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f9033e;

    l(Object[] objArr, int i11) {
        this.f9032d = objArr;
        this.f9033e = i11;
    }

    @Override // ar.f, ar.c
    final int a(Object[] objArr, int i11) {
        System.arraycopy(this.f9032d, 0, objArr, 0, this.f9033e);
        return this.f9033e;
    }

    @Override // ar.c
    final int b() {
        return this.f9033e;
    }

    @Override // ar.c
    final int c() {
        return 0;
    }

    @Override // ar.c
    final Object[] d() {
        return this.f9032d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        x0.a(i11, this.f9033e, "index");
        Object obj = this.f9032d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9033e;
    }
}
