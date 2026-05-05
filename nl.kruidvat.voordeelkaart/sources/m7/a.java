package m7;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f49490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f49493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f49494h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f49495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f49497c;

    /* JADX INFO: renamed from: m7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0733a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f49498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f49499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g f49500c;

        public C0733a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z11) {
            return z11 ? a.f49494h : a.f49493g;
        }

        private void c(boolean z11) {
            this.f49498a = z11;
            this.f49500c = a.f49490d;
            this.f49499b = 2;
        }

        public a a() {
            return (this.f49499b == 2 && this.f49500c == a.f49490d) ? b(this.f49498a) : new a(this.f49498a, this.f49499b, this.f49500c);
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f49501f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f49502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f49503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f49504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f49505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f49506e;

        static {
            for (int i11 = 0; i11 < 1792; i11++) {
                f49501f[i11] = Character.getDirectionality(i11);
            }
        }

        b(CharSequence charSequence, boolean z11) {
            this.f49502a = charSequence;
            this.f49503b = z11;
            this.f49504c = charSequence.length();
        }

        private static byte c(char c11) {
            return c11 < 1792 ? f49501f[c11] : Character.getDirectionality(c11);
        }

        private byte f() {
            char cCharAt;
            int i11 = this.f49505d;
            do {
                int i12 = this.f49505d;
                if (i12 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f49502a;
                int i13 = i12 - 1;
                this.f49505d = i13;
                cCharAt = charSequence.charAt(i13);
                this.f49506e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f49505d = i11;
            this.f49506e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i11 = this.f49505d;
                if (i11 >= this.f49504c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f49502a;
                this.f49505d = i11 + 1;
                cCharAt = charSequence.charAt(i11);
                this.f49506e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i11 = this.f49505d;
            while (true) {
                int i12 = this.f49505d;
                if (i12 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f49502a;
                int i13 = i12 - 1;
                this.f49505d = i13;
                char cCharAt2 = charSequence.charAt(i13);
                this.f49506e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i14 = this.f49505d;
                        if (i14 > 0) {
                            CharSequence charSequence2 = this.f49502a;
                            int i15 = i14 - 1;
                            this.f49505d = i15;
                            cCharAt = charSequence2.charAt(i15);
                            this.f49506e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f49505d = i11;
            this.f49506e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i11 = this.f49505d;
            while (true) {
                int i12 = this.f49505d;
                if (i12 >= this.f49504c) {
                    this.f49505d = i11;
                    this.f49506e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f49502a;
                this.f49505d = i12 + 1;
                char cCharAt2 = charSequence.charAt(i12);
                this.f49506e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f49505d;
                        if (i13 < this.f49504c) {
                            CharSequence charSequence2 = this.f49502a;
                            this.f49505d = i13 + 1;
                            cCharAt = charSequence2.charAt(i13);
                            this.f49506e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f49502a.charAt(this.f49505d - 1);
            this.f49506e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f49502a, this.f49505d);
                this.f49505d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f49505d--;
            byte bC = c(this.f49506e);
            if (!this.f49503b) {
                return bC;
            }
            char c11 = this.f49506e;
            return c11 == '>' ? h() : c11 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f49502a.charAt(this.f49505d);
            this.f49506e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f49502a, this.f49505d);
                this.f49505d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f49505d++;
            byte bC = c(this.f49506e);
            if (!this.f49503b) {
                return bC;
            }
            char c11 = this.f49506e;
            return c11 == '<' ? i() : c11 == '&' ? g() : bC;
        }

        int d() {
            this.f49505d = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (this.f49505d < this.f49504c && i11 == 0) {
                byte b11 = b();
                if (b11 != 0) {
                    if (b11 == 1 || b11 == 2) {
                        if (i13 == 0) {
                            return 1;
                        }
                    } else if (b11 != 9) {
                        switch (b11) {
                            case 14:
                            case 15:
                                i13++;
                                i12 = -1;
                                continue;
                            case 16:
                            case 17:
                                i13++;
                                i12 = 1;
                                continue;
                            case 18:
                                i13--;
                                i12 = 0;
                                continue;
                        }
                    }
                } else if (i13 == 0) {
                    return -1;
                }
                i11 = i13;
            }
            if (i11 == 0) {
                return 0;
            }
            if (i12 != 0) {
                return i12;
            }
            while (this.f49505d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i11 == i13) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i11 == i13) {
                            return 1;
                        }
                        break;
                    case 18:
                        i13++;
                        continue;
                }
                i13--;
            }
            return 0;
        }

        int e() {
            this.f49505d = this.f49504c;
            int i11 = 0;
            while (true) {
                int i12 = i11;
                while (this.f49505d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i11 == 0) {
                            return -1;
                        }
                        if (i12 == 0) {
                            break;
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                        if (i12 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i12 == i11) {
                                    return -1;
                                }
                                i11--;
                                break;
                            case 16:
                            case 17:
                                if (i12 == i11) {
                                    return 1;
                                }
                                i11--;
                                break;
                            case 18:
                                i11++;
                                break;
                            default:
                                if (i12 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        g gVar = h.f49522c;
        f49490d = gVar;
        f49491e = Character.toString((char) 8206);
        f49492f = Character.toString((char) 8207);
        f49493g = new a(false, 2, gVar);
        f49494h = new a(true, 2, gVar);
    }

    a(boolean z11, int i11, g gVar) {
        this.f49495a = z11;
        this.f49496b = i11;
        this.f49497c = gVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0733a().a();
    }

    static boolean e(Locale locale) {
        return i.a(locale) == 1;
    }

    private String f(CharSequence charSequence, g gVar) {
        boolean zIsRtl = gVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f49495a || !(zIsRtl || b(charSequence) == 1)) ? this.f49495a ? (!zIsRtl || b(charSequence) == -1) ? f49492f : "" : "" : f49491e;
    }

    private String g(CharSequence charSequence, g gVar) {
        boolean zIsRtl = gVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f49495a || !(zIsRtl || a(charSequence) == 1)) ? this.f49495a ? (!zIsRtl || a(charSequence) == -1) ? f49492f : "" : "" : f49491e;
    }

    public boolean d() {
        return (this.f49496b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f49497c, true);
    }

    public CharSequence i(CharSequence charSequence, g gVar, boolean z11) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = gVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z11) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? h.f49521b : h.f49520a));
        }
        if (zIsRtl != this.f49495a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z11) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? h.f49521b : h.f49520a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f49497c, true);
    }

    public String k(String str, g gVar, boolean z11) {
        if (str == null) {
            return null;
        }
        return i(str, gVar, z11).toString();
    }
}
