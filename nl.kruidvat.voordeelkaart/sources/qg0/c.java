package qg0;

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
import lh0.e;
import lh0.g;
import org.bouncycastle.asn1.t;
import wf0.f;

/* JADX INFO: loaded from: classes6.dex */
public class c extends ni0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<t> f63199c;

    static {
        HashSet hashSet = new HashSet();
        f63199c = hashSet;
        hashSet.add(qf0.a.X0);
        hashSet.add(qf0.a.Y0);
        hashSet.add(qf0.a.Z0);
    }

    public c() {
        super(f63199c);
    }

    @Override // tg0.b
    public PrivateKey a(rf0.b bVar) throws IOException {
        return new a(bVar);
    }

    @Override // tg0.b
    public PublicKey b(f fVar) throws IOException {
        return new b(fVar);
    }

    @Override // ni0.a, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        lh0.f fVar;
        if (!(keySpec instanceof ug0.c)) {
            return super.engineGeneratePrivate(keySpec);
        }
        ug0.c cVar = (ug0.c) keySpec;
        e eVarA = d.a(cVar.a().b());
        if (cVar.e()) {
            fVar = new lh0.f(eVarA, cVar.d());
        } else {
            fVar = new lh0.f(eVarA, cVar.b());
            byte[] bArrC = cVar.c();
            if (bArrC != null && !ti0.a.k(bArrC, fVar.d())) {
                throw new InvalidKeySpecException("public key data does not match private key data");
            }
        }
        return new a(fVar);
    }

    @Override // ni0.a, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof ug0.d)) {
            return super.engineGeneratePublic(keySpec);
        }
        ug0.d dVar = (ug0.d) keySpec;
        return new b(new g(d.a(dVar.a().b()), dVar.b()));
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (ug0.c.class.isAssignableFrom(cls)) {
                a aVar = (a) key;
                byte[] bArrD = aVar.d();
                return bArrD != null ? new ug0.c(aVar.a(), bArrD) : new ug0.c(aVar.a(), aVar.b(), aVar.c().w());
            }
            if (ug0.d.class.isAssignableFrom(cls)) {
                a aVar2 = (a) key;
                return new ug0.d(aVar2.a(), aVar2.c().w());
            }
        } else {
            if (!(key instanceof b)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (ug0.d.class.isAssignableFrom(cls)) {
                b bVar = (b) key;
                return new ug0.d(bVar.a(), bVar.w());
            }
        }
        throw new InvalidKeySpecException("unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof a) || (key instanceof b)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
