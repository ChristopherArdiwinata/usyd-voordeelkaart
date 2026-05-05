package y20;

import g20.d;
import g20.i;
import l20.c;
import l20.g;

/* JADX INFO: compiled from: PDThreadBead.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f88878a;

    public a(d dVar) {
        this.f88878a = dVar;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d d0() {
        return this.f88878a;
    }

    public g b() {
        g20.a aVar = (g20.a) this.f88878a.U1(i.V8);
        if (aVar != null) {
            return new g(aVar);
        }
        return null;
    }

    protected final void c(a aVar) {
        this.f88878a.A2("N", aVar);
    }

    protected final void d(a aVar) {
        this.f88878a.A2("V", aVar);
    }

    public a() {
        d dVar = new d();
        this.f88878a = dVar;
        dVar.D2("Type", "Bead");
        c(this);
        d(this);
    }
}
