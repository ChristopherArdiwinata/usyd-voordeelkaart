package org.jsoup.parser;

import com.adjust.sdk.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import org.jsoup.nodes.f;
import org.jsoup.nodes.y;
import org.jsoup.parser.i0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: HtmlTreeBuilderState.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class n {
    public static final n Initial = new k("Initial", 0);
    public static final n BeforeHtml = new n("BeforeHtml", 1) { // from class: org.jsoup.parser.n.r
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            mVar.t("html");
            mVar.h1(n.BeforeHead);
            return mVar.r(i0Var);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.k()) {
                mVar.M(this);
                return false;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            if (i0Var.n() && i0Var.e().I().equals("html")) {
                mVar.m0(i0Var.e());
                mVar.h1(n.BeforeHead);
                return true;
            }
            if (i0Var.m() && aj0.t.g(i0Var.d().I(), z.f58893e)) {
                return m(i0Var, mVar);
            }
            if (!i0Var.m()) {
                return m(i0Var, mVar);
            }
            mVar.M(this);
            return false;
        }
    };
    public static final n BeforeHead = new n("BeforeHead", 2) { // from class: org.jsoup.parser.n.s
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k()) {
                mVar.M(this);
                return false;
            }
            if (i0Var.n() && i0Var.e().I().equals("html")) {
                return n.InBody.l(i0Var, mVar);
            }
            if (i0Var.n() && i0Var.e().I().equals("head")) {
                mVar.e1(mVar.m0(i0Var.e()));
                mVar.h1(n.InHead);
                return true;
            }
            if (i0Var.m() && aj0.t.g(i0Var.d().I(), z.f58893e)) {
                mVar.t("head");
                return mVar.r(i0Var);
            }
            if (i0Var.m()) {
                mVar.M(this);
                return false;
            }
            mVar.t("head");
            return mVar.r(i0Var);
        }
    };
    public static final n InHead = new n("InHead", 3) { // from class: org.jsoup.parser.n.t
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, o0 o0Var) {
            o0Var.s("head");
            return o0Var.r(i0Var);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            int i11 = q.f58888a[i0Var.f58808a.ordinal()];
            if (i11 == 1) {
                mVar.l0(i0Var.b());
            } else {
                if (i11 == 2) {
                    mVar.M(this);
                    return false;
                }
                if (i11 == 3) {
                    i0.h hVarE = i0Var.e();
                    String strI = hVarE.I();
                    if (strI.equals("html")) {
                        return n.InBody.l(i0Var, mVar);
                    }
                    if (aj0.t.g(strI, z.f58889a)) {
                        org.jsoup.nodes.m mVarN0 = mVar.n0(hVarE);
                        if (strI.equals("base") && mVarN0.B("href")) {
                            mVar.C0(mVarN0);
                        }
                    } else if (strI.equals(Constants.REFERRER_API_META)) {
                        mVar.n0(hVarE);
                    } else if (strI.equals(OTUXParamsKeys.OT_UX_TITLE) || aj0.t.g(strI, z.f58890b)) {
                        n.b(hVarE, mVar, mVar.y(hVarE).q());
                    } else if (strI.equals("noscript")) {
                        mVar.m0(hVarE);
                        mVar.h1(n.InHeadNoscript);
                    } else if (strI.equals("script")) {
                        mVar.f58920c.x(n0.ScriptData);
                        mVar.B0();
                        mVar.h1(n.Text);
                        mVar.m0(hVarE);
                    } else {
                        if (strI.equals("head")) {
                            mVar.M(this);
                            return false;
                        }
                        if (!strI.equals("template")) {
                            return m(i0Var, mVar);
                        }
                        mVar.m0(hVarE);
                        mVar.r0();
                        mVar.N(false);
                        n nVar = n.InTemplate;
                        mVar.h1(nVar);
                        mVar.Q0(nVar);
                    }
                } else {
                    if (i11 != 4) {
                        return m(i0Var, mVar);
                    }
                    String strI2 = i0Var.d().I();
                    if (strI2.equals("head")) {
                        mVar.q();
                        mVar.h1(n.AfterHead);
                    } else {
                        if (aj0.t.g(strI2, z.f58891c)) {
                            return m(i0Var, mVar);
                        }
                        if (!strI2.equals("template")) {
                            mVar.M(this);
                            return false;
                        }
                        if (mVar.E0(strI2)) {
                            mVar.R(true);
                            if (!mVar.d(strI2)) {
                                mVar.M(this);
                            }
                            mVar.J0(strI2);
                            mVar.D();
                            mVar.M0();
                            mVar.a1();
                        } else {
                            mVar.M(this);
                        }
                    }
                }
            }
            return true;
        }
    };
    public static final n InHeadNoscript = new n("InHeadNoscript", 4) { // from class: org.jsoup.parser.n.u
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            mVar.M(this);
            mVar.j0(new i0.c().t(i0Var.toString()));
            return true;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.k()) {
                mVar.M(this);
                return true;
            }
            if (i0Var.n() && i0Var.e().I().equals("html")) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (i0Var.m() && i0Var.d().I().equals("noscript")) {
                mVar.q();
                mVar.h1(n.InHead);
                return true;
            }
            if (n.j(i0Var) || i0Var.j() || (i0Var.n() && aj0.t.g(i0Var.e().I(), z.f58894f))) {
                return mVar.O0(i0Var, n.InHead);
            }
            if (i0Var.m() && i0Var.d().I().equals("br")) {
                return m(i0Var, mVar);
            }
            if ((!i0Var.n() || !aj0.t.g(i0Var.e().I(), z.I)) && !i0Var.m()) {
                return m(i0Var, mVar);
            }
            mVar.M(this);
            return false;
        }
    };
    public static final n AfterHead = new n("AfterHead", 5) { // from class: org.jsoup.parser.n.v
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            mVar.t("body");
            mVar.N(true);
            return mVar.r(i0Var);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k()) {
                mVar.M(this);
                return true;
            }
            if (!i0Var.n()) {
                if (!i0Var.m()) {
                    m(i0Var, mVar);
                    return true;
                }
                String strI = i0Var.d().I();
                if (aj0.t.g(strI, z.f58892d)) {
                    m(i0Var, mVar);
                    return true;
                }
                if (strI.equals("template")) {
                    mVar.O0(i0Var, n.InHead);
                    return true;
                }
                mVar.M(this);
                return false;
            }
            i0.h hVarE = i0Var.e();
            String strI2 = hVarE.I();
            if (strI2.equals("html")) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (strI2.equals("body")) {
                mVar.m0(hVarE);
                mVar.N(false);
                mVar.h1(n.InBody);
                return true;
            }
            if (strI2.equals("frameset")) {
                mVar.m0(hVarE);
                mVar.h1(n.InFrameset);
                return true;
            }
            if (!aj0.t.g(strI2, z.f58895g)) {
                if (strI2.equals("head")) {
                    mVar.M(this);
                    return false;
                }
                m(i0Var, mVar);
                return true;
            }
            mVar.M(this);
            org.jsoup.nodes.m mVarX = mVar.X();
            mVar.u(mVarX);
            mVar.O0(i0Var, n.InHead);
            mVar.U0(mVarX);
            return true;
        }
    };
    public static final n InBody = new n("InBody", 6) { // from class: org.jsoup.parser.n.w
        private static final int MaxStackScan = 24;

        {
            k kVar = null;
        }

        private boolean n(i0 i0Var, org.jsoup.parser.m mVar) {
            i0.g gVarD;
            String strI;
            gVarD = i0Var.d();
            strI = gVarD.I();
            strI.getClass();
            switch (strI) {
                case "template":
                    mVar.O0(i0Var, n.InHead);
                    return true;
                case "p":
                    if (!mVar.a0(strI)) {
                        mVar.M(this);
                        mVar.t(strI);
                        return mVar.r(gVarD);
                    }
                    mVar.Q(strI);
                    if (!mVar.d(strI)) {
                        mVar.M(this);
                    }
                    mVar.J0(strI);
                    return true;
                case "br":
                    mVar.M(this);
                    mVar.t("br");
                    return false;
                case "dd":
                case "dt":
                    if (!mVar.c0(strI)) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.Q(strI);
                    if (!mVar.d(strI)) {
                        mVar.M(this);
                    }
                    mVar.J0(strI);
                    return true;
                case "h1":
                case "h2":
                case "h3":
                case "h4":
                case "h5":
                case "h6":
                    String[] strArr = z.f58897i;
                    if (!mVar.e0(strArr)) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.Q(strI);
                    if (!mVar.d(strI)) {
                        mVar.M(this);
                    }
                    mVar.K0(strArr);
                    return true;
                case "li":
                    if (!mVar.b0(strI)) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.Q(strI);
                    if (!mVar.d(strI)) {
                        mVar.M(this);
                    }
                    mVar.J0(strI);
                    return true;
                case "body":
                    if (!mVar.c0("body")) {
                        mVar.M(this);
                        return false;
                    }
                    if (mVar.H0(z.f58905q)) {
                        mVar.M(this);
                    }
                    mVar.z(mVar.W("body"), false);
                    mVar.h1(n.AfterBody);
                    return true;
                case "form":
                    if (!mVar.E0("template")) {
                        org.jsoup.nodes.r rVarV = mVar.V();
                        mVar.c1(null);
                        if (rVarV == null || !mVar.c0(strI)) {
                            mVar.M(this);
                            return false;
                        }
                        mVar.P();
                        if (!mVar.d(strI)) {
                            mVar.M(this);
                        }
                        mVar.U0(rVarV);
                    } else {
                        if (!mVar.c0(strI)) {
                            mVar.M(this);
                            return false;
                        }
                        mVar.P();
                        if (!mVar.d(strI)) {
                            mVar.M(this);
                        }
                        mVar.J0(strI);
                    }
                    return true;
                case "html":
                    if (!mVar.E0("body")) {
                        mVar.M(this);
                        return false;
                    }
                    if (mVar.H0(z.f58905q)) {
                        mVar.M(this);
                    }
                    mVar.h1(n.AfterBody);
                    return mVar.r(i0Var);
                case "span":
                case "sarcasm":
                    return m(i0Var, mVar);
                default:
                    if (aj0.t.g(strI, z.f58906r)) {
                        return o(i0Var, mVar);
                    }
                    if (aj0.t.g(strI, z.f58904p)) {
                        if (!mVar.c0(strI)) {
                            mVar.M(this);
                            return false;
                        }
                        mVar.P();
                        if (!mVar.d(strI)) {
                            mVar.M(this);
                        }
                        mVar.J0(strI);
                    } else {
                        if (!aj0.t.g(strI, z.f58900l)) {
                            return m(i0Var, mVar);
                        }
                        if (!mVar.c0("name")) {
                            if (!mVar.c0(strI)) {
                                mVar.M(this);
                                return false;
                            }
                            mVar.P();
                            if (!mVar.d(strI)) {
                                mVar.M(this);
                            }
                            mVar.J0(strI);
                            mVar.D();
                        }
                    }
                    return true;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x00dd, code lost:
        
            r16 = r4 == true ? 1 : 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x013e, code lost:
        
            r19.M(r17);
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v2, types: [int] */
        /* JADX WARN: Type inference failed for: r10v3, types: [int] */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r19v0, types: [org.jsoup.parser.m, org.jsoup.parser.o0] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v14 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r6v10, types: [org.jsoup.nodes.m] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean o(org.jsoup.parser.i0 r18, org.jsoup.parser.m r19) {
            /*
                Method dump skipped, instruction units count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.n.w.o(org.jsoup.parser.i0, org.jsoup.parser.m):boolean");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:4:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean p(org.jsoup.parser.i0 r20, org.jsoup.parser.m r21) {
            /*
                Method dump skipped, instruction units count: 2148
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.n.w.p(org.jsoup.parser.i0, org.jsoup.parser.m):boolean");
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            switch (q.f58888a[i0Var.f58808a.ordinal()]) {
                case 1:
                    mVar.l0(i0Var.b());
                    return true;
                case 2:
                    mVar.M(this);
                    return false;
                case 3:
                    return p(i0Var, mVar);
                case 4:
                    return n(i0Var, mVar);
                case 5:
                    i0.c cVarA = i0Var.a();
                    if (cVarA.u().equals(n.nullString)) {
                        mVar.M(this);
                        return false;
                    }
                    if (mVar.O() && n.j(cVarA)) {
                        mVar.S0();
                        mVar.j0(cVarA);
                        return true;
                    }
                    mVar.S0();
                    mVar.j0(cVarA);
                    mVar.N(false);
                    return true;
                case 6:
                    if (mVar.g1() > 0) {
                        return mVar.O0(i0Var, n.InTemplate);
                    }
                    if (!mVar.H0(z.f58905q)) {
                        return true;
                    }
                    mVar.M(this);
                    return true;
                default:
                    zi0.b.l("Unexpected state: " + i0Var.f58808a);
                    return true;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean m(org.jsoup.parser.i0 r7, org.jsoup.parser.m r8) {
            /*
                r6 = this;
                org.jsoup.parser.i0$g r7 = r7.d()
                java.lang.String r7 = r7.f58820e
                java.util.ArrayList r0 = r8.Z()
                org.jsoup.nodes.m r1 = r8.W(r7)
                r2 = 0
                if (r1 != 0) goto L15
                r8.M(r6)
                return r2
            L15:
                int r1 = r0.size()
                r3 = 1
                int r1 = r1 - r3
            L1b:
                if (r1 < 0) goto L46
                java.lang.Object r4 = r0.get(r1)
                org.jsoup.nodes.m r4 = (org.jsoup.nodes.m) r4
                boolean r5 = r4.F(r7)
                if (r5 == 0) goto L39
                r8.Q(r7)
                boolean r0 = r8.d(r7)
                if (r0 != 0) goto L35
                r8.M(r6)
            L35:
                r8.J0(r7)
                goto L46
            L39:
                boolean r4 = org.jsoup.parser.m.z0(r4)
                if (r4 == 0) goto L43
                r8.M(r6)
                return r2
            L43:
                int r1 = r1 + (-1)
                goto L1b
            L46:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.n.w.m(org.jsoup.parser.i0, org.jsoup.parser.m):boolean");
        }
    };
    public static final n Text = new n("Text", 7) { // from class: org.jsoup.parser.n.x
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.i()) {
                mVar.j0(i0Var.a());
                return true;
            }
            if (!i0Var.l()) {
                if (!i0Var.m()) {
                    return true;
                }
                mVar.q();
                mVar.h1(mVar.I0());
                return true;
            }
            mVar.M(this);
            mVar.q();
            mVar.h1(mVar.I0());
            if (mVar.f1() == n.Text) {
                mVar.h1(n.InBody);
            }
            return mVar.r(i0Var);
        }
    };
    public static final n InTable = new n("InTable", 8) { // from class: org.jsoup.parser.n.y
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.i() && aj0.t.g(mVar.c().N(), z.A)) {
                mVar.b1();
                mVar.B0();
                mVar.h1(n.InTableText);
                return mVar.r(i0Var);
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k()) {
                mVar.M(this);
                return false;
            }
            if (!i0Var.n()) {
                if (!i0Var.m()) {
                    if (!i0Var.l()) {
                        return m(i0Var, mVar);
                    }
                    if (mVar.d("html")) {
                        mVar.M(this);
                    }
                    return true;
                }
                String strI = i0Var.d().I();
                if (strI.equals("table")) {
                    if (!mVar.i0(strI)) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.J0("table");
                    mVar.a1();
                } else {
                    if (aj0.t.g(strI, z.f58914z)) {
                        mVar.M(this);
                        return false;
                    }
                    if (!strI.equals("template")) {
                        return m(i0Var, mVar);
                    }
                    mVar.O0(i0Var, n.InHead);
                }
                return true;
            }
            i0.h hVarE = i0Var.e();
            String strI2 = hVarE.I();
            if (strI2.equals("caption")) {
                mVar.G();
                mVar.r0();
                mVar.m0(hVarE);
                mVar.h1(n.InCaption);
            } else if (strI2.equals("colgroup")) {
                mVar.G();
                mVar.m0(hVarE);
                mVar.h1(n.InColumnGroup);
            } else {
                if (strI2.equals("col")) {
                    mVar.G();
                    mVar.t("colgroup");
                    return mVar.r(i0Var);
                }
                if (aj0.t.g(strI2, z.f58907s)) {
                    mVar.G();
                    mVar.m0(hVarE);
                    mVar.h1(n.InTableBody);
                } else {
                    if (aj0.t.g(strI2, z.f58908t)) {
                        mVar.G();
                        mVar.t("tbody");
                        return mVar.r(i0Var);
                    }
                    if (strI2.equals("table")) {
                        mVar.M(this);
                        if (!mVar.i0(strI2)) {
                            return false;
                        }
                        mVar.J0(strI2);
                        if (mVar.a1()) {
                            return mVar.r(i0Var);
                        }
                        mVar.m0(hVarE);
                        return true;
                    }
                    if (aj0.t.g(strI2, z.f58909u)) {
                        return mVar.O0(i0Var, n.InHead);
                    }
                    if (strI2.equals("input")) {
                        if (!hVarE.D() || !hVarE.f58822g.o("type").equalsIgnoreCase("hidden")) {
                            return m(i0Var, mVar);
                        }
                        mVar.n0(hVarE);
                    } else {
                        if (!strI2.equals("form")) {
                            return m(i0Var, mVar);
                        }
                        mVar.M(this);
                        if (mVar.V() != null || mVar.E0("template")) {
                            return false;
                        }
                        mVar.p0(hVarE, false, false);
                    }
                }
            }
            return true;
        }

        boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            mVar.M(this);
            mVar.d1(true);
            mVar.O0(i0Var, n.InBody);
            mVar.d1(false);
            return true;
        }
    };
    public static final n InTableText = new n("InTableText", 9) { // from class: org.jsoup.parser.n.a
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.f58808a == i0.j.Character) {
                i0.c cVarA = i0Var.a();
                if (cVarA.u().equals(n.nullString)) {
                    mVar.M(this);
                    return false;
                }
                mVar.B(cVarA);
                return true;
            }
            if (mVar.Y().size() > 0) {
                i0 i0Var2 = mVar.f58924g;
                for (i0.c cVar : mVar.Y()) {
                    mVar.f58924g = cVar;
                    if (n.j(cVar)) {
                        mVar.j0(cVar);
                    } else {
                        mVar.M(this);
                        if (aj0.t.g(mVar.c().N(), z.A)) {
                            mVar.d1(true);
                            mVar.O0(cVar, n.InBody);
                            mVar.d1(false);
                        } else {
                            mVar.O0(cVar, n.InBody);
                        }
                    }
                }
                mVar.f58924g = i0Var2;
                mVar.b1();
            }
            mVar.h1(mVar.I0());
            return mVar.r(i0Var);
        }
    };
    public static final n InCaption = new n("InCaption", 10) { // from class: org.jsoup.parser.n.b
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.m() && i0Var.d().I().equals("caption")) {
                if (!mVar.i0("caption")) {
                    mVar.M(this);
                    return false;
                }
                mVar.P();
                if (!mVar.d("caption")) {
                    mVar.M(this);
                }
                mVar.J0("caption");
                mVar.D();
                mVar.h1(n.InTable);
                return true;
            }
            if ((!i0Var.n() || !aj0.t.g(i0Var.e().I(), z.f58913y)) && (!i0Var.m() || !i0Var.d().I().equals("table"))) {
                if (!i0Var.m() || !aj0.t.g(i0Var.d().I(), z.J)) {
                    return mVar.O0(i0Var, n.InBody);
                }
                mVar.M(this);
                return false;
            }
            if (!mVar.i0("caption")) {
                mVar.M(this);
                return false;
            }
            mVar.R(false);
            if (!mVar.d("caption")) {
                mVar.M(this);
            }
            mVar.J0("caption");
            mVar.D();
            n nVar = n.InTable;
            mVar.h1(nVar);
            nVar.l(i0Var, mVar);
            return true;
        }
    };
    public static final n InColumnGroup = new n("InColumnGroup", 11) { // from class: org.jsoup.parser.n.c
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            if (!mVar.d("colgroup")) {
                mVar.M(this);
                return false;
            }
            mVar.q();
            mVar.h1(n.InTable);
            mVar.r(i0Var);
            return true;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            i0.h hVarE;
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            int i11 = q.f58888a[i0Var.f58808a.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    mVar.M(this);
                } else if (i11 == 3) {
                    hVarE = i0Var.e();
                    String strI = hVarE.I();
                    strI.getClass();
                    switch (strI) {
                        case "template":
                            mVar.O0(i0Var, n.InHead);
                            break;
                        case "col":
                            mVar.n0(hVarE);
                            break;
                        case "html":
                            return mVar.O0(i0Var, n.InBody);
                        default:
                            return m(i0Var, mVar);
                    }
                } else {
                    if (i11 != 4) {
                        if (i11 != 6) {
                            return m(i0Var, mVar);
                        }
                        if (mVar.d("html")) {
                            return true;
                        }
                        return m(i0Var, mVar);
                    }
                    String strI2 = i0Var.d().I();
                    strI2.getClass();
                    if (strI2.equals("template")) {
                        mVar.O0(i0Var, n.InHead);
                    } else {
                        if (!strI2.equals("colgroup")) {
                            return m(i0Var, mVar);
                        }
                        if (!mVar.d(strI2)) {
                            mVar.M(this);
                            return false;
                        }
                        mVar.q();
                        mVar.h1(n.InTable);
                    }
                }
            } else {
                mVar.l0(i0Var.b());
            }
            return true;
        }
    };
    public static final n InTableBody = new n("InTableBody", 12) { // from class: org.jsoup.parser.n.d
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            return mVar.O0(i0Var, n.InTable);
        }

        private boolean n(i0 i0Var, org.jsoup.parser.m mVar) {
            if (!mVar.i0("tbody") && !mVar.i0("thead") && !mVar.c0("tfoot")) {
                mVar.M(this);
                return false;
            }
            mVar.F();
            mVar.s(mVar.c().N());
            return mVar.r(i0Var);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            int i11 = q.f58888a[i0Var.f58808a.ordinal()];
            if (i11 == 3) {
                i0.h hVarE = i0Var.e();
                String strI = hVarE.I();
                if (strI.equals("tr")) {
                    mVar.F();
                    mVar.m0(hVarE);
                    mVar.h1(n.InRow);
                    return true;
                }
                if (!aj0.t.g(strI, z.f58910v)) {
                    return aj0.t.g(strI, z.B) ? n(i0Var, mVar) : m(i0Var, mVar);
                }
                mVar.M(this);
                mVar.t("tr");
                return mVar.r(hVarE);
            }
            if (i11 != 4) {
                return m(i0Var, mVar);
            }
            String strI2 = i0Var.d().I();
            if (!aj0.t.g(strI2, z.H)) {
                if (strI2.equals("table")) {
                    return n(i0Var, mVar);
                }
                if (!aj0.t.g(strI2, z.C)) {
                    return m(i0Var, mVar);
                }
                mVar.M(this);
                return false;
            }
            if (!mVar.i0(strI2)) {
                mVar.M(this);
                return false;
            }
            mVar.F();
            mVar.q();
            mVar.h1(n.InTable);
            return true;
        }
    };
    public static final n InRow = new n("InRow", 13) { // from class: org.jsoup.parser.n.e
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            return mVar.O0(i0Var, n.InTable);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.n()) {
                i0.h hVarE = i0Var.e();
                String strI = hVarE.I();
                if (aj0.t.g(strI, z.f58910v)) {
                    mVar.H();
                    mVar.m0(hVarE);
                    mVar.h1(n.InCell);
                    mVar.r0();
                    return true;
                }
                if (!aj0.t.g(strI, z.D)) {
                    return m(i0Var, mVar);
                }
                if (!mVar.i0("tr")) {
                    mVar.M(this);
                    return false;
                }
                mVar.H();
                mVar.q();
                mVar.h1(n.InTableBody);
                return mVar.r(i0Var);
            }
            if (!i0Var.m()) {
                return m(i0Var, mVar);
            }
            String strI2 = i0Var.d().I();
            if (strI2.equals("tr")) {
                if (!mVar.i0(strI2)) {
                    mVar.M(this);
                    return false;
                }
                mVar.H();
                mVar.q();
                mVar.h1(n.InTableBody);
                return true;
            }
            if (strI2.equals("table")) {
                if (!mVar.i0("tr")) {
                    mVar.M(this);
                    return false;
                }
                mVar.H();
                mVar.q();
                mVar.h1(n.InTableBody);
                return mVar.r(i0Var);
            }
            if (!aj0.t.g(strI2, z.f58907s)) {
                if (!aj0.t.g(strI2, z.E)) {
                    return m(i0Var, mVar);
                }
                mVar.M(this);
                return false;
            }
            if (!mVar.i0(strI2)) {
                mVar.M(this);
                return false;
            }
            if (!mVar.i0("tr")) {
                return false;
            }
            mVar.H();
            mVar.q();
            mVar.h1(n.InTableBody);
            return mVar.r(i0Var);
        }
    };
    public static final n InCell = new n("InCell", 14) { // from class: org.jsoup.parser.n.f
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            return mVar.O0(i0Var, n.InBody);
        }

        private void n(org.jsoup.parser.m mVar) {
            if (mVar.i0("td")) {
                mVar.s("td");
            } else {
                mVar.s("th");
            }
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (!i0Var.m()) {
                if (!i0Var.n() || !aj0.t.g(i0Var.e().I(), z.f58913y)) {
                    return m(i0Var, mVar);
                }
                if (mVar.i0("td") || mVar.i0("th")) {
                    n(mVar);
                    return mVar.r(i0Var);
                }
                mVar.M(this);
                return false;
            }
            String strI = i0Var.d().I();
            if (!aj0.t.g(strI, z.f58910v)) {
                if (aj0.t.g(strI, z.f58911w)) {
                    mVar.M(this);
                    return false;
                }
                if (!aj0.t.g(strI, z.f58912x)) {
                    return m(i0Var, mVar);
                }
                if (mVar.i0(strI)) {
                    n(mVar);
                    return mVar.r(i0Var);
                }
                mVar.M(this);
                return false;
            }
            if (!mVar.i0(strI)) {
                mVar.M(this);
                mVar.h1(n.InRow);
                return false;
            }
            mVar.P();
            if (!mVar.d(strI)) {
                mVar.M(this);
            }
            mVar.J0(strI);
            mVar.D();
            mVar.h1(n.InRow);
            return true;
        }
    };
    public static final n InSelect = new n("InSelect", 15) { // from class: org.jsoup.parser.n.g
        {
            k kVar = null;
        }

        private boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            mVar.M(this);
            return false;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            String strI;
            switch (q.f58888a[i0Var.f58808a.ordinal()]) {
                case 1:
                    mVar.l0(i0Var.b());
                    return true;
                case 2:
                    mVar.M(this);
                    return false;
                case 3:
                    i0.h hVarE = i0Var.e();
                    String strI2 = hVarE.I();
                    if (strI2.equals("html")) {
                        return mVar.O0(hVarE, n.InBody);
                    }
                    if (strI2.equals("option")) {
                        if (mVar.d("option")) {
                            mVar.s("option");
                        }
                        mVar.m0(hVarE);
                    } else {
                        if (!strI2.equals("optgroup")) {
                            if (strI2.equals("select")) {
                                mVar.M(this);
                                return mVar.s("select");
                            }
                            if (!aj0.t.g(strI2, z.F)) {
                                return (strI2.equals("script") || strI2.equals("template")) ? mVar.O0(i0Var, n.InHead) : m(i0Var, mVar);
                            }
                            mVar.M(this);
                            if (!mVar.f0("select")) {
                                return false;
                            }
                            do {
                                mVar.J0("select");
                                mVar.a1();
                            } while (mVar.f0("select"));
                            return mVar.r(hVarE);
                        }
                        if (mVar.d("option")) {
                            mVar.s("option");
                        }
                        if (mVar.d("optgroup")) {
                            mVar.s("optgroup");
                        }
                        mVar.m0(hVarE);
                    }
                    return true;
                case 4:
                    strI = i0Var.d().I();
                    strI.getClass();
                    switch (strI) {
                        case "template":
                            return mVar.O0(i0Var, n.InHead);
                        case "option":
                            if (mVar.d("option")) {
                                mVar.q();
                            } else {
                                mVar.M(this);
                            }
                            return true;
                        case "select":
                            if (!mVar.f0(strI)) {
                                mVar.M(this);
                                return false;
                            }
                            mVar.J0(strI);
                            mVar.a1();
                            return true;
                        case "optgroup":
                            if (mVar.d("option") && mVar.A(mVar.c()) != null && mVar.A(mVar.c()).F("optgroup")) {
                                mVar.s("option");
                            }
                            if (mVar.d("optgroup")) {
                                mVar.q();
                            } else {
                                mVar.M(this);
                            }
                            return true;
                        default:
                            return m(i0Var, mVar);
                    }
                case 5:
                    i0.c cVarA = i0Var.a();
                    if (cVarA.u().equals(n.nullString)) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.j0(cVarA);
                    return true;
                case 6:
                    if (!mVar.d("html")) {
                        mVar.M(this);
                    }
                    return true;
                default:
                    return m(i0Var, mVar);
            }
        }
    };
    public static final n InSelectInTable = new n("InSelectInTable", 16) { // from class: org.jsoup.parser.n.h
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.n() && aj0.t.g(i0Var.e().I(), z.G)) {
                mVar.M(this);
                mVar.J0("select");
                mVar.a1();
                return mVar.r(i0Var);
            }
            if (!i0Var.m() || !aj0.t.g(i0Var.d().I(), z.G)) {
                return mVar.O0(i0Var, n.InSelect);
            }
            mVar.M(this);
            if (!mVar.i0(i0Var.d().I())) {
                return false;
            }
            mVar.J0("select");
            mVar.a1();
            return mVar.r(i0Var);
        }
    };
    public static final n InTemplate = new n("InTemplate", 17) { // from class: org.jsoup.parser.n.i
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            switch (q.f58888a[i0Var.f58808a.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    mVar.O0(i0Var, n.InBody);
                    return true;
                case 3:
                    String strI = i0Var.e().I();
                    if (aj0.t.g(strI, z.K)) {
                        mVar.O0(i0Var, n.InHead);
                        return true;
                    }
                    if (aj0.t.g(strI, z.L)) {
                        mVar.M0();
                        n nVar = n.InTable;
                        mVar.Q0(nVar);
                        mVar.h1(nVar);
                        return mVar.r(i0Var);
                    }
                    if (strI.equals("col")) {
                        mVar.M0();
                        n nVar2 = n.InColumnGroup;
                        mVar.Q0(nVar2);
                        mVar.h1(nVar2);
                        return mVar.r(i0Var);
                    }
                    if (strI.equals("tr")) {
                        mVar.M0();
                        n nVar3 = n.InTableBody;
                        mVar.Q0(nVar3);
                        mVar.h1(nVar3);
                        return mVar.r(i0Var);
                    }
                    if (strI.equals("td") || strI.equals("th")) {
                        mVar.M0();
                        n nVar4 = n.InRow;
                        mVar.Q0(nVar4);
                        mVar.h1(nVar4);
                        return mVar.r(i0Var);
                    }
                    mVar.M0();
                    n nVar5 = n.InBody;
                    mVar.Q0(nVar5);
                    mVar.h1(nVar5);
                    return mVar.r(i0Var);
                case 4:
                    if (i0Var.d().I().equals("template")) {
                        mVar.O0(i0Var, n.InHead);
                        return true;
                    }
                    mVar.M(this);
                    return false;
                case 6:
                    if (!mVar.E0("template")) {
                        return true;
                    }
                    mVar.M(this);
                    mVar.J0("template");
                    mVar.D();
                    mVar.M0();
                    mVar.a1();
                    if (mVar.f1() == n.InTemplate || mVar.g1() >= 12) {
                        return true;
                    }
                    return mVar.r(i0Var);
                default:
                    zi0.b.l("Unexpected state: " + i0Var.f58808a);
                    return true;
            }
        }
    };
    public static final n AfterBody = new n("AfterBody", 18) { // from class: org.jsoup.parser.n.j
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            org.jsoup.nodes.m mVarW = mVar.W("html");
            if (n.j(i0Var)) {
                if (mVarW != null) {
                    mVar.k0(i0Var.a(), mVarW);
                    return true;
                }
                mVar.O0(i0Var, n.InBody);
                return true;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k()) {
                mVar.M(this);
                return false;
            }
            if (i0Var.n() && i0Var.e().I().equals("html")) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (!i0Var.m() || !i0Var.d().I().equals("html")) {
                if (i0Var.l()) {
                    return true;
                }
                mVar.M(this);
                mVar.Z0();
                return mVar.r(i0Var);
            }
            if (mVar.u0()) {
                mVar.M(this);
                return false;
            }
            if (mVarW != null) {
                mVar.z(mVarW, false);
            }
            mVar.h1(n.AfterAfterBody);
            return true;
        }
    };
    public static final n InFrameset = new n("InFrameset", 19) { // from class: org.jsoup.parser.n.l
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            i0.h hVarE;
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
            } else if (i0Var.j()) {
                mVar.l0(i0Var.b());
            } else {
                if (i0Var.k()) {
                    mVar.M(this);
                    return false;
                }
                if (i0Var.n()) {
                    hVarE = i0Var.e();
                    String strI = hVarE.I();
                    strI.getClass();
                    switch (strI) {
                        case "frameset":
                            mVar.m0(hVarE);
                            break;
                        case "html":
                            return mVar.O0(hVarE, n.InBody);
                        case "frame":
                            mVar.n0(hVarE);
                            break;
                        case "noframes":
                            return mVar.O0(hVarE, n.InHead);
                        default:
                            mVar.M(this);
                            return false;
                    }
                } else if (i0Var.m() && i0Var.d().I().equals("frameset")) {
                    if (mVar.d("html")) {
                        mVar.M(this);
                        return false;
                    }
                    mVar.q();
                    if (!mVar.u0() && !mVar.d("frameset")) {
                        mVar.h1(n.AfterFrameset);
                    }
                } else {
                    if (!i0Var.l()) {
                        mVar.M(this);
                        return false;
                    }
                    if (!mVar.d("html")) {
                        mVar.M(this);
                    }
                }
            }
            return true;
        }
    };
    public static final n AfterFrameset = new n("AfterFrameset", 20) { // from class: org.jsoup.parser.n.m
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (n.j(i0Var)) {
                mVar.j0(i0Var.a());
                return true;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k()) {
                mVar.M(this);
                return false;
            }
            if (i0Var.n() && i0Var.e().I().equals("html")) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (i0Var.m() && i0Var.d().I().equals("html")) {
                mVar.h1(n.AfterAfterFrameset);
                return true;
            }
            if (i0Var.n() && i0Var.e().I().equals("noframes")) {
                return mVar.O0(i0Var, n.InHead);
            }
            if (i0Var.l()) {
                return true;
            }
            mVar.M(this);
            return false;
        }
    };
    public static final n AfterAfterBody = new n("AfterAfterBody", 21) { // from class: org.jsoup.parser.n.n
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k() || (i0Var.n() && i0Var.e().I().equals("html"))) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (n.j(i0Var)) {
                mVar.k0(i0Var.a(), mVar.U());
                return true;
            }
            if (i0Var.l()) {
                return true;
            }
            mVar.M(this);
            mVar.Z0();
            return mVar.r(i0Var);
        }
    };
    public static final n AfterAfterFrameset = new n("AfterAfterFrameset", 22) { // from class: org.jsoup.parser.n.o
        {
            k kVar = null;
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
                return true;
            }
            if (i0Var.k() || n.j(i0Var) || (i0Var.n() && i0Var.e().I().equals("html"))) {
                return mVar.O0(i0Var, n.InBody);
            }
            if (i0Var.l()) {
                return true;
            }
            if (i0Var.n() && i0Var.e().I().equals("noframes")) {
                return mVar.O0(i0Var, n.InHead);
            }
            mVar.M(this);
            return false;
        }
    };
    public static final n ForeignContent = new n("ForeignContent", 23) { // from class: org.jsoup.parser.n.p
        {
            k kVar = null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            switch (q.f58888a[i0Var.f58808a.ordinal()]) {
                case 1:
                    mVar.l0(i0Var.b());
                    return true;
                case 2:
                    mVar.M(this);
                    return true;
                case 3:
                    i0.h hVarE = i0Var.e();
                    if (aj0.t.f(hVarE.f58820e, z.M)) {
                        return m(i0Var, mVar);
                    }
                    if (hVarE.f58820e.equals("font") && (hVarE.C("color") || hVarE.C("face") || hVarE.C("size"))) {
                        return m(i0Var, mVar);
                    }
                    String strL = mVar.c().u1().l();
                    mVar.o0(hVarE, strL);
                    n0 n0VarQ = mVar.x(hVarE.f58819d.h(), hVarE.f58820e, strL, mVar.f58925h).q();
                    if (n0VarQ != null) {
                        if (hVarE.f58820e.equals("script")) {
                            mVar.f58920c.x(n0.ScriptData);
                        } else {
                            mVar.f58920c.x(n0VarQ);
                        }
                    }
                    return true;
                case 4:
                    i0.g gVarD = i0Var.d();
                    if (gVarD.f58820e.equals("br") || gVarD.f58820e.equals("p")) {
                        return m(i0Var, mVar);
                    }
                    if (gVarD.f58820e.equals("script") && mVar.e("script", "http://www.w3.org/2000/svg")) {
                        mVar.q();
                        return true;
                    }
                    ArrayList<org.jsoup.nodes.m> arrayListZ = mVar.Z();
                    if (arrayListZ.isEmpty()) {
                        zi0.b.l("Stack unexpectedly empty");
                    }
                    int size = arrayListZ.size() - 1;
                    org.jsoup.nodes.m mVar2 = arrayListZ.get(size);
                    if (!mVar2.F(gVarD.f58820e)) {
                        mVar.M(this);
                    }
                    while (size != 0) {
                        if (mVar2.F(gVarD.f58820e)) {
                            mVar.L0(mVar2.N());
                            return true;
                        }
                        size--;
                        mVar2 = arrayListZ.get(size);
                        if (mVar2.u1().l().equals("http://www.w3.org/1999/xhtml")) {
                            return m(i0Var, mVar);
                        }
                    }
                    return true;
                case 5:
                    i0.c cVarA = i0Var.a();
                    if (cVarA.u().equals(n.nullString)) {
                        mVar.M(this);
                    } else if (n.j(cVarA)) {
                        mVar.j0(cVarA);
                    } else {
                        mVar.j0(cVarA);
                        mVar.N(false);
                    }
                    return true;
                case 6:
                    return true;
                default:
                    zi0.b.l("Unexpected state: " + i0Var.f58808a);
                    return true;
            }
        }

        boolean m(i0 i0Var, org.jsoup.parser.m mVar) {
            return mVar.f1().l(i0Var, mVar);
        }
    };
    private static final /* synthetic */ n[] $VALUES = a();
    private static final String nullString = String.valueOf((char) 0);

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    enum k extends n {
        k(String str, int i11) {
            super(str, i11, null);
        }

        @Override // org.jsoup.parser.n
        boolean l(i0 i0Var, org.jsoup.parser.m mVar) {
            if (n.j(i0Var)) {
                return true;
            }
            if (i0Var.j()) {
                mVar.l0(i0Var.b());
            } else {
                if (!i0Var.k()) {
                    mVar.U().L1(f.b.quirks);
                    mVar.h1(n.BeforeHtml);
                    return mVar.r(i0Var);
                }
                i0.e eVarC = i0Var.c();
                org.jsoup.nodes.g gVar = new org.jsoup.nodes.g(mVar.f58925h.d(eVarC.s()), eVarC.u(), eVarC.v());
                gVar.B0(eVarC.t());
                mVar.U().w0(gVar);
                mVar.n(gVar);
                if (eVarC.w() || !gVar.y0().equals("html") || gVar.z0().equalsIgnoreCase("HTML")) {
                    mVar.U().L1(f.b.quirks);
                }
                mVar.h1(n.BeforeHtml);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    static /* synthetic */ class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58888a;

        static {
            int[] iArr = new int[i0.j.values().length];
            f58888a = iArr;
            try {
                iArr[i0.j.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58888a[i0.j.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58888a[i0.j.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58888a[i0.j.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58888a[i0.j.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58888a[i0.j.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    static final class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String[] f58889a = {"base", "basefont", "bgsound", "command", "link"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String[] f58890b = {"noframes", "style"};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String[] f58891c = {"body", "br", "html"};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final String[] f58892d = {"body", "br", "html"};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final String[] f58893e = {"body", "br", "head", "html"};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final String[] f58894f = {"basefont", "bgsound", "link", Constants.REFERRER_API_META, "noframes", "style"};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final String[] f58895g = {"base", "basefont", "bgsound", "command", "link", Constants.REFERRER_API_META, "noframes", "script", "style", "template", OTUXParamsKeys.OT_UX_TITLE};

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final String[] f58896h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", OTUXParamsKeys.OT_UX_SUMMARY, "ul"};

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final String[] f58897i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final String[] f58898j = {"address", "div", "p"};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String[] f58899k = {"dd", "dt"};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final String[] f58900l = {"applet", "marquee", "object"};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String[] f58901m = {"param", "source", "track"};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String[] f58902n = {"action", "name", "prompt"};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String[] f58903o = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String[] f58904p = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", OTUXParamsKeys.OT_UX_SUMMARY, "ul"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final String[] f58905q = {"body", "dd", "dt", "html", "li", "optgroup", "option", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21723h, "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String[] f58906r = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", Constants.SMALL, "strike", "strong", "tt", "u"};

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final String[] f58907s = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final String[] f58908t = {"td", "th", "tr"};

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final String[] f58909u = {"script", "style", "template"};

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String[] f58910v = {"td", "th"};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final String[] f58911w = {"body", "caption", "col", "colgroup", "html"};

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final String[] f58912x = {"table", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final String[] f58913y = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        static final String[] f58914z = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] A = {"table", "tbody", "tfoot", "thead", "tr"};
        static final String[] B = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        static final String[] C = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        static final String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        static final String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        static final String[] F = {"input", "keygen", "textarea"};
        static final String[] G = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] H = {"tbody", "tfoot", "thead"};
        static final String[] I = {"head", "noscript"};
        static final String[] J = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] K = {"base", "basefont", "bgsound", "link", Constants.REFERRER_API_META, "noframes", "script", "style", "template", OTUXParamsKeys.OT_UX_TITLE};
        static final String[] L = {"caption", "colgroup", "tbody", "tfoot", "thead"};
        static final String[] M = {"b", "big", "blockquote", "body", "br", "center", "code", "dd", "div", "dl", "dt", "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", "head", "hr", "i", "img", "li", "listing", "menu", Constants.REFERRER_API_META, "nobr", "ol", "p", "pre", "ruby", "s", Constants.SMALL, "span", "strike", "strong", "sub", "sup", "table", "tt", "u", "ul", "var"};
    }

    private n(String str, int i11) {
    }

    private static /* synthetic */ n[] a() {
        return new n[]{Initial, BeforeHtml, BeforeHead, InHead, InHeadNoscript, AfterHead, InBody, Text, InTable, InTableText, InCaption, InColumnGroup, InTableBody, InRow, InCell, InSelect, InSelectInTable, InTemplate, AfterBody, InFrameset, AfterFrameset, AfterAfterBody, AfterAfterFrameset, ForeignContent};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(i0.h hVar, org.jsoup.parser.m mVar, n0 n0Var) {
        if (n0Var != null) {
            mVar.f58920c.x(n0Var);
        }
        mVar.B0();
        mVar.h1(Text);
        mVar.m0(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j(i0 i0Var) {
        if (i0Var.i()) {
            return aj0.t.j(i0Var.a().u());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(i0.h hVar, org.jsoup.nodes.m mVar) {
        if (hVar.D()) {
            for (org.jsoup.nodes.a aVar : hVar.f58822g) {
                org.jsoup.nodes.b bVarI = mVar.i();
                if (!bVarI.r(aVar.getKey())) {
                    y.a aVarQ = aVar.q();
                    bVarI.H(aVar);
                    if (hVar.f58827l) {
                        bVarI.M(aVar.getKey(), aVarQ);
                    }
                }
            }
        }
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    abstract boolean l(i0 i0Var, org.jsoup.parser.m mVar);

    /* synthetic */ n(String str, int i11, k kVar) {
        this(str, i11);
    }
}
