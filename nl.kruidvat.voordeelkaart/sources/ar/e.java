package ar;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f9011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f9012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ f f9013f;

    e(f fVar, int i11, int i12) {
        this.f9013f = fVar;
        this.f9011d = i11;
        this.f9012e = i12;
    }

    @Override // ar.c
    final int b() {
        return this.f9013f.c() + this.f9011d + this.f9012e;
    }

    @Override // ar.c
    final int c() {
        return this.f9013f.c() + this.f9011d;
    }

    @Override // ar.c
    final Object[] d() {
        return this.f9013f.d();
    }

    @Override // ar.f
    /* JADX INFO: renamed from: f */
    public final f subList(int i11, int i12) {
        x0.c(i11, i12, this.f9012e);
        int i13 = this.f9011d;
        return this.f9013f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        x0.a(i11, this.f9012e, "index");
        return this.f9013f.get(i11 + this.f9011d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9012e;
    }

    @Override // ar.f, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
