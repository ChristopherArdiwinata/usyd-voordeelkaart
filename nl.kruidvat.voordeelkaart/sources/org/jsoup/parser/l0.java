package org.jsoup.parser;

import org.jsoup.parser.l;

/* JADX INFO: compiled from: TokenQueue.java */
/* JADX INFO: loaded from: classes6.dex */
public class l0 implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f58850b = {'*', '|', '_', '-'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f58851c = {'-', '_'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f58852a;

    public l0(String str) {
        this.f58852a = new l(str);
    }

    private String A(char... cArr) {
        StringBuilder sbE = aj0.t.e();
        while (!a0()) {
            char cS = S();
            if (cS != '\\') {
                if (!C0(cArr)) {
                    break;
                }
                sbE.append(cS);
                f();
            } else {
                f();
                if (a0()) {
                    break;
                }
                sbE.append(k());
            }
        }
        return aj0.t.v(sbE);
    }

    private boolean C0(char... cArr) {
        return P0() || this.f58852a.d2(cArr);
    }

    public static String W0(String str) {
        if (str.indexOf(92) == -1) {
            return str;
        }
        StringBuilder sbE = aj0.t.e();
        char c11 = 0;
        for (char c12 : str.toCharArray()) {
            if (c12 == '\\') {
                if (c11 == '\\') {
                    sbE.append(c12);
                    c11 = 0;
                }
            } else {
                sbE.append(c12);
            }
            c11 = c12;
        }
        return aj0.t.v(sbE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b0(char c11) {
        return c11 == '-' || aj0.t.k(c11) || d0(c11);
    }

    private static boolean d0(char c11) {
        return c11 == '_' || aj0.t.i(c11) || i0(c11);
    }

    private static boolean h0(char c11) {
        return c11 == '\n' || c11 == '\r' || c11 == '\f';
    }

    private static boolean i0(char c11) {
        return c11 >= 128;
    }

    private static boolean n0(int i11) {
        return (i11 == 0 || !Character.isValidCodePoint(i11) || Character.isSurrogate((char) i11)) ? false : true;
    }

    private void s(StringBuilder sb2) {
        if (a0()) {
            sb2.append((char) 65533);
            return;
        }
        char cK = k();
        if (!aj0.t.l(cK)) {
            sb2.append(cK);
            return;
        }
        this.f58852a.r2();
        String strC0 = this.f58852a.C0(new k(), 6);
        try {
            int i11 = Integer.parseInt(strC0, 16);
            if (n0(i11)) {
                sb2.appendCodePoint(i11);
            } else {
                sb2.append((char) 65533);
            }
            if (a0()) {
                return;
            }
            char cS = S();
            if (cS == '\r') {
                f();
                if (a0() || S() != '\n') {
                    return;
                }
                f();
                return;
            }
            if (cS == ' ' || cS == '\t' || h0(cS)) {
                f();
            }
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("Invalid escape sequence: " + strC0, e11);
        }
    }

    public boolean A0(char... cArr) {
        return this.f58852a.d2(cArr);
    }

    public boolean D0() {
        return aj0.t.o(this.f58852a.R1());
    }

    public String E(String... strArr) {
        StringBuilder sbE = aj0.t.e();
        loop0: while (!a0()) {
            for (String str : strArr) {
                if (this.f58852a.h2(str)) {
                    break loop0;
                }
            }
            sbE.append(k());
        }
        return aj0.t.v(sbE);
    }

    public boolean I() {
        boolean z11 = false;
        while (D0()) {
            f();
            z11 = true;
        }
        return z11;
    }

    public boolean P0() {
        return Character.isLetterOrDigit(this.f58852a.R1());
    }

    char S() {
        return this.f58852a.R1();
    }

    public String T0() {
        return this.f58852a.c1();
    }

    public boolean a0() {
        return this.f58852a.T1();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f58852a.close();
    }

    public void f() {
        if (a0()) {
            return;
        }
        this.f58852a.I();
    }

    public String g(char c11, char c12) {
        StringBuilder sbE = aj0.t.e();
        this.f58852a.u1();
        char c13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        int i11 = 0;
        boolean z13 = false;
        while (!a0()) {
            char cK = k();
            if (c13 == '\\') {
                if (cK == 'Q') {
                    z13 = true;
                } else if (cK == 'E') {
                    z13 = false;
                }
                sbE.append(cK);
            } else {
                if (cK == '\'' && cK != c11 && !z11) {
                    z12 = !z12;
                } else if (cK == '\"' && cK != c11 && !z12) {
                    z11 = !z11;
                }
                if (z12 || z11 || z13) {
                    sbE.append(cK);
                } else if (cK == c11) {
                    i11++;
                    if (i11 > 1) {
                        sbE.append(cK);
                    }
                } else if (cK != c12 || i11 - 1 > 0) {
                    sbE.append(cK);
                }
            }
            if (i11 <= 0) {
                break;
            }
            c13 = cK;
        }
        String strV = aj0.t.v(sbE);
        if (i11 > 0) {
            this.f58852a.o2();
            zi0.b.a("Did not find balanced marker at '" + strV + "'");
        }
        return strV;
    }

    public char k() {
        return this.f58852a.h0();
    }

    public boolean o0(char c11) {
        if (!this.f58852a.b2(c11)) {
            return false;
        }
        k();
        return true;
    }

    public boolean p0(String str) {
        return this.f58852a.a2(str);
    }

    public boolean r0(char c11) {
        return this.f58852a.b2(c11);
    }

    public String toString() {
        return this.f58852a.toString();
    }

    public String u() {
        if (a0()) {
            throw new IllegalArgumentException("CSS identifier expected, but end of input found");
        }
        String strA0 = this.f58852a.A0(new l.a() { // from class: org.jsoup.parser.k0
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l0.b0(c11);
            }
        });
        char cS = S();
        if (cS != '\\' && cS != 0) {
            return strA0;
        }
        StringBuilder sbE = aj0.t.e();
        if (!strA0.isEmpty()) {
            sbE.append(strA0);
        }
        while (true) {
            if (!a0()) {
                char cS2 = S();
                if (!b0(cS2)) {
                    if (cS2 != 0) {
                        if (cS2 != '\\') {
                            break;
                        }
                        f();
                        if (!a0() && h0(S())) {
                            this.f58852a.r2();
                            break;
                        }
                        s(sbE);
                    } else {
                        f();
                        sbE.append((char) 65533);
                    }
                } else {
                    sbE.append(k());
                }
            } else {
                break;
            }
        }
        return aj0.t.v(sbE);
    }

    public boolean v0(String str) {
        return this.f58852a.h2(str);
    }

    public String z() {
        return A(f58850b);
    }
}
