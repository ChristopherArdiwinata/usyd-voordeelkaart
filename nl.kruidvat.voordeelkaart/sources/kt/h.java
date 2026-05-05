package kt;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import jt.l;
import rt.d;
import wt.y;

/* JADX INFO: compiled from: AesEaxKeyManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends rt.d<wt.i> {

    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    class a extends rt.m<jt.a, wt.i> {
        a(Class cls) {
            super(cls);
        }

        @Override // rt.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public jt.a a(wt.i iVar) throws GeneralSecurityException {
            return new xt.b(iVar.R().t(), iVar.S().Q());
        }
    }

    /* JADX INFO: compiled from: AesEaxKeyManager.java */
    class b extends d.a<wt.j, wt.i> {
        b(Class cls) {
            super(cls);
        }

        @Override // rt.d.a
        public Map<String, d.a.C1035a<wt.j>> c() throws GeneralSecurityException {
            HashMap map = new HashMap();
            l.b bVar = l.b.TINK;
            map.put("AES128_EAX", h.l(16, 16, bVar));
            l.b bVar2 = l.b.RAW;
            map.put("AES128_EAX_RAW", h.l(16, 16, bVar2));
            map.put("AES256_EAX", h.l(32, 16, bVar));
            map.put("AES256_EAX_RAW", h.l(32, 16, bVar2));
            return Collections.unmodifiableMap(map);
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public wt.i a(wt.j jVar) throws GeneralSecurityException {
            return wt.i.U().s(com.google.crypto.tink.shaded.protobuf.h.f(xt.p.c(jVar.Q()))).t(jVar.R()).u(h.this.m()).build();
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public wt.j d(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
            return wt.j.T(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
        }

        @Override // rt.d.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(wt.j jVar) throws GeneralSecurityException {
            xt.r.a(jVar.Q());
            if (jVar.R().Q() != 12 && jVar.R().Q() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    h() {
        super(wt.i.class, new a(jt.a.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d.a.C1035a<wt.j> l(int i11, int i12, l.b bVar) {
        return new d.a.C1035a<>(wt.j.S().s(i11).t(wt.k.R().s(i12).build()).build(), bVar);
    }

    public static void o(boolean z11) throws GeneralSecurityException {
        jt.x.l(new h(), z11);
        n.c();
    }

    @Override // rt.d
    public String d() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // rt.d
    public d.a<wt.j, wt.i> f() {
        return new b(wt.j.class);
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
    public wt.i h(com.google.crypto.tink.shaded.protobuf.h hVar) throws InvalidProtocolBufferException {
        return wt.i.V(hVar, com.google.crypto.tink.shaded.protobuf.o.b());
    }

    @Override // rt.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(wt.i iVar) throws GeneralSecurityException {
        xt.r.c(iVar.T(), m());
        xt.r.a(iVar.R().size());
        if (iVar.S().Q() != 12 && iVar.S().Q() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
