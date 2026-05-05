package br;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class h1 extends i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f10797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f10798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i1 f10799f;

    h1(i1 i1Var, int i11, int i12) {
        this.f10799f = i1Var;
        this.f10797d = i11;
        this.f10798e = i12;
    }

    @Override // br.d1
    final int b() {
        return this.f10799f.c() + this.f10797d + this.f10798e;
    }

    @Override // br.d1
    final int c() {
        return this.f10799f.c() + this.f10797d;
    }

    @Override // br.d1
    final Object[] f() {
        return this.f10799f.f();
    }

    @Override // br.i1
    /* JADX INFO: renamed from: g */
    public final i1 subList(int i11, int i12) {
        t.d(i11, i12, this.f10798e);
        int i13 = this.f10797d;
        return this.f10799f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t.a(i11, this.f10798e, "index");
        return this.f10799f.get(i11 + this.f10797d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10798e;
    }

    @Override // br.i1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
