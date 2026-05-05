package xh0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, org.bouncycastle.asn1.t> f87477a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<org.bouncycastle.asn1.t, String> f87478b = new HashMap();

    static {
        Map<String, org.bouncycastle.asn1.t> map = f87477a;
        org.bouncycastle.asn1.t tVar = qf0.a.f63120c;
        map.put("SHA-256", tVar);
        Map<String, org.bouncycastle.asn1.t> map2 = f87477a;
        org.bouncycastle.asn1.t tVar2 = qf0.a.f63124e;
        map2.put("SHA-512", tVar2);
        Map<String, org.bouncycastle.asn1.t> map3 = f87477a;
        org.bouncycastle.asn1.t tVar3 = qf0.a.f63140m;
        map3.put("SHAKE128", tVar3);
        Map<String, org.bouncycastle.asn1.t> map4 = f87477a;
        org.bouncycastle.asn1.t tVar4 = qf0.a.f63142n;
        map4.put("SHAKE256", tVar4);
        f87478b.put(tVar, "SHA-256");
        f87478b.put(tVar2, "SHA-512");
        f87478b.put(tVar3, "SHAKE128");
        f87478b.put(tVar4, "SHAKE256");
    }

    static cg0.j a(org.bouncycastle.asn1.t tVar) {
        if (tVar.o(qf0.a.f63120c)) {
            return new eg0.g();
        }
        if (tVar.o(qf0.a.f63124e)) {
            return new eg0.j();
        }
        if (tVar.o(qf0.a.f63140m)) {
            return new eg0.l(128);
        }
        if (tVar.o(qf0.a.f63142n)) {
            return new eg0.l(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + tVar);
    }

    static String b(org.bouncycastle.asn1.t tVar) {
        String str = f87478b.get(tVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + tVar);
    }

    static org.bouncycastle.asn1.t c(String str) {
        org.bouncycastle.asn1.t tVar = f87477a.get(str);
        if (tVar != null) {
            return tVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
