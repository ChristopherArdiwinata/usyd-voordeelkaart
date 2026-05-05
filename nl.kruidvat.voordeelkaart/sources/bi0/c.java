package bi0;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.t;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class c extends ni0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<t> f10526c;

    static {
        HashSet hashSet = new HashSet();
        f10526c = hashSet;
        hashSet.add(lf0.a.S1);
        hashSet.add(lf0.a.T1);
        hashSet.add(lf0.a.U1);
        hashSet.add(lf0.a.V1);
        hashSet.add(lf0.a.W1);
        hashSet.add(lf0.a.X1);
    }

    public c() {
        super(f10526c);
    }

    @Override // tg0.b
    public PrivateKey a(rf0.b bVar) throws IOException {
        return new a(bVar);
    }

    @Override // tg0.b
    public PublicKey b(f fVar) throws IOException {
        return new b(fVar);
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof b)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof a) || (key instanceof b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
