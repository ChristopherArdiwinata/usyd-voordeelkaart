package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.l;
import rt.d;
import wt.l0;
import wt.y;

/* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class h0 extends rt.d<wt.k0> {

    /* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
    class a extends rt.m<jt.a, wt.k0> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.k0 k0Var) throws GeneralSecurityException {
            return new xt.s(k0Var.Q().t());
        }
    }

    h0() {
        super(wt.k0.class, new a(jt.a.class));
    }

    public static void m(boolean z11) throws GeneralSecurityException {
        jt.x.l(new h0(), z11);
        k0.c();
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // rt.d
    public d.a<l0, wt.k0> f() {
        return new b(l0.class);
    }

    @Override // rt.d
    public y.c g() {
        return y.c.SYMMETRIC;
    }

    public int k() {
        return 0;
    }

    @Override // rt.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public wt.k0 h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.k0.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(wt.k0 k0Var) throws GeneralSecurityException {
        xt.r.c(k0Var.R(), k());
        if (k0Var.Q().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
    class b extends d.a<l0, wt.k0> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<l0>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            map.put("XCHACHA20_POLY1305", new d.a.C1035a(l0.O(), l.b.TINK));
            map.put("XCHACHA20_POLY1305_RAW", new d.a.C1035a(l0.O(), l.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.k0 a(l0 l0Var) throws GeneralSecurityException {
            return wt.k0.S().t(h0.this.k()).s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(32))).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public l0 d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return l0.P(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(l0 l0Var) throws GeneralSecurityException {
        }
    }
}
