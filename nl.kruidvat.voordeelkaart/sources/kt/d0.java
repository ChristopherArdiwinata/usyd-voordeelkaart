package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: KmsAeadKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 extends rt.d<wt.e0> {

    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    class a extends rt.m<jt.a, wt.e0> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.e0 e0Var) throws GeneralSecurityException {
            String strP = e0Var.Q().P();
            return jt.s.a(strP).b(strP);
        }
    }

    d0() {
        super(wt.e0.class, new a(jt.a.class));
    }

    public static void m(boolean z11) throws GeneralSecurityException {
        jt.x.l(new d0(), z11);
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // rt.d
    public d.a<wt.f0, wt.e0> f() {
        return new b(wt.f0.class);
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
    public wt.e0 h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.e0.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(wt.e0 e0Var) throws GeneralSecurityException {
        xt.r.c(e0Var.R(), k());
    }

    /* JADX INFO: compiled from: KmsAeadKeyManager.java */
    class b extends d.a<wt.f0, wt.e0> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.e0 a(wt.f0 f0Var) throws GeneralSecurityException {
            return wt.e0.S().s(f0Var).t(d0.this.k()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.f0 d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.f0.Q(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.f0 f0Var) throws GeneralSecurityException {
        }
    }
}
