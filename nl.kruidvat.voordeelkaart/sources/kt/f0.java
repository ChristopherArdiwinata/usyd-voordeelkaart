package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 extends rt.d<wt.g0> {

    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    class a extends rt.m<jt.a, wt.g0> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.g0 g0Var) throws GeneralSecurityException {
            String strQ = g0Var.Q().Q();
            return new e0(g0Var.Q().P(), jt.s.a(strQ).b(strQ));
        }
    }

    /* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
    class b extends d.a<wt.h0, wt.g0> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.g0 a(wt.h0 h0Var) throws GeneralSecurityException {
            return wt.g0.S().s(h0Var).t(f0.this.k()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.h0 d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.h0.S(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.h0 h0Var) throws GeneralSecurityException {
            if (h0Var.Q().isEmpty() || !h0Var.R()) {
                throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
            }
        }
    }

    f0() {
        super(wt.g0.class, new a(jt.a.class));
    }

    public static void m(boolean z11) throws GeneralSecurityException {
        jt.x.l(new f0(), z11);
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // rt.d
    public d.a<wt.h0, wt.g0> f() {
        return new b(wt.h0.class);
    }

    @Override // rt.d
    public y.c g() {
        return y.c.REMOTE;
    }

    public int k() {
        return 0;
    }

    @Override // rt.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public wt.g0 h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.g0.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(wt.g0 g0Var) throws GeneralSecurityException {
        xt.r.c(g0Var.R(), k());
    }
}
