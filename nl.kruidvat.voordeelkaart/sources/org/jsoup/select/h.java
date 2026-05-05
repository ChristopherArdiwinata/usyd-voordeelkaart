package org.jsoup.select;

import java.util.function.Function;
import java.util.regex.Pattern;
import org.jsoup.nodes.s;
import org.jsoup.nodes.t;
import org.jsoup.nodes.z;
import org.jsoup.parser.l0;
import org.jsoup.select.Selector;
import org.jsoup.select.c;
import org.jsoup.select.d;
import org.jsoup.select.e;
import org.jsoup.select.j;

/* JADX INFO: compiled from: QueryParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class h implements AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f58990d = {'>', '+', '~'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f58991e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f58992f = {',', ')'};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f58993g = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f58994h = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f58995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58997c;

    private h(String str) {
        zi0.b.g(str);
        String strTrim = str.trim();
        this.f58996b = strTrim;
        this.f58995a = new l0(strTrim);
    }

    private String A() {
        return this.f58995a.g('(', ')');
    }

    private d A0(Function<d, d> function, String str) {
        zi0.b.d(this.f58995a.o0('('), str);
        d dVarT0 = T0();
        zi0.b.d(this.f58995a.o0(')'), str);
        return function.apply(dVarT0);
    }

    private d C0() {
        String strU;
        d cVar;
        strU = this.f58995a.u();
        this.f58997c = true;
        strU.getClass();
        switch (strU) {
            case "data":
                cVar = new e.c(org.jsoup.nodes.e.class, strU);
                break;
            case "node":
                cVar = new e.c(t.class, strU);
                break;
            case "text":
                cVar = new e.c(z.class, strU);
                break;
            case "cdata":
                cVar = new e.c(org.jsoup.nodes.c.class, strU);
                break;
            case "comment":
                cVar = new e.c(org.jsoup.nodes.d.class, strU);
                break;
            case "leafnode":
                cVar = new e.c(s.class, strU);
                break;
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unknown node type '::%s'", this.f58996b, strU);
        }
        while (true) {
            d dVarX0 = X0();
            if (dVarX0 == null) {
                this.f58997c = false;
                return cVar;
            }
            cVar = e(cVar, dVarX0);
        }
    }

    private d D0() {
        String strU = this.f58995a.u();
        strU.getClass();
        switch (strU) {
            case "containsData":
                return I();
            case "first-child":
                return new d.x();
            case "matchesWholeText":
                return n0(false);
            case "nth-child":
                return a0(false, false);
            case "nth-last-child":
                return a0(true, false);
            case "only-child":
                return new d.f0();
            case "nth-of-type":
                return a0(false, true);
            case "nth-last-of-type":
                return a0(true, true);
            case "contains":
                return E(false);
            case "containsWholeOwnText":
                return S(true);
            case "eq":
                return new d.s(z());
            case "gt":
                return new d.u(z());
            case "is":
                return h0();
            case "lt":
                return new d.v(z());
            case "has":
                return d0();
            case "not":
                return o0();
            case "root":
                return new d.h0();
            case "blank":
                return new e.a();
            case "empty":
                return new d.w();
            case "containsOwn":
                return E(true);
            case "matchText":
                return new d.i0();
            case "last-child":
                return new d.z();
            case "matches":
                return i0(false);
            case "matchesWholeOwnText":
                return n0(true);
            case "first-of-type":
                return new d.y();
            case "only-of-type":
                return new d.g0();
            case "matchesOwn":
                return i0(true);
            case "containsWholeText":
                return S(false);
            case "last-of-type":
                return new d.a0();
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f58996b, this.f58995a.T0());
        }
    }

    private d E(boolean z11) {
        String str = z11 ? ":containsOwn" : ":contains";
        String strW0 = l0.W0(A());
        zi0.b.h(strW0, str + "(text) query must not be empty");
        return this.f58997c ? new e.b(strW0) : z11 ? new d.m(strW0) : new d.n(strW0);
    }

    private d I() {
        String strW0 = l0.W0(A());
        zi0.b.h(strW0, ":containsData(text) query must not be empty");
        return new d.l(strW0);
    }

    private d S(boolean z11) {
        String str = z11 ? ":containsWholeOwnText" : ":containsWholeText";
        String strW0 = l0.W0(A());
        zi0.b.h(strW0, str + "(text) query must not be empty");
        return z11 ? new d.o(strW0) : new d.p(strW0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[PHI: r3
      0x001d: PHI (r3v7 int) = (r3v0 int), (r3v5 int) binds: [B:6:0x001b, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.jsoup.select.d a0(boolean r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = r8.A()
            java.lang.String r0 = aj0.f.b(r0)
            java.lang.String r1 = "odd"
            boolean r1 = r1.equals(r0)
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L14
            goto L80
        L14:
            java.lang.String r1 = "even"
            boolean r1 = r1.equals(r0)
            r4 = 0
            if (r1 == 0) goto L1f
        L1d:
            r2 = r4
            goto L80
        L1f:
            java.util.regex.Pattern r1 = org.jsoup.select.h.f58993g
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r5 = r1.matches()
            java.lang.String r6 = ""
            java.lang.String r7 = "^\\+"
            if (r5 == 0) goto L67
            r0 = 3
            java.lang.String r0 = r1.group(r0)
            if (r0 == 0) goto L44
            java.lang.String r0 = r1.group(r2)
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r0 = java.lang.Integer.parseInt(r0)
            r3 = r0
            goto L52
        L44:
            java.lang.String r0 = "-"
            java.lang.String r3 = r1.group(r3)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L51
            r2 = -1
        L51:
            r3 = r2
        L52:
            r0 = 4
            java.lang.String r2 = r1.group(r0)
            if (r2 == 0) goto L1d
            java.lang.String r0 = r1.group(r0)
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r0 = java.lang.Integer.parseInt(r0)
            r2 = r0
            goto L80
        L67:
            java.util.regex.Pattern r1 = org.jsoup.select.h.f58994h
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r2 = r1.matches()
            if (r2 == 0) goto L9e
            java.lang.String r0 = r1.group()
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r2 = java.lang.Integer.parseInt(r0)
            r3 = r4
        L80:
            if (r10 == 0) goto L90
            if (r9 == 0) goto L8a
            org.jsoup.select.d$d0 r9 = new org.jsoup.select.d$d0
            r9.<init>(r3, r2)
            return r9
        L8a:
            org.jsoup.select.d$e0 r9 = new org.jsoup.select.d$e0
            r9.<init>(r3, r2)
            return r9
        L90:
            if (r9 == 0) goto L98
            org.jsoup.select.d$c0 r9 = new org.jsoup.select.d$c0
            r9.<init>(r3, r2)
            return r9
        L98:
            org.jsoup.select.d$b0 r9 = new org.jsoup.select.d$b0
            r9.<init>(r3, r2)
            return r9
        L9e:
            org.jsoup.select.Selector$SelectorParseException r9 = new org.jsoup.select.Selector$SelectorParseException
            java.lang.String r10 = "Could not parse nth-index '%s': unexpected format"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r9.<init>(r10, r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.h.a0(boolean, boolean):org.jsoup.select.d");
    }

    private d b0(l0 l0Var) {
        String strE = l0Var.E(f58991e);
        zi0.b.g(strE);
        l0Var.I();
        if (l0Var.a0()) {
            return strE.startsWith("^") ? new d.C0910d(strE.substring(1)) : strE.equals("*") ? new d.C0910d("") : new d.b(strE);
        }
        if (l0Var.o0('=')) {
            return new d.e(strE, l0Var.T0());
        }
        if (l0Var.p0("!=")) {
            return new d.i(strE, l0Var.T0());
        }
        if (l0Var.p0("^=")) {
            return new d.j(strE, l0Var.T0());
        }
        if (l0Var.p0("$=")) {
            return new d.g(strE, l0Var.T0());
        }
        if (l0Var.p0("*=")) {
            return new d.f(strE, l0Var.T0());
        }
        if (l0Var.p0("~=")) {
            return new d.h(strE, Pattern.compile(l0Var.T0()));
        }
        throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f58996b, l0Var.T0());
    }

    private d d0() {
        return A0(new Function() { // from class: org.jsoup.select.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new j.b((d) obj);
            }
        }, ":has() must have a selector");
    }

    static d e(d dVar, d dVar2) {
        if (dVar == null) {
            return dVar2;
        }
        if (!(dVar instanceof c.a)) {
            return new c.a(dVar, dVar2);
        }
        ((c.a) dVar).k(dVar2);
        return dVar;
    }

    private d f() {
        l0 l0Var = new l0(this.f58995a.g('[', ']'));
        try {
            d dVarB0 = b0(l0Var);
            l0Var.close();
            return dVarB0;
        } catch (Throwable th2) {
            try {
                l0Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private d g() {
        String strU = this.f58995a.u();
        zi0.b.g(strU);
        return new d.k(strU.trim());
    }

    private d h0() {
        return A0(new Function() { // from class: org.jsoup.select.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new j.e((d) obj);
            }
        }, ":is() must have a selector");
    }

    private d i0(boolean z11) {
        String str = z11 ? ":matchesOwn" : ":matches";
        String strA = A();
        zi0.b.h(strA, str + "(regex) query must not be empty");
        Pattern patternCompile = Pattern.compile(strA);
        return this.f58997c ? new e.d(patternCompile) : z11 ? new d.k0(patternCompile) : new d.j0(patternCompile);
    }

    private d k() {
        String strU = this.f58995a.u();
        zi0.b.g(strU);
        return new d.r(strU);
    }

    private d n0(boolean z11) {
        String str = z11 ? ":matchesWholeOwnText" : ":matchesWholeText";
        String strA = A();
        zi0.b.h(strA, str + "(regex) query must not be empty");
        return z11 ? new d.l0(Pattern.compile(strA)) : new d.m0(Pattern.compile(strA));
    }

    private d o0() {
        String strA = A();
        zi0.b.h(strA, ":not(selector) subselect must not be empty");
        return new j.f(v0(strA));
    }

    static d p0(d dVar, d dVar2) {
        if (!(dVar instanceof c.b)) {
            return new c.b(dVar, dVar2);
        }
        ((c.b) dVar).k(dVar2);
        return dVar;
    }

    private d s() {
        String strB = aj0.f.b(this.f58995a.z());
        zi0.b.g(strB);
        if (strB.startsWith("*|")) {
            String strSubstring = strB.substring(2);
            return new c.b(new d.n0(strSubstring), new d.o0(":" + strSubstring));
        }
        if (!strB.endsWith("|*")) {
            if (strB.contains("|")) {
                strB = strB.replace("|", ":");
            }
            return new d.n0(strB);
        }
        return new d.p0(strB.substring(0, strB.length() - 2) + ":");
    }

    static d u(d dVar, char c11, d dVar2) {
        if (c11 == ' ') {
            return e(new j.a(dVar), dVar2);
        }
        if (c11 == '+') {
            return e(new j.d(dVar), dVar2);
        }
        if (c11 != '>') {
            if (c11 == '~') {
                return e(new j.g(dVar), dVar2);
            }
            throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c11));
        }
        j.c cVar = dVar instanceof j.c ? (j.c) dVar : new j.c(dVar);
        cVar.n(dVar2);
        return cVar;
    }

    public static d v0(String str) {
        try {
            h hVar = new h(str);
            try {
                d dVarR0 = hVar.r0();
                hVar.close();
                return dVarR0;
            } finally {
            }
        } catch (IllegalArgumentException e11) {
            throw new Selector.SelectorParseException(e11.getMessage());
        }
    }

    private int z() {
        String strTrim = A().trim();
        zi0.b.d(aj0.t.n(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    d P0() {
        this.f58995a.I();
        d hVar = this.f58995a.A0(f58990d) ? new j.h() : W0();
        while (true) {
            char cK = this.f58995a.I() ? ' ' : (char) 0;
            if (!this.f58995a.A0(f58990d)) {
                if (!this.f58995a.A0(f58992f)) {
                    break;
                    break;
                }
                break;
            }
            cK = this.f58995a.k();
            if (cK == 0) {
                break;
            }
            hVar = u(hVar, cK, W0());
        }
        return hVar;
    }

    d T0() {
        d dVarP0 = P0();
        while (this.f58995a.o0(',')) {
            dVarP0 = p0(dVarP0, P0());
        }
        return dVarP0;
    }

    d W0() {
        this.f58995a.I();
        d dVarS = (this.f58995a.P0() || this.f58995a.v0("*|")) ? s() : this.f58995a.o0('*') ? new d.a() : null;
        while (true) {
            d dVarX0 = X0();
            if (dVarX0 == null) {
                break;
            }
            dVarS = e(dVarS, dVarX0);
        }
        if (dVarS != null) {
            return dVarS;
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f58996b, this.f58995a.T0());
    }

    d X0() {
        if (this.f58995a.o0('#')) {
            return k();
        }
        if (this.f58995a.o0(com.modiface.mfecommon.utils.h.f20778d)) {
            return g();
        }
        if (this.f58995a.r0('[')) {
            return f();
        }
        if (this.f58995a.p0("::")) {
            return C0();
        }
        if (this.f58995a.o0(':')) {
            return D0();
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f58995a.close();
    }

    d r0() {
        d dVarT0 = T0();
        this.f58995a.I();
        if (this.f58995a.a0()) {
            return dVarT0;
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f58996b, this.f58995a.T0());
    }

    public String toString() {
        return this.f58996b;
    }
}
