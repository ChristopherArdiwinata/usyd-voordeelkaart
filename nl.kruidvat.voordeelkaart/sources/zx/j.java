package zx;

import com.adyen.threeds2.R;
import com.google.re2j.PatternSyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import zx.n;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes4.dex */
class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[][] f93758g = {new int[]{0, 1114111, 1}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93760b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f93762d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f93761c = new c(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f93763e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, Integer> f93764f = new HashMap();

    /* JADX INFO: compiled from: Parser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93765a;

        static {
            int[] iArr = new int[n.b.values().length];
            f93765a = iArr;
            try {
                iArr[n.b.LITERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93765a[n.b.CHAR_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93765a[n.b.ANY_CHAR_NOT_NL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93765a[n.b.ANY_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Parser.java */
    private static class b<F, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final F f93766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final S f93767b;

        b(F f11, S s11) {
            this.f93766a = f11;
            this.f93767b = s11;
        }

        static <F, S> b<F, S> a(F f11, S s11) {
            return new b<>(f11, s11);
        }
    }

    /* JADX INFO: compiled from: Parser.java */
    private static class c extends ArrayList<n> {
        private c() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList
        public void removeRange(int i11, int i12) {
            super.removeRange(i11, i12);
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Parser.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f93768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93769b = 0;

        d(String str) {
            this.f93768a = str;
        }

        String a(int i11) {
            return this.f93768a.substring(i11, this.f93769b);
        }

        boolean b(char c11) {
            return this.f93768a.charAt(this.f93769b) == c11;
        }

        boolean c(String str) {
            return h().startsWith(str);
        }

        boolean d() {
            return this.f93769b < this.f93768a.length();
        }

        int e() {
            return this.f93768a.codePointAt(this.f93769b);
        }

        int f() {
            int iCodePointAt = this.f93768a.codePointAt(this.f93769b);
            this.f93769b += Character.charCount(iCodePointAt);
            return iCodePointAt;
        }

        int g() {
            return this.f93769b;
        }

        String h() {
            return this.f93768a.substring(this.f93769b);
        }

        void i(int i11) {
            this.f93769b = i11;
        }

        void j(int i11) {
            this.f93769b += i11;
        }

        void k(String str) {
            this.f93769b += str.length();
        }

        public String toString() {
            return h();
        }
    }

    j(String str, int i11) {
        this.f93759a = str;
        this.f93760b = i11;
    }

    private void A(d dVar) throws PatternSyntaxException {
        int iG = dVar.g();
        String strH = dVar.h();
        if (strH.startsWith("(?P<")) {
            int iIndexOf = strH.indexOf(62);
            if (iIndexOf < 0) {
                throw new PatternSyntaxException("invalid named capture", strH);
            }
            String strSubstring = strH.substring(4, iIndexOf);
            dVar.k(strSubstring);
            dVar.j(5);
            if (!h(strSubstring)) {
                throw new PatternSyntaxException("invalid named capture", strH.substring(0, iIndexOf));
            }
            n nVarR = r(n.b.LEFT_PAREN);
            int i11 = this.f93763e + 1;
            this.f93763e = i11;
            nVarR.f93795g = i11;
            if (this.f93764f.put(strSubstring, Integer.valueOf(i11)) != null) {
                throw new PatternSyntaxException("duplicate capture group name", strSubstring);
            }
            nVarR.f93796h = strSubstring;
            return;
        }
        dVar.j(2);
        int i12 = this.f93760b;
        boolean z11 = false;
        byte b11 = 1;
        while (dVar.d()) {
            int iF = dVar.f();
            if (iF != 41) {
                if (iF == 45) {
                    if (b11 < 0) {
                        break;
                    }
                    i12 = ~i12;
                    b11 = -1;
                    z11 = false;
                } else if (iF != 58) {
                    if (iF == 85) {
                        i12 |= 32;
                    } else if (iF == 105) {
                        i12 |= 1;
                    } else if (iF == 109) {
                        i12 &= -17;
                    } else if (iF != 115) {
                        break;
                    } else {
                        i12 |= 8;
                    }
                    z11 = true;
                }
            }
            if (b11 < 0) {
                if (z11) {
                    i12 = ~i12;
                }
            }
            if (iF == 58) {
                r(n.b.LEFT_PAREN);
            }
            this.f93760b = i12;
            return;
        }
        throw new PatternSyntaxException("invalid or unsupported Perl syntax", dVar.a(iG));
    }

