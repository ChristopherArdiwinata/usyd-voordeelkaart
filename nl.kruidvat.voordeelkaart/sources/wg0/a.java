package wg0;

import bh0.g;
import cg0.d;
import cg0.h;
import com.adyen.threeds2.R;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import oi0.f;
import org.bouncycastle.asn1.t;
import org.bouncycastle.crypto.CryptoServiceConstraintsException;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Provider implements rg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f84194b = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f84195c = "BouncyCastle Security Provider v1.81";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final rg0.b f84196d = new wg0.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f84197e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f84198f = sg0.a.a(a.class, "java.security.cert.PKIXRevocationChecker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f84199g = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f84200h = {"SipHash", "SipHash128", "Poly1305"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d[] f84201i = {p("AES", 256), p("ARC4", 20), p("ARIA", 256), p("Blowfish", 128), p("Camellia", 256), p("CAST5", 128), p("CAST6", 256), p("ChaCha", 128), p("DES", 56), p("DESede", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), p("GOST28147", 128), p("Grainv1", 128), p("Grain128", 128), p("HC128", 128), p("HC256", 256), p("IDEA", 128), p("Noekeon", 128), p("RC2", 128), p("RC5", 128), p("RC6", 256), p("Rijndael", 256), p("Salsa20", 128), p("SEED", 128), p("Serpent", 256), p("Shacal2", 128), p("Skipjack", 80), p("SM4", 128), p("TEA", 128), p("Twofish", 256), p("Threefish", 128), p("VMPC", 128), p("VMPCKSA3", 128), p("XTEA", 128), p("XSalsa20", 128), p("OpenSSLPBKDF", 128), p("DSTU7624", 256), p("GOST3412_2015", 256), p("Zuc", 128)};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f84202j = {"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures", "NoSig"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f84203k = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus", "Dilithium", "Falcon", "NTRU", "CONTEXT", "SLHDSA", "MLDSA", "MLKEM"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f84204l = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f84205m = {"BC", "BCFKS", "PKCS12"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f84206n = {"DRBG"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Provider.Service> f84207a;

    /* JADX INFO: renamed from: wg0.a$a, reason: collision with other inner class name */
    class C1251a implements PrivilegedAction {
        C1251a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.q();
            return null;
        }
    }

    class b implements PrivilegedAction<Provider.Service> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f84209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f84210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f84211c;

        b(String str, String str2, String str3) {
            this.f84209a = str;
            this.f84210b = str2;
            this.f84211c = str3;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Provider.Service run() {
            Provider.Service service = a.super.getService(this.f84209a, this.f84210b);
            if (service == null || service.getClassName() == null) {
                return null;
            }
            a.this.f84207a.put(this.f84211c, service);
            a.super.remove(service.getType() + "." + service.getAlgorithm());
            a.super.putService(service);
            return service;
        }
    }

    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f84213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f84214b;

        c(String str, int i11) {
            this.f84213a = str;
            this.f84214b = i11;
        }

        @Override // cg0.d
        public String a() {
            return this.f84213a;
        }
    }

    public a() {
        super("BC", 1.81d, f84195c);
        this.f84207a = new ConcurrentHashMap();
        AccessController.doPrivileged(new C1251a());
    }

    private void l(String str, d[] dVarArr) {
        for (int i11 = 0; i11 != dVarArr.length; i11++) {
            d dVar = dVarArr[i11];
            try {
                h.a(dVar);
                o(str, dVar.a());
            } catch (CryptoServiceConstraintsException unused) {
                Logger logger = f84194b;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("service for " + dVar.a() + " ignored due to constraints");
                }
            }
        }
    }

    private void m(String str, String[] strArr) {
        for (int i11 = 0; i11 != strArr.length; i11++) {
            o(str, strArr[i11]);
        }
    }

    private void n() {
        k(lf0.a.f48168a0, new mi0.c());
        k(lf0.a.f48175b0, new mi0.c());
        k(lf0.a.f48182c0, new mi0.c());
        k(lf0.a.f48189d0, new mi0.c());
        k(lf0.a.f48196e0, new mi0.c());
        k(lf0.a.f48203f0, new mi0.c());
        k(lf0.a.f48210g0, new mi0.c());
        k(lf0.a.f48217h0, new mi0.c());
        k(lf0.a.f48224i0, new mi0.c());
        k(lf0.a.f48231j0, new mi0.c());
        k(lf0.a.f48238k0, new mi0.c());
        k(lf0.a.f48245l0, new mi0.c());
        k(lf0.a.f48252m0, new mi0.c());
        k(lf0.a.f48259n0, new mi0.c());
        k(lf0.a.f48265o0, new mi0.c());
        k(lf0.a.f48271p0, new mi0.c());
        k(lf0.a.f48277q0, new mi0.c());
        k(lf0.a.f48283r0, new mi0.c());
        k(lf0.a.f48289s0, new mi0.c());
        k(lf0.a.f48295t0, new mi0.c());
        k(lf0.a.f48301u0, new mi0.c());
        k(lf0.a.f48307v0, new mi0.c());
        k(lf0.a.f48313w0, new mi0.c());
        k(lf0.a.f48319x0, new mi0.c());
        k(lf0.a.f48325y0, new mi0.c());
        k(lf0.a.f48331z0, new mi0.c());
        k(lf0.a.A0, new mi0.c());
        k(lf0.a.B0, new mi0.c());
        k(lf0.a.C0, new mi0.c());
        k(lf0.a.D0, new mi0.c());
        k(lf0.a.E0, new mi0.c());
        k(lf0.a.F0, new mi0.c());
        k(lf0.a.G0, new mi0.c());
        k(lf0.a.H0, new mi0.c());
        k(lf0.a.I0, new mi0.c());
        k(lf0.a.J0, new mi0.c());
        k(lf0.a.K0, new mi0.c());
        k(lf0.a.N0, new mi0.c());
        k(lf0.a.P0, new mi0.c());
        k(lf0.a.R0, new mi0.c());
        k(new t("1.3.9999.6.4.10"), new mi0.c());
        k(lf0.a.S0, new mi0.c());
        k(lf0.a.U0, new mi0.c());
        k(lf0.a.W0, new mi0.c());
        k(g.f10469r, new li0.c());
        k(g.f10473v, new hi0.c());
        k(g.f10474w, new f());
        k(kg0.a.f44650a, new f());
        k(g.F, new oi0.g());
        k(kg0.a.f44651b, new oi0.g());
        k(rf0.a.R0, new fi0.c());
        k(lf0.a.f48272p1, new ji0.c());
        k(lf0.a.H1, new ci0.c());
        k(lf0.a.K1, new ci0.c());
        k(qf0.a.X0, new qg0.c());
        k(qf0.a.Y0, new qg0.c());
        k(qf0.a.Z0, new qg0.c());
        k(lf0.a.S1, new bi0.c());
        k(lf0.a.T1, new bi0.c());
        k(lf0.a.U1, new bi0.c());
        k(lf0.a.V1, new bi0.c());
        k(lf0.a.W1, new bi0.c());
        k(lf0.a.X1, new bi0.c());
        k(lf0.a.D2, new ai0.c());
        k(lf0.a.F2, new ai0.c());
        k(lf0.a.H2, new ai0.c());
        k(lf0.a.J2, new ai0.c());
        k(lf0.a.L2, new ai0.c());
        k(lf0.a.f48172a4, new zh0.c());
        k(lf0.a.f48179b4, new zh0.c());
        k(lf0.a.f48186c4, new zh0.c());
        k(lf0.a.f48200e4, new di0.c());
        k(lf0.a.f48207f4, new di0.c());
        k(lf0.a.f48214g4, new di0.c());
        k(lf0.a.H3, new ei0.c());
        k(lf0.a.I3, new ei0.c());
        k(lf0.a.J3, new ei0.c());
        k(lf0.a.f48322x3, new ii0.c());
        k(lf0.a.f48328y3, new ii0.c());
        k(lf0.a.f48334z3, new ii0.c());
        k(lf0.a.A3, new ii0.c());
        k(lf0.a.f48228i4, new gi0.c());
        k(lf0.a.f48235j4, new gi0.c());
        k(lf0.a.f48242k4, new gi0.c());
        k(lf0.a.f48249l4, new gi0.c());
        k(lf0.a.f48311v4, new ki0.c());
        k(lf0.a.f48317w4, new ki0.c());
        k(lf0.a.f48323x4, new ki0.c());
        k(lf0.a.f48329y4, new ki0.c());
        k(lf0.a.f48335z4, new ki0.c());
        k(lf0.a.A4, new ki0.c());
        k(lf0.a.B4, new ki0.c());
        k(lf0.a.C4, new ki0.c());
        k(lf0.a.D4, new ki0.c());
        k(lf0.a.E4, new ki0.c());
        k(lf0.a.F4, new ki0.c());
        k(lf0.a.G4, new ki0.c());
        k(lf0.a.L4, new ki0.c());
        k(lf0.a.M4, new ki0.c());
        k(lf0.a.N4, new ki0.c());
        k(lf0.a.O4, new ki0.c());
        k(lf0.a.P4, new ki0.c());
        k(lf0.a.Q4, new ki0.c());
        k(lf0.a.R4, new ki0.c());
        k(lf0.a.S4, new ki0.c());
        k(lf0.a.T4, new ki0.c());
        k(lf0.a.U4, new ki0.c());
        k(lf0.a.V4, new ki0.c());
        k(lf0.a.W4, new ki0.c());
        k(lf0.a.X4, new ki0.c());
        k(lf0.a.Y4, new ki0.c());
        k(lf0.a.Z4, new ki0.c());
        k(lf0.a.f48173a5, new ki0.c());
        k(lf0.a.f48180b5, new ki0.c());
        k(lf0.a.f48187c5, new ki0.c());
        k(lf0.a.f48194d5, new ki0.c());
        k(lf0.a.f48201e5, new ki0.c());
        k(lf0.a.f48208f5, new ki0.c());
        k(lf0.a.f48215g5, new ki0.c());
        k(lf0.a.f48222h5, new ki0.c());
        k(lf0.a.f48229i5, new ki0.c());
        k(lf0.a.f48236j5, new ki0.c());
        k(lf0.a.f48243k5, new ki0.c());
        k(lf0.a.f48250l5, new ki0.c());
        k(lf0.a.f48257m5, new ki0.c());
    }

    private void o(String str, String str2) {
        Class clsA = sg0.a.a(a.class, str + str2 + "$Mappings");
        if (clsA != null) {
            try {
                ((tg0.a) clsA.newInstance()).a(this);
            } catch (Exception e11) {
                throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e11);
            }
        }
    }

    private static d p(String str, int i11) {
        return new c(str, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        String str;
        String str2;
        m("org.bouncycastle.jcajce.provider.digest.", f84204l);
        m("org.bouncycastle.jcajce.provider.symmetric.", f84199g);
        m("org.bouncycastle.jcajce.provider.symmetric.", f84200h);
        l("org.bouncycastle.jcajce.provider.symmetric.", f84201i);
        m("org.bouncycastle.jcajce.provider.asymmetric.", f84202j);
        m("org.bouncycastle.jcajce.provider.asymmetric.", f84203k);
        m("org.bouncycastle.jcajce.provider.keystore.", f84205m);
        m("org.bouncycastle.jcajce.provider.drbg.", f84206n);
        n();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = f84198f;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    @Override // java.security.Provider
    public final Provider.Service getService(String str, String str2) {
        Provider.Service service;
        String str3 = str + "." + j.g(str2);
        Provider.Service service2 = this.f84207a.get(str3);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.f84207a.containsKey(str3) ? AccessController.doPrivileged(new b(str, str2, str3)) : this.f84207a.get(str3));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return service;
    }

    public void k(t tVar, tg0.b bVar) {
        Map map = f84197e;
        synchronized (map) {
            map.put(tVar, bVar);
        }
    }
}
