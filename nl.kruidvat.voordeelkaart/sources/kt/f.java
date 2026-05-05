package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: AesCtrKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends rt.d<wt.f> {

    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    class a extends rt.m<xt.l, wt.f> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public xt.l a(wt.f fVar) throws GeneralSecurityException {
            return new xt.a(fVar.S().t(), fVar.T().Q());
        }
    }

    /* JADX INFO: compiled from: AesCtrKeyManager.java */
    class b extends d.a<wt.g, wt.f> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.f a(wt.g gVar) throws GeneralSecurityException {
            return wt.f.V().t(gVar.S()).s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(gVar.R()))).u(f.this.l()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.g d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.g.U(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.g gVar) throws GeneralSecurityException {
            xt.r.a(gVar.R());
            f.this.o(gVar.S());
        }
    }

    f() {
        super(wt.f.class, new a(xt.l.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(wt.h hVar) throws GeneralSecurityException {
        if (hVar.Q() < 12 || hVar.Q() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // rt.d
    public d.a<wt.g, wt.f> f() {
        return new b(wt.g.class);
    }

    @Override // rt.d
    public y.c g() {
        return y.c.SYMMETRIC;
    }

    public int l() {
        return 0;
    }

    @Override // rt.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public wt.f h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.f.W(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(wt.f fVar) throws GeneralSecurityException {
        xt.r.c(fVar.U(), l());
        xt.r.a(fVar.S().size());
        o(fVar.T());
    }
}
