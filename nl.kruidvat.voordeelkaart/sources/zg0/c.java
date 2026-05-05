package zg0;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f93386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f93387b;

    static {
        HashMap map = new HashMap();
        f93386a = map;
        HashMap map2 = new HashMap();
        f93387b = map2;
        map.put(rf0.a.f65762k, "RSASSA-PSS");
        map.put(EdECObjectIdentifiers.id_Ed25519, "ED25519");
        map.put(EdECObjectIdentifiers.id_Ed448, "ED448");
        map.put(new t("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(rf0.a.f65774o, "SHA224WITHRSA");
        map.put(rf0.a.f65765l, "SHA256WITHRSA");
        map.put(rf0.a.f65768m, "SHA384WITHRSA");
        map.put(rf0.a.f65771n, "SHA512WITHRSA");
        map.put(nf0.a.f52635q0, "SHAKE128WITHRSAPSS");
        map.put(nf0.a.f52636r0, "SHAKE256WITHRSAPSS");
        map.put(of0.a.f58018n, "GOST3411WITHGOST3410");
        map.put(of0.a.f58019o, "GOST3411WITHECGOST3410");
        map.put(RosstandartObjectIdentifiers.id_tc26_signwithdigest_gost_3410_12_256, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(RosstandartObjectIdentifiers.id_tc26_signwithdigest_gost_3410_12_512, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(mf0.a.f49805d, "SHA1WITHPLAIN-ECDSA");
        map.put(mf0.a.f49806e, "SHA224WITHPLAIN-ECDSA");
        map.put(mf0.a.f49807f, "SHA256WITHPLAIN-ECDSA");
        map.put(mf0.a.f49808g, "SHA384WITHPLAIN-ECDSA");
        map.put(mf0.a.f49809h, "SHA512WITHPLAIN-ECDSA");
        map.put(mf0.a.f49811j, "SHA3-224WITHPLAIN-ECDSA");
        map.put(mf0.a.f49812k, "SHA3-256WITHPLAIN-ECDSA");
        map.put(mf0.a.f49813l, "SHA3-384WITHPLAIN-ECDSA");
        map.put(mf0.a.f49814m, "SHA3-512WITHPLAIN-ECDSA");
        map.put(mf0.a.f49810i, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(pf0.a.f61473s, "SHA1WITHCVC-ECDSA");
        map.put(pf0.a.f61474t, "SHA224WITHCVC-ECDSA");
        map.put(pf0.a.f61475u, "SHA256WITHCVC-ECDSA");
        map.put(pf0.a.f61476v, "SHA384WITHCVC-ECDSA");
        map.put(pf0.a.f61477w, "SHA512WITHCVC-ECDSA");
        map.put(IsaraObjectIdentifiers.id_alg_xmss, "XMSS");
        map.put(IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT");
        map.put(tf0.a.f73729g, "RIPEMD128WITHRSA");
        map.put(tf0.a.f73728f, "RIPEMD160WITHRSA");
        map.put(tf0.a.f73730h, "RIPEMD256WITHRSA");
        map.put(new t("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new t("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new t("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(xf0.b.J0, "SHA1WITHECDSA");
        map.put(xf0.b.N0, "SHA224WITHECDSA");
        map.put(xf0.b.O0, "SHA256WITHECDSA");
        map.put(xf0.b.P0, "SHA384WITHECDSA");
        map.put(xf0.b.Q0, "SHA512WITHECDSA");
        map.put(nf0.a.f52637s0, "SHAKE128WITHECDSA");
        map.put(nf0.a.f52638t0, "SHAKE256WITHECDSA");
        map.put(OIWObjectIdentifiers.sha1WithRSA, "SHA1WITHRSA");
        map.put(OIWObjectIdentifiers.dsaWithSHA1, "SHA1WITHDSA");
        map.put(qf0.a.f63121c0, "SHA224WITHDSA");
        map.put(qf0.a.f63123d0, "SHA256WITHDSA");
        map2.put(OIWObjectIdentifiers.idSHA1, "SHA1");
        map2.put(qf0.a.f63126f, "SHA224");
        map2.put(qf0.a.f63120c, "SHA256");
        map2.put(qf0.a.f63122d, "SHA384");
        map2.put(qf0.a.f63124e, "SHA512");
        map2.put(qf0.a.f63132i, "SHA3-224");
        map2.put(qf0.a.f63134j, "SHA3-256");
        map2.put(qf0.a.f63136k, "SHA3-384");
        map2.put(qf0.a.f63138l, "SHA3-512");
        map2.put(tf0.a.f73725c, "RIPEMD128");
        map2.put(tf0.a.f73724b, "RIPEMD160");
        map2.put(tf0.a.f73726d, "RIPEMD256");
    }
}
