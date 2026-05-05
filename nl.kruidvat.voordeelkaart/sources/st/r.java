package st;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import jt.t;
import jt.v;
import jt.w;
import jt.x;
import ut.b;
import wt.i0;

/* JADX INFO: compiled from: MacWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
class r implements w<t, t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f69444a = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f69445b = {0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f69446c = new r();

    /* JADX INFO: compiled from: MacWrapper.java */
    private static class b implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<t> f69447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b.a f69448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f69449c;

        @Override // jt.t
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f69449c.b();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (v.c<t> cVar : this.f69447a.f(bArrCopyOf)) {
                try {
                    cVar.g().a(bArrCopyOfRange, cVar.f().equals(i0.LEGACY) ? xt.f.a(bArr2, r.f69445b) : bArr2);
                    this.f69449c.a(cVar.d(), r3.length);
                    return;
                } catch (GeneralSecurityException e11) {
                    r.f69444a.info("tag prefix matches a key, but cannot verify: " + e11);
                }
            }
            for (v.c<t> cVar2 : this.f69447a.h()) {
                try {
                    cVar2.g().a(bArr, bArr2);
                    this.f69449c.a(cVar2.d(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f69449c.b();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // jt.t
        public byte[] b(byte[] bArr) throws GeneralSecurityException {
            if (this.f69447a.e().f().equals(i0.LEGACY)) {
                bArr = xt.f.a(bArr, r.f69445b);
            }
            try {
                byte[] bArrA = xt.f.a(this.f69447a.e().b(), this.f69447a.e().g().b(bArr));
                this.f69448b.a(this.f69447a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e11) {
                this.f69448b.b();
                throw e11;
            }
        }

        private b(v<t> vVar) {
            this.f69447a = vVar;
            if (!vVar.i()) {
                b.a aVar = rt.f.f66258a;
                this.f69448b = aVar;
                this.f69449c = aVar;
            } else {
                ut.b bVarA = rt.g.b().a();
                ut.c cVarA = rt.f.a(vVar);
                this.f69448b = bVarA.a(cVarA, "mac", "compute");
                this.f69449c = bVarA.a(cVarA, "mac", "verify");
            }
        }
    }

    r() {
    }

    public static void f() throws GeneralSecurityException {
        x.n(f69446c);
    }

    private void g(v<t> vVar) throws GeneralSecurityException {
        Iterator<List<v.c<t>>> it = vVar.c().iterator();
        while (it.hasNext()) {
            for (v.c<t> cVar : it.next()) {
                if (cVar.c() instanceof p) {
                    p pVar = (p) cVar.c();
                    yt.a aVarA = yt.a.a(cVar.b());
                    if (!aVarA.equals(pVar.a())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + pVar.b() + " has wrong output prefix (" + pVar.a() + ") instead of (" + aVarA + ")");
                    }
                }
            }
        }
    }

    @Override // jt.w
    public Class<t> a() {
        return t.class;
    }

    @Override // jt.w
    public Class<t> c() {
        return t.class;
    }

    @Override // jt.w
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public t b(v<t> vVar) throws GeneralSecurityException {
        g(vVar);
        return new b(vVar);
    }
}
