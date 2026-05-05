package kt;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import jt.v;
import ut.b;

/* JADX INFO: compiled from: AeadWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements jt.w<jt.a, jt.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f45518a = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f45519b = new d();

    /* JADX INFO: compiled from: AeadWrapper.java */
    private static class b implements jt.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final jt.v<jt.a> f45520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b.a f45521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f45522c;

        @Override // jt.a
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = xt.f.a(this.f45520a.e().b(), this.f45520a.e().g().a(bArr, bArr2));
                this.f45521b.a(this.f45520a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e11) {
                this.f45521b.b();
                throw e11;
            }
        }

        @Override // jt.a
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (v.c<jt.a> cVar : this.f45520a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = cVar.g().b(bArrCopyOfRange, bArr2);
                        this.f45522c.a(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e11) {
                        d.f45518a.info("ciphertext prefix matches a key, but cannot decrypt: " + e11);
                    }
                }
            }
            for (v.c<jt.a> cVar2 : this.f45520a.h()) {
                try {
                    byte[] bArrB2 = cVar2.g().b(bArr, bArr2);
                    this.f45522c.a(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f45522c.b();
            throw new GeneralSecurityException("decryption failed");
        }

        private b(jt.v<jt.a> vVar) {
            this.f45520a = vVar;
            if (!vVar.i()) {
                b.a aVar = rt.f.f66258a;
                this.f45521b = aVar;
                this.f45522c = aVar;
            } else {
                ut.b bVarA = rt.g.b().a();
                ut.c cVarA = rt.f.a(vVar);
                this.f45521b = bVarA.a(cVarA, "aead", "encrypt");
                this.f45522c = bVarA.a(cVarA, "aead", "decrypt");
            }
        }
    }

    d() {
    }

    public static void e() throws GeneralSecurityException {
        jt.x.n(f45519b);
    }

    @Override // jt.w
    public Class<jt.a> a() {
        return jt.a.class;
    }

    @Override // jt.w
    public Class<jt.a> c() {
        return jt.a.class;
    }

    @Override // jt.w
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public jt.a b(jt.v<jt.a> vVar) throws GeneralSecurityException {
        return new b(vVar);
    }
}
