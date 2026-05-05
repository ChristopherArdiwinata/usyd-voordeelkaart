package hx;

import android.view.View;
import androidx.annotation.NonNull;
import hx.a;
import ir.c;
import kr.h;
import kr.i;

/* JADX INFO: compiled from: MarkerManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends hx.a<h, a> implements c.j, c.p, c.q, c.b, c.l {

    /* JADX INFO: compiled from: MarkerManager.java */
    public class a extends a.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c.j f35728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c.l f35729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c.p f35730e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.q f35731f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c.b f35732g;

        public a() {
            super();
        }

        public h i(i iVar) {
            h hVarA = b.this.f35722a.a(iVar);
            super.a(hVarA);
            return hVarA;
        }

        public void j(c.j jVar) {
            this.f35728c = jVar;
        }

        public void k(c.l lVar) {
            this.f35729d = lVar;
        }

        public void l(c.p pVar) {
            this.f35730e = pVar;
        }
    }

    public b(c cVar) {
        super(cVar);
    }

    @Override // ir.c.q
    public void a(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35731f == null) {
            return;
        }
        aVar.f35731f.a(hVar);
    }

    @Override // ir.c.q
    public void b(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35731f == null) {
            return;
        }
        aVar.f35731f.b(hVar);
    }

    @Override // ir.c.b
    public View c(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35732g == null) {
            return null;
        }
        return aVar.f35732g.c(hVar);
    }

    @Override // ir.c.l
    public void d(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35729d == null) {
            return;
        }
        aVar.f35729d.d(hVar);
    }

    @Override // ir.c.j
    public void e(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35728c == null) {
            return;
        }
        aVar.f35728c.e(hVar);
    }

    @Override // ir.c.b
    public View f(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35732g == null) {
            return null;
        }
        return aVar.f35732g.f(hVar);
    }

    @Override // ir.c.q
    public void g(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35731f == null) {
            return;
        }
        aVar.f35731f.g(hVar);
    }

    @Override // ir.c.p
    public boolean h(@NonNull h hVar) {
        a aVar = (a) this.f35724c.get(hVar);
        if (aVar == null || aVar.f35730e == null) {
            return false;
        }
        return aVar.f35730e.h(hVar);
    }

    @Override // hx.a
    public /* bridge */ /* synthetic */ boolean i(h hVar) {
        return super.i(hVar);
    }

    @Override // hx.a
    void k() {
        c cVar = this.f35722a;
        if (cVar != null) {
            cVar.A(this);
            this.f35722a.C(this);
            this.f35722a.G(this);
            this.f35722a.H(this);
            this.f35722a.l(this);
        }
    }

    public a l() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // hx.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void j(h hVar) {
        hVar.e();
    }
}