    private static int B(d dVar) throws PatternSyntaxException {
        int iW;
        int iG = dVar.g();
        if (dVar.d() && dVar.b('{')) {
            dVar.j(1);
            int iW2 = w(dVar);
            if (iW2 == -1 || !dVar.d()) {
                return -1;
            }
            if (dVar.b(',')) {
                dVar.j(1);
                if (!dVar.d()) {
                    return -1;
                }
                if (dVar.b('}')) {
                    iW = -1;
                } else {
                    iW = w(dVar);
                    if (iW == -1) {
                        return -1;
                    }
                }
            } else {
                iW = iW2;
            }
            if (dVar.d() && dVar.b('}')) {
                dVar.j(1);
                if (iW2 < 0 || iW2 > 1000 || iW == -2 || iW > 1000 || (iW >= 0 && iW2 > iW)) {
                    throw new PatternSyntaxException("invalid repeat count", dVar.a(iG));
                }
                return (iW2 << 16) | (65535 & iW);
            }
        }
        return -1;
    }

    private void C() throws PatternSyntaxException {
        d();
        if (N()) {
            F();
        }
        a();
        if (this.f93761c.size() < 2) {
            throw new PatternSyntaxException("regexp/syntax: internal error", "stack underflow");
        }
        n nVarF = F();
        n nVarF2 = F();
        if (nVarF2.f93789a != n.b.LEFT_PAREN) {
            throw new PatternSyntaxException("missing closing )", this.f93759a);
        }
        this.f93760b = nVarF2.f93790b;
        if (nVarF2.f93795g == 0) {
            H(nVarF);
            return;
        }
        nVarF2.f93789a = n.b.CAPTURE;
        nVarF2.f93791c = new n[]{nVarF};
        H(nVarF2);
    }

    private boolean D(d dVar, zx.a aVar) throws PatternSyntaxException {
        String strSubstring;
        int iG = dVar.g();
        if ((this.f93760b & 128) == 0 || !(dVar.c("\\p") || dVar.c("\\P"))) {
            return false;
        }
        dVar.j(1);
        int i11 = dVar.f() == 80 ? -1 : 1;
        if (!dVar.d()) {
            dVar.i(iG);
            throw new PatternSyntaxException("invalid character class range", dVar.h());
        }
        int iF = dVar.f();
        if (iF != 123) {
            strSubstring = r.f(iF);
        } else {
            String strH = dVar.h();
            int iIndexOf = strH.indexOf(R.styleable.AppCompatTheme_windowMinWidthMinor);
            if (iIndexOf < 0) {
                dVar.i(iG);
                throw new PatternSyntaxException("invalid character class range", dVar.h());
            }
            strSubstring = strH.substring(0, iIndexOf);
            dVar.k(strSubstring);
            dVar.j(1);
        }
        if (!strSubstring.isEmpty() && strSubstring.charAt(0) == '^') {
            i11 = -i11;
            strSubstring = strSubstring.substring(1);
        }
        b<int[][], int[][]> bVarO = O(strSubstring);
        if (bVarO == null) {
            throw new PatternSyntaxException("invalid character class range", dVar.a(iG));
        }
        int[][] iArr = bVarO.f93766a;
        int[][] iArr2 = bVarO.f93767b;
        if ((this.f93760b & 1) == 0 || iArr2 == null) {
            aVar.k(iArr, i11);
        } else {
            aVar.b(new zx.a().j(iArr).j(iArr2).m().r(), i11);
        }
        return true;
    }

