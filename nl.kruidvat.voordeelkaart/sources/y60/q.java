package y60;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import y60.r;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\n*\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, d2 = {"", "isoString", "Ly60/r;", "n", "(Ljava/lang/CharSequence;)Ly60/r;", "Ly60/i;", "instant", "", "j", "(Ly60/i;)Ljava/lang/String;", "", "year", "", "l", "(I)Z", "isLeapYear", "m", "(IZ)I", "maxLength", "x", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "", "a", "[I", "POWERS_OF_TEN", "b", "asciiDigitPositionsInIsoStringAfterYear", "c", "colonsInIsoOffsetString", "d", "asciiDigitsInIsoOffsetString", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f90078a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f90079b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f90080c = {3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f90081d = {1, 2, 4, 5, 7, 8};

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(i iVar) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        y yVarA = y.INSTANCE.a(iVar);
        int iG = yVarA.getYear();
        int i11 = 0;
        if (Math.abs(iG) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (iG >= 0) {
                sb3.append(iG + 10000);
                kotlin.jvm.internal.s.h(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(iG - 10000);
                kotlin.jvm.internal.s.h(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (iG >= 10000) {
                sb2.append('+');
            }
            sb2.append(iG);
        }
        sb2.append('-');
        k(sb2, sb2, yVarA.getMonth());
        sb2.append('-');
        k(sb2, sb2, yVarA.getDay());
        sb2.append('T');
        k(sb2, sb2, yVarA.getHour());
        sb2.append(':');
        k(sb2, sb2, yVarA.getMinute());
        sb2.append(':');
        k(sb2, sb2, yVarA.getSecond());
        if (yVarA.getNanosecond() != 0) {
            sb2.append(com.modiface.mfecommon.utils.h.f20778d);
            while (true) {
                int iE = yVarA.getNanosecond();
                iArr = f90078a;
                int i12 = i11 + 1;
                if (iE % iArr[i12] != 0) {
                    break;
                }
                i11 = i12;
            }
            int i13 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((yVarA.getNanosecond() / iArr[i13]) + iArr[9 - i13]);
            kotlin.jvm.internal.s.g(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    private static final void k(Appendable appendable, StringBuilder sb2, int i11) throws IOException {
        if (i11 < 10) {
            appendable.append('0');
        }
        sb2.append(i11);
    }

    public static final boolean l(int i11) {
        if ((i11 & 3) == 0) {
            return i11 % 100 != 0 || i11 % Constants.MINIMAL_ERROR_STATUS_CODE == 0;
        }
        return false;
    }

    private static final int m(int i11, boolean z11) {
        return i11 != 2 ? (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) ? 30 : 31 : z11 ? 29 : 28;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r n(CharSequence charSequence) {
        int i11;
        int i12;
        int i13;
        int i14;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new r.a("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i11 = 1;
        } else {
            i11 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i15 = i11;
        while (i15 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i15)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i15) - '0');
            i15++;
        }
        int i16 = i15 - i11;
        if (i16 > 10) {
            return v(charSequence, "Expected at most 10 digits for the year number, got " + i16 + " digits");
        }
        if (i16 == 10 && kotlin.jvm.internal.s.k(charSequence.charAt(i11), 50) >= 0) {
            return v(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i16 + " digits");
        }
        if (i16 < 4) {
            return v(charSequence, "The year number must be padded to 4 digits, got " + i16 + " digits");
        }
        if (cCharAt3 == '+' && i16 == 4) {
            return v(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i16 != 4) {
            return v(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i17 = iCharAt;
        int i18 = i15 + 16;
        if (charSequence.length() < i18) {
            return v(charSequence, "The input string is too short");
        }
        r.a aVarO = o(charSequence, "'-'", i15, new z30.l() { // from class: y60.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.p(((Character) obj).charValue()));
            }
        });
        if (aVarO != null) {
            return aVarO;
        }
        r.a aVarO2 = o(charSequence, "'-'", i15 + 3, new z30.l() { // from class: y60.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.r(((Character) obj).charValue()));
            }
        });
        if (aVarO2 != null) {
            return aVarO2;
        }
        r.a aVarO3 = o(charSequence, "'T' or 't'", i15 + 6, new z30.l() { // from class: y60.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.s(((Character) obj).charValue()));
            }
        });
        if (aVarO3 != null) {
            return aVarO3;
        }
        r.a aVarO4 = o(charSequence, "':'", i15 + 9, new z30.l() { // from class: y60.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.t(((Character) obj).charValue()));
            }
        });
        if (aVarO4 != null) {
            return aVarO4;
        }
        r.a aVarO5 = o(charSequence, "':'", i15 + 12, new z30.l() { // from class: y60.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.u(((Character) obj).charValue()));
            }
        });
        if (aVarO5 != null) {
            return aVarO5;
        }
        for (int i19 : f90079b) {
            r.a aVarO6 = o(charSequence, "an ASCII digit", i19 + i15, new z30.l() { // from class: y60.p
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(q.q(((Character) obj).charValue()));
                }
            });
            if (aVarO6 != null) {
                return aVarO6;
            }
        }
        int iW = w(charSequence, i15 + 1);
        int iW2 = w(charSequence, i15 + 4);
        int iW3 = w(charSequence, i15 + 7);
        int iW4 = w(charSequence, i15 + 10);
        int iW5 = w(charSequence, i15 + 13);
        int i21 = i15 + 15;
        if (charSequence.charAt(i21) == '.') {
            i21 = i18;
            int iCharAt2 = 0;
            while (i21 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i21)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i21) - '0');
                i21++;
            }
            int i22 = i21 - i18;
            if (1 > i22 || i22 >= 10) {
                return v(charSequence, "1..9 digits are supported for the fraction of the second, got " + i22 + " digits");
            }
            i12 = iCharAt2 * f90078a[9 - i22];
        } else {
            i12 = 0;
        }
        if (i21 >= charSequence.length()) {
            return v(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i21);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i21;
            if (length > 9) {
                return v(charSequence, "The UTC offset string \"" + x(charSequence.subSequence(i21, charSequence.length()).toString(), 16) + "\" is too long");
            }
            if (length % 3 != 0) {
                return v(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i21, charSequence.length()).toString() + '\"');
            }
            for (int i23 : f90080c) {
                int i24 = i21 + i23;
                if (i24 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i24) != ':') {
                    return v(charSequence, "Expected ':' at index " + i24 + ", got '" + charSequence.charAt(i24) + '\'');
                }
            }
            int[] iArr = f90081d;
            int length2 = iArr.length;
            int i25 = 0;
            while (i25 < length2) {
                int i26 = iArr[i25] + i21;
                if (i26 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i26);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    return v(charSequence, "Expected an ASCII digit at index " + i26 + ", got '" + charSequence.charAt(i26) + '\'');
                }
                i25++;
                iArr = iArr2;
            }
            int iW6 = w(charSequence, i21 + 1);
            i13 = 3;
            int iW7 = length > 3 ? w(charSequence, i21 + 4) : 0;
            int iW8 = length > 6 ? w(charSequence, i21 + 7) : 0;
            if (iW7 > 59) {
                return v(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iW7);
            }
            if (iW8 > 59) {
                return v(charSequence, "Expected offset-second-of-minute in 0..59, got " + iW8);
            }
            if (iW6 > 17 && (iW6 != 18 || iW7 != 0 || iW8 != 0)) {
                return v(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i21, charSequence.length()).toString());
            }
            i14 = (cCharAt4 == '-' ? -1 : 1) * ((iW6 * 3600) + (iW7 * 60) + iW8);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return v(charSequence, "Expected the UTC offset at position " + i21 + ", got '" + cCharAt4 + '\'');
            }
            int i27 = i21 + 1;
            if (charSequence.length() != i27) {
                return v(charSequence, "Extra text after the instant at position " + i27);
            }
            i14 = 0;
            i13 = 3;
        }
        if (1 > iW || iW >= 13) {
            return v(charSequence, "Expected a month number in 1..12, got " + iW);
        }
        if (1 > iW2 || iW2 > m(iW, l(i17))) {
            return v(charSequence, "Expected a valid day-of-month for month " + iW + " of year " + i17 + ", got " + iW2);
        }
        if (iW3 > 23) {
            return v(charSequence, "Expected hour in 0..23, got " + iW3);
        }
        if (iW4 > 59) {
            return v(charSequence, "Expected minute-of-hour in 0..59, got " + iW4);
        }
        if (iW5 > 59) {
            return v(charSequence, "Expected second-of-minute in 0..59, got " + iW5);
        }
        y yVar = new y(i17, iW, iW2, iW3, iW4, iW5, i12);
        long jG = yVar.getYear();
        long j11 = ((long) 365) * jG;
        long jD = (jG >= 0 ? j11 + (((((long) i13) + jG) / ((long) 4)) - ((((long) 99) + jG) / ((long) 100))) + ((jG + ((long) 399)) / ((long) Constants.MINIMAL_ERROR_STATUS_CODE)) : j11 - (((jG / ((long) (-4))) - (jG / ((long) (-100)))) + (jG / ((long) (-400))))) + ((long) (((yVar.getMonth() * 367) - 362) / 12)) + ((long) (yVar.getDay() - 1));
        if (yVar.getMonth() > 2) {
            jD = !l(yVar.getYear()) ? jD - 2 : (-1) + jD;
        }
        return new r.b((((jD - ((long) 719528)) * ((long) 86400)) + ((long) (((yVar.getHour() * 3600) + (yVar.getMinute() * 60)) + yVar.getSecond()))) - ((long) i14), yVar.getNanosecond());
    }

    private static final r.a o(CharSequence charSequence, String str, int i11, z30.l<? super Character, Boolean> lVar) {
        char cCharAt = charSequence.charAt(i11);
        if (lVar.invoke(Character.valueOf(cCharAt)).booleanValue()) {
            return null;
        }
        return v(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(char c11) {
        return c11 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(char c11) {
        return '0' <= c11 && c11 < ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(char c11) {
        return c11 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(char c11) {
        return c11 == 'T' || c11 == 't';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(char c11) {
        return c11 == ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(char c11) {
        return c11 == ':';
    }

    private static final r.a v(CharSequence charSequence, String str) {
        return new r.a(str + " when parsing an Instant from \"" + x(charSequence, 64) + '\"', charSequence);
    }

    private static final int w(CharSequence charSequence, int i11) {
        return ((charSequence.charAt(i11) - '0') * 10) + (charSequence.charAt(i11 + 1) - '0');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String x(CharSequence charSequence, int i11) {
        if (charSequence.length() <= i11) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i11).toString() + "...";
    }
}
