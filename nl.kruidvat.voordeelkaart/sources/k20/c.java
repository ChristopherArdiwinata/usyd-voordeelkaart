package k20;

import g20.i;

/* JADX INFO: compiled from: PDDocumentCatalog.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f43014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f43015b;

    public c(b bVar) {
        this.f43015b = bVar;
        g20.d dVar = new g20.d();
        this.f43014a = dVar;
        dVar.x2(i.Oa, i.J2);
        bVar.e().c1().x2(i.f31032n9, dVar);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f43014a;
    }

    public e b() {
        return new e((g20.d) this.f43014a.U1(i.f31053p8), this.f43015b);
    }

    public c(b bVar, g20.d dVar) {
        this.f43015b = bVar;
        this.f43014a = dVar;
    }
}
