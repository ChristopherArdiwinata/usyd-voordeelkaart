package st;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import jt.l;
import jt.t;
import ot.b;
import rt.d;
import rt.l;
import wt.u;
import wt.v;
import wt.w;
import wt.x;
import wt.y;

/* JADX INFO: compiled from: HmacKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends rt.d<v> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final rt.l<i, g> f69411d = rt.l.b(new l.b() { // from class: st.j
        @Override // rt.l.b
        public final Object a(jt.g gVar) {
            return new tt.c((i) gVar);
        }
    }, i.class, g.class);

    /* JADX INFO: compiled from: HmacKeyManager.java */
    class a extends rt.m<t, v> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public t a(v vVar) throws GeneralSecurityException {
            u uVarR = vVar.T().R();
            SecretKeySpec secretKeySpec = new SecretKeySpec(vVar.S().t(), "HMAC");
            int iS = vVar.T().S();
            int i11 = c.f69413a[uVarR.ordinal()];
            if (i11 == 1) {
                return new xt.o(new xt.n("HMACSHA1", secretKeySpec), iS);
            }
            if (i11 == 2) {
                return new xt.o(new xt.n("HMACSHA224", secretKeySpec), iS);
            }
            if (i11 == 3) {
                return new xt.o(new xt.n("HMACSHA256", secretKeySpec), iS);
            }
            if (i11 == 4) {
                return new xt.o(new xt.n("HMACSHA384", secretKeySpec), iS);
            }
            if (i11 == 5) {
                return new xt.o(new xt.n("HMACSHA512", secretKeySpec), iS);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: compiled from: HmacKeyManager.java */
    class b extends d.a<w, v> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<w>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            u uVar = u.SHA256;
            l.b bVar = l.b.TINK;
            map.put("HMAC_SHA256_128BITTAG", k.m(32, 16, uVar, bVar));
            l.b bVar2 = l.b.RAW;
            map.put("HMAC_SHA256_128BITTAG_RAW", k.m(32, 16, uVar, bVar2));
            map.put("HMAC_SHA256_256BITTAG", k.m(32, 32, uVar, bVar));
            map.put("HMAC_SHA256_256BITTAG_RAW", k.m(32, 32, uVar, bVar2));
            u uVar2 = u.SHA512;
            map.put("HMAC_SHA512_128BITTAG", k.m(64, 16, uVar2, bVar));
            map.put("HMAC_SHA512_128BITTAG_RAW", k.m(64, 16, uVar2, bVar2));
            map.put("HMAC_SHA512_256BITTAG", k.m(64, 32, uVar2, bVar));
            map.put("HMAC_SHA512_256BITTAG_RAW", k.m(64, 32, uVar2, bVar2));
            map.put("HMAC_SHA512_512BITTAG", k.m(64, 64, uVar2, bVar));
            map.put("HMAC_SHA512_512BITTAG_RAW", k.m(64, 64, uVar2, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public v a(w wVar) throws GeneralSecurityException {
            return v.V().u(k.this.n()).t(wVar.S()).s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(wVar.R()))).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public w d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return w.U(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(w wVar) throws GeneralSecurityException {
            if (wVar.R() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            k.r(wVar.S());
        }
    }

    /* JADX INFO: compiled from: HmacKeyManager.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69413a;

        static {
            int[] iArr = new int[u.values().length];
            f69413a = iArr;
            try {
                iArr[u.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69413a[u.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69413a[u.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69413a[u.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69413a[u.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public k() {
        super(v.class, new a(t.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d.a.C1035a<w> m(int i11, int i12, u uVar, l.b bVar) {
        return new d.a.C1035a<>(w.T().t(x.T().s(uVar).t(i12).build()).s(i11).build(), bVar);
    }

    public static void p(boolean z11) throws GeneralSecurityException {
        jt.x.l(new k(), z11);
        n.c();
        rt.h.c().d(f69411d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(x xVar) throws GeneralSecurityException {
        if (xVar.S() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i11 = c.f69413a[xVar.R().ordinal()];
        if (i11 == 1) {
            if (xVar.S() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i11 == 2) {
            if (xVar.S() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i11 == 3) {
            if (xVar.S() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i11 == 4) {
            if (xVar.S() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i11 != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (xVar.S() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // rt.d
    public b.EnumC0911b a() {
        return b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // rt.d
    public d.a<w, v> f() {
        return new b(w.class);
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
    public v h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return v.W(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(v vVar) throws GeneralSecurityException {
        xt.r.c(vVar.U(), n());
        if (vVar.S().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        r(vVar.T());
    }
}
