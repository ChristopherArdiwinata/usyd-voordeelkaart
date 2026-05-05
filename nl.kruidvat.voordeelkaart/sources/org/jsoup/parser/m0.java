package org.jsoup.parser;

import java.util.Arrays;
import org.jsoup.nodes.f;
import org.jsoup.parser.i0;

/* JADX INFO: compiled from: Tokeniser.java */
/* JADX INFO: loaded from: classes6.dex */
final class m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final char[] f58866u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int[] f58867v = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f58868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f58869b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final i0.h f58875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final i0.g f58876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    i0.i f58877j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final i0.k f58881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f58882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f58883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f58884q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n0 f58870c = n0.Data;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0 f58871d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58872e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final j0 f58873f = new j0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final i0.c f58878k = new i0.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final i0.e f58879l = new i0.e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final i0.d f58880m = new i0.d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f58885r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f58886s = new int[1];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f58887t = new int[2];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final f.a.EnumC0907a f58874g = f.a.EnumC0907a.html;

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f58866u = cArr;
        Arrays.sort(cArr);
    }

    m0(o0 o0Var) {
        i0.h hVar = new i0.h(o0Var);
        this.f58875h = hVar;
        this.f58877j = hVar;
        this.f58876i = new i0.g(o0Var);
        this.f58881n = new i0.k(o0Var);
        this.f58868a = o0Var.f58919b;
        this.f58869b = o0Var.f58918a.c();
    }

    private void d(String str, Object... objArr) {
        if (this.f58869b.a()) {
            this.f58869b.add(new o(this.f58868a, String.format("Invalid character reference: " + str, objArr)));
        }
    }

    void a(n0 n0Var) {
        x(n0Var);
        this.f58868a.I();
    }

    String b() {
        return this.f58882o;
    }

    String c() {
        if (this.f58883p == null) {
            this.f58883p = "</" + this.f58882o;
        }
        return this.f58883p;
    }

    int[] e(Character ch2, boolean z11) {
        int iIntValue;
        if (this.f58868a.T1()) {
            return null;
        }
        if ((ch2 != null && ch2.charValue() == this.f58868a.R1()) || this.f58868a.e2(f58866u)) {
            return null;
        }
        int[] iArr = this.f58886s;
        this.f58868a.u1();
        if (this.f58868a.Z1("#")) {
            boolean zA2 = this.f58868a.a2("X");
            l lVar = this.f58868a;
            String strP0 = zA2 ? lVar.p0() : lVar.o0();
            if (strP0.isEmpty()) {
                d("numeric reference with no numerals", new Object[0]);
                this.f58868a.o2();
                return null;
            }
            this.f58868a.s2();
            if (!this.f58868a.Z1(";")) {
                d("missing semicolon on [&#%s]", strP0);
            }
            try {
                iIntValue = Integer.valueOf(strP0, zA2 ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || iIntValue > 1114111) {
                d("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                iArr[0] = 65533;
            } else {
                if (iIntValue >= 128) {
                    int[] iArr2 = f58867v;
                    if (iIntValue < iArr2.length + 128) {
                        d("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                        iIntValue = iArr2[iIntValue - 128];
                    }
                }
                iArr[0] = iIntValue;
            }
            return iArr;
        }
        String strV0 = this.f58868a.v0();
        boolean zB2 = this.f58868a.b2(';');
        if (!org.jsoup.nodes.o.n(strV0) && (!org.jsoup.nodes.o.o(strV0) || !zB2)) {
            this.f58868a.o2();
            if (zB2) {
                d("invalid named reference [%s]", strV0);
            }
            if (z11) {
                return null;
            }
            strV0 = org.jsoup.nodes.o.m(strV0);
            if (strV0.isEmpty()) {
                return null;
            }
            this.f58868a.Z1(strV0);
        }
        if (z11 && (this.f58868a.f2() || this.f58868a.g2() || this.f58868a.d2('=', '-', '_'))) {
            this.f58868a.o2();
            return null;
        }
        this.f58868a.s2();
        if (!this.f58868a.Z1(";")) {
            d("missing semicolon on [&%s]", strV0);
        }
        int i11 = org.jsoup.nodes.o.i(strV0, this.f58887t);
        if (i11 == 1) {
            iArr[0] = this.f58887t[0];
            return iArr;
        }
        if (i11 == 2) {
            return this.f58887t;
        }
        zi0.b.a("Unexpected characters returned for " + strV0);
        return this.f58887t;
    }

    void f() {
        this.f58880m.o();
        this.f58880m.f58813e = true;
    }

    void g() {
        this.f58880m.o();
    }

    void h() {
        this.f58879l.o();
    }

    i0.i i(boolean z11) {
        i0.i iVarO = z11 ? this.f58875h.o() : this.f58876i.o();
        this.f58877j = iVarO;
        return iVarO;
    }

    void j() {
        this.f58873f.f();
    }

    i0.k k(boolean z11) {
        i0.k kVarO = this.f58881n.o();
        kVarO.f58832q = z11;
        this.f58877j = kVarO;
        return kVarO;
    }

    void l(char c11) {
        this.f58878k.f58811d.a(c11);
        this.f58878k.q(this.f58885r);
        this.f58878k.g(this.f58868a.k2());
    }

    void m(String str) {
        this.f58878k.s(str);
        this.f58878k.q(this.f58885r);
        this.f58878k.g(this.f58868a.k2());
    }

    void n(i0 i0Var) {
        zi0.b.b(this.f58872e);
        this.f58871d = i0Var;
        this.f58872e = true;
        i0Var.q(this.f58884q);
        i0Var.g(this.f58868a.k2());
        this.f58885r = this.f58868a.k2();
        i0.j jVar = i0Var.f58808a;
        if (jVar == i0.j.StartTag) {
            this.f58882o = ((i0.h) i0Var).F();
            this.f58883p = null;
        } else if (jVar == i0.j.EndTag) {
            i0.g gVar = (i0.g) i0Var;
            if (gVar.D()) {
                t("Attributes incorrectly present on end tag [/%s]", gVar.I());
            }
        }
    }

    void o(int[] iArr) {
        m(new String(iArr, 0, iArr.length));
    }

    void p() {
        n(this.f58880m);
    }

    void q() {
        n(this.f58879l);
    }

    void r() {
        this.f58877j.B();
        n(this.f58877j);
    }

    void s(n0 n0Var) {
        if (this.f58869b.a()) {
            this.f58869b.add(new o(this.f58868a, "Unexpectedly reached end of file (EOF) in input state [%s]", n0Var));
        }
    }

    void t(String str, Object... objArr) {
        if (this.f58869b.a()) {
            this.f58869b.add(new o(this.f58868a, str, objArr));
        }
    }

    void u(n0 n0Var) {
        if (this.f58869b.a()) {
            p pVar = this.f58869b;
            l lVar = this.f58868a;
            pVar.add(new o(lVar, "Unexpected character '%s' in input state [%s]", Character.valueOf(lVar.R1()), n0Var));
        }
    }

    boolean v() {
        return this.f58882o != null && this.f58877j.F().equalsIgnoreCase(this.f58882o);
    }

    i0 w() {
        while (!this.f58872e) {
            this.f58870c.m(this, this.f58868a);
        }
        if (this.f58878k.f58811d.e()) {
            return this.f58878k;
        }
        this.f58872e = false;
        return this.f58871d;
    }

    void x(n0 n0Var) {
        if (n0Var == n0.TagOpen) {
            this.f58884q = this.f58868a.k2();
        }
        this.f58870c = n0Var;
    }
}
