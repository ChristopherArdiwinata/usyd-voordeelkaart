package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import jt.l;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: AesGcmSivKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends rt.d<wt.n> {

    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    class a extends rt.m<jt.a, wt.n> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.n nVar) throws GeneralSecurityException {
            return new mt.a(nVar.Q().t());
        }
    }

    /* JADX INFO: compiled from: AesGcmSivKeyManager.java */
    class b extends d.a<wt.o, wt.n> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.o>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            l.b bVar = l.b.TINK;
            map.put("AES128_GCM_SIV", u.m(16, bVar));
            l.b bVar2 = l.b.RAW;
            map.put("AES128_GCM_SIV_RAW", u.m(16, bVar2));
            map.put("AES256_GCM_SIV", u.m(32, bVar));
            map.put("AES256_GCM_SIV_RAW", u.m(32, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.n a(wt.o oVar) {
            return wt.n.S().s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(oVar.P()))).t(u.this.n()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.o d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.o.R(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.o oVar) throws GeneralSecurityException {
            xt.r.a(oVar.P());
        }
    }

    u() {
        super(wt.n.class, new a(jt.a.class));
    }

    private static boolean l() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d.a.C1035a<wt.o> m(int i11, l.b bVar) {
        return new d.a.C1035a<>(wt.o.Q().s(i11).build(), bVar);
    }

    public static void p(boolean z11) throws GeneralSecurityException {
        if (l()) {
            jt.x.l(new u(), z11);
            x.c();
        }
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // rt.d
    public d.a<wt.o, wt.n> f() {
        return new b(wt.o.class);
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
    public wt.n h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.n.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void j(wt.n nVar) throws GeneralSecurityException {
        xt.r.c(nVar.R(), n());
        xt.r.a(nVar.Q().size());
    }
}
