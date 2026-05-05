package p20;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DictionaryEncoding.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g20.d f60110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f60111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, String> f60112e;

    public b(g20.d dVar) {
        this.f60112e = new HashMap();
        this.f60110c = dVar;
        this.f60111d = null;
        h();
    }

    private void h() {
        g20.b bVarU1 = this.f60110c.U1(g20.i.f30939f4);
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            int iD0 = -1;
            for (int i11 = 0; i11 < aVar.size(); i11++) {
                g20.b bVarR1 = aVar.R1(i11);
                if (bVarR1 instanceof g20.k) {
                    iD0 = ((g20.k) bVarR1).D0();
                } else if (bVarR1 instanceof g20.i) {
                    g20.i iVar = (g20.i) bVarR1;
                    g(iD0, iVar.A0());
                    this.f60112e.put(Integer.valueOf(iD0), iVar.A0());
                    iD0++;
                }
            }
        }
    }

    @Override // l20.c
    public g20.b d0() {
        return this.f60110c;
    }

    public c i() {
        return this.f60111d;
    }

    public Map<Integer, String> j() {
        return this.f60112e;
    }

    public b(g20.d dVar, boolean z11, c cVar) {
        this.f60112e = new HashMap();
        this.f60110c = dVar;
        g20.i iVar = g20.i.f30926e2;
        c cVarD = dVar.A0(iVar) ? c.d(dVar.d1(iVar)) : null;
        if (cVarD != null) {
            cVar = cVarD;
        } else if (z11) {
            cVar = h.f60127d;
        } else if (cVar == null) {
            throw new IllegalArgumentException("Symbolic fonts must have a built-in encoding");
        }
        this.f60111d = cVar;
        this.f60113a.putAll(cVar.f60113a);
        this.f60114b.putAll(cVar.f60114b);
        h();
    }
}
