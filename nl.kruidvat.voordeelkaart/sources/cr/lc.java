package cr;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class lc extends mc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient int f22205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f22206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ mc f22207e;

    lc(mc mcVar, int i11, int i12) {
        this.f22207e = mcVar;
        this.f22205c = i11;
        this.f22206d = i12;
    }

    @Override // cr.la
    final int b() {
        return this.f22207e.c() + this.f22205c + this.f22206d;
    }

    @Override // cr.la
    final int c() {
        return this.f22207e.c() + this.f22205c;
    }

    @Override // cr.la
    final Object[] d() {
        return this.f22207e.d();
    }

    @Override // cr.mc
    /* JADX INFO: renamed from: f */
    public final mc subList(int i11, int i12) {
        f4.c(i11, i12, this.f22206d);
        mc mcVar = this.f22207e;
        int i13 = this.f22205c;
        return mcVar.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        f4.a(i11, this.f22206d, "index");
        return this.f22207e.get(i11 + this.f22205c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22206d;
    }

    @Override // cr.mc, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
