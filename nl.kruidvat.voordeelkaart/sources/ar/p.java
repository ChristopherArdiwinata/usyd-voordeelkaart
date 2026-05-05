package ar;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f9051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f9052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f9053f;

    p(Object[] objArr, int i11, int i12) {
        this.f9051d = objArr;
        this.f9052e = i11;
        this.f9053f = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        x0.a(i11, this.f9053f, "index");
        Object obj = this.f9051d[i11 + i11 + this.f9052e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9053f;
    }
}
