package bg0;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.PrivateKey;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.t;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f10367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f10368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f10369c;

    static {
        HashSet hashSet = new HashSet();
        f10367a = hashSet;
        HashSet hashSet2 = new HashSet();
        f10368b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f10369c = hashSet3;
        hashSet.add(xf0.b.E1);
        hashSet.add(sf0.a.R);
        hashSet.add(sf0.a.S);
        hashSet.add(sf0.a.T);
        hashSet.add(sf0.a.U);
        hashSet2.add(xf0.b.D1);
        hashSet2.add(xf0.b.C1);
        hashSet2.add(sf0.a.N);
        hashSet2.add(sf0.a.J);
        hashSet2.add(sf0.a.O);
        hashSet2.add(sf0.a.K);
        hashSet2.add(sf0.a.P);
        hashSet2.add(sf0.a.L);
        hashSet2.add(sf0.a.Q);
        hashSet2.add(sf0.a.M);
        hashSet3.add(of0.a.C);
        hashSet3.add(of0.a.f58017m);
        hashSet3.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_256);
        hashSet3.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_512);
        hashSet3.add(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256);
        hashSet3.add(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512);
    }

    static PrivateKey a(PrivateKey privateKey) {
        return privateKey instanceof vg0.b ? a(((vg0.b) privateKey).a()) : privateKey;
    }

    static boolean b(t tVar) {
        return f10369c.contains(tVar);
    }

    static void c(AlgorithmParameters algorithmParameters, org.bouncycastle.asn1.f fVar) throws CMSException {
        try {
            vg0.a.a(algorithmParameters, fVar);
        } catch (IOException e11) {
            throw new CMSException("error encoding algorithm parameters.", e11);
        }
    }
}
