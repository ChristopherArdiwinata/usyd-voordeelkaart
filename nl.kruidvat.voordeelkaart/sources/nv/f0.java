package nv;

import com.google.firebase.firestore.local.g0;
import com.google.firebase.firestore.local.o2;
import com.google.firebase.firestore.local.s3;
import com.google.firebase.firestore.local.y0;
import nv.d;

/* JADX INFO: compiled from: SQLiteComponentProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 extends v {
    public f0(com.google.firebase.firestore.l lVar) {
        super(lVar);
    }

    @Override // nv.v, nv.d
    protected s3 b(d.a aVar) {
        return ((o2) o()).g().b().i(aVar.f55263b, n());
    }

    @Override // nv.v, nv.d
    protected com.google.firebase.firestore.local.l c(d.a aVar) {
        return new com.google.firebase.firestore.local.l(o(), aVar.f55263b, n());
    }

    @Override // nv.v, nv.d
    protected y0 e(d.a aVar) {
        return new o2(aVar.f55262a, aVar.f55264c.c(), aVar.f55264c.a(), new com.google.firebase.firestore.local.p(p()), g0.b.a(this.f55253a.b()));
    }
}
