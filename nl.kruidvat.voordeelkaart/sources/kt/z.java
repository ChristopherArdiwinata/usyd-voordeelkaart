package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.l;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class z extends rt.d<wt.r> {

    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    class a extends rt.m<jt.a, wt.r> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.r rVar) throws GeneralSecurityException {
            return new xt.g(rVar.Q().t());
        }
    }

    z() {
        super(wt.r.class, new a(jt.a.class));
    }

    public static void m(boolean z11) throws GeneralSecurityException {
        jt.x.l(new z(), z11);
        c0.c();
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // rt.d
    public d.a<wt.s, wt.r> f() {
        return new b(wt.s.class);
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
    public wt.r h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.r.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(wt.r rVar) throws GeneralSecurityException {
        xt.r.c(rVar.R(), k());
        if (rVar.Q().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
    class b extends d.a<wt.s, wt.r> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.s>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            map.put("CHACHA20_POLY1305", new d.a.C1035a(wt.s.O(), l.b.TINK));
            map.put("CHACHA20_POLY1305_RAW", new d.a.C1035a(wt.s.O(), l.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.r a(wt.s sVar) throws GeneralSecurityException {
            return wt.r.S().t(z.this.k()).s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(32))).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.s d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.s.P(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.s sVar) throws GeneralSecurityException {
        }
    }
}
