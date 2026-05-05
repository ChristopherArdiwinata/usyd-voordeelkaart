package io.grpc.okhttp.internal;

import com.adyen.threeds2.R;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: DistinguishedNameParser.java */
/* JADX INFO: loaded from: classes5.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f39705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char[] f39706g;

    public d(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f39700a = name;
        this.f39701b = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f39703d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f39704e - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a() {
        /*
            r8 = this;
            int r0 = r8.f39702c
            r8.f39703d = r0
            r8.f39704e = r0
        L6:
            int r0 = r8.f39702c
            int r1 = r8.f39701b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f39706g
            int r2 = r8.f39703d
            int r3 = r8.f39704e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.f39706g
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.f39704e
            int r4 = r3 + 1
            r8.f39704e = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.f39702c = r0
            goto L6
        L3e:
            int r0 = r8.f39704e
            int r2 = r0 + 1
            r8.f39704e = r2
            char r2 = r8.d()
            r1[r0] = r2
            int r0 = r8.f39702c
            int r0 = r0 + 1
            r8.f39702c = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.f39703d
            int r3 = r8.f39704e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.f39704e
            r8.f39705f = r2
            int r0 = r0 + 1
            r8.f39702c = r0
            int r0 = r2 + 1
            r8.f39704e = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.f39702c
            int r1 = r8.f39701b
            if (r0 >= r1) goto L83
            char[] r2 = r8.f39706g
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.f39704e
            int r7 = r1 + 1
            r8.f39704e = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.f39702c = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.f39706g
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f39706g
            int r2 = r8.f39703d
            int r3 = r8.f39705f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.d.a():java.lang.String");
    }

    private int c(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        if (i14 >= this.f39701b) {
            throw new IllegalStateException("Malformed DN: " + this.f39700a);
        }
        char[] cArr = this.f39706g;
        char c11 = cArr[i11];
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i12 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f39700a);
            }
            i12 = c11 - '7';
        }
        char c12 = cArr[i14];
        if (c12 >= '0' && c12 <= '9') {
            i13 = c12 - '0';
        } else if (c12 >= 'a' && c12 <= 'f') {
            i13 = c12 - 'W';
        } else {
            if (c12 < 'A' || c12 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f39700a);
            }
            i13 = c12 - '7';
        }
        return (i12 << 4) + i13;
    }

    private char d() {
        int i11 = this.f39702c + 1;
        this.f39702c = i11;
        if (i11 == this.f39701b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f39700a);
        }
        char c11 = this.f39706g[i11];
        if (c11 == ' ' || c11 == '%' || c11 == '\\' || c11 == '_' || c11 == '\"' || c11 == '#') {
            return c11;
        }
        switch (c11) {
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case ',':
                return c11;
            default:
                switch (c11) {
                    case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                        return c11;
                    default:
                        return e();
                }
        }
    }

    private char e() {
        int i11;
        int i12;
        int iC = c(this.f39702c);
        this.f39702c++;
        if (iC < 128) {
            return (char) iC;
        }
        if (iC < 192 || iC > 247) {
            return '?';
        }
        if (iC <= 223) {
            i11 = iC & 31;
            i12 = 1;
        } else if (iC <= 239) {
            i11 = iC & 15;
            i12 = 2;
        } else {
            i11 = iC & 7;
            i12 = 3;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = this.f39702c;
            int i15 = i14 + 1;
            this.f39702c = i15;
            if (i15 == this.f39701b || this.f39706g[i15] != '\\') {
                return '?';
            }
            int i16 = i14 + 2;
            this.f39702c = i16;
            int iC2 = c(i16);
            this.f39702c++;
            if ((iC2 & 192) != 128) {
                return '?';
            }
            i11 = (i11 << 6) + (iC2 & 63);
        }
        return (char) i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f39704e = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String f() {
        /*
            r6 = this;
            int r0 = r6.f39702c
            int r1 = r0 + 4
            int r2 = r6.f39701b
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L98
            r6.f39703d = r0
            int r0 = r0 + 1
            r6.f39702c = r0
        L10:
            int r0 = r6.f39702c
            int r1 = r6.f39701b
            if (r0 == r1) goto L54
            char[] r1 = r6.f39706g
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L54
            r4 = 44
            if (r2 == r4) goto L54
            r4 = 59
            if (r2 != r4) goto L27
            goto L54
        L27:
            r4 = 32
            if (r2 != r4) goto L42
            r6.f39704e = r0
            int r0 = r0 + 1
            r6.f39702c = r0
        L31:
            int r0 = r6.f39702c
            int r1 = r6.f39701b
            if (r0 >= r1) goto L56
            char[] r1 = r6.f39706g
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.f39702c = r0
            goto L31
        L42:
            r4 = 65
            if (r2 < r4) goto L4f
            r4 = 70
            if (r2 > r4) goto L4f
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L4f:
            int r0 = r0 + 1
            r6.f39702c = r0
            goto L10
        L54:
            r6.f39704e = r0
        L56:
            int r0 = r6.f39704e
            int r1 = r6.f39703d
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L81
            r2 = r0 & 1
            if (r2 == 0) goto L81
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L69:
            if (r4 >= r2) goto L77
            int r5 = r6.c(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f39706g
            int r3 = r6.f39703d
            r1.<init>(r2, r3, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f39700a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L98:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f39700a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.d.f():java.lang.String");
    }

    private String g() {
        int i11;
        int i12;
        int i13;
        int i14;
        char c11;
        int i15;
        int i16;
        char c12;
        char c13;
        while (true) {
            i11 = this.f39702c;
            i12 = this.f39701b;
            if (i11 >= i12 || this.f39706g[i11] != ' ') {
                break;
            }
            this.f39702c = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.f39703d = i11;
        this.f39702c = i11 + 1;
        while (true) {
            i13 = this.f39702c;
            i14 = this.f39701b;
            if (i13 >= i14 || (c13 = this.f39706g[i13]) == '=' || c13 == ' ') {
                break;
            }
            this.f39702c = i13 + 1;
        }
        if (i13 >= i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f39700a);
        }
        this.f39704e = i13;
        if (this.f39706g[i13] == ' ') {
            while (true) {
                i15 = this.f39702c;
                i16 = this.f39701b;
                if (i15 >= i16 || (c12 = this.f39706g[i15]) == '=' || c12 != ' ') {
                    break;
                }
                this.f39702c = i15 + 1;
            }
            if (this.f39706g[i15] != '=' || i15 == i16) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f39700a);
            }
        }
        this.f39702c++;
        while (true) {
            int i17 = this.f39702c;
            if (i17 >= this.f39701b || this.f39706g[i17] != ' ') {
                break;
            }
            this.f39702c = i17 + 1;
        }
        int i18 = this.f39704e;
        int i19 = this.f39703d;
        if (i18 - i19 > 4) {
            char[] cArr = this.f39706g;
            if (cArr[i19 + 3] == '.' && (((c11 = cArr[i19]) == 'O' || c11 == 'o') && ((cArr[i19 + 1] == 'I' || cArr[i19 + 1] == 'i') && (cArr[i19 + 2] == 'D' || cArr[i19 + 2] == 'd')))) {
                this.f39703d = i19 + 4;
            }
        }
        char[] cArr2 = this.f39706g;
        int i21 = this.f39703d;
        return new String(cArr2, i21, i18 - i21);
    }

    private String h() {
        int i11 = this.f39702c + 1;
        this.f39702c = i11;
        this.f39703d = i11;
        this.f39704e = i11;
        while (true) {
            int i12 = this.f39702c;
            if (i12 == this.f39701b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f39700a);
            }
            char[] cArr = this.f39706g;
            char c11 = cArr[i12];
            if (c11 == '\"') {
                this.f39702c = i12 + 1;
                while (true) {
                    int i13 = this.f39702c;
                    if (i13 >= this.f39701b || this.f39706g[i13] != ' ') {
                        break;
                    }
                    this.f39702c = i13 + 1;
                }
                char[] cArr2 = this.f39706g;
                int i14 = this.f39703d;
                return new String(cArr2, i14, this.f39704e - i14);
            }
            if (c11 == '\\') {
                cArr[this.f39704e] = d();
            } else {
                cArr[this.f39704e] = c11;
            }
            this.f39702c++;
            this.f39704e++;
        }
    }

    public String b(String str) {
        this.f39702c = 0;
        this.f39703d = 0;
        this.f39704e = 0;
        this.f39705f = 0;
        this.f39706g = this.f39700a.toCharArray();
        String strG = g();
        if (strG == null) {
            return null;
        }
        do {
            int i11 = this.f39702c;
            if (i11 == this.f39701b) {
                return null;
            }
            char c11 = this.f39706g[i11];
            String strA = c11 != '\"' ? c11 != '#' ? (c11 == '+' || c11 == ',' || c11 == ';') ? "" : a() : f() : h();
            if (str.equalsIgnoreCase(strG)) {
                return strA;
            }
            int i12 = this.f39702c;
            if (i12 >= this.f39701b) {
                return null;
            }
            char c12 = this.f39706g[i12];
            if (c12 != ',' && c12 != ';' && c12 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f39700a);
            }
            this.f39702c = i12 + 1;
            strG = g();
        } while (strG != null);
        throw new IllegalStateException("Malformed DN: " + this.f39700a);
    }
}
