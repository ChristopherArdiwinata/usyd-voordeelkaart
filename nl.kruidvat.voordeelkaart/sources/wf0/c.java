package wf0;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.z;

/* JADX INFO: loaded from: classes6.dex */
public class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f84146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f84148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f84125d = new t("2.5.29.9").B();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f84127e = new t("2.5.29.14").B();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f84128f = new t("2.5.29.15").B();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f84129g = new t("2.5.29.16").B();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f84130h = new t("2.5.29.17").B();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f84131i = new t("2.5.29.18").B();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t f84132j = new t("2.5.29.19").B();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f84133k = new t("2.5.29.20").B();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f84134l = new t("2.5.29.21").B();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t f84135m = new t("2.5.29.23").B();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f84136n = new t("2.5.29.24").B();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t f84137o = new t("2.5.29.27").B();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t f84138p = new t("2.5.29.28").B();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t f84139q = new t("2.5.29.29").B();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t f84140r = new t("2.5.29.30").B();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t f84142x = new t("2.5.29.31").B();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t f84144y = new t("2.5.29.32").B();
    public static final t A = new t("2.5.29.33").B();
    public static final t B = new t("2.5.29.35").B();
    public static final t C = new t("2.5.29.36").B();
    public static final t D = new t("2.5.29.37").B();
    public static final t E = new t("2.5.29.46").B();
    public static final t F = new t("2.5.29.54").B();
    public static final t H = new t("1.3.6.1.5.5.7.1.1").B();
    public static final t L = new t("1.3.6.1.5.5.7.1.11").B();
    public static final t M = new t("1.3.6.1.5.5.7.1.12").B();
    public static final t N = new t("1.3.6.1.5.5.7.1.2").B();
    public static final t Q = new t("1.3.6.1.5.5.7.1.3").B();
    public static final t X = new t("1.3.6.1.5.5.7.1.4").B();
    public static final t Y = new t("2.5.29.56").B();
    public static final t Z = new t("2.5.29.55").B();

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final t f84126d1 = new t("2.5.29.60").B();

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final t f84141s1 = new t("2.5.29.72").B();

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final t f84143x1 = new t("2.5.29.73").B();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final t f84145y1 = new t("2.5.29.74").B();
    public static final t W1 = new t("2.16.840.1.114027.80.6.1");

    private c(z zVar) {
        org.bouncycastle.asn1.f fVarY;
        if (zVar.size() == 2) {
            this.f84146a = t.A(zVar.y(0));
            this.f84147b = false;
            fVarY = zVar.y(1);
        } else {
            if (zVar.size() != 3) {
                throw new IllegalArgumentException("Bad sequence size: " + zVar.size());
            }
            this.f84146a = t.A(zVar.y(0));
            this.f84147b = org.bouncycastle.asn1.d.v(zVar.y(1)).x();
            fVarY = zVar.y(2);
        }
        this.f84148c = u.v(fVarY);
    }

    private static ASN1Primitive h(c cVar) throws IllegalArgumentException {
        try {
            return ASN1Primitive.p(cVar.j().x());
        } catch (IOException e11) {
            throw new IllegalArgumentException("can't convert extension: " + e11);
        }
    }

    public static c l(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(z.w(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.f
    public ASN1Primitive d() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.a(this.f84146a);
        if (this.f84147b) {
            gVar.a(org.bouncycastle.asn1.d.w(true));
        }
        gVar.a(this.f84148c);
        return new p1(gVar);
    }

    @Override // org.bouncycastle.asn1.r
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.i().o(i()) && cVar.j().o(j()) && cVar.n() == n();
    }

    @Override // org.bouncycastle.asn1.r
    public int hashCode() {
        return n() ? j().hashCode() ^ i().hashCode() : ~(j().hashCode() ^ i().hashCode());
    }

    public t i() {
        return this.f84146a;
    }

    public u j() {
        return this.f84148c;
    }

    public org.bouncycastle.asn1.f m() {
        return h(this);
    }

    public boolean n() {
        return this.f84147b;
    }
}
