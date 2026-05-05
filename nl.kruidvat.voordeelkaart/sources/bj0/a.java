package bj0;

import cj0.h;
import org.jsoup.nodes.e;
import org.jsoup.nodes.f;
import org.jsoup.nodes.m;
import org.jsoup.nodes.t;
import org.jsoup.nodes.z;

/* JADX INFO: compiled from: Cleaner.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bj0.b f10542a;

    /* JADX INFO: compiled from: Cleaner.java */
    private final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m f10544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m f10545c;

        @Override // cj0.h
        public void a(t tVar, int i11) {
            if ((tVar instanceof m) && a.this.f10542a.c(tVar.N())) {
                this.f10545c = this.f10545c.T();
            }
        }

        @Override // cj0.h
        public void c(t tVar, int i11) {
            if (!(tVar instanceof m)) {
                if (tVar instanceof z) {
                    this.f10545c.w0(new z(((z) tVar).y0()));
                    return;
                } else if (!(tVar instanceof e) || !a.this.f10542a.c(tVar.T().N())) {
                    this.f10543a++;
                    return;
                } else {
                    this.f10545c.w0(new e(((e) tVar).y0()));
                    return;
                }
            }
            m mVar = (m) tVar;
            if (!a.this.f10542a.c(mVar.N())) {
                if (tVar != this.f10544b) {
                    this.f10543a++;
                }
            } else {
                c cVarE = a.this.e(mVar);
                m mVar2 = cVarE.f10547a;
                this.f10545c.w0(mVar2);
                this.f10543a += cVarE.f10548b;
                this.f10545c = mVar2;
            }
        }

        private b(m mVar, m mVar2) {
            this.f10543a = 0;
            this.f10544b = mVar;
            this.f10545c = mVar2;
        }
    }

    /* JADX INFO: compiled from: Cleaner.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m f10547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10548b;

        c(m mVar, int i11) {
            this.f10547a = mVar;
            this.f10548b = i11;
        }
    }

    public a(bj0.b bVar) {
        zi0.b.i(bVar);
        this.f10542a = bVar;
    }

    private int d(m mVar, m mVar2) {
        b bVar = new b(mVar, mVar2);
        bVar.b(mVar);
        return bVar.f10543a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c e(m mVar) {
        m mVarR1 = mVar.r1();
        String strV1 = mVar.v1();
        org.jsoup.nodes.b bVarI = mVarR1.i();
        mVarR1.I0();
        int i11 = 0;
        for (org.jsoup.nodes.a aVar : mVar.i()) {
            if (this.f10542a.b(strV1, mVar, aVar)) {
                bVarI.H(aVar);
            } else {
                i11++;
            }
        }
        org.jsoup.nodes.b bVarA = this.f10542a.a(strV1);
        if (mVar.F("a") && bVarA.o("rel").equals("nofollow")) {
            String strA = mVar.a("href");
            String strJ = mVar.j();
            if (!strA.isEmpty() && !strJ.isEmpty() && strA.startsWith(strJ)) {
                bVarA.L("rel");
            }
        }
        bVarI.c(bVarA);
        mVarR1.i().c(bVarI);
        return new c(mVarR1, i11);
    }

    public f c(f fVar) {
        zi0.b.i(fVar);
        f fVarE1 = f.E1(fVar.j());
        d(fVar.C1(), fVarE1.C1());
        fVarE1.H1(fVar.G1().clone());
        return fVarE1;
    }
}
