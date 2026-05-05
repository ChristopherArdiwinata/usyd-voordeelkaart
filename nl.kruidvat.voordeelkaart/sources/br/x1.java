package br;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class x1 extends i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final i1 f11285f = new x1(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f11286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f11287e;

    x1(Object[] objArr, int i11) {
        this.f11286d = objArr;
        this.f11287e = i11;
    }

    @Override // br.i1, br.d1
    final int a(Object[] objArr, int i11) {
        System.arraycopy(this.f11286d, 0, objArr, i11, this.f11287e);
        return i11 + this.f11287e;
    }

    @Override // br.d1
    final int b() {
        return this.f11287e;
    }

    @Override // br.d1
    final int c() {
        return 0;
    }

    @Override // br.d1
    final Object[] f() {
        return this.f11286d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t.a(i11, this.f11287e, "index");
        Object obj = this.f11286d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11287e;
    }
}
