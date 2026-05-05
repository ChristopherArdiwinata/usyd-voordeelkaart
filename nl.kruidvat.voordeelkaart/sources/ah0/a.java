package ah0;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.t;
import org.bouncycastle.operator.OperatorException;
import vg0.d;

/* JADX INFO: loaded from: classes6.dex */
public class a extends zg0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f2323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f2324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PrivateKey f2325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2326e;

    public a(wf0.a aVar, PrivateKey privateKey) {
        super(aVar);
        this.f2323b = new c(new d());
        this.f2324c = new HashMap();
        this.f2325d = privateKey;
    }

    public zg0.d b(wf0.a aVar, byte[] bArr) throws OperatorException {
        byte[] encoded;
        try {
            Cipher cipherB = this.f2323b.b(a().h(), this.f2324c);
            AlgorithmParameters algorithmParametersA = this.f2323b.a(a());
            Key secretKeySpec = null;
            try {
                if (algorithmParametersA != null) {
                    cipherB.init(4, this.f2325d, algorithmParametersA);
                } else {
                    cipherB.init(4, this.f2325d);
                }
                Key keyUnwrap = cipherB.unwrap(bArr, this.f2323b.c(aVar.h()), 3);
                if (!this.f2326e || ((encoded = keyUnwrap.getEncoded()) != null && encoded.length != 0)) {
                    secretKeySpec = keyUnwrap;
                }
            } catch (IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException | Exception unused) {
            }
            if (secretKeySpec == null) {
                if (algorithmParametersA != null) {
                    cipherB.init(2, this.f2325d, algorithmParametersA);
                } else {
                    cipherB.init(2, this.f2325d);
                }
                secretKeySpec = new SecretKeySpec(cipherB.doFinal(bArr), aVar.h().y());
            }
            return new b(aVar, secretKeySpec);
        } catch (InvalidAlgorithmParameterException e11) {
            throw new OperatorException("invalid algorithm parameters: " + e11.getMessage(), e11);
        } catch (InvalidKeyException e12) {
            throw new OperatorException("key invalid: " + e12.getMessage(), e12);
        } catch (BadPaddingException e13) {
            throw new OperatorException("bad padding: " + e13.getMessage(), e13);
        } catch (IllegalBlockSizeException e14) {
            throw new OperatorException("illegal blocksize: " + e14.getMessage(), e14);
        }
    }

    public a c(t tVar, String str) {
        this.f2324c.put(tVar, str);
        return this;
    }

    public a d(boolean z11) {
        this.f2326e = z11;
        return this;
    }
}
