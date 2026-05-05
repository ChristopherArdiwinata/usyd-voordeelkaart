package bg0;

import ag0.v;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.cms.CMSException;
import zg0.g;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final g f10370b = zg0.b.f93384a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f10371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Map f10372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Map f10373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Map f10374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f10375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final short[] f10376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final short[] f10377i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f10378a;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wf0.a f10379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Key f10380b;

        a(wf0.a aVar, Key key) {
            this.f10379a = aVar;
            this.f10380b = key;
        }

        @Override // bg0.c.b
        public Object a() throws NoSuchPaddingException, CMSException, NoSuchAlgorithmException, InvalidParameterSpecException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
            Cipher cipherC = c.this.c(this.f10379a.h());
            org.bouncycastle.asn1.f fVarL = this.f10379a.l();
            String strY = this.f10379a.h().y();
            if (fVarL == null || (fVarL instanceof p)) {
                if (strY.equals(ag0.b.f2212a.y()) || strY.equals(ag0.d.f2260a) || strY.equals("1.3.6.1.4.1.188.7.1.1.2") || strY.equals("1.2.840.113533.7.66.10")) {
                    cipherC.init(2, this.f10380b, new IvParameterSpec(new byte[8]));
                    return cipherC;
                }
                cipherC.init(2, this.f10380b);
                return cipherC;
            }
            try {
                AlgorithmParameters algorithmParametersA = c.this.a(this.f10379a.h());
                bg0.a.c(algorithmParametersA, fVarL);
                cipherC.init(2, this.f10380b, algorithmParametersA);
                return cipherC;
            } catch (NoSuchAlgorithmException e11) {
                if (!strY.equals(ag0.b.f2212a.y()) && !strY.equals(ag0.d.f2260a) && !strY.equals("1.3.6.1.4.1.188.7.1.1.2") && !strY.equals(ag0.d.f2262c) && !strY.equals(ag0.d.f2263d) && !strY.equals(ag0.d.f2264e)) {
                    throw e11;
                }
                cipherC.init(2, this.f10380b, new IvParameterSpec(u.v(fVarL).x()));
                return cipherC;
            }
        }
    }

    interface b {
        Object a() throws NoSuchPaddingException, CMSException, NoSuchAlgorithmException, InvalidParameterSpecException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException;
    }

    static {
        HashSet hashSet = new HashSet();
        f10371c = hashSet;
        HashMap map = new HashMap();
        f10372d = map;
        HashMap map2 = new HashMap();
        f10373e = map2;
        HashMap map3 = new HashMap();
        f10374f = map3;
        HashMap map4 = new HashMap();
        f10375g = map4;
        t tVar = ag0.b.f2212a;
        map.put(tVar, "DES");
        t tVar2 = ag0.b.f2214b;
        map.put(tVar2, "DESEDE");
        t tVar3 = ag0.b.f2222f;
        map.put(tVar3, "AES");
        t tVar4 = ag0.b.f2224g;
        map.put(tVar4, "AES");
        t tVar5 = ag0.b.f2226h;
        map.put(tVar5, "AES");
        t tVar6 = ag0.b.f2216c;
        map.put(tVar6, "RC2");
        t tVar7 = ag0.b.f2220e;
        map.put(tVar7, "CAST5");
        t tVar8 = ag0.b.f2240o;
        map.put(tVar8, "Camellia");
        t tVar9 = ag0.b.f2241p;
        map.put(tVar9, "Camellia");
        t tVar10 = ag0.b.f2242q;
        map.put(tVar10, "Camellia");
        t tVar11 = ag0.b.f2244s;
        map.put(tVar11, "SEED");
        t tVar12 = rf0.a.G;
        map.put(tVar12, "RC4");
        map.put(of0.a.f58010f, "GOST28147");
        map2.put(tVar, "DES/CBC/PKCS5Padding");
        map2.put(tVar6, "RC2/CBC/PKCS5Padding");
        map2.put(tVar2, "DESEDE/CBC/PKCS5Padding");
        map2.put(tVar3, "AES/CBC/PKCS5Padding");
        map2.put(tVar4, "AES/CBC/PKCS5Padding");
        map2.put(tVar5, "AES/CBC/PKCS5Padding");
        map2.put(rf0.a.f65733b, "RSA/ECB/PKCS1Padding");
        map2.put(tVar7, "CAST5/CBC/PKCS5Padding");
        map2.put(tVar8, "Camellia/CBC/PKCS5Padding");
        map2.put(tVar9, "Camellia/CBC/PKCS5Padding");
        map2.put(tVar10, "Camellia/CBC/PKCS5Padding");
        map2.put(tVar11, "SEED/CBC/PKCS5Padding");
        map2.put(tVar12, "RC4");
        map3.put(tVar2, "DESEDEMac");
        map3.put(tVar3, "AESMac");
        map3.put(tVar4, "AESMac");
        map3.put(tVar5, "AESMac");
        map3.put(tVar6, "RC2Mac");
        map4.put(v.a.f2301c.a(), "PBKDF2WITHHMACSHA1");
        map4.put(v.a.f2302d.a(), "PBKDF2WITHHMACSHA224");
        map4.put(v.a.f2303e.a(), "PBKDF2WITHHMACSHA256");
        map4.put(v.a.f2304f.a(), "PBKDF2WITHHMACSHA384");
        map4.put(v.a.f2305g.a(), "PBKDF2WITHHMACSHA512");
        hashSet.add(qf0.a.E);
        hashSet.add(qf0.a.N);
        hashSet.add(qf0.a.W);
        hashSet.add(qf0.a.F);
        hashSet.add(qf0.a.O);
        hashSet.add(qf0.a.X);
        f10376h = new short[]{189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, 130, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, 129, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};
        f10377i = new short[]{93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};
    }

    c(d dVar) {
        this.f10378a = dVar;
    }

    static Object g(b bVar) throws CMSException {
        try {
            return bVar.a();
        } catch (InvalidAlgorithmParameterException e11) {
            throw new CMSException("algorithm parameters invalid.", e11);
        } catch (InvalidKeyException e12) {
            throw new CMSException("key invalid in message.", e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new CMSException("can't find algorithm.", e13);
        } catch (NoSuchProviderException e14) {
            throw new CMSException("can't find provider.", e14);
        } catch (InvalidParameterSpecException e15) {
            throw new CMSException("MAC algorithm parameter spec invalid.", e15);
        } catch (NoSuchPaddingException e16) {
            throw new CMSException("required padding not supported.", e16);
        }
    }

    AlgorithmParameters a(t tVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        String str = (String) f10372d.get(tVar);
        if (str != null) {
            try {
                return this.f10378a.e(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.f10378a.e(tVar.y());
    }

    public ah0.a b(wf0.a aVar, PrivateKey privateKey) {
        return this.f10378a.d(aVar, bg0.a.a(privateKey));
    }

    Cipher c(t tVar) throws CMSException {
        try {
            String str = (String) f10373e.get(tVar);
            if (str != null) {
                try {
                    return this.f10378a.a(str);
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return this.f10378a.a(tVar.y());
        } catch (GeneralSecurityException e11) {
            throw new CMSException("cannot create cipher: " + e11.getMessage(), e11);
        }
    }

    public Cipher d(Key key, wf0.a aVar) throws CMSException {
        return (Cipher) g(new a(aVar, key));
    }

    KeyAgreement e(t tVar) throws CMSException {
        try {
            String str = (String) f10372d.get(tVar);
            if (str != null) {
                try {
                    return this.f10378a.b(str);
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return this.f10378a.b(tVar.y());
        } catch (GeneralSecurityException e11) {
            throw new CMSException("cannot create key agreement: " + e11.getMessage(), e11);
        }
    }

    public KeyFactory f(t tVar) throws CMSException {
        try {
            String str = (String) f10372d.get(tVar);
            if (str != null) {
                try {
                    return this.f10378a.c(str);
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return this.f10378a.c(tVar.y());
        } catch (GeneralSecurityException e11) {
            throw new CMSException("cannot create key factory: " + e11.getMessage(), e11);
        }
    }

    String h(t tVar) {
        String str = (String) f10372d.get(tVar);
        return str == null ? tVar.y() : str;
    }

    public Key i(t tVar, zg0.d dVar) {
        if (dVar.a() instanceof Key) {
            return (Key) dVar.a();
        }
        if (dVar.a() instanceof byte[]) {
            return new SecretKeySpec((byte[]) dVar.a(), h(tVar));
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    public void j(wf0.a aVar, Key key) throws CMSException {
        byte[] encoded;
        int iA = f10370b.a(aVar);
        if (iA > 0) {
            try {
                encoded = key.getEncoded();
            } catch (Exception unused) {
                encoded = null;
            }
            if (encoded != null && encoded.length * 8 != iA) {
                throw new CMSException("Expected key size for algorithm OID not found in recipient.");
            }
        }
    }
}
