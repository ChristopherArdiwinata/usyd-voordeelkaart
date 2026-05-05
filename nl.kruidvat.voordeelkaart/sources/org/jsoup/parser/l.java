package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.function.Supplier;

/* JADX INFO: compiled from: CharacterReader.java */
/* JADX INFO: loaded from: classes6.dex */
public final class l implements AutoCloseable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final aj0.n<String[]> f58835n = new aj0.n<>(new Supplier() { // from class: org.jsoup.parser.a
        @Override // java.util.function.Supplier
        public final Object get() {
            return l.E();
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final aj0.n<char[]> f58836o = new aj0.n<>(new Supplier() { // from class: org.jsoup.parser.c
        @Override // java.util.function.Supplier
        public final Object get() {
            return l.s();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f58837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f58838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f58839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f58842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f58843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f58844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<Integer> f58846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f58847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f58848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f58849m;

    /* JADX INFO: compiled from: CharacterReader.java */
    @FunctionalInterface
    interface a {
        boolean a(char c11);
    }

    public l(Reader reader) {
        this.f58842f = 0;
        this.f58844h = -1;
        this.f58846j = null;
        this.f58847k = 1;
        zi0.b.i(reader);
        this.f58838b = reader;
        this.f58839c = f58836o.b();
        this.f58837a = f58835n.b();
        S();
    }

    public static /* synthetic */ boolean A(char[] cArr, char c11) {
        return Arrays.binarySearch(cArr, c11) < 0;
    }

    public static /* synthetic */ String[] E() {
        return new String[512];
    }

    private void S() {
        if (this.f58845i || this.f58840d < this.f58842f || this.f58844h != -1) {
            return;
        }
        S1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        r4.f58845i = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void S1() {
        /*
            r4 = this;
            int r0 = r4.f58843g
            int r1 = r4.f58840d
            int r0 = r0 + r1
            r4.f58843g = r0
            int r0 = r4.f58841e
            int r0 = r0 - r1
            r4.f58841e = r0
            r2 = 0
            if (r0 <= 0) goto L14
            char[] r3 = r4.f58839c
            java.lang.System.arraycopy(r3, r1, r3, r2, r0)
        L14:
            r4.f58840d = r2
        L16:
            int r0 = r4.f58841e
            r1 = 2048(0x800, float:2.87E-42)
            if (r0 >= r1) goto L3e
            java.io.Reader r1 = r4.f58838b     // Catch: java.io.IOException -> L2d
            char[] r2 = r4.f58839c     // Catch: java.io.IOException -> L2d
            int r3 = r2.length     // Catch: java.io.IOException -> L2d
            int r3 = r3 - r0
            int r0 = r1.read(r2, r0, r3)     // Catch: java.io.IOException -> L2d
            r1 = -1
            if (r0 != r1) goto L2f
            r0 = 1
            r4.f58845i = r0     // Catch: java.io.IOException -> L2d
            goto L3e
        L2d:
            r0 = move-exception
            goto L38
        L2f:
            if (r0 != 0) goto L32
            goto L3e
        L32:
            int r1 = r4.f58841e     // Catch: java.io.IOException -> L2d
            int r1 = r1 + r0
            r4.f58841e = r1     // Catch: java.io.IOException -> L2d
            goto L16
        L38:
            java.io.UncheckedIOException r1 = new java.io.UncheckedIOException
            r1.<init>(r0)
            throw r1
        L3e:
            int r0 = r4.f58841e
            r1 = 1024(0x400, float:1.435E-42)
            int r0 = java.lang.Math.min(r0, r1)
            r4.f58842f = r0
            r4.p2()
            r0 = 0
            r4.f58848l = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.l.S1():void");
    }

    private boolean U1() {
        return this.f58840d >= this.f58841e;
    }

    private int W1(int i11) {
        if (!V1()) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(this.f58846j, Integer.valueOf(i11));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    private static String a0(char[] cArr, String[] strArr, int i11, int i12) {
        if (i12 > 12) {
            return new String(cArr, i11, i12);
        }
        if (i12 < 1) {
            return "";
        }
        int i13 = i12 + i11;
        int i14 = 0;
        for (int i15 = i11; i15 < i13; i15++) {
            i14 = (i14 * 31) + cArr[i15];
        }
        int i16 = i14 & 511;
        String str = strArr[i16];
        if (str != null && m2(cArr, i11, i12, str)) {
            return str;
        }
        String str2 = new String(cArr, i11, i12);
        strArr[i16] = str2;
        return str2;
    }

    public static /* synthetic */ boolean e(char c11) {
        return (c11 == '\t' || c11 == '\n' || c11 == '\f' || c11 == '\r' || c11 == ' ' || c11 == '/' || c11 == '>') ? false : true;
    }

    public static /* synthetic */ boolean f(boolean z11, char c11) {
        if (c11 == 0 || c11 == '&') {
            return false;
        }
        return z11 ? c11 != '\'' : c11 != '\"';
    }

    public static /* synthetic */ boolean g(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    public static /* synthetic */ boolean k(char[] cArr, char c11) {
        for (char c12 : cArr) {
            if (c11 == c12) {
                return false;
            }
        }
        return true;
    }

    static boolean m2(char[] cArr, int i11, int i12, String str) {
        if (i12 != str.length()) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 == 0) {
                return true;
            }
            int i15 = i11 + 1;
            int i16 = i13 + 1;
            if (cArr[i11] != str.charAt(i13)) {
                return false;
            }
            i11 = i15;
            i12 = i14;
            i13 = i16;
        }
    }

    private void p2() {
        if (V1()) {
            if (this.f58846j.size() > 0) {
                int iW1 = W1(this.f58843g);
                if (iW1 == -1) {
                    iW1 = 0;
                }
                Integer num = this.f58846j.get(iW1);
                num.intValue();
                this.f58847k += iW1;
                this.f58846j.clear();
                this.f58846j.add(num);
            }
            for (int i11 = this.f58840d; i11 < this.f58841e; i11++) {
                if (this.f58839c[i11] == '\n') {
                    this.f58846j.add(Integer.valueOf(this.f58843g + 1 + i11));
                }
            }
        }
    }

    public static /* synthetic */ char[] s() {
        return new char[2048];
    }

    public static /* synthetic */ boolean u(char c11) {
        return (c11 == '&' || c11 == '<' || c11 == 0) ? false : true;
    }

    public static /* synthetic */ boolean z(char c11) {
        return (c11 == '<' || c11 == 0) ? false : true;
    }

    String A0(a aVar) {
        return C0(aVar, -1);
    }

    String C0(a aVar, int i11) {
        S();
        int i12 = this.f58840d;
        int i13 = this.f58841e;
        char[] cArr = this.f58839c;
        int i14 = i12;
        while (i14 < i13 && ((i11 == -1 || i14 - i12 < i11) && aVar.a(cArr[i14]))) {
            i14++;
        }
        this.f58840d = i14;
        return i14 > i12 ? a0(this.f58839c, this.f58837a, i12, i14 - i12) : "";
    }

    String D0() {
        return A0(new a() { // from class: org.jsoup.parser.e
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.z(c11);
            }
        });
    }

    public void I() {
        this.f58840d++;
    }

    String P0() {
        return A0(new a() { // from class: org.jsoup.parser.g
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.e(c11);
            }
        });
    }

    public char R1() {
        S();
        if (U1()) {
            return (char) 65535;
        }
        return this.f58839c[this.f58840d];
    }

    public String T0(char c11) {
        int iI2 = i2(c11);
        if (iI2 == -1) {
            return c1();
        }
        String strA0 = a0(this.f58839c, this.f58837a, this.f58840d, iI2);
        this.f58840d += iI2;
        return strA0;
    }

    public boolean T1() {
        S();
        return this.f58840d >= this.f58841e;
    }

    public boolean V1() {
        return this.f58846j != null;
    }

    public String W0(String str) {
        int iJ2 = j2(str);
        if (iJ2 != -1) {
            String strA0 = a0(this.f58839c, this.f58837a, this.f58840d, iJ2);
            this.f58840d += iJ2;
            return strA0;
        }
        if (this.f58841e - this.f58840d < str.length()) {
            return c1();
        }
        int length = (this.f58841e - str.length()) + 1;
        char[] cArr = this.f58839c;
        String[] strArr = this.f58837a;
        int i11 = this.f58840d;
        String strA02 = a0(cArr, strArr, i11, length - i11);
        this.f58840d = length;
        return strA02;
    }

    public String X0(final char... cArr) {
        return A0(new a() { // from class: org.jsoup.parser.d
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.k(cArr, c11);
            }
        });
    }

    public int X1() {
        return Y1(k2());
    }

    int Y1(int i11) {
        if (!V1()) {
            return 1;
        }
        int iW1 = W1(i11);
        return iW1 == -1 ? this.f58847k : iW1 + this.f58847k + 1;
    }

    boolean Z1(String str) {
        S();
        if (!c2(str)) {
            return false;
        }
        this.f58840d += str.length();
        return true;
    }

    boolean a2(String str) {
        if (!h2(str)) {
            return false;
        }
        this.f58840d += str.length();
        return true;
    }

    public int b0() {
        return d0(k2());
    }

    String b1(final char... cArr) {
        return A0(new a() { // from class: org.jsoup.parser.f
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.A(cArr, c11);
            }
        });
    }

    boolean b2(char c11) {
        return !T1() && this.f58839c[this.f58840d] == c11;
    }

    String c1() {
        S();
        char[] cArr = this.f58839c;
        String[] strArr = this.f58837a;
        int i11 = this.f58840d;
        String strA0 = a0(cArr, strArr, i11, this.f58841e - i11);
        this.f58840d = this.f58841e;
        return strA0;
    }

    boolean c2(String str) {
        S();
        int length = str.length();
        if (length > this.f58841e - this.f58840d) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != this.f58839c[this.f58840d + i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Reader reader = this.f58838b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
            this.f58838b = null;
            Arrays.fill(this.f58839c, (char) 0);
            f58836o.d(this.f58839c);
            this.f58839c = null;
            f58835n.d(this.f58837a);
        } catch (IOException unused) {
            this.f58838b = null;
            Arrays.fill(this.f58839c, (char) 0);
            f58836o.d(this.f58839c);
            this.f58839c = null;
            f58835n.d(this.f58837a);
        } catch (Throwable th2) {
            this.f58838b = null;
            Arrays.fill(this.f58839c, (char) 0);
            f58836o.d(this.f58839c);
            this.f58839c = null;
            f58835n.d(this.f58837a);
            this.f58837a = null;
            throw th2;
        }
        this.f58837a = null;
    }

    int d0(int i11) {
        if (!V1()) {
            return i11 + 1;
        }
        int iW1 = W1(i11);
        return iW1 == -1 ? i11 + 1 : (i11 - this.f58846j.get(iW1).intValue()) + 1;
    }

    boolean d1(String str) {
        if (str.equals(this.f58848l)) {
            int i11 = this.f58849m;
            if (i11 == -1) {
                return false;
            }
            if (i11 >= this.f58840d) {
                return true;
            }
        }
        this.f58848l = str;
        Locale locale = Locale.ENGLISH;
        int iJ2 = j2(str.toLowerCase(locale));
        if (iJ2 > -1) {
            this.f58849m = this.f58840d + iJ2;
            return true;
        }
        int iJ22 = j2(str.toUpperCase(locale));
        boolean z11 = iJ22 > -1;
        this.f58849m = z11 ? this.f58840d + iJ22 : -1;
        return z11;
    }

    boolean d2(char... cArr) {
        if (T1()) {
            return false;
        }
        S();
        char c11 = this.f58839c[this.f58840d];
        for (char c12 : cArr) {
            if (c12 == c11) {
                return true;
            }
        }
        return false;
    }

    boolean e2(char[] cArr) {
        S();
        return !T1() && Arrays.binarySearch(cArr, this.f58839c[this.f58840d]) >= 0;
    }

    boolean f2() {
        if (T1()) {
            return false;
        }
        return aj0.t.i(this.f58839c[this.f58840d]);
    }

    boolean g2() {
        if (T1()) {
            return false;
        }
        return aj0.t.k(this.f58839c[this.f58840d]);
    }

    public char h0() {
        S();
        char c11 = U1() ? (char) 65535 : this.f58839c[this.f58840d];
        this.f58840d++;
        return c11;
    }

    boolean h2(String str) {
        S();
        int length = str.length();
        if (length > this.f58841e - this.f58840d) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            char c11 = this.f58839c[this.f58840d + i11];
            if (cCharAt != c11 && Character.toUpperCase(cCharAt) != Character.toUpperCase(c11)) {
                return false;
            }
        }
        return true;
    }

    String i0(final boolean z11) {
        return A0(new a() { // from class: org.jsoup.parser.i
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.f(z11, c11);
            }
        });
    }

    int i2(char c11) {
        S();
        for (int i11 = this.f58840d; i11 < this.f58841e; i11++) {
            if (c11 == this.f58839c[i11]) {
                return i11 - this.f58840d;
            }
        }
        return -1;
    }

    int j2(CharSequence charSequence) {
        S();
        char cCharAt = charSequence.charAt(0);
        int i11 = this.f58840d;
        while (i11 < this.f58841e) {
            if (cCharAt != this.f58839c[i11]) {
                do {
                    i11++;
                    if (i11 >= this.f58841e) {
                        break;
                    }
                } while (cCharAt != this.f58839c[i11]);
            }
            int i12 = i11 + 1;
            int length = (charSequence.length() + i12) - 1;
            int i13 = this.f58841e;
            if (i11 < i13 && length <= i13) {
                int i14 = i12;
                for (int i15 = 1; i14 < length && charSequence.charAt(i15) == this.f58839c[i14]; i15++) {
                    i14++;
                }
                if (i14 == length) {
                    return i11 - this.f58840d;
                }
            }
            i11 = i12;
        }
        return -1;
    }

    public int k2() {
        return this.f58843g + this.f58840d;
    }

    String l2() {
        return X1() + ":" + b0();
    }

    String n0() {
        return A0(new a() { // from class: org.jsoup.parser.h
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.u(c11);
            }
        });
    }

    boolean n2() {
        return this.f58845i;
    }

    String o0() {
        return A0(new a() { // from class: org.jsoup.parser.j
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return l.g(c11);
            }
        });
    }

    void o2() {
        int i11 = this.f58844h;
        if (i11 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f58840d = i11;
        s2();
    }

    String p0() {
        return A0(new k());
    }

    public void q2(boolean z11) {
        if (z11 && this.f58846j == null) {
            this.f58846j = new ArrayList<>(25);
            p2();
        } else {
            if (z11) {
                return;
            }
            this.f58846j = null;
        }
    }

    String r0() {
        return A0(new a() { // from class: org.jsoup.parser.b
            @Override // org.jsoup.parser.l.a
            public final boolean a(char c11) {
                return Character.isLetter(c11);
            }
        });
    }

    void r2() {
        int i11 = this.f58840d;
        if (i11 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f58840d = i11 - 1;
    }

    void s2() {
        this.f58844h = -1;
    }

    public String toString() {
        int i11 = this.f58841e;
        int i12 = this.f58840d;
        return i11 - i12 < 0 ? "" : new String(this.f58839c, i12, i11 - i12);
    }

    void u1() {
        if (this.f58841e - this.f58840d < 1024) {
            this.f58842f = 0;
        }
        S();
        this.f58844h = this.f58840d;
    }

    String v0() {
        S();
        int i11 = this.f58840d;
        while (true) {
            int i12 = this.f58840d;
            if (i12 >= this.f58841e || !aj0.t.i(this.f58839c[i12])) {
                break;
            }
            this.f58840d++;
        }
        while (!U1() && aj0.t.k(this.f58839c[this.f58840d])) {
            this.f58840d++;
        }
        return a0(this.f58839c, this.f58837a, i11, this.f58840d - i11);
    }

    public l(String str) {
        this(new StringReader(str));
    }
}
