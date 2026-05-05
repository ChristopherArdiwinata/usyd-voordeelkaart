package fy;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f30795b = new e(null, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f30796a;

    g(g gVar) {
        this.f30796a = gVar;
    }

    final g a(int i11, int i12) {
        return new e(this, i11, i12);
    }

    final g b(int i11, int i12) {
        return new b(this, i11, i12);
    }

    abstract void c(gy.a aVar, byte[] bArr);

    final g d() {
        return this.f30796a;
    }
}
