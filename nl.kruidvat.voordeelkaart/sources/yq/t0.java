package yq;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t0 extends u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient int f91136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f91137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u0 f91138e;

    t0(u0 u0Var, int i11, int i12) {
        this.f91138e = u0Var;
        this.f91136c = i11;
        this.f91137d = i12;
    }

    @Override // yq.r0
    final Object[] a() {
        return this.f91138e.a();
    }

    @Override // yq.r0
    final int b() {
        return this.f91138e.b() + this.f91136c;
    }

    @Override // yq.r0
    final int c() {
        return this.f91138e.b() + this.f91136c + this.f91137d;
    }

    @Override // yq.r0
    final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        o0.a(i11, this.f91137d, "index");
        return this.f91138e.get(i11 + this.f91136c);
    }

    @Override // yq.u0
    /* JADX INFO: renamed from: h */
    public final u0 subList(int i11, int i12) {
        o0.c(i11, i12, this.f91137d);
        int i13 = this.f91136c;
        return this.f91138e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f91137d;
    }

    @Override // yq.u0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
