package ki0;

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
    private static final Set<t> f44739c;

    static {
        HashSet hashSet = new HashSet();
        f44739c = hashSet;
        hashSet.add(lf0.a.f48311v4);
        hashSet.add(lf0.a.f48317w4);
        hashSet.add(lf0.a.f48323x4);
        hashSet.add(lf0.a.f48329y4);
        hashSet.add(lf0.a.f48335z4);
        hashSet.add(lf0.a.A4);
        hashSet.add(lf0.a.B4);
        hashSet.add(lf0.a.C4);
        hashSet.add(lf0.a.D4);
        hashSet.add(lf0.a.E4);
        hashSet.add(lf0.a.F4);
        hashSet.add(lf0.a.G4);
        hashSet.add(lf0.a.H4);
        hashSet.add(lf0.a.I4);
        hashSet.add(lf0.a.J4);
        hashSet.add(lf0.a.K4);
        hashSet.add(lf0.a.L4);
        hashSet.add(lf0.a.M4);
        hashSet.add(lf0.a.N4);
        hashSet.add(lf0.a.O4);
        hashSet.add(lf0.a.P4);
        hashSet.add(lf0.a.Q4);
        hashSet.add(lf0.a.R4);
        hashSet.add(lf0.a.S4);
        hashSet.add(lf0.a.T4);
        hashSet.add(lf0.a.U4);
        hashSet.add(lf0.a.V4);
        hashSet.add(lf0.a.W4);
        hashSet.add(lf0.a.X4);
        hashSet.add(lf0.a.Y4);
        hashSet.add(lf0.a.Z4);
        hashSet.add(lf0.a.f48173a5);
        hashSet.add(lf0.a.f48180b5);
        hashSet.add(lf0.a.f48187c5);
        hashSet.add(lf0.a.f48194d5);
        hashSet.add(lf0.a.f48201e5);
        hashSet.add(lf0.a.f48208f5);
        hashSet.add(lf0.a.f48215g5);
        hashSet.add(lf0.a.f48222h5);
        hashSet.add(lf0.a.f48229i5);
        hashSet.add(lf0.a.f48236j5);
        hashSet.add(lf0.a.f48243k5);
        hashSet.add(lf0.a.f48250l5);
        hashSet.add(lf0.a.f48257m5);
    }

    public c() {
        super(f44739c);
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
