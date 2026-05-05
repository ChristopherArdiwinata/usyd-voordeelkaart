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

/* JADX INFO: compiled from: AesGcmKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends rt.d<wt.l> {

    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    class a extends rt.m<jt.a, wt.l> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.l lVar) throws GeneralSecurityException {
            return new xt.c(lVar.Q().t());
        }
    }

    /* JADX INFO: compiled from: AesGcmKeyManager.java */
    class b extends d.a<wt.m, wt.l> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.m>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            l.b bVar = l.b.TINK;
            map.put("AES128_GCM", p.l(16, bVar));
            l.b bVar2 = l.b.RAW;
            map.put("AES128_GCM_RAW", p.l(16, bVar2));
            map.put("AES256_GCM", p.l(32, bVar));
            map.put("AES256_GCM_RAW", p.l(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.l a(wt.m mVar) throws GeneralSecurityException {
            return wt.l.S().s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(mVar.P()))).t(p.this.m()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.m d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.m.R(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.m mVar) throws GeneralSecurityException {
            xt.r.a(mVar.P());
        }
    }

    p() {
        super(wt.l.class, new a(jt.a.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d.a.C1035a<wt.m> l(int i11, l.b bVar) {
        return new d.a.C1035a<>(wt.m.Q().s(i11).build(), bVar);
    }

    public static void o(boolean z11) throws GeneralSecurityException {
        jt.x.l(new p(), z11);
        s.c();
    }

    @Override // rt.d
    public b.EnumC0911b a() {
        return b.EnumC0911b.ALGORITHM_REQUIRES_BORINGCRYPTO;
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // rt.d
    public d.a<wt.m, wt.l> f() {
        return new b(wt.m.class);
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
    public wt.l h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.l.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(wt.l lVar) throws GeneralSecurityException {
        xt.r.c(lVar.R(), m());
        xt.r.a(lVar.Q().size());
    }
}
