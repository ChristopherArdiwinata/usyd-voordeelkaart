package zg0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f93384a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f93385b;

    static {
        HashMap map = new HashMap();
        map.put(new t("1.2.840.113533.7.66.10"), ti0.e.c(128));
        map.put(rf0.a.E, ti0.e.c(192));
        map.put(rf0.a.L0, ti0.e.c(192));
        map.put(rf0.a.f65804y, ti0.e.c(64));
        map.put(rf0.a.f65798w, ti0.e.c(64));
        map.put(qf0.a.A, ti0.e.c(128));
        map.put(qf0.a.J, ti0.e.c(192));
        map.put(qf0.a.S, ti0.e.c(256));
        map.put(qf0.a.E, ti0.e.c(128));
        map.put(qf0.a.N, ti0.e.c(192));
        map.put(qf0.a.W, ti0.e.c(256));
        map.put(qf0.a.F, ti0.e.c(128));
        map.put(qf0.a.O, ti0.e.c(192));
        map.put(qf0.a.X, ti0.e.c(256));
        map.put(qf0.a.D, ti0.e.c(128));
        map.put(qf0.a.M, ti0.e.c(192));
        map.put(qf0.a.V, ti0.e.c(256));
        map.put(qf0.a.G, ti0.e.c(128));
        map.put(qf0.a.P, ti0.e.c(192));
        map.put(qf0.a.Y, ti0.e.c(256));
        map.put(NTTObjectIdentifiers.id_camellia128_cbc, ti0.e.c(128));
        map.put(NTTObjectIdentifiers.id_camellia192_cbc, ti0.e.c(192));
        map.put(NTTObjectIdentifiers.id_camellia256_cbc, ti0.e.c(256));
        map.put(NTTObjectIdentifiers.id_camellia128_wrap, ti0.e.c(128));
        map.put(NTTObjectIdentifiers.id_camellia192_wrap, ti0.e.c(192));
        map.put(NTTObjectIdentifiers.id_camellia256_wrap, ti0.e.c(256));
        map.put(KISAObjectIdentifiers.id_seedCBC, ti0.e.c(128));
        map.put(OIWObjectIdentifiers.desCBC, ti0.e.c(64));
        map.put(of0.a.f58010f, ti0.e.c(256));
        f93385b = Collections.unmodifiableMap(map);
    }

    @Override // zg0.g
    public int a(wf0.a aVar) {
        int iB = b(aVar.h());
        if (iB > 0) {
            return iB;
        }
        return -1;
    }

    public int b(t tVar) {
        Integer num = (Integer) f93385b.get(tVar);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
