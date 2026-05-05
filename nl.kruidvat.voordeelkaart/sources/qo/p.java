package qo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: TextBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final char[] f63548l = new char[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f63549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f63550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f63551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<char[]> f63553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f63554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char[] f63556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f63558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private char[] f63559k;

    public p(a aVar) {
        this.f63549a = aVar;
    }

    private void A(int i11) {
        int i12 = this.f63552d;
        this.f63552d = 0;
        char[] cArr = this.f63550b;
        this.f63550b = null;
        int i13 = this.f63551c;
        this.f63551c = -1;
        int i14 = i11 + i12;
        char[] cArr2 = this.f63556h;
        if (cArr2 == null || i14 > cArr2.length) {
            this.f63556h = e(i14);
        }
        if (i12 > 0) {
            System.arraycopy(cArr, i13, this.f63556h, 0, i12);
        }
        this.f63555g = 0;
        this.f63557i = i12;
    }

    private void B(int i11) throws IOException {
        int i12 = this.f63555g + this.f63557i + i11;
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        C(i12);
    }

    private char[] e(int i11) {
        a aVar = this.f63549a;
        return aVar != null ? aVar.d(2, i11) : new char[Math.max(i11, 500)];
    }

    private char[] f(int i11) {
        return new char[i11];
    }

    private void g() {
        this.f63554f = false;
        this.f63553e.clear();
        this.f63555g = 0;
        this.f63557i = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r1
      0x002e: PHI (r1v8 int) = (r1v6 int), (r1v7 int) binds: [B:9:0x002c, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m() {
        /*
            r3 = this;
            java.util.ArrayList<char[]> r0 = r3.f63553e
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f63553e = r0
        Lb:
            char[] r0 = r3.f63556h
            r1 = 1
            r3.f63554f = r1
            java.util.ArrayList<char[]> r1 = r3.f63553e
            r1.add(r0)
            int r1 = r3.f63555g
            int r2 = r0.length
            int r1 = r1 + r2
            r3.f63555g = r1
            if (r1 >= 0) goto L23
            int r2 = r0.length
            int r1 = r1 - r2
            int r2 = r0.length
            r3.a(r1, r2)
        L23:
            r1 = 0
            r3.f63557i = r1
            int r0 = r0.length
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L30
        L2e:
            r0 = r1
            goto L35
        L30:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 <= r1) goto L35
            goto L2e
        L35:
            char[] r0 = r3.f(r0)
            r3.f63556h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qo.p.m():void");
    }

    public static p o(char[] cArr) {
        return new p(null, cArr);
    }

    private char[] x() throws IOException {
        int i11;
        String str = this.f63558j;
        if (str != null) {
            return str.toCharArray();
        }
        if (this.f63551c >= 0) {
            int i12 = this.f63552d;
            if (i12 < 1) {
                return f63548l;
            }
            C(i12);
            int i13 = this.f63551c;
            return i13 == 0 ? Arrays.copyOf(this.f63550b, i12) : Arrays.copyOfRange(this.f63550b, i13, i12 + i13);
        }
        int iZ = z();
        if (iZ < 1) {
            if (iZ < 0) {
                a(this.f63555g, this.f63557i);
            }
            return f63548l;
        }
        C(iZ);
        char[] cArrF = f(iZ);
        ArrayList<char[]> arrayList = this.f63553e;
        if (arrayList != null) {
            int size = arrayList.size();
            i11 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                char[] cArr = this.f63553e.get(i14);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrF, i11, length);
                i11 += length;
            }
        } else {
            i11 = 0;
        }
        System.arraycopy(this.f63556h, 0, cArrF, i11, this.f63557i);
        return cArrF;
    }

    protected void a(int i11, int i12) {
        throw new IllegalStateException("TextBuffer overrun: size reached (" + (((long) i11) + ((long) i12)) + ") exceeds maximum of 2147483647");
    }

    public void b(char c11) throws IOException {
        if (this.f63551c >= 0) {
            A(16);
        }
        this.f63558j = null;
        this.f63559k = null;
        char[] cArr = this.f63556h;
        if (this.f63557i >= cArr.length) {
            B(1);
            m();
            cArr = this.f63556h;
        }
        int i11 = this.f63557i;
        this.f63557i = i11 + 1;
        cArr[i11] = c11;
    }

    public void c(String str, int i11, int i12) throws IOException {
        if (this.f63551c >= 0) {
            A(i12);
        }
        this.f63558j = null;
        this.f63559k = null;
        char[] cArr = this.f63556h;
        int length = cArr.length;
        int i13 = this.f63557i;
        int i14 = length - i13;
        if (i14 >= i12) {
            str.getChars(i11, i11 + i12, cArr, i13);
            this.f63557i += i12;
            return;
        }
        B(i12);
        if (i14 > 0) {
            int i15 = i11 + i14;
            str.getChars(i11, i15, cArr, this.f63557i);
            i12 -= i14;
            i11 = i15;
        }
        while (true) {
            m();
            int iMin = Math.min(this.f63556h.length, i12);
            int i16 = i11 + iMin;
            str.getChars(i11, i16, this.f63556h, 0);
            this.f63557i += iMin;
            i12 -= iMin;
            if (i12 <= 0) {
                return;
            } else {
                i11 = i16;
            }
        }
    }

    public void d(char[] cArr, int i11, int i12) throws IOException {
        if (this.f63551c >= 0) {
            A(i12);
        }
        this.f63558j = null;
        this.f63559k = null;
        char[] cArr2 = this.f63556h;
        int length = cArr2.length;
        int i13 = this.f63557i;
        int i14 = length - i13;
        if (i14 >= i12) {
            System.arraycopy(cArr, i11, cArr2, i13, i12);
            this.f63557i += i12;
            return;
        }
        B(i12);
        if (i14 > 0) {
            System.arraycopy(cArr, i11, cArr2, this.f63557i, i14);
            i11 += i14;
            i12 -= i14;
        }
        do {
            m();
            int iMin = Math.min(this.f63556h.length, i12);
            System.arraycopy(cArr, i11, this.f63556h, 0, iMin);
            this.f63557i += iMin;
            i11 += iMin;
            i12 -= iMin;
        } while (i12 > 0);
    }

    public char[] h() throws IOException {
        char[] cArr = this.f63559k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrX = x();
        this.f63559k = cArrX;
        return cArrX;
    }

    public int i(boolean z11) {
        char[] cArr;
        int i11 = this.f63551c;
        return (i11 < 0 || (cArr = this.f63550b) == null) ? z11 ? -ko.h.l(this.f63556h, 1, this.f63557i - 1) : ko.h.l(this.f63556h, 0, this.f63557i) : z11 ? -ko.h.l(cArr, i11 + 1, this.f63552d - 1) : ko.h.l(cArr, i11, this.f63552d);
    }

    public long j(boolean z11) {
        char[] cArr;
        int i11 = this.f63551c;
        return (i11 < 0 || (cArr = this.f63550b) == null) ? z11 ? -ko.h.n(this.f63556h, 1, this.f63557i - 1) : ko.h.n(this.f63556h, 0, this.f63557i) : z11 ? -ko.h.n(cArr, i11 + 1, this.f63552d - 1) : ko.h.n(cArr, i11, this.f63552d);
    }

    public String k() throws IOException {
        if (this.f63558j == null) {
            char[] cArr = this.f63559k;
            if (cArr != null) {
                this.f63558j = new String(cArr);
            } else if (this.f63551c >= 0) {
                int i11 = this.f63552d;
                if (i11 < 1) {
                    this.f63558j = "";
                    return "";
                }
                C(i11);
                this.f63558j = new String(this.f63550b, this.f63551c, this.f63552d);
            } else {
                int i12 = this.f63555g;
                int i13 = this.f63557i;
                if (i12 != 0) {
                    int i14 = i12 + i13;
                    if (i14 < 0) {
                        a(i12, i13);
                    }
                    C(i14);
                    StringBuilder sb2 = new StringBuilder(i14);
                    ArrayList<char[]> arrayList = this.f63553e;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            char[] cArr2 = this.f63553e.get(i15);
                            sb2.append(cArr2, 0, cArr2.length);
                        }
                    }
                    sb2.append(this.f63556h, 0, this.f63557i);
                    this.f63558j = sb2.toString();
                } else if (i13 == 0) {
                    this.f63558j = "";
                } else {
                    C(i13);
                    this.f63558j = new String(this.f63556h, 0, i13);
                }
            }
        }
        return this.f63558j;
    }

    public char[] l() {
        this.f63551c = -1;
        this.f63557i = 0;
        this.f63552d = 0;
        this.f63550b = null;
        this.f63558j = null;
        this.f63559k = null;
        if (this.f63554f) {
            g();
        }
        char[] cArr = this.f63556h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrE = e(0);
        this.f63556h = cArrE;
        return cArrE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032 A[PHI: r1
      0x0032: PHI (r1v8 int) = (r1v6 int), (r1v7 int) binds: [B:9:0x0030, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] n() throws java.io.IOException {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r0 = r2.f63553e
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f63553e = r0
        Lb:
            r0 = 1
            r2.f63554f = r0
            java.util.ArrayList<char[]> r0 = r2.f63553e
            char[] r1 = r2.f63556h
            r0.add(r1)
            char[] r0 = r2.f63556h
            int r0 = r0.length
            int r1 = r2.f63555g
            int r1 = r1 + r0
            r2.f63555g = r1
            if (r1 >= 0) goto L23
            int r1 = r1 - r0
            r2.a(r1, r0)
        L23:
            r1 = 0
            r2.f63557i = r1
            int r1 = r2.f63555g
            r2.C(r1)
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L34
        L32:
            r0 = r1
            goto L39
        L34:
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 <= r1) goto L39
            goto L32
        L39:
            char[] r0 = r2.f(r0)
            r2.f63556h = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qo.p.n():char[]");
    }

    public char[] p() {
        if (this.f63551c >= 0) {
            A(1);
        } else {
            char[] cArr = this.f63556h;
            if (cArr == null) {
                this.f63556h = e(0);
            } else if (this.f63557i >= cArr.length) {
                m();
            }
        }
        return this.f63556h;
    }

    public int q() {
        return this.f63557i;
    }

    public char[] r() throws IOException {
        if (this.f63551c >= 0) {
            return this.f63550b;
        }
        char[] cArr = this.f63559k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f63558j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f63559k = charArray;
            return charArray;
        }
        if (this.f63554f) {
            return h();
        }
        char[] cArr2 = this.f63556h;
        return cArr2 == null ? f63548l : cArr2;
    }

    public int s() {
        int i11 = this.f63551c;
        if (i11 >= 0) {
            return i11;
        }
        return 0;
    }

    public void t() {
        char[] cArr;
        this.f63551c = -1;
        this.f63557i = 0;
        this.f63552d = 0;
        this.f63550b = null;
        this.f63559k = null;
        if (this.f63554f) {
            g();
        }
        a aVar = this.f63549a;
        if (aVar == null || (cArr = this.f63556h) == null) {
            return;
        }
        this.f63556h = null;
        aVar.j(2, cArr);
    }

    public String toString() {
        try {
            return k();
        } catch (IOException unused) {
            return "TextBuffer: Exception when reading contents";
        }
    }

    public void u(char[] cArr, int i11, int i12) throws IOException {
        this.f63550b = null;
        this.f63551c = -1;
        this.f63552d = 0;
        this.f63558j = null;
        this.f63559k = null;
        if (this.f63554f) {
            g();
        } else if (this.f63556h == null) {
            this.f63556h = e(i12);
        }
        this.f63555g = 0;
        this.f63557i = 0;
        d(cArr, i11, i12);
    }

    public void v(char[] cArr, int i11, int i12) {
        this.f63558j = null;
        this.f63559k = null;
        this.f63550b = cArr;
        this.f63551c = i11;
        this.f63552d = i12;
        if (this.f63554f) {
            g();
        }
    }

    public void w(String str) throws IOException {
        this.f63550b = null;
        this.f63551c = -1;
        this.f63552d = 0;
        C(str.length());
        this.f63558j = str;
        this.f63559k = null;
        if (this.f63554f) {
            g();
        }
        this.f63557i = 0;
    }

    public void y(int i11) {
        this.f63557i = i11;
    }

    public int z() {
        if (this.f63551c >= 0) {
            return this.f63552d;
        }
        char[] cArr = this.f63559k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f63558j;
        return str != null ? str.length() : this.f63555g + this.f63557i;
    }

    protected p(a aVar, char[] cArr) {
        this(aVar);
        this.f63556h = cArr;
        this.f63557i = cArr.length;
        this.f63551c = -1;
    }

    protected void C(int i11) throws IOException {
    }
}
