package pt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.o;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.e;
import jt.l;
import jt.x;
import rt.d;
import rt.m;
import wt.p;
import wt.q;
import wt.y;
import xt.r;

/* JADX INFO: compiled from: AesSivKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d<p> {

    /* JADX INFO: renamed from: pt.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesSivKeyManager.java */
    class C0961a extends m<e, p> {
        C0961a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e a(p pVar) throws GeneralSecurityException {
            return new xt.d(pVar.Q().t());
        }
    }

    /* JADX INFO: compiled from: AesSivKeyManager.java */
    class b extends d.a<q, p> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<q>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            map.put("AES256_SIV", new d.a.C1035a(q.Q().s(64).build(), l.b.TINK));
            map.put("AES256_SIV_RAW", new d.a.C1035a(q.Q().s(64).build(), l.b.RAW));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public p a(q qVar) throws GeneralSecurityException {
            return p.S().s(h.f(xt.p.c(qVar.P()))).t(a.this.k()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public q d(h hVar) throws InvalidProtocolBufferException {
            return q.R(hVar, o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(q qVar) throws GeneralSecurityException {
            if (qVar.P() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + qVar.P() + ". Valid keys must have 64 bytes.");
        }
    }

    a() {
        super(p.class, new C0961a(e.class));
    }

    public static void m(boolean z11) throws GeneralSecurityException {
        x.l(new a(), z11);
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // rt.d
    public d.a<q, p> f() {
        return new b(q.class);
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
    public p h(h hVar) throws InvalidProtocolBufferException {
        return p.T(hVar, o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(p pVar) throws GeneralSecurityException {
        r.c(pVar.R(), k());
        if (pVar.Q().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + pVar.Q().size() + ". Valid keys must have 64 bytes.");
    }
}
