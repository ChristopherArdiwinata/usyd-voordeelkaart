package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.l;
import ot.b;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends rt.d<wt.d> {

    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    class a extends rt.m<jt.a, wt.d> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.d dVar) throws GeneralSecurityException {
            return new xt.h((xt.l) new f().e(dVar.R(), xt.l.class), (jt.t) new st.k().e(dVar.S(), jt.t.class), dVar.S().T().S());
        }
    }

    /* JADX INFO: compiled from: AesCtrHmacAeadKeyManager.java */
    class b extends d.a<wt.e, wt.d> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.e>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            wt.u uVar = wt.u.SHA256;
            l.b bVar = l.b.TINK;
            map.put("AES128_CTR_HMAC_SHA256", e.l(16, 16, 32, 16, uVar, bVar));
            l.b bVar2 = l.b.RAW;
            map.put("AES128_CTR_HMAC_SHA256_RAW", e.l(16, 16, 32, 16, uVar, bVar2));
            map.put("AES256_CTR_HMAC_SHA256", e.l(32, 16, 32, 32, uVar, bVar));
            map.put("AES256_CTR_HMAC_SHA256_RAW", e.l(32, 16, 32, 32, uVar, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.d a(wt.e eVar) throws GeneralSecurityException {
            wt.f fVar = (wt.f) new f().f().a(eVar.Q());
            return wt.d.U().s(fVar).t((wt.v) new st.k().f().a(eVar.R())).u(e.this.n()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.e d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.e.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.e eVar) throws GeneralSecurityException {
            new f().f().e(eVar.Q());
            new st.k().f().e(eVar.R());
            xt.r.a(eVar.Q().R());
        }
    }

    e() {
        super(wt.d.class, new a(jt.a.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d.a.C1035a<wt.e> l(int i11, int i12, int i13, int i14, wt.u uVar, l.b bVar) {
        return new d.a.C1035a<>(m(i11, i12, i13, i14, uVar), bVar);
    }

    private static wt.e m(int i11, int i12, int i13, int i14, wt.u uVar) {
        wt.g gVarBuild = wt.g.T().t(wt.h.R().s(i12).build()).s(i11).build();
        return wt.e.S().s(gVarBuild).t(wt.w.T().t(wt.x.T().s(uVar).t(i14).build()).s(i13).build()).build();
    }

    public static void p(boolean z11) throws GeneralSecurityException {
        jt.x.l(new e(), z11);
    }

    @Override // rt.d
    public b.EnumC0911b a() {
        return b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // rt.d
    public d.a<wt.e, wt.d> f() {
        return new b(wt.e.class);
    }

    @Override // rt.d
    public y.c g() {
        return y.c.SYMMETRIC;
    }

    public int n() {
        return 0;
    }

    @Override // rt.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public wt.d h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.d.V(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(wt.d dVar) throws GeneralSecurityException {
        xt.r.c(dVar.T(), n());
        new f().j(dVar.R());
        new st.k().j(dVar.S());
    }
}
