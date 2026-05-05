package ni0;

import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;
import org.bouncycastle.asn1.t;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends KeyFactorySpi implements tg0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<t> f52749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f52750b = null;

    protected a(Set<t> set) {
        this.f52749a = set;
    }

    private void c(t tVar) throws InvalidKeySpecException {
        t tVar2 = this.f52750b;
        if (tVar2 != null) {
            if (tVar2.o(tVar)) {
                return;
            }
            throw new InvalidKeySpecException("incorrect algorithm OID for key: " + tVar);
        }
        if (this.f52749a.contains(tVar)) {
            return;
        }
        throw new InvalidKeySpecException("incorrect algorithm OID for key: " + tVar);
    }

    @Override // java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            rf0.b bVarI = rf0.b.i(((PKCS8EncodedKeySpec) keySpec).getEncoded());
            c(bVarI.l().h());
            return a(bVarI);
        } catch (IllegalStateException e11) {
            throw new InvalidKeySpecException(e11.getMessage());
        } catch (InvalidKeySpecException e12) {
            throw e12;
        } catch (Exception e13) {
            throw new InvalidKeySpecException(e13.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
        }
        try {
            f fVarI = f.i(((X509EncodedKeySpec) keySpec).getEncoded());
            c(fVarI.h().h());
            return b(fVarI);
        } catch (InvalidKeySpecException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new InvalidKeySpecException(e12.toString());
        }
    }
}
