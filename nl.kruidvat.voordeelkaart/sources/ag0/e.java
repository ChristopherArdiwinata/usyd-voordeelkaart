package ag0;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
class e {

    static class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private wf0.a f2279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.bouncycastle.asn1.t f2280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g f2281c;

        a(wf0.a aVar, org.bouncycastle.asn1.t tVar, g gVar) {
            this.f2279a = aVar;
            this.f2280b = tVar;
            this.f2281c = gVar;
        }

        @Override // ag0.h
        public InputStream a() throws CMSException, IOException {
            return this.f2281c.a();
        }

        @Override // ag0.h
        public org.bouncycastle.asn1.t getContentType() {
            return this.f2280b;
        }
    }

    static b0 a(org.bouncycastle.asn1.a0 a0Var, wf0.a aVar, h hVar) {
        return b(a0Var, aVar, hVar, null);
    }

    static b0 b(org.bouncycastle.asn1.a0 a0Var, wf0.a aVar, h hVar, ag0.a aVar2) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 != a0Var.size(); i11++) {
            c(arrayList, nf0.s.i(a0Var.x(i11)), aVar, hVar, aVar2);
        }
        return new b0(arrayList);
    }

    private static void c(List list, nf0.s sVar, wf0.a aVar, h hVar, ag0.a aVar2) {
        org.bouncycastle.asn1.f fVarH = sVar.h();
        if (fVarH instanceof nf0.j) {
            list.add(new s((nf0.j) fVarH, aVar, hVar, aVar2));
            return;
        }
        if (fVarH instanceof nf0.g) {
            list.add(new m((nf0.g) fVarH, aVar, hVar, aVar2));
        } else if (fVarH instanceof nf0.i) {
            p.h(list, (nf0.i) fVarH, aVar, hVar, aVar2);
        } else if (fVarH instanceof nf0.p) {
            list.add(new x((nf0.p) fVarH, aVar, hVar, aVar2));
        }
    }
}
