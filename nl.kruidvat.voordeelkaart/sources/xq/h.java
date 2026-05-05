package xq;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f87802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f87803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i f87804f;

    h(i iVar, int i11, int i12) {
        Objects.requireNonNull(iVar);
        this.f87804f = iVar;
        this.f87802d = i11;
        this.f87803e = i12;
    }

    @Override // xq.d
    final Object[] a() {
        return this.f87804f.a();
    }

    @Override // xq.d
    final int b() {
        return this.f87804f.b() + this.f87802d;
    }

    @Override // xq.d
    final int c() {
        return this.f87804f.b() + this.f87802d + this.f87803e;
    }

    @Override // xq.i
    /* JADX INFO: renamed from: g */
    public final i subList(int i11, int i12) {
        t.d(i11, i12, this.f87803e);
        int i13 = this.f87802d;
        return this.f87804f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t.b(i11, this.f87803e, "index");
        return this.f87804f.get(i11 + this.f87802d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f87803e;
    }

    @Override // xq.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
