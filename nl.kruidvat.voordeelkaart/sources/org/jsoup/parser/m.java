package org.jsoup.parser;

import com.adjust.sdk.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.parser.i0;
import org.jsoup.parser.n;

/* JADX INFO: compiled from: HtmlTreeBuilder.java */
/* JADX INFO: loaded from: classes6.dex */
public class m extends o0 {
    static final String[] B = {"applet", "caption", "html", "marquee", "object", "table", "td", "template", "th"};
    static final String[] C = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};
    static final String[] D = {"desc", "foreignObject", OTUXParamsKeys.OT_UX_TITLE};
    static final String[] E = {"ol", "ul"};
    static final String[] F = {"button"};
    static final String[] G = {"html", "table"};
    static final String[] H = {"optgroup", "option"};
    static final String[] I = {"dd", "dt", "li", "optgroup", "option", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21723h, "rp", "rt", "rtc"};
    static final String[] J = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21723h, "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    static final String[] K = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "keygen", "li", "link", "listing", "main", "marquee", "menu", Constants.REFERRER_API_META, "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "search", "section", "select", "source", "style", OTUXParamsKeys.OT_UX_SUMMARY, "table", "tbody", "td", "template", "textarea", "tfoot", "th", "thead", OTUXParamsKeys.OT_UX_TITLE, "tr", "track", "ul", "wbr", "xmp"};
    static String[] L = {"annotation-xml", "mi", "mn", "mo", "ms", "mtext"};
    static final String[] M = {"mi", "mn", "mo", "ms", "mtext"};
    static final String[] N = {"desc", "foreignObject", OTUXParamsKeys.OT_UX_TITLE};
    static final String[] O = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
    private final String[] A = {null};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n f58853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private n f58854o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f58855p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private org.jsoup.nodes.m f58856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private org.jsoup.nodes.r f58857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private org.jsoup.nodes.m f58858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ArrayList<org.jsoup.nodes.m> f58859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<n> f58860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<i0.c> f58861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private i0.g f58862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f58863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f58864y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f58865z;

    private void E(String... strArr) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.m mVar = this.f58922e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(mVar.u1().l()) && (aj0.t.f(mVar.N(), strArr) || mVar.F("html"))) {
                return;
            }
            q();
        }
    }

    private static boolean F0(ArrayList<org.jsoup.nodes.m> arrayList, org.jsoup.nodes.m mVar) {
        int size = arrayList.size();
        int i11 = size - 1;
        int i12 = i11 >= 256 ? size - 257 : 0;
        while (i11 >= i12) {
            if (arrayList.get(i11) == mVar) {
                return true;
            }
            i11--;
        }
        return false;
    }

    private void L(org.jsoup.nodes.m mVar) {
        if (this.f58857r != null && mVar.u1().f58953a.equals("http://www.w3.org/1999/xhtml") && aj0.t.g(mVar.N(), O)) {
            this.f58857r.C1(mVar);
        }
        if (this.f58918a.c().a() && mVar.B("xmlns") && !mVar.c("xmlns").equals(mVar.u1().l())) {
            i("Invalid xmlns attribute [%s] on tag [%s]", mVar.c("xmlns"), mVar.v1());
        }
        if (t0() && aj0.t.g(c().N(), n.z.A)) {
            q0(mVar);
        } else {
            c().w0(mVar);
        }
        u(mVar);
    }

    private static void X0(ArrayList<org.jsoup.nodes.m> arrayList, org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        int iLastIndexOf = arrayList.lastIndexOf(mVar);
        zi0.b.c(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, mVar2);
    }

    private boolean g0(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.A;
        strArr3[0] = str;
        return h0(strArr3, strArr, strArr2);
    }

    private boolean h0(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f58922e.size();
        int i11 = size - 1;
        int i12 = i11 > 100 ? size - 101 : 0;
        while (i11 >= i12) {
            org.jsoup.nodes.m mVar = this.f58922e.get(i11);
            String strN = mVar.N();
            String strL = mVar.u1().l();
            if (strL.equals("http://www.w3.org/1999/xhtml")) {
                if (aj0.t.g(strN, strArr)) {
                    return true;
                }
                if (aj0.t.g(strN, strArr2)) {
                    return false;
                }
                if (strArr3 != null && aj0.t.g(strN, strArr3)) {
                    return false;
                }
            } else if (strArr2 != B) {
                continue;
            } else {
                if (strL.equals("http://www.w3.org/1998/Math/MathML") && aj0.t.g(strN, C)) {
                    return false;
                }
                if (strL.equals("http://www.w3.org/2000/svg") && aj0.t.g(strN, D)) {
                    return false;
                }
            }
            i11--;
        }
        return false;
    }

    static boolean v0(org.jsoup.nodes.m mVar) {
        if ("http://www.w3.org/1998/Math/MathML".equals(mVar.u1().l()) && mVar.F("annotation-xml")) {
            String strB = aj0.f.b(mVar.c("encoding"));
            if (strB.equals("text/html") || strB.equals("application/xhtml+xml")) {
                return true;
            }
        }
        return "http://www.w3.org/2000/svg".equals(mVar.u1().l()) && aj0.t.f(mVar.v1(), N);
    }

    static boolean x0(org.jsoup.nodes.m mVar) {
        return "http://www.w3.org/1998/Math/MathML".equals(mVar.u1().l()) && aj0.t.g(mVar.N(), M);
    }

    private static boolean y0(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        return mVar.N().equals(mVar2.N()) && mVar.i().equals(mVar2.i());
    }

    static boolean z0(org.jsoup.nodes.m mVar) {
        String strN;
        String strL = mVar.u1().l();
        strN = mVar.N();
        strL.getClass();
        switch (strL) {
            case "http://www.w3.org/1999/xhtml":
                return aj0.t.g(strN, K);
            case "http://www.w3.org/2000/svg":
                return aj0.t.g(strN, N);
            case "http://www.w3.org/1998/Math/MathML":
                return aj0.t.g(strN, L);
            default:
                return false;
        }
    }

    org.jsoup.nodes.m A(org.jsoup.nodes.m mVar) {
        if (!G0(mVar)) {
            return null;
        }
        for (int size = this.f58922e.size() - 1; size > 0; size--) {
            if (this.f58922e.get(size) == mVar) {
                return this.f58922e.get(size - 1);
            }
        }
        return null;
    }

    org.jsoup.nodes.m A0() {
        if (this.f58859t.size() <= 0) {
            return null;
        }
        return this.f58859t.get(r0.size() - 1);
    }

    void B(i0.c cVar) {
        this.f58861v.add(new i0.c(cVar));
    }

    void B0() {
        this.f58854o = this.f58853n;
    }

    void C(org.jsoup.nodes.m mVar) {
        int size = this.f58859t.size();
        int i11 = size - 13;
        int i12 = 0;
        if (i11 < 0) {
            i11 = 0;
        }
        for (int i13 = size - 1; i13 >= i11; i13--) {
            org.jsoup.nodes.m mVar2 = this.f58859t.get(i13);
            if (mVar2 == null) {
                return;
            }
            if (y0(mVar, mVar2)) {
                i12++;
            }
            if (i12 == 3) {
                this.f58859t.remove(i13);
                return;
            }
        }
    }

    void C0(org.jsoup.nodes.m mVar) {
        if (this.f58855p) {
            return;
        }
        String strA = mVar.a("href");
        if (strA.length() != 0) {
            this.f58923f = strA;
            this.f58855p = true;
            this.f58921d.g0(strA);
        }
    }

    void D() {
        while (!this.f58859t.isEmpty() && V0() != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.o0
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public m l() {
        return new m();
    }

    boolean E0(String str) {
        return W(str) != null;
    }

    void F() {
        E("tbody", "tfoot", "thead", "template");
    }

    void G() {
        E("table", "template");
    }

    boolean G0(org.jsoup.nodes.m mVar) {
        return F0(this.f58922e, mVar);
    }

    void H() {
        E("tr", "template");
    }

    boolean H0(String[] strArr) {
        int size = this.f58922e.size();
        int i11 = size - 1;
        int i12 = i11 > 100 ? size - 101 : 0;
        while (i11 >= i12) {
            if (!aj0.t.g(this.f58922e.get(i11).N(), strArr)) {
                return true;
            }
            i11--;
        }
        return false;
    }

    void I(String str) {
        Q(str);
        if (!str.equals(c().N())) {
            M(f1());
        }
        J0(str);
    }

    n I0() {
        return this.f58854o;
    }

    org.jsoup.nodes.m J(i0.h hVar, String str, boolean z11) {
        org.jsoup.nodes.b bVar = hVar.f58822g;
        if (bVar != null && !bVar.isEmpty()) {
            if (!z11) {
                this.f58925h.c(bVar);
            }
            if (bVar.n(this.f58925h) > 0) {
                i("Dropped duplicate attribute(s) in tag [%s]", hVar.f58820e);
            }
        }
        s sVarX = x(hVar.F(), hVar.f58820e, str, z11 ? q.f58934d : this.f58925h);
        return sVarX.m().equals("form") ? new org.jsoup.nodes.r(sVarX, null, bVar) : new org.jsoup.nodes.m(sVarX, null, bVar);
    }

    org.jsoup.nodes.m J0(String str) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.m mVarQ = q();
            if (mVarQ.M0(str, "http://www.w3.org/1999/xhtml")) {
                return mVarQ;
            }
        }
        return null;
    }

    n K() {
        if (this.f58860u.size() <= 0) {
            return null;
        }
        return this.f58860u.get(r0.size() - 1);
    }

    void K0(String... strArr) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.m mVarQ = q();
            if (aj0.t.g(mVarQ.N(), strArr) && "http://www.w3.org/1999/xhtml".equals(mVarQ.u1().l())) {
                return;
            }
        }
    }

    org.jsoup.nodes.m L0(String str) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.m mVarQ = q();
            if (mVarQ.F(str)) {
                return mVarQ;
            }
        }
        return null;
    }

    void M(n nVar) {
        if (this.f58918a.c().a()) {
            this.f58918a.c().add(new o(this.f58919b, "Unexpected %s token [%s] when in state [%s]", this.f58924g.r(), this.f58924g, nVar));
        }
    }

    n M0() {
        if (this.f58860u.size() <= 0) {
            return null;
        }
        return this.f58860u.remove(r0.size() - 1);
    }

    void N(boolean z11) {
        this.f58863x = z11;
    }

    int N0(org.jsoup.nodes.m mVar) {
        for (int i11 = 0; i11 < this.f58859t.size(); i11++) {
            if (mVar == this.f58859t.get(i11)) {
                return i11;
            }
        }
        return -1;
    }

    boolean O() {
        return this.f58863x;
    }

    boolean O0(i0 i0Var, n nVar) {
        return nVar.l(i0Var, this);
    }

    void P() {
        R(false);
    }

    void P0(org.jsoup.nodes.m mVar) {
        C(mVar);
        this.f58859t.add(mVar);
    }

    void Q(String str) {
        while (aj0.t.g(c().N(), I)) {
            if (str != null && d(str)) {
                return;
            } else {
                q();
            }
        }
    }

    void Q0(n nVar) {
        this.f58860u.add(nVar);
    }

    void R(boolean z11) {
        String[] strArr = z11 ? J : I;
        while ("http://www.w3.org/1999/xhtml".equals(c().u1().l()) && aj0.t.g(c().N(), strArr)) {
            q();
        }
    }

    void R0(org.jsoup.nodes.m mVar, int i11) {
        C(mVar);
        try {
            this.f58859t.add(i11, mVar);
        } catch (IndexOutOfBoundsException unused) {
            this.f58859t.add(mVar);
        }
    }

    org.jsoup.nodes.m S(String str) {
        for (int size = this.f58859t.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.m mVar = this.f58859t.get(size);
            if (mVar == null) {
                return null;
            }
            if (mVar.F(str)) {
                return mVar;
            }
        }
        return null;
    }

    void S0() {
        org.jsoup.nodes.m mVarA0;
        if (this.f58922e.size() > 256 || (mVarA0 = A0()) == null || G0(mVarA0)) {
            return;
        }
        int size = this.f58859t.size();
        int i11 = size - 12;
        if (i11 < 0) {
            i11 = 0;
        }
        boolean z11 = true;
        int i12 = size - 1;
        int i13 = i12;
        while (i13 != i11) {
            i13--;
            mVarA0 = this.f58859t.get(i13);
            if (mVarA0 == null || G0(mVarA0)) {
                z11 = false;
                break;
            }
        }
        while (true) {
            if (!z11) {
                i13++;
                mVarA0 = this.f58859t.get(i13);
            }
            zi0.b.i(mVarA0);
            org.jsoup.nodes.m mVar = new org.jsoup.nodes.m(x(mVarA0.J(), mVarA0.N(), f(), this.f58925h), null, mVarA0.i().clone());
            L(mVar);
            this.f58859t.set(i13, mVar);
            if (i13 == i12) {
                return;
            } else {
                z11 = false;
            }
        }
    }

    String T() {
        return this.f58923f;
    }

    void T0(org.jsoup.nodes.m mVar) {
        for (int size = this.f58859t.size() - 1; size >= 0; size--) {
            if (this.f58859t.get(size) == mVar) {
                this.f58859t.remove(size);
                return;
            }
        }
    }

    org.jsoup.nodes.f U() {
        return this.f58921d;
    }

    boolean U0(org.jsoup.nodes.m mVar) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            if (this.f58922e.get(size) == mVar) {
                this.f58922e.remove(size);
                m(mVar);
                return true;
            }
        }
        return false;
    }

    org.jsoup.nodes.r V() {
        return this.f58857r;
    }

    org.jsoup.nodes.m V0() {
        int size = this.f58859t.size();
        if (size > 0) {
            return this.f58859t.remove(size - 1);
        }
        return null;
    }

    org.jsoup.nodes.m W(String str) {
        int size = this.f58922e.size();
        int i11 = size - 1;
        int i12 = i11 >= 256 ? size - 257 : 0;
        while (i11 >= i12) {
            org.jsoup.nodes.m mVar = this.f58922e.get(i11);
            if (mVar.M0(str, "http://www.w3.org/1999/xhtml")) {
                return mVar;
            }
            i11--;
        }
        return null;
    }

    void W0(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        X0(this.f58859t, mVar, mVar2);
    }

    org.jsoup.nodes.m X() {
        return this.f58856q;
    }

    List<i0.c> Y() {
        return this.f58861v;
    }

    void Y0(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        X0(this.f58922e, mVar, mVar2);
    }

    ArrayList<org.jsoup.nodes.m> Z() {
        return this.f58922e;
    }

    void Z0() {
        if (!E0("body")) {
            this.f58922e.add(this.f58921d.C1());
        }
        h1(n.InBody);
    }

    boolean a0(String str) {
        return d0(str, F);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean a1() {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.m.a1():boolean");
    }

    @Override // org.jsoup.parser.o0
    List<org.jsoup.nodes.t> b() {
        org.jsoup.nodes.m mVar = this.f58858s;
        if (mVar == null) {
            return this.f58921d.o();
        }
        List<org.jsoup.nodes.t> listM0 = mVar.m0();
        if (!listM0.isEmpty()) {
            this.f58858s.e1(-1, listM0);
        }
        return this.f58858s.o();
    }

    boolean b0(String str) {
        return d0(str, E);
    }

    void b1() {
        this.f58861v.clear();
    }

    boolean c0(String str) {
        return d0(str, null);
    }

    void c1(org.jsoup.nodes.r rVar) {
        this.f58857r = rVar;
    }

    boolean d0(String str, String[] strArr) {
        return g0(str, B, strArr);
    }

    void d1(boolean z11) {
        this.f58864y = z11;
    }

    boolean e0(String[] strArr) {
        return h0(strArr, B, null);
    }

    void e1(org.jsoup.nodes.m mVar) {
        this.f58856q = mVar;
    }

    boolean f0(String str) {
        for (int size = this.f58922e.size() - 1; size >= 0; size--) {
            String strN = this.f58922e.get(size).N();
            if (strN.equals(str)) {
                return true;
            }
            if (!aj0.t.g(strN, H)) {
                return false;
            }
        }
        return false;
    }

    n f1() {
        return this.f58853n;
    }

    @Override // org.jsoup.parser.o0
    q g() {
        return q.f58933c;
    }

    int g1() {
        return this.f58860u.size();
    }

    void h1(n nVar) {
        this.f58853n = nVar;
    }

    boolean i0(String str) {
        return g0(str, G, null);
    }

    boolean i1(i0 i0Var) {
        if (this.f58922e.isEmpty()) {
            return true;
        }
        org.jsoup.nodes.m mVarC = c();
        String strL = mVarC.u1().l();
        if ("http://www.w3.org/1999/xhtml".equals(strL)) {
            return true;
        }
        if (x0(mVarC) && ((i0Var.n() && !"mglyph".equals(i0Var.e().f58820e) && !"malignmark".equals(i0Var.e().f58820e)) || i0Var.i())) {
            return true;
        }
        if ("http://www.w3.org/1998/Math/MathML".equals(strL) && mVarC.F("annotation-xml") && i0Var.n() && "svg".equals(i0Var.e().f58820e)) {
            return true;
        }
        if (v0(mVarC) && (i0Var.n() || i0Var.i())) {
            return true;
        }
        return i0Var.l();
    }

    @Override // org.jsoup.parser.o0
    protected void j(Reader reader, String str, r rVar) {
        super.j(reader, str, rVar);
        this.f58853n = n.Initial;
        this.f58854o = null;
        this.f58855p = false;
        this.f58856q = null;
        this.f58857r = null;
        this.f58858s = null;
        this.f58859t = new ArrayList<>();
        this.f58860u = new ArrayList<>();
        this.f58861v = new ArrayList();
        this.f58862w = new i0.g(this);
        this.f58863x = true;
        this.f58864y = false;
        this.f58865z = false;
    }

    void j0(i0.c cVar) {
        k0(cVar, c());
    }

    @Override // org.jsoup.parser.o0
    void k(org.jsoup.nodes.m mVar) {
        this.f58853n = n.Initial;
        this.f58865z = true;
        if (mVar != null) {
            String strN = mVar.N();
            this.f58858s = new org.jsoup.nodes.m(x(strN, strN, f(), this.f58925h), this.f58923f);
            if (mVar.R() != null) {
                this.f58921d.L1(mVar.R().K1());
            }
            strN.getClass();
            switch (strN) {
                case "template":
                    this.f58920c.x(n0.Data);
                    Q0(n.InTemplate);
                    break;
                case "script":
                    this.f58920c.x(n0.ScriptData);
                    break;
                case "plaintext":
                    this.f58920c.x(n0.PLAINTEXT);
                    break;
                default:
                    n0 n0VarQ = this.f58858s.u1().q();
                    if (n0VarQ == null) {
                        this.f58920c.x(n0.Data);
                        break;
                    } else {
                        this.f58920c.x(n0VarQ);
                        break;
                    }
                    break;
            }
            this.f58921d.w0(this.f58858s);
            u(this.f58858s);
            a1();
            while (mVar != null) {
                if (mVar instanceof org.jsoup.nodes.r) {
                    this.f58857r = (org.jsoup.nodes.r) mVar;
                    return;
                }
                mVar = mVar.T();
            }
        }
    }

    void k0(i0.c cVar, org.jsoup.nodes.m mVar) {
        String strU = cVar.u();
        org.jsoup.nodes.t cVar2 = cVar.h() ? new org.jsoup.nodes.c(strU) : mVar.u1().c(s.f58951m) ? new org.jsoup.nodes.e(strU) : new org.jsoup.nodes.z(strU);
        mVar.w0(cVar2);
        n(cVar2);
    }

    void l0(i0.d dVar) {
        org.jsoup.nodes.d dVar2 = new org.jsoup.nodes.d(dVar.u());
        c().w0(dVar2);
        n(dVar2);
    }

    org.jsoup.nodes.m m0(i0.h hVar) {
        org.jsoup.nodes.m mVarJ = J(hVar, "http://www.w3.org/1999/xhtml", false);
        L(mVarJ);
        if (hVar.E()) {
            s sVarU1 = mVarJ.u1();
            sVarU1.p();
            if (sVarU1.j() && (sVarU1.e() || sVarU1.k())) {
                this.f58920c.x(n0.Data);
                this.f58920c.n(this.f58862w.o().G(mVarJ.v1()));
                return mVarJ;
            }
            this.f58920c.t("Tag [%s] cannot be self-closing; not a void tag", sVarU1.m());
        }
        return mVarJ;
    }

    org.jsoup.nodes.m n0(i0.h hVar) {
        org.jsoup.nodes.m mVarJ = J(hVar, "http://www.w3.org/1999/xhtml", false);
        L(mVarJ);
        q();
        return mVarJ;
    }

    org.jsoup.nodes.m o0(i0.h hVar, String str) {
        org.jsoup.nodes.m mVarJ = J(hVar, str, true);
        L(mVarJ);
        if (hVar.E()) {
            mVarJ.u1().p();
            q();
        }
        return mVarJ;
    }

    org.jsoup.nodes.r p0(i0.h hVar, boolean z11, boolean z12) {
        org.jsoup.nodes.r rVar = (org.jsoup.nodes.r) J(hVar, "http://www.w3.org/1999/xhtml", false);
        if (!z12 || !E0("template")) {
            c1(rVar);
        }
        L(rVar);
        if (!z11) {
            q();
        }
        return rVar;
    }

    void q0(org.jsoup.nodes.t tVar) {
        org.jsoup.nodes.m mVarA;
        org.jsoup.nodes.m mVarW = W("table");
        boolean z11 = false;
        if (mVarW == null) {
            mVarA = this.f58922e.get(0);
        } else if (mVarW.T() != null) {
            mVarA = mVarW.T();
            z11 = true;
        } else {
            mVarA = A(mVarW);
        }
        if (!z11) {
            mVarA.w0(tVar);
        } else {
            zi0.b.i(mVarW);
            mVarW.E0(tVar);
        }
    }

    @Override // org.jsoup.parser.o0
    protected boolean r(i0 i0Var) {
        return (i1(i0Var) ? this.f58853n : n.ForeignContent).l(i0Var, this);
    }

    void r0() {
        this.f58859t.add(null);
    }

    void s0(org.jsoup.nodes.m mVar, org.jsoup.nodes.m mVar2) {
        int iLastIndexOf = this.f58922e.lastIndexOf(mVar);
        zi0.b.c(iLastIndexOf != -1);
        this.f58922e.add(iLastIndexOf + 1, mVar2);
    }

    boolean t0() {
        return this.f58864y;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f58924g + ", state=" + this.f58853n + ", currentElement=" + c() + '}';
    }

    boolean u0() {
        return this.f58865z;
    }

    boolean w0(org.jsoup.nodes.m mVar) {
        return F0(this.f58859t, mVar);
    }
}
