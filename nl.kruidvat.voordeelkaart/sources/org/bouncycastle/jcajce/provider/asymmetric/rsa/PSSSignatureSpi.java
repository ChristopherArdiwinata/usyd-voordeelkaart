package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import cg0.j;
import hg0.g;
import hg0.i;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import org.bouncycastle.crypto.CryptoException;
import vg0.e;

/* JADX INFO: loaded from: classes6.dex */
public class PSSSignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f58680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlgorithmParameters f58681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PSSParameterSpec f58682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PSSParameterSpec f58683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cg0.a f58684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f58685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j f58686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f58688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f58690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SecureRandom f58691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ig0.a f58692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f58693n;

    public static class SHA256withRSA extends PSSSignatureSpi {
        public SHA256withRSA() {
            super(new fg0.c(), new PSSParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), 32, 1));
        }
    }

    private static class a implements j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private j f58695b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ByteArrayOutputStream f58694a = new ByteArrayOutputStream();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f58696c = true;

        public a(j jVar) {
            this.f58695b = jVar;
        }

        @Override // cg0.j
        public int a(byte[] bArr, int i11) {
            byte[] byteArray = this.f58694a.toByteArray();
            if (this.f58696c) {
                System.arraycopy(byteArray, 0, bArr, i11, byteArray.length);
            } else {
                this.f58695b.update(byteArray, 0, byteArray.length);
                this.f58695b.a(bArr, i11);
            }
            reset();
            this.f58696c = !this.f58696c;
            return byteArray.length;
        }

        @Override // cg0.j
        public void b(byte b11) {
            this.f58694a.write(b11);
        }

        @Override // cg0.j
        public String c() {
            return "NULL";
        }

        @Override // cg0.j
        public int d() {
            return this.f58695b.d();
        }

        @Override // cg0.j
        public void reset() {
            this.f58694a.reset();
            this.f58695b.reset();
        }

        @Override // cg0.j
        public void update(byte[] bArr, int i11, int i12) {
            this.f58694a.write(bArr, i11, i12);
        }
    }

    protected PSSSignatureSpi(cg0.a aVar, PSSParameterSpec pSSParameterSpec) {
        this(aVar, pSSParameterSpec, false);
    }

    private byte a(int i11) {
        if (i11 == 1) {
            return (byte) -68;
        }
        throw new IllegalArgumentException("unknown trailer field");
    }

    private void b() {
        j jVarA = tg0.c.a(this.f58682c.getDigestAlgorithm());
        this.f58685f = jVarA;
        if (this.f58689j) {
            this.f58685f = new a(jVarA);
        }
    }

    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    protected AlgorithmParameters engineGetParameters() {
        if (this.f58681b == null && this.f58682c != null) {
            try {
                AlgorithmParameters algorithmParametersE = this.f58680a.e("PSS");
                this.f58681b = algorithmParametersE;
                algorithmParametersE.init(this.f58682c);
            } catch (Exception e11) {
                throw new RuntimeException(e11.toString());
            }
        }
        return this.f58681b;
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof RSAPrivateKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        }
        this.f58690k = c.a((RSAPrivateKey) privateKey);
        ig0.a aVar = new ig0.a(this.f58684e, this.f58685f, this.f58686g, this.f58687h, this.f58688i);
        this.f58692m = aVar;
        SecureRandom secureRandom = this.f58691l;
        if (secureRandom != null) {
            aVar.d(true, new g(this.f58690k, secureRandom));
        } else {
            aVar.d(true, this.f58690k);
        }
        this.f58693n = true;
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof RSAPublicKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
        }
        this.f58690k = c.b((RSAPublicKey) publicKey);
        ig0.a aVar = new ig0.a(this.f58684e, this.f58685f, this.f58686g, this.f58687h, this.f58688i);
        this.f58692m = aVar;
        aVar.d(false, this.f58690k);
        this.f58693n = true;
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() throws SignatureException {
        this.f58693n = true;
        try {
            return this.f58692m.c();
        } catch (CryptoException e11) {
            throw new SignatureException(e11.getMessage());
        }
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte b11) throws SignatureException {
        this.f58692m.h(b11);
        this.f58693n = false;
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] bArr) throws SignatureException {
        this.f58693n = true;
        return this.f58692m.j(bArr);
    }

    protected PSSSignatureSpi(cg0.a aVar, PSSParameterSpec pSSParameterSpec, boolean z11) {
        this.f58680a = new vg0.c();
        this.f58693n = true;
        this.f58684e = aVar;
        this.f58683d = pSSParameterSpec;
        if (pSSParameterSpec == null) {
            this.f58682c = PSSParameterSpec.DEFAULT;
        } else {
            this.f58682c = pSSParameterSpec;
        }
        this.f58686g = tg0.c.a("MGF1".equals(this.f58682c.getMGFAlgorithm()) ? this.f58682c.getDigestAlgorithm() : this.f58682c.getMGFAlgorithm());
        this.f58687h = this.f58682c.getSaltLength();
        this.f58688i = a(this.f58682c.getTrailerField());
        this.f58689j = z11;
        b();
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f58691l = secureRandom;
        engineInitSign(privateKey);
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        String digestAlgorithm;
        ig0.a aVar;
        boolean z11;
        if (algorithmParameterSpec == null && (algorithmParameterSpec = this.f58683d) == null) {
            return;
        }
        if (!this.f58693n) {
            throw new ProviderException("cannot call setParameter in the middle of update");
        }
        if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
            throw new InvalidAlgorithmParameterException("Only PSSParameterSpec supported");
        }
        PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) algorithmParameterSpec;
        PSSParameterSpec pSSParameterSpec2 = this.f58683d;
        if (pSSParameterSpec2 != null && !tg0.c.b(pSSParameterSpec2.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
            throw new InvalidAlgorithmParameterException("parameter must be using " + this.f58683d.getDigestAlgorithm());
        }
        if (pSSParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1") || pSSParameterSpec.getMGFAlgorithm().equals(rf0.a.f65756i.y())) {
            if (!(pSSParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec)) {
                throw new InvalidAlgorithmParameterException("unknown MGF parameters");
            }
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
            if (!tg0.c.b(mGF1ParameterSpec.getDigestAlgorithm(), pSSParameterSpec.getDigestAlgorithm())) {
                throw new InvalidAlgorithmParameterException("digest algorithm for MGF should be the same as for PSS parameters.");
            }
            digestAlgorithm = mGF1ParameterSpec.getDigestAlgorithm();
        } else {
            if (!pSSParameterSpec.getMGFAlgorithm().equals("SHAKE128") && !pSSParameterSpec.getMGFAlgorithm().equals("SHAKE256")) {
                throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
            }
            digestAlgorithm = pSSParameterSpec.getMGFAlgorithm();
        }
        j jVarA = tg0.c.a(digestAlgorithm);
        if (jVarA == null) {
            throw new InvalidAlgorithmParameterException("no match on MGF algorithm: " + pSSParameterSpec.getMGFAlgorithm());
        }
        this.f58681b = null;
        this.f58682c = pSSParameterSpec;
        this.f58686g = jVarA;
        this.f58687h = pSSParameterSpec.getSaltLength();
        this.f58688i = a(this.f58682c.getTrailerField());
        b();
        if (this.f58690k != null) {
            this.f58692m = new ig0.a(this.f58684e, this.f58685f, jVarA, this.f58687h, this.f58688i);
            if (this.f58690k.a()) {
                aVar = this.f58692m;
                z11 = true;
            } else {
                aVar = this.f58692m;
                z11 = false;
            }
            aVar.d(z11, this.f58690k);
        }
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] bArr, int i11, int i12) throws SignatureException {
        this.f58692m.i(bArr, i11, i12);
        this.f58693n = false;
    }
}
