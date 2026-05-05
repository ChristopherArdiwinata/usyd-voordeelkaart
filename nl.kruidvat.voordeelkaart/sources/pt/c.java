package pt;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import jt.e;
import jt.v;
import jt.w;
import jt.x;
import rt.f;
import rt.g;
import ut.b;

/* JADX INFO: compiled from: DeterministicAeadWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements w<e, e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f61912a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f61913b = new c();

    /* JADX INFO: compiled from: DeterministicAeadWrapper.java */
    private static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<e> f61914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b.a f61915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f61916c;

        public a(v<e> vVar) {
            this.f61914a = vVar;
            if (!vVar.i()) {
                b.a aVar = f.f66258a;
                this.f61915b = aVar;
                this.f61916c = aVar;
            } else {
                ut.b bVarA = g.b().a();
                ut.c cVarA = f.a(vVar);
                this.f61915b = bVarA.a(cVarA, "daead", "encrypt");
                this.f61916c = bVarA.a(cVarA, "daead", "decrypt");
            }
        }

        @Override // jt.e
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = xt.f.a(this.f61914a.e().b(), this.f61914a.e().g().a(bArr, bArr2));
                this.f61915b.a(this.f61914a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e11) {
                this.f61915b.b();
                throw e11;
            }
        }

        @Override // jt.e
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (v.c<e> cVar : this.f61914a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = cVar.g().b(bArrCopyOfRange, bArr2);
                        this.f61916c.a(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e11) {
                        c.f61912a.info("ciphertext prefix matches a key, but cannot decrypt: " + e11);
                    }
                }
            }
            for (v.c<e> cVar2 : this.f61914a.h()) {
                try {
                    byte[] bArrB2 = cVar2.g().b(bArr, bArr2);
                    this.f61916c.a(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f61916c.b();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    c() {
    }

    public static void e() throws GeneralSecurityException {
        x.n(f61913b);
    }

    @Override // jt.w
    public Class<e> a() {
        return e.class;
    }

    @Override // jt.w
    public Class<e> c() {
        return e.class;
    }

    @Override // jt.w
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e b(v<e> vVar) {
        return new a(vVar);
    }
}