    private void E() {
        d();
        if (N()) {
            return;
        }
        r(n.b.VERTICAL_BAR);
    }

    private n F() {
        return this.f93761c.remove(r0.size() - 1);
    }

    private n[] G() {
        int size = this.f93761c.size();
        int i11 = size;
        while (i11 > 0 && !this.f93761c.get(i11 - 1).f93789a.a()) {
            i11--;
        }
        n[] nVarArr = (n[]) this.f93761c.subList(i11, size).toArray(new n[size - i11]);
        this.f93761c.removeRange(i11, size);
        return nVarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zx.n H(zx.n r10) {
        /*
            r9 = this;
            zx.n$b r0 = r10.f93789a
            zx.n$b r1 = zx.n.b.CHAR_CLASS
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r0 != r1) goto L36
            int[] r6 = r10.f93792d
            int r7 = r6.length
            if (r7 != r3) goto L36
            r7 = r6[r5]
            r6 = r6[r4]
            if (r7 != r6) goto L36
            int r0 = r9.f93760b
            r0 = r0 & (-2)
            boolean r0 = r9.m(r7, r0)
            if (r0 == 0) goto L20
            return r2
        L20:
            zx.n$b r0 = zx.n.b.LITERAL
            r10.f93789a = r0
            int[] r0 = r10.f93792d
            r0 = r0[r5]
            int[] r0 = new int[]{r0}
            r10.f93792d = r0
            int r0 = r9.f93760b
            r0 = r0 & (-2)
            r10.f93790b = r0
            goto Laa
        L36:
            if (r0 != r1) goto L5f
            int[] r0 = r10.f93792d
            int r6 = r0.length
            r7 = 4
            if (r6 != r7) goto L5f
            r6 = r0[r5]
            r7 = r0[r4]
            if (r6 != r7) goto L5f
            r7 = r0[r3]
            r8 = 3
            r0 = r0[r8]
            if (r7 != r0) goto L5f
            int r0 = zx.p.d(r6)
            int[] r6 = r10.f93792d
            r6 = r6[r3]
            if (r0 != r6) goto L5f
            int r0 = zx.p.d(r6)
            int[] r6 = r10.f93792d
            r6 = r6[r5]
            if (r0 == r6) goto L84
        L5f:
            zx.n$b r0 = r10.f93789a
            if (r0 != r1) goto La6
            int[] r0 = r10.f93792d
            int r1 = r0.length
            if (r1 != r3) goto La6
            r1 = r0[r5]
            int r3 = r1 + 1
            r0 = r0[r4]
            if (r3 != r0) goto La6
            int r0 = zx.p.d(r1)
            int[] r1 = r10.f93792d
            r1 = r1[r4]
            if (r0 != r1) goto La6
            int r0 = zx.p.d(r1)
            int[] r1 = r10.f93792d
            r1 = r1[r5]
            if (r0 != r1) goto La6
        L84:
            int[] r0 = r10.f93792d
            r0 = r0[r5]
            int r1 = r9.f93760b
            r1 = r1 | r4
            boolean r0 = r9.m(r0, r1)
            if (r0 == 0) goto L92
            return r2
        L92:
            zx.n$b r0 = zx.n.b.LITERAL
            r10.f93789a = r0
            int[] r0 = r10.f93792d
            r0 = r0[r5]
            int[] r0 = new int[]{r0}
            r10.f93792d = r0
            int r0 = r9.f93760b
            r0 = r0 | r4
            r10.f93790b = r0
            goto Laa
        La6:
            r0 = -1
            r9.m(r0, r5)
        Laa:
            zx.j$c r0 = r9.f93761c
            r0.add(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.H(zx.n):zx.n");
    }

    private n I(n nVar, boolean z11) {
        if (nVar.f93789a == n.b.CONCAT) {
            n[] nVarArr = nVar.f93791c;
            if (nVarArr.length > 0) {
                if (z11) {
                    L(nVarArr[0]);
                }
                n[] nVarArr2 = nVar.f93791c;
                n[] nVarArrM = M(nVarArr2, 1, nVarArr2.length);
                nVar.f93791c = nVarArrM;
                int length = nVarArrM.length;
                if (length == 0) {
                    nVar.f93789a = n.b.EMPTY_MATCH;
                    nVar.f93791c = n.f93788j;
                    return nVar;
                }
                if (length != 1) {
                    return nVar;
                }
                n nVar2 = nVarArrM[0];
                L(nVar);
                return nVar2;
            }
        }
        if (z11) {
            L(nVar);
        }
        return q(n.b.EMPTY_MATCH);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zx.n J(zx.n r4, int r5) {
        /*
            r3 = this;
            zx.n$b r0 = r4.f93789a
            zx.n$b r1 = zx.n.b.CONCAT
            if (r0 != r1) goto L3e
            zx.n[] r1 = r4.f93791c
            int r2 = r1.length
            if (r2 <= 0) goto L3e
            r0 = 0
            r1 = r1[r0]
            zx.n r5 = r3.J(r1, r5)
            zx.n[] r1 = r4.f93791c
            r1[r0] = r5
            zx.n$b r0 = r5.f93789a
            zx.n$b r1 = zx.n.b.EMPTY_MATCH
            if (r0 != r1) goto L52
            r3.L(r5)
            zx.n[] r5 = r4.f93791c
            int r0 = r5.length
            if (r0 == 0) goto L38
            r2 = 1
            if (r0 == r2) goto L38
            r1 = 2
            if (r0 == r1) goto L32
            int r0 = r5.length
            zx.n[] r5 = M(r5, r2, r0)
            r4.f93791c = r5
            return r4
        L32:
            r5 = r5[r2]
            r3.L(r4)
            return r5
        L38:
            r4.f93789a = r1
            r5 = 0
            r4.f93791c = r5
            return r4
        L3e:
            zx.n$b r1 = zx.n.b.LITERAL
            if (r0 != r1) goto L52
            int[] r0 = r4.f93792d
            int r1 = r0.length
            int[] r5 = zx.r.h(r0, r5, r1)
            r4.f93792d = r5
            int r5 = r5.length
            if (r5 != 0) goto L52
            zx.n$b r5 = zx.n.b.EMPTY_MATCH
            r4.f93789a = r5
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.J(zx.n, int):zx.n");
    }

    private void K(n.b bVar, int i11, int i12, int i13, d dVar, int i14) throws PatternSyntaxException {
        int i15 = this.f93760b;
        if ((i15 & 64) != 0) {
            if (dVar.d() && dVar.b('?')) {
                dVar.j(1);
                i15 ^= 32;
            }
            if (i14 != -1) {
                throw new PatternSyntaxException("invalid nested repetition operator", dVar.a(i14));
            }
        }
        int size = this.f93761c.size();
        if (size == 0) {
            throw new PatternSyntaxException("missing argument to repetition operator", dVar.a(i13));
        }
        int i16 = size - 1;
        n nVar = this.f93761c.get(i16);
        if (nVar.f93789a.a()) {
            throw new PatternSyntaxException("missing argument to repetition operator", dVar.a(i13));
        }
        n nVarQ = q(bVar);
        nVarQ.f93793e = i11;
        nVarQ.f93794f = i12;
        nVarQ.f93790b = i15;
        nVarQ.f93791c = new n[]{nVar};
        this.f93761c.set(i16, nVarQ);
    }

    private void L(n nVar) {
        n[] nVarArr = nVar.f93791c;
        if (nVarArr != null && nVarArr.length > 0) {
            nVarArr[0] = this.f93762d;
        }
        this.f93762d = nVar;
    }

    static n[] M(n[] nVarArr, int i11, int i12) {
        n[] nVarArr2 = new n[i12 - i11];
        for (int i13 = i11; i13 < i12; i13++) {
            nVarArr2[i13 - i11] = nVarArr[i13];
        }
        return nVarArr2;
    }

    private boolean N() {
        int size = this.f93761c.size();
        if (size >= 3 && this.f93761c.get(size - 2).f93789a == n.b.VERTICAL_BAR) {
            int i11 = size - 1;
            if (g(this.f93761c.get(i11))) {
                int i12 = size - 3;
                if (g(this.f93761c.get(i12))) {
                    n nVar = this.f93761c.get(i11);
                    n nVar2 = this.f93761c.get(i12);
                    if (nVar.f93789a.ordinal() > nVar2.f93789a.ordinal()) {
                        this.f93761c.set(i12, nVar);
                    } else {
                        nVar2 = nVar;
                        nVar = nVar2;
                    }
                    n(nVar, nVar2);
                    L(nVar2);
                    F();
                    return true;
                }
            }
        }
        if (size < 2) {
            return false;
        }
        int i13 = size - 1;
        n nVar3 = this.f93761c.get(i13);
        int i14 = size - 2;
        n nVar4 = this.f93761c.get(i14);
        if (nVar4.f93789a != n.b.VERTICAL_BAR) {
            return false;
        }
        if (size >= 3) {
            b(this.f93761c.get(size - 3));
        }
        this.f93761c.set(i14, nVar3);
        this.f93761c.set(i13, nVar4);
        return true;
    }

    private static b<int[][], int[][]> O(String str) {
        if (str.equals("Any")) {
            int[][] iArr = f93758g;
            return b.a(iArr, iArr);
        }
        int[][] iArr2 = q.E1.get(str);
        if (iArr2 != null) {
            return b.a(iArr2, q.O1.get(str));
        }
        int[][] iArr3 = q.F1.get(str);
        if (iArr3 != null) {
            return b.a(iArr3, q.J1.get(str));
        }
        return null;
    }

    private n a() {
        n[] nVarArrG = G();
        if (nVarArrG.length > 0) {
            b(nVarArrG[nVarArrG.length - 1]);
        }
        return nVarArrG.length == 0 ? H(q(n.b.NO_MATCH)) : H(c(nVarArrG, n.b.ALTERNATE));
    }

    private void b(n nVar) {
        if (nVar.f93789a == n.b.CHAR_CLASS) {
            int[] iArrR = new zx.a(nVar.f93792d).m().r();
            nVar.f93792d = iArrR;
            if (iArrR.length == 2 && iArrR[0] == 0 && iArrR[1] == 1114111) {
                nVar.f93792d = null;
                nVar.f93789a = n.b.ANY_CHAR;
            } else if (iArrR.length == 4 && iArrR[0] == 0 && iArrR[1] == 9 && iArrR[2] == 11 && iArrR[3] == 1114111) {
                nVar.f93792d = null;
                nVar.f93789a = n.b.ANY_CHAR_NOT_NL;
            }
        }
    }

    private n c(n[] nVarArr, n.b bVar) {
        if (nVarArr.length == 1) {
            return nVarArr[0];
        }
        int length = 0;
        for (n nVar : nVarArr) {
            length += nVar.f93789a == bVar ? nVar.f93791c.length : 1;
        }
        n[] nVarArr2 = new n[length];
        int length2 = 0;
        for (n nVar2 : nVarArr) {
            if (nVar2.f93789a == bVar) {
                n[] nVarArr3 = nVar2.f93791c;
                System.arraycopy(nVarArr3, 0, nVarArr2, length2, nVarArr3.length);
                length2 += nVar2.f93791c.length;
                L(nVar2);
            } else {
                nVarArr2[length2] = nVar2;
                length2++;
            }
        }
        n nVarQ = q(bVar);
        nVarQ.f93791c = nVarArr2;
        if (bVar == n.b.ALTERNATE) {
            n[] nVarArrF = f(nVarArr2, nVarQ.f93790b);
            nVarQ.f93791c = nVarArrF;
            if (nVarArrF.length == 1) {
                n nVar3 = nVarArrF[0];
                L(nVarQ);
                return nVar3;
            }
        }
        return nVarQ;
    }

    private n d() {
        m(-1, 0);
        n[] nVarArrG = G();
        return nVarArrG.length == 0 ? H(q(n.b.EMPTY_MATCH)) : H(c(nVarArrG, n.b.CONCAT));
    }

    private static int[] e(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zx.n[] f(zx.n[] r17, int r18) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.f(zx.n[], int):zx.n[]");
    }

    private static boolean g(n nVar) {
        n.b bVar = nVar.f93789a;
        return (bVar == n.b.LITERAL && nVar.f93792d.length == 1) || bVar == n.b.CHAR_CLASS || bVar == n.b.ANY_CHAR_NOT_NL || bVar == n.b.ANY_CHAR;
    }

    private static boolean h(String str) {
        if (str.isEmpty()) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '_' && !r.e(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    private static n i(n nVar) {
        n.b bVar = nVar.f93789a;
        n.b bVar2 = n.b.EMPTY_MATCH;
        if (bVar == bVar2) {
            return null;
        }
        if (bVar == n.b.CONCAT) {
            n[] nVarArr = nVar.f93791c;
            if (nVarArr.length > 0) {
                nVar = nVarArr[0];
                if (nVar.f93789a == bVar2) {
                    return null;
                }
            }
        }
        return nVar;
    }

    private void j(int i11) {
        H(p(i11, this.f93760b));
    }

    private static n k(String str, int i11) {
        n nVar = new n(n.b.LITERAL);
        nVar.f93790b = i11;
        nVar.f93792d = r.g(str);
        return nVar;
    }

    private static boolean l(n nVar, int i11) {
        int i12 = a.f93765a[nVar.f93789a.ordinal()];
        if (i12 == 1) {
            int[] iArr = nVar.f93792d;
            return iArr.length == 1 && iArr[0] == i11;
        }
        if (i12 != 2) {
            return i12 != 3 ? i12 == 4 : i11 != 10;
        }
        int i13 = 0;
        while (true) {
            int[] iArr2 = nVar.f93792d;
            if (i13 >= iArr2.length) {
                return false;
            }
            if (iArr2[i13] <= i11 && i11 <= iArr2[i13 + 1]) {
                return true;
            }
            i13 += 2;
        }
    }

    private boolean m(int i11, int i12) {
        int size = this.f93761c.size();
        if (size < 2) {
            return false;
        }
        n nVar = this.f93761c.get(size - 1);
        n nVar2 = this.f93761c.get(size - 2);
        n.b bVar = nVar.f93789a;
        n.b bVar2 = n.b.LITERAL;
        if (bVar == bVar2 && nVar2.f93789a == bVar2 && (nVar.f93790b & 1) == (nVar2.f93790b & 1)) {
            nVar2.f93792d = e(nVar2.f93792d, nVar.f93792d);
            if (i11 >= 0) {
                nVar.f93792d = new int[]{i11};
                nVar.f93790b = i12;
                return true;
            }
            F();
            L(nVar);
        }
        return false;
    }

    private static void n(n nVar, n nVar2) {
        int i11 = a.f93765a[nVar.f93789a.ordinal()];
        if (i11 == 1) {
            if (nVar2.f93792d[0] == nVar.f93792d[0] && nVar2.f93790b == nVar.f93790b) {
                return;
            }
            nVar.f93789a = n.b.CHAR_CLASS;
            nVar.f93792d = new zx.a().f(nVar.f93792d[0], nVar.f93790b).f(nVar2.f93792d[0], nVar2.f93790b).r();
            return;
        }
        if (i11 != 2) {
            if (i11 == 3 && l(nVar2, 10)) {
                nVar.f93789a = n.b.ANY_CHAR;
                return;
            }
            return;
        }
        if (nVar2.f93789a == n.b.LITERAL) {
            nVar.f93792d = new zx.a(nVar.f93792d).f(nVar2.f93792d[0], nVar2.f93790b).r();
        } else {
            nVar.f93792d = new zx.a(nVar.f93792d).a(nVar2.f93792d).r();
        }
    }

    private static int o(int i11) {
        if (i11 < 65 || i11 > 66639) {
            return i11;
        }
        int i12 = i11;
        for (int iD = p.d(i11); iD != i11; iD = p.d(iD)) {
            if (i12 > iD) {
                i12 = iD;
            }
        }
        return i12;
    }

    private n p(int i11, int i12) {
        n nVarQ = q(n.b.LITERAL);
        nVarQ.f93790b = i12;
        if ((i12 & 1) != 0) {
            i11 = o(i11);
        }
        nVarQ.f93792d = new int[]{i11};
        return nVarQ;
    }

    private n q(n.b bVar) {
        n[] nVarArr;
        n nVar = this.f93762d;
        if (nVar == null || (nVarArr = nVar.f93791c) == null || nVarArr.length <= 0) {
            return new n(bVar);
        }
        this.f93762d = nVarArr[0];
        nVar.d();
        nVar.f93789a = bVar;
        return nVar;
    }

    private n r(n.b bVar) {
        n nVarQ = q(bVar);
        nVarQ.f93790b = this.f93760b;
        return H(nVarQ);
    }

    static n s(String str, int i11) throws PatternSyntaxException {
        return new j(str, i11).x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r13.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
    
        throw new com.google.re2j.PatternSyntaxException("invalid character class range", r13.h());
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void t(zx.j.d r13) throws com.google.re2j.PatternSyntaxException {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.t(zx.j$d):void");
    }

    private static int u(d dVar, int i11) throws PatternSyntaxException {
        if (dVar.d()) {
            return dVar.b('\\') ? v(dVar) : dVar.f();
        }
        throw new PatternSyntaxException("missing closing ]", dVar.a(i11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r6.e() <= 55) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int v(zx.j.d r6) throws com.google.re2j.PatternSyntaxException {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.v(zx.j$d):int");
    }

    private static int w(d dVar) {
        int iE;
        int iG = dVar.g();
        while (dVar.d() && (iE = dVar.e()) >= 48 && iE <= 57) {
            dVar.j(1);
        }
        String strA = dVar.a(iG);
        if (strA.isEmpty()) {
            return -1;
        }
        if (strA.length() > 1 && strA.charAt(0) == '0') {
            return -1;
        }
        if (strA.length() > 8) {
            return -2;
        }
        return Integer.valueOf(strA, 10).intValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zx.n x() throws com.google.re2j.PatternSyntaxException {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.j.x():zx.n");
    }

    private boolean y(d dVar, zx.a aVar) throws PatternSyntaxException {
        String strH = dVar.h();
        int iIndexOf = strH.indexOf(":]");
        if (iIndexOf < 0) {
            return false;
        }
        String strSubstring = strH.substring(0, iIndexOf + 2);
        dVar.k(strSubstring);
        zx.b bVar = zx.b.f93713u.get(strSubstring);
        if (bVar == null) {
            throw new PatternSyntaxException("invalid character class range", strSubstring);
        }
        aVar.e(bVar, (this.f93760b & 1) != 0);
        return true;
    }

    private boolean z(d dVar, zx.a aVar) {
        int iG = dVar.g();
        if ((this.f93760b & 64) == 0 || !dVar.d() || dVar.f() != 92 || !dVar.d()) {
            return false;
        }
        dVar.f();
        zx.b bVar = zx.b.f93698f.get(dVar.a(iG));
        if (bVar == null) {
            return false;
        }
        aVar.e(bVar, (this.f93760b & 1) != 0);
        return true;
    }
}
