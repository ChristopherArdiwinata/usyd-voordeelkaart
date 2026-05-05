package br;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class b2 extends i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f10666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f10667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f10668f = 1;

    b2(Object[] objArr, int i11, int i12) {
        this.f10666d = objArr;
        this.f10667e = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t.a(i11, this.f10668f, "index");
        Object obj = this.f10666d[i11 + i11 + this.f10667e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10668f;
    }
}
