package n20;

/* JADX INFO: compiled from: PDCryptFilterDictionary.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected g20.d f50869a;

    public c(g20.d dVar) {
        this.f50869a = dVar;
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f50869a;
    }

    public g20.i b() {
        return (g20.i) this.f50869a.U1(g20.i.P2);
    }

    public int c() {
        return this.f50869a.c2(g20.i.L6, 40);
    }

    public boolean d() {
        g20.b bVarU1 = d0().U1(g20.i.T4);
        if (bVarU1 instanceof g20.c) {
            return ((g20.c) bVarU1).A0();
        }
        return true;
    }
}
