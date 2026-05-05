package j20;

import android.util.Log;
import com.adyen.checkout.components.core.Address;
import g20.l;
import g20.m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: compiled from: BaseParser.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f40943d = Long.toString(Long.MAX_VALUE).length();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f40944a = a30.a.f572f.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f40945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g20.e f40946c;

    a(j jVar) {
        this.f40945b = jVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
    
        if (r0 != (-1)) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
    
        r6.f40945b.t0(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean I() throws java.io.IOException {
        /*
            r6 = this;
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
        L6:
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L90
            r4 = 47
            if (r0 == r4) goto L90
            r4 = 62
            if (r0 == r4) goto L90
            r1 = 101(0x65, float:1.42E-43)
            if (r0 != r1) goto L88
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            r4 = 110(0x6e, float:1.54E-43)
            if (r0 != r4) goto L88
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            r4 = 100
            if (r0 != r4) goto L88
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            r4 = 115(0x73, float:1.61E-43)
            if (r0 != r4) goto L67
            j20.j r4 = r6.f40945b
            int r4 = r4.read()
            r5 = 116(0x74, float:1.63E-43)
            if (r4 != r5) goto L67
            j20.j r4 = r6.f40945b
            int r4 = r4.read()
            r5 = 114(0x72, float:1.6E-43)
            if (r4 != r5) goto L67
            j20.j r4 = r6.f40945b
            int r4 = r4.read()
            if (r4 != r1) goto L67
            j20.j r1 = r6.f40945b
            int r1 = r1.read()
            r4 = 97
            if (r1 != r4) goto L67
            j20.j r1 = r6.f40945b
            int r1 = r1.read()
            r4 = 109(0x6d, float:1.53E-43)
            if (r1 != r4) goto L67
            r1 = r3
            goto L68
        L67:
            r1 = r2
        L68:
            if (r1 != 0) goto L83
            r4 = 111(0x6f, float:1.56E-43)
            if (r0 != r4) goto L83
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            r4 = 98
            if (r0 != r4) goto L83
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            r4 = 106(0x6a, float:1.49E-43)
            if (r0 != r4) goto L83
            r2 = r3
        L83:
            if (r1 != 0) goto L87
            if (r2 == 0) goto L88
        L87:
            return r3
        L88:
            j20.j r0 = r6.f40945b
            int r0 = r0.read()
            goto L6
        L90:
            if (r0 != r1) goto L93
            return r3
        L93:
            j20.j r1 = r6.f40945b
            r1.t0(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.a.I():boolean");
    }

    private int a(int i11) throws IOException {
        byte b11;
        byte[] bArr = new byte[3];
        int i12 = this.f40945b.read(bArr);
        if (i12 == 3 && bArr[0] == 13 && (((b11 = bArr[1]) == 10 && bArr[2] == 47) || bArr[2] == 62 || b11 == 47 || b11 == 62)) {
            i11 = 0;
        }
        if (i12 > 0) {
            this.f40945b.q1(bArr, 0, i12);
        }
        return i11;
    }

    private g20.b b(m mVar) throws IOException {
        g20.e eVar = this.f40946c;
        if (eVar != null) {
            return eVar.X0(mVar);
        }
        throw new IOException("object reference " + mVar + " at offset " + this.f40945b.getPosition() + " in content stream");
    }

    private boolean c(int i11) {
        return 13 == i11;
    }

    protected static boolean f(int i11) {
        return i11 >= 48 && i11 <= 57;
    }

    private static boolean i(char c11) {
        if (f(c11)) {
            return true;
        }
        if (c11 < 'a' || c11 > 'f') {
            return c11 >= 'A' && c11 <= 'F';
        }
        return true;
    }

    private boolean j(int i11) {
        return 10 == i11;
    }

    private boolean m(byte[] bArr) {
        try {
            this.f40944a.decode(ByteBuffer.wrap(bArr));
            return true;
        } catch (CharacterCodingException unused) {
            return false;
        }
    }

    private boolean r(g20.d dVar) throws IOException {
        g20.i iVarU = u();
        if (iVarU == null || iVarU.A0().isEmpty()) {
            Log.w("PdfBox-Android", "Empty COSName at offset " + this.f40945b.getPosition());
        }
        g20.b bVarS = s();
        J();
        if (bVarS == null) {
            Log.w("PdfBox-Android", "Bad dictionary declaration at offset " + this.f40945b.getPosition());
            return false;
        }
        if (!(bVarS instanceof g20.h) || ((g20.h) bVarS).c1()) {
            bVarS.p0(true);
            dVar.x2(iVarU, bVarS);
        } else {
            Log.w("PdfBox-Android", "Skipped out of range number value at offset " + this.f40945b.getPosition());
        }
        return true;
    }

    private g20.b s() throws IOException {
        long position = this.f40945b.getPosition();
        g20.b bVarX = x();
        J();
        if (!(bVarX instanceof g20.k) || !e()) {
            return bVarX;
        }
        long position2 = this.f40945b.getPosition();
        g20.b bVarX2 = x();
        J();
        y('R');
        if (!(bVarX instanceof g20.h)) {
            Log.e("PdfBox-Android", "expected number, actual=" + bVarX + " at offset " + position);
            return g20.j.f31167c;
        }
        if (!(bVarX2 instanceof g20.h)) {
            Log.e("PdfBox-Android", "expected number, actual=" + bVarX2 + " at offset " + position2);
            return g20.j.f31167c;
        }
        long jW0 = ((g20.h) bVarX).W0();
        if (jW0 <= 0) {
            Log.w("PdfBox-Android", "invalid object number value =" + jW0 + " at offset " + position);
            return g20.j.f31167c;
        }
        int iD0 = ((g20.h) bVarX2).D0();
        if (iD0 >= 0) {
            return b(new m(jW0, iD0));
        }
        Log.e("PdfBox-Android", "invalid generation number value =" + iD0 + " at offset " + position);
        return g20.j.f31167c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        return g20.o.D0(r0.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private g20.o t() throws java.io.IOException {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L5:
            j20.j r1 = r5.f40945b
            int r1 = r1.read()
            char r2 = (char) r1
            boolean r3 = i(r2)
            if (r3 == 0) goto L16
            r0.append(r2)
            goto L5
        L16:
            r2 = 62
            if (r1 != r2) goto L1b
            goto L55
        L1b:
            java.lang.String r3 = "Missing closing bracket for hex string. Reached EOS."
            if (r1 < 0) goto L64
            r4 = 32
            if (r1 == r4) goto L5
            r4 = 10
            if (r1 == r4) goto L5
            r4 = 9
            if (r1 == r4) goto L5
            r4 = 13
            if (r1 == r4) goto L5
            r4 = 8
            if (r1 == r4) goto L5
            r4 = 12
            if (r1 != r4) goto L38
            goto L5
        L38:
            int r1 = r0.length()
            int r1 = r1 % 2
            if (r1 == 0) goto L49
            int r1 = r0.length()
            int r1 = r1 + (-1)
            r0.deleteCharAt(r1)
        L49:
            j20.j r1 = r5.f40945b
            int r1 = r1.read()
            if (r1 == r2) goto L53
            if (r1 >= 0) goto L49
        L53:
            if (r1 < 0) goto L5e
        L55:
            java.lang.String r0 = r0.toString()
            g20.o r0 = g20.o.D0(r0)
            return r0
        L5e:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r3)
            throw r0
        L64:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.a.t():g20.o");
    }

    private g20.k v() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f40945b.read();
        while (true) {
            char c11 = (char) i11;
            if (!Character.isDigit(c11) && c11 != '-' && c11 != '+' && c11 != '.' && c11 != 'E' && c11 != 'e') {
                break;
            }
            sb2.append(c11);
            i11 = this.f40945b.read();
        }
        if (i11 != -1) {
            this.f40945b.t0(i11);
        }
        return g20.k.A0(sb2.toString());
    }

    protected final void A(char[] cArr, boolean z11) throws IOException {
        J();
        for (char c11 : cArr) {
            if (this.f40945b.read() != c11) {
                throw new IOException("Expected string '" + new String(cArr) + "' but missed at character '" + c11 + "' at offset " + this.f40945b.getPosition());
            }
        }
        J();
    }

    protected int B() throws IOException {
        int iC = C();
        if (iC >= 0 && iC <= 65535) {
            return iC;
        }
        throw new IOException("Generation Number '" + iC + "' has more than 5 digits");
    }

    protected int C() throws IOException {
        J();
        StringBuilder sbH = H();
        try {
            return Integer.parseInt(sbH.toString());
        } catch (NumberFormatException e11) {
            this.f40945b.H0(sbH.toString().getBytes(a30.a.f570d));
            throw new IOException("Error: Expected an integer type at offset " + this.f40945b.getPosition() + ", instead got '" + ((Object) sbH) + "'", e11);
        }
    }

    protected String D() throws IOException {
        int i11;
        if (this.f40945b.x()) {
            throw new IOException("Error: End-of-File, expected line at offset " + this.f40945b.getPosition());
        }
        StringBuilder sb2 = new StringBuilder(11);
        while (true) {
            i11 = this.f40945b.read();
            if (i11 == -1 || g(i11)) {
                break;
            }
            sb2.append((char) i11);
        }
        if (c(i11) && j(this.f40945b.peek())) {
            this.f40945b.read();
        }
        return sb2.toString();
    }

    protected long E() throws IOException {
        J();
        StringBuilder sbH = H();
        try {
            return Long.parseLong(sbH.toString());
        } catch (NumberFormatException e11) {
            this.f40945b.H0(sbH.toString().getBytes(a30.a.f570d));
            throw new IOException("Error: Expected a long type at offset " + this.f40945b.getPosition() + ", instead got '" + ((Object) sbH) + "'", e11);
        }
    }

    protected long F() throws IOException {
        long jE = E();
        if (jE >= 0 && jE < 10000000000L) {
            return jE;
        }
        throw new IOException("Object Number '" + jE + "' has more than 10 digits or is negative");
    }

    protected String G() throws IOException {
        J();
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f40945b.read();
        while (true) {
            char c11 = (char) i11;
            if (h(c11) || i11 == -1) {
                break;
            }
            sb2.append(c11);
            i11 = this.f40945b.read();
        }
        if (i11 != -1) {
            this.f40945b.t0(i11);
        }
        return sb2.toString();
    }

    protected final StringBuilder H() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        do {
            int i11 = this.f40945b.read();
            if (i11 < 48 || i11 > 57) {
                if (i11 != -1) {
                    this.f40945b.t0(i11);
                }
                return sb2;
            }
            sb2.append((char) i11);
        } while (sb2.length() <= f40943d);
        throw new IOException("Number '" + ((Object) sb2) + "' is getting too long, stop reading at offset " + this.f40945b.getPosition());
    }

    protected void J() throws IOException {
        int i11 = this.f40945b.read();
        while (true) {
            if (!o(i11) && i11 != 37) {
                break;
            }
            if (i11 == 37) {
                i11 = this.f40945b.read();
                while (!g(i11) && i11 != -1) {
                    i11 = this.f40945b.read();
                }
            } else {
                i11 = this.f40945b.read();
            }
        }
        if (i11 != -1) {
            this.f40945b.t0(i11);
        }
    }

    protected void K() throws IOException {
        int i11 = this.f40945b.read();
        while (32 == i11) {
            i11 = this.f40945b.read();
        }
        if (13 != i11) {
            if (10 != i11) {
                this.f40945b.t0(i11);
            }
        } else {
            int i12 = this.f40945b.read();
            if (10 != i12) {
                this.f40945b.t0(i12);
            }
        }
    }

    protected boolean d(int i11) {
        return i11 == 93;
    }

    protected boolean e() throws IOException {
        return f(this.f40945b.peek());
    }

    protected boolean g(int i11) {
        return j(i11) || c(i11);
    }

    protected boolean h(int i11) {
        return i11 == 32 || i11 == 13 || i11 == 10 || i11 == 9 || i11 == 62 || i11 == 60 || i11 == 91 || i11 == 47 || i11 == 93 || i11 == 41 || i11 == 40 || i11 == 0 || i11 == 12 || i11 == 37;
    }

    protected boolean k() throws IOException {
        return l(this.f40945b.peek());
    }

    protected boolean l(int i11) {
        return 32 == i11;
    }

    protected boolean n() throws IOException {
        return o(this.f40945b.peek());
    }

    protected boolean o(int i11) {
        return i11 == 0 || i11 == 9 || i11 == 12 || i11 == 10 || i11 == 13 || i11 == 32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00db, code lost:
    
        r9.f40945b.read();
        J();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected g20.a p() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.a.p():g20.a");
    }

    protected g20.d q() throws IOException {
        y('<');
        y('<');
        J();
        g20.d dVar = new g20.d();
        boolean z11 = false;
        while (!z11) {
            J();
            char cPeek = (char) this.f40945b.peek();
            if (cPeek == '>') {
                z11 = true;
            } else if (cPeek != '/') {
                Log.w("PdfBox-Android", "Invalid dictionary, found: '" + cPeek + "' but expected: '/' at offset " + this.f40945b.getPosition());
                if (I()) {
                    return dVar;
                }
            } else if (!r(dVar)) {
                return dVar;
            }
        }
        y('>');
        y('>');
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected g20.i u() throws java.io.IOException {
        /*
            r8 = this;
            r0 = 47
            r8.y(r0)
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            j20.j r1 = r8.f40945b
            int r1 = r1.read()
        L10:
            r2 = -1
            if (r1 == r2) goto L9b
            r3 = 35
            if (r1 != r3) goto L89
            j20.j r3 = r8.f40945b
            int r3 = r3.read()
            j20.j r4 = r8.f40945b
            int r4 = r4.read()
            char r5 = (char) r3
            boolean r6 = i(r5)
            if (r6 == 0) goto L71
            char r6 = (char) r4
            boolean r7 = i(r6)
            if (r7 == 0) goto L71
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = java.lang.Character.toString(r5)
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r2 = 16
            int r2 = java.lang.Integer.parseInt(r1, r2)     // Catch: java.lang.NumberFormatException -> L54
            r0.write(r2)     // Catch: java.lang.NumberFormatException -> L54
            j20.j r1 = r8.f40945b
            int r3 = r1.read()
            goto L7e
        L54:
            r0 = move-exception
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Error: expected hex digit, actual='"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = "'"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L71:
            if (r4 == r2) goto L80
            if (r3 != r2) goto L76
            goto L80
        L76:
            j20.j r2 = r8.f40945b
            r2.t0(r4)
            r0.write(r1)
        L7e:
            r1 = r3
            goto L10
        L80:
            java.lang.String r1 = "PdfBox-Android"
            java.lang.String r3 = "Premature EOF in BaseParser#parseCOSName"
            android.util.Log.e(r1, r3)
            r1 = r2
            goto L9b
        L89:
            boolean r3 = r8.h(r1)
            if (r3 == 0) goto L90
            goto L9b
        L90:
            r0.write(r1)
            j20.j r1 = r8.f40945b
            int r1 = r1.read()
            goto L10
        L9b:
            if (r1 == r2) goto La2
            j20.j r2 = r8.f40945b
            r2.t0(r1)
        La2:
            byte[] r0 = r0.toByteArray()
            boolean r1 = r8.m(r0)
            if (r1 == 0) goto Lb4
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = a30.a.f572f
            r1.<init>(r0, r2)
            goto Lbb
        Lb4:
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = a30.a.f571e
            r1.<init>(r0, r2)
        Lbb:
            g20.i r0 = g20.i.D0(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.a.u():g20.i");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0020 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected g20.o w() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.a.w():g20.o");
    }

    protected g20.b x() throws IOException {
        J();
        char cPeek = (char) this.f40945b.peek();
        if (cPeek == '(') {
            return w();
        }
        if (cPeek == '/') {
            return u();
        }
        if (cPeek == '<') {
            int i11 = this.f40945b.read();
            char cPeek2 = (char) this.f40945b.peek();
            this.f40945b.t0(i11);
            return cPeek2 == '<' ? q() : w();
        }
        if (cPeek == 'R') {
            this.f40945b.read();
            return new l(null);
        }
        if (cPeek == '[') {
            return p();
        }
        if (cPeek == 'f') {
            String str = new String(this.f40945b.w(5), a30.a.f570d);
            if (str.equals("false")) {
                return g20.c.f30855f;
            }
            throw new IOException("expected false actual='" + str + "' " + this.f40945b + "' at offset " + this.f40945b.getPosition());
        }
        if (cPeek == 'n') {
            z(Address.ADDRESS_NULL_PLACEHOLDER);
            return g20.j.f31167c;
        }
        if (cPeek == 't') {
            String str2 = new String(this.f40945b.w(4), a30.a.f570d);
            if (str2.equals("true")) {
                return g20.c.f30854e;
            }
            throw new IOException("expected true actual='" + str2 + "' " + this.f40945b + "' at offset " + this.f40945b.getPosition());
        }
        if (cPeek == 65535) {
            return null;
        }
        if (Character.isDigit(cPeek) || cPeek == '-' || cPeek == '+' || cPeek == '.') {
            return v();
        }
        long position = this.f40945b.getPosition();
        String strG = G();
        if (!strG.isEmpty()) {
            if ("endobj".equals(strG) || "endstream".equals(strG)) {
                this.f40945b.H0(strG.getBytes(a30.a.f570d));
            } else {
                Log.w("PdfBox-Android", "Skipped unexpected dir object = '" + strG + "' at offset " + this.f40945b.getPosition() + " (start offset: " + position + ")");
            }
            return null;
        }
        int iPeek = this.f40945b.peek();
        throw new IOException("Unknown dir object c='" + cPeek + "' cInt=" + ((int) cPeek) + " peek='" + ((char) iPeek) + "' peekInt=" + iPeek + " at offset " + this.f40945b.getPosition() + " (start offset: " + position + ")");
    }

    protected void y(char c11) throws IOException {
        char c12 = (char) this.f40945b.read();
        if (c12 == c11) {
            return;
        }
        throw new IOException("expected='" + c11 + "' actual='" + c12 + "' at offset " + this.f40945b.getPosition());
    }

    protected void z(String str) throws IOException {
        A(str.toCharArray(), false);
    }
}
