package nv;

import com.google.firebase.firestore.local.a1;
import com.google.firebase.firestore.local.g0;
import com.google.firebase.firestore.local.s0;
import com.google.firebase.firestore.local.s3;
import com.google.firebase.firestore.local.y0;
import com.google.firebase.firestore.remote.z;
import nv.d;

/* JADX INFO: compiled from: MemoryComponentProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class v extends d {

    /* JADX INFO: compiled from: MemoryComponentProvider.java */
    private class b implements z.c {
        private b() {
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public void a(x xVar) {
            v.this.r().a(xVar);
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public cv.e<pv.k> b(int i11) {
            return v.this.r().b(i11);
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public void c(int i11, io.grpc.x xVar) {
            v.this.r().c(i11, xVar);
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public void d(qv.h hVar) {
            v.this.r().d(hVar);
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public void e(uv.l lVar) {
            v.this.r().e(lVar);
        }

        @Override // com.google.firebase.firestore.remote.z.c
        public void f(int i11, io.grpc.x xVar) {
            v.this.r().f(i11, xVar);
        }
    }

    public v(com.google.firebase.firestore.l lVar) {
        super(lVar);
    }

    private boolean t(com.google.firebase.firestore.l lVar) {
        if (lVar.a() == null || !(lVar.a() instanceof com.google.firebase.firestore.s)) {
            return false;
        }
        return ((com.google.firebase.firestore.s) lVar.a()).a() instanceof com.google.firebase.firestore.u;
    }

    @Override // nv.d
    protected h a(d.a aVar) {
        return new h(r());
    }

    @Override // nv.d
    protected s3 b(d.a aVar) {
        return null;
    }

    @Override // nv.d
    protected com.google.firebase.firestore.local.l c(d.a aVar) {
        return null;
    }

    @Override // nv.d
    protected com.google.firebase.firestore.local.a0 d(d.a aVar) {
        return new com.google.firebase.firestore.local.a0(o(), new a1(), aVar.f55265d);
    }

    @Override // nv.d
    protected y0 e(d.a aVar) {
        if (!t(this.f55253a)) {
            return s0.n();
        }
        return s0.o(g0.b.a(this.f55253a.b()), new com.google.firebase.firestore.local.p(p()));
    }

    @Override // nv.d
    protected com.google.firebase.firestore.remote.z f(d.a aVar) {
        return new com.google.firebase.firestore.remote.z(aVar.f55264c.a(), new b(), n(), j(), aVar.f55263b, i());
    }

    @Override // nv.d
    protected g0 g(d.a aVar) {
        return new g0(n(), q(), aVar.f55265d, aVar.f55266e);
    }
}
