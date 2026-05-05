package ag0;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.cms.CMSException;

/* JADX INFO: loaded from: classes6.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f2286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f2287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f2288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f2289d;

    static {
        HashSet hashSet = new HashSet();
        f2286a = hashSet;
        HashSet hashSet2 = new HashSet();
        f2287b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f2288c = hashSet3;
        HashSet hashSet4 = new HashSet();
        f2289d = hashSet4;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(OIWObjectIdentifiers.desCBC.y());
        hashSet.add(rf0.a.E.y());
        hashSet.add(rf0.a.L0.y());
        hashSet2.add(xf0.b.E1);
        hashSet2.add(sf0.a.R);
        hashSet2.add(sf0.a.S);
        hashSet2.add(sf0.a.T);
        hashSet2.add(sf0.a.U);
        hashSet3.add(xf0.b.D1);
        hashSet3.add(xf0.b.C1);
        hashSet3.add(sf0.a.N);
        hashSet3.add(sf0.a.J);
        hashSet3.add(sf0.a.O);
        hashSet3.add(sf0.a.K);
        hashSet3.add(sf0.a.P);
        hashSet3.add(sf0.a.L);
        hashSet3.add(sf0.a.Q);
        hashSet3.add(sf0.a.M);
        hashSet4.add(of0.a.C);
        hashSet4.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_256);
        hashSet4.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_512);
    }

    private static nf0.b a(org.bouncycastle.asn1.n nVar) throws CMSException {
        try {
            nf0.b bVarI = nf0.b.i(nVar.E());
            if (bVarI != null) {
                return bVarI;
            }
            throw new CMSException("No content found.");
        } catch (IOException e11) {
            throw new CMSException("IOException reading content.", e11);
        } catch (ClassCastException e12) {
            throw new CMSException("Malformed content.", e12);
        } catch (IllegalArgumentException e13) {
            throw new CMSException("Malformed content.", e13);
        }
    }

    static nf0.b b(byte[] bArr) throws CMSException {
        return a(new org.bouncycastle.asn1.n(bArr));
    }

    public static byte[] c(InputStream inputStream) throws IOException {
        return vi0.a.c(inputStream);
    }
}
