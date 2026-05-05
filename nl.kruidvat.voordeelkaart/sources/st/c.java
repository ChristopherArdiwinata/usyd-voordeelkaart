package st;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.l;
import jt.t;
import jt.x;
import rt.d;
import rt.l;
import wt.y;

/* JADX INFO: compiled from: AesCmacKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends rt.d<wt.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.l<st.a, g> f69383d = rt.l.b(new l.b() { // from class: st.b
        @Override // rt.l.b
        public final Object a(jt.g gVar) {
            return new tt.b((a) gVar);
        }
    }, st.a.class, g.class);

    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    class a extends rt.m<t, wt.a> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public t a(wt.a aVar) throws GeneralSecurityException {
            return new xt.o(new xt.m(aVar.R().t()), aVar.S().Q());
        }
    }

    /* JADX INFO: compiled from: AesCmacKeyManager.java */
    class b extends d.a<wt.b, wt.a> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.b>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            wt.b bVarBuild = wt.b.S().s(32).t(wt.c.R().s(16).build()).build();
            l.b bVar = l.b.TINK;
            map.put("AES_CMAC", new d.a.C1035a(bVarBuild, bVar));
            map.put("AES256_CMAC", new d.a.C1035a(wt.b.S().s(32).t(wt.c.R().s(16).build()).build(), bVar));
            map.put("AES256_CMAC_RAW", new d.a.C1035a(wt.b.S().s(32).t(wt.c.R().s(16).build()).build(), l.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.a a(wt.b bVar) throws GeneralSecurityException {
            return wt.a.U().u(0).s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(bVar.Q()))).t(bVar.R()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.b d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.b.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.b bVar) throws GeneralSecurityException {
            c.q(bVar.R());
            c.r(bVar.Q());
        }
    }

    c() {
        super(wt.a.class, new a(t.class));
    }

    public static void o(boolean z11) throws GeneralSecurityException {
        x.l(new c(), z11);
        f.c();
        rt.h.c().d(f69383d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(wt.c cVar) throws GeneralSecurityException {
        if (cVar.Q() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (cVar.Q() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(int i11) throws GeneralSecurityException {
        if (i11 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // rt.d
    public d.a<wt.b, wt.a> f() {
        return new b(wt.b.class);
    }

    @Override // rt.d
    public y.c g() {
        return y.c.SYMMETRIC;
    }

    public int m() {
        return 0;
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public wt.a h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.a.V(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(wt.a aVar) throws GeneralSecurityException {
        xt.r.c(aVar.T(), m());
        r(aVar.R().size());
        q(aVar.S());
    }
}
