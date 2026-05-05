package ah0;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.t;
import org.bouncycastle.operator.OperatorCreationException;
import vg0.e;

/* JADX INFO: loaded from: classes6.dex */
class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f2327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f2328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f2329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f2330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f2331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static zg0.c f2332g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f2333a;

    static {
        HashMap map = new HashMap();
        f2327b = map;
        HashMap map2 = new HashMap();
        f2328c = map2;
        HashMap map3 = new HashMap();
        f2329d = map3;
        HashMap map4 = new HashMap();
        f2330e = map4;
        HashMap map5 = new HashMap();
        f2331f = map5;
        f2332g = new zg0.c();
        map.put(OIWObjectIdentifiers.idSHA1, "SHA1");
        map.put(qf0.a.f63126f, "SHA224");
        map.put(qf0.a.f63120c, "SHA256");
        map.put(qf0.a.f63122d, "SHA384");
        map.put(qf0.a.f63124e, "SHA512");
        map.put(tf0.a.f73725c, "RIPEMD128");
        map.put(tf0.a.f73724b, "RIPEMD160");
        map.put(tf0.a.f73726d, "RIPEMD256");
        map2.put(rf0.a.f65733b, "RSA/ECB/PKCS1Padding");
        map2.put(of0.a.f58017m, "ECGOST3410");
        t tVar = rf0.a.L0;
        map3.put(tVar, "DESEDEWrap");
        map3.put(rf0.a.M0, "RC2Wrap");
        t tVar2 = qf0.a.D;
        map3.put(tVar2, "AESWrap");
        t tVar3 = qf0.a.M;
        map3.put(tVar3, "AESWrap");
        t tVar4 = qf0.a.V;
        map3.put(tVar4, "AESWrap");
        map3.put(NTTObjectIdentifiers.id_camellia128_wrap, "CamelliaWrap");
        map3.put(NTTObjectIdentifiers.id_camellia192_wrap, "CamelliaWrap");
        map3.put(NTTObjectIdentifiers.id_camellia256_wrap, "CamelliaWrap");
        map3.put(KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap, "SEEDWrap");
        t tVar5 = rf0.a.E;
        map3.put(tVar5, "DESede");
        map5.put(tVar, ti0.e.c(192));
        map5.put(tVar2, ti0.e.c(128));
        map5.put(tVar3, ti0.e.c(192));
        map5.put(tVar4, ti0.e.c(256));
        map5.put(NTTObjectIdentifiers.id_camellia128_wrap, ti0.e.c(128));
        map5.put(NTTObjectIdentifiers.id_camellia192_wrap, ti0.e.c(192));
        map5.put(NTTObjectIdentifiers.id_camellia256_wrap, ti0.e.c(256));
        map5.put(KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap, ti0.e.c(128));
        map5.put(tVar5, ti0.e.c(192));
        map4.put(qf0.a.f63164y, "AES");
        map4.put(qf0.a.A, "AES");
        map4.put(qf0.a.J, "AES");
        map4.put(qf0.a.S, "AES");
        map4.put(tVar5, "DESede");
        map4.put(rf0.a.F, "RC2");
    }

    c(e eVar) {
        this.f2333a = eVar;
    }

    AlgorithmParameters a(wf0.a aVar) throws OperatorCreationException {
        if (aVar.h().o(rf0.a.f65733b)) {
            return null;
        }
        try {
            AlgorithmParameters algorithmParametersE = this.f2333a.e(aVar.h().y());
            try {
                algorithmParametersE.init(aVar.l().d().getEncoded());
                return algorithmParametersE;
            } catch (IOException e11) {
                throw new OperatorCreationException("cannot initialise algorithm parameters: " + e11.getMessage(), e11);
            }
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (NoSuchProviderException e12) {
            throw new OperatorCreationException("cannot create algorithm parameters: " + e12.getMessage(), e12);
        }
    }

    Cipher b(t tVar, Map map) throws OperatorCreationException {
        try {
            String str = !map.isEmpty() ? (String) map.get(tVar) : null;
            if (str == null) {
                str = (String) f2328c.get(tVar);
            }
            if (str != null) {
                try {
                    return this.f2333a.a(str);
                } catch (NoSuchAlgorithmException unused) {
                    if (str.equals("RSA/ECB/PKCS1Padding")) {
                        try {
                            return this.f2333a.a("RSA/NONE/PKCS1Padding");
                        } catch (NoSuchAlgorithmException unused2) {
                        }
                    }
                    return this.f2333a.a(tVar.y());
                }
            }
            return this.f2333a.a(tVar.y());
        } catch (GeneralSecurityException e11) {
            throw new OperatorCreationException("cannot create cipher: " + e11.getMessage(), e11);
        }
    }

    String c(t tVar) {
        String str = (String) f2330e.get(tVar);
        return str != null ? str : tVar.y();
    }
}
