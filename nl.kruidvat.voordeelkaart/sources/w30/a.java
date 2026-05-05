package w30;

import com.adyen.threeds2.R;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Base64.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0016\b\u0017\u0018\u0000 (2\u00020\u0001:\u000202B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b%\u0010&J)\u0010(\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020'2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b*\u0010&J7\u0010+\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b+\u0010\u0014J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b/\u0010\u001dJ'\u00100\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b0\u0010)J'\u00101\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b1\u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b5\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u00106\u001a\u0004\b7\u00108R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u00109\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00106¨\u0006="}, d2 = {"Lw30/a;", "", "", "isUrlSafe", "isMimeScheme", "", "mimeLineLength", "Lw30/a$b;", "paddingOption", "<init>", "(ZZILw30/a$b;)V", "r", "()Z", "", "source", "destination", "destinationOffset", "startIndex", "endIndex", "j", "([B[BIII)I", "padIndex", "byteStart", "q", "([BIII)I", "Ll30/j0;", "d", "(I)V", "s", "([BII)I", "destinationSize", "capacityNeeded", "c", "(III)V", "", "l", "([BII)Ljava/lang/String;", "g", "([BII)[B", "", "f", "(Ljava/lang/CharSequence;II)[B", "p", "n", "sourceSize", "o", "(I)I", "k", "b", "e", "a", "Z", "isUrlSafe$kotlin_stdlib", "isMimeScheme$kotlin_stdlib", "I", "getMimeLineLength$kotlin_stdlib", "()I", "Lw30/a$b;", "getPaddingOption$kotlin_stdlib", "()Lw30/a$b;", "mimeGroupsPerLine", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f82872g = {13, 10};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f82873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f82874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f82875j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isUrlSafe;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isMimeScheme;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mimeLineLength;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b paddingOption;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mimeGroupsPerLine;

    /* JADX INFO: renamed from: w30.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Base64.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lw30/a$a;", "Lw30/a;", "<init>", "()V", "UrlSafe", "Lw30/a;", "t", "()Lw30/a;", "", "bitsPerByte", "I", "bitsPerSymbol", "bytesPerGroup", "symbolsPerGroup", "", "padSymbol", "B", "lineLengthMime", "lineLengthPem", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends a {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a t() {
            return a.f82873h;
        }

        private Companion() {
            super(false, false, -1, b.PRESENT, null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Base64.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lw30/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "PRESENT", "ABSENT", "PRESENT_OPTIONAL", "ABSENT_OPTIONAL", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PRESENT = new b("PRESENT", 0);
        public static final b ABSENT = new b("ABSENT", 1);
        public static final b PRESENT_OPTIONAL = new b("PRESENT_OPTIONAL", 2);
        public static final b ABSENT_OPTIONAL = new b("ABSENT_OPTIONAL", 3);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{PRESENT, ABSENT, PRESENT_OPTIONAL, ABSENT_OPTIONAL};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    static {
        b bVar = b.PRESENT;
        f82873h = new a(true, false, -1, bVar);
        f82874i = new a(false, true, 76, bVar);
        f82875j = new a(false, true, 64, bVar);
    }

    public /* synthetic */ a(boolean z11, boolean z12, int i11, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, i11, bVar);
    }

    private final void c(int destinationSize, int destinationOffset, int capacityNeeded) {
        if (destinationOffset < 0 || destinationOffset > destinationSize) {
            throw new IndexOutOfBoundsException("destination offset: " + destinationOffset + ", destination size: " + destinationSize);
        }
        int i11 = destinationOffset + capacityNeeded;
        if (i11 < 0 || i11 > destinationSize) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + destinationOffset + ", destination size: " + destinationSize + ", capacity needed: " + capacityNeeded);
        }
    }

    private final void d(int padIndex) {
        if (this.paddingOption != b.ABSENT) {
            return;
        }
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + padIndex);
    }

    public static /* synthetic */ byte[] h(a aVar, CharSequence charSequence, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = charSequence.length();
        }
        return aVar.f(charSequence, i11, i12);
    }

    public static /* synthetic */ byte[] i(a aVar, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return aVar.g(bArr, i11, i12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00db, code lost:
    
        if (r7 == (-2)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00de, code lost:
    
        if (r7 == (-8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e0, code lost:
    
        if (r4 != 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e6, code lost:
    
        if (r19.paddingOption == w30.a.b.PRESENT) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f0, code lost:
    
        throw new java.lang.IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f1, code lost:
    
        if (r8 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        r3 = s(r20, r6, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
    
        if (r3 < r24) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        return r9 - r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fc, code lost:
    
        r1 = r20[r3] & 255;
        r4 = new java.lang.StringBuilder();
        r4.append("Symbol '");
        r4.append((char) r1);
        r4.append("'(");
        r1 = java.lang.Integer.toString(r1, x60.a.a(r23));
        kotlin.jvm.internal.s.h(r1, "toString(...)");
        r4.append(r1);
        r4.append(") at index ");
        r4.append(r3 - 1);
        r4.append(" is prohibited after the pad character");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0135, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013d, code lost:
    
        throw new java.lang.IllegalArgumentException("The pad bits must be zeros");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        throw new java.lang.IllegalArgumentException("The last unit of input does not have enough bits");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int j(byte[] r20, byte[] r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w30.a.j(byte[], byte[], int, int, int):int");
    }

    public static /* synthetic */ String m(a aVar, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return aVar.l(bArr, i11, i12);
    }

    private final int q(byte[] source, int padIndex, int endIndex, int byteStart) {
        if (byteStart == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + padIndex);
        }
        if (byteStart == -6) {
            d(padIndex);
            return padIndex + 1;
        }
        if (byteStart != -4) {
            if (byteStart == -2) {
                return padIndex + 1;
            }
            throw new IllegalStateException("Unreachable");
        }
        d(padIndex);
        int iS = s(source, padIndex + 1, endIndex);
        if (iS != endIndex && source[iS] == 61) {
            return iS + 1;
        }
        throw new IllegalArgumentException("Missing one pad character at index " + iS);
    }

    private final boolean r() {
        b bVar = this.paddingOption;
        return bVar == b.PRESENT || bVar == b.PRESENT_OPTIONAL;
    }

    private final int s(byte[] source, int startIndex, int endIndex) {
        if (!this.isMimeScheme) {
            return startIndex;
        }
        while (startIndex < endIndex) {
            if (w30.b.f82882b[source[startIndex] & 255] != -1) {
                break;
            }
            startIndex++;
        }
        return startIndex;
    }

    public final byte[] b(CharSequence source, int startIndex, int endIndex) {
        s.i(source, "source");
        e(source.length(), startIndex, endIndex);
        byte[] bArr = new byte[endIndex - startIndex];
        int i11 = 0;
        while (startIndex < endIndex) {
            char cCharAt = source.charAt(startIndex);
            if (cCharAt <= 255) {
                bArr[i11] = (byte) cCharAt;
                i11++;
            } else {
                bArr[i11] = 63;
                i11++;
            }
            startIndex++;
        }
        return bArr;
    }

    public final void e(int sourceSize, int startIndex, int endIndex) {
        d.INSTANCE.a(startIndex, endIndex, sourceSize);
    }

    public final byte[] f(CharSequence source, int startIndex, int endIndex) {
        byte[] bArrB;
        s.i(source, "source");
        if (source instanceof String) {
            String str = (String) source;
            e(str.length(), startIndex, endIndex);
            String strSubstring = str.substring(startIndex, endIndex);
            s.h(strSubstring, "substring(...)");
            Charset charset = x60.d.ISO_8859_1;
            s.g(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrB = strSubstring.getBytes(charset);
            s.h(bArrB, "getBytes(...)");
        } else {
            bArrB = b(source, startIndex, endIndex);
        }
        return i(this, bArrB, 0, 0, 6, null);
    }

    public final byte[] g(byte[] source, int startIndex, int endIndex) {
        s.i(source, "source");
        e(source.length, startIndex, endIndex);
        int iK = k(source, startIndex, endIndex);
        byte[] bArr = new byte[iK];
        if (j(source, bArr, 0, startIndex, endIndex) == iK) {
            return bArr;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int k(byte[] source, int startIndex, int endIndex) {
        s.i(source, "source");
        int i11 = endIndex - startIndex;
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + startIndex + ", endIndex: " + endIndex);
        }
        if (this.isMimeScheme) {
            while (true) {
                if (startIndex >= endIndex) {
                    break;
                }
                int i12 = w30.b.f82882b[source[startIndex] & 255];
                if (i12 < 0) {
                    if (i12 == -2) {
                        i11 -= endIndex - startIndex;
                        break;
                    }
                    i11--;
                }
                startIndex++;
            }
        } else if (source[endIndex - 1] == 61) {
            i11 = source[endIndex + (-2)] == 61 ? i11 - 2 : i11 - 1;
        }
        return (int) ((((long) i11) * ((long) 6)) / ((long) 8));
    }

    public final String l(byte[] source, int startIndex, int endIndex) {
        s.i(source, "source");
        return new String(p(source, startIndex, endIndex), x60.d.ISO_8859_1);
    }

    public final int n(byte[] source, byte[] destination, int destinationOffset, int startIndex, int endIndex) {
        int i11 = startIndex;
        s.i(source, "source");
        s.i(destination, "destination");
        e(source.length, i11, endIndex);
        c(destination.length, destinationOffset, o(endIndex - i11));
        byte[] bArr = this.isUrlSafe ? w30.b.f82883c : w30.b.f82881a;
        int i12 = this.isMimeScheme ? this.mimeGroupsPerLine : Integer.MAX_VALUE;
        int i13 = destinationOffset;
        while (i11 + 2 < endIndex) {
            int iMin = Math.min((endIndex - i11) / 3, i12);
            for (int i14 = 0; i14 < iMin; i14++) {
                int i15 = source[i11] & 255;
                int i16 = i11 + 2;
                int i17 = source[i11 + 1] & 255;
                i11 += 3;
                int i18 = (i17 << 8) | (i15 << 16) | (source[i16] & 255);
                destination[i13] = bArr[i18 >>> 18];
                destination[i13 + 1] = bArr[(i18 >>> 12) & 63];
                int i19 = i13 + 3;
                destination[i13 + 2] = bArr[(i18 >>> 6) & 63];
                i13 += 4;
                destination[i19] = bArr[i18 & 63];
            }
            if (iMin == i12 && i11 != endIndex) {
                int i21 = i13 + 1;
                byte[] bArr2 = f82872g;
                destination[i13] = bArr2[0];
                i13 += 2;
                destination[i21] = bArr2[1];
            }
        }
        int i22 = endIndex - i11;
        if (i22 == 1) {
            int i23 = i11 + 1;
            int i24 = (source[i11] & 255) << 4;
            destination[i13] = bArr[i24 >>> 6];
            int i25 = i13 + 2;
            destination[i13 + 1] = bArr[i24 & 63];
            if (r()) {
                int i26 = i13 + 3;
                destination[i25] = 61;
                i13 += 4;
                destination[i26] = 61;
                i11 = i23;
            } else {
                i11 = i23;
                i13 = i25;
            }
        } else if (i22 == 2) {
            int i27 = i11 + 1;
            int i28 = source[i11] & 255;
            i11 += 2;
            int i29 = ((source[i27] & 255) << 2) | (i28 << 10);
            destination[i13] = bArr[i29 >>> 12];
            destination[i13 + 1] = bArr[(i29 >>> 6) & 63];
            int i31 = i13 + 3;
            destination[i13 + 2] = bArr[i29 & 63];
            if (r()) {
                i13 += 4;
                destination[i31] = 61;
            } else {
                i13 = i31;
            }
        }
        if (i11 == endIndex) {
            return i13 - destinationOffset;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int o(int sourceSize) {
        int i11 = sourceSize / 3;
        int i12 = sourceSize % 3;
        int i13 = i11 * 4;
        if (i12 != 0) {
            i13 += r() ? 4 : i12 + 1;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        if (this.isMimeScheme) {
            i13 += ((i13 - 1) / this.mimeLineLength) * 2;
        }
        if (i13 >= 0) {
            return i13;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    public final byte[] p(byte[] source, int startIndex, int endIndex) {
        s.i(source, "source");
        e(source.length, startIndex, endIndex);
        byte[] bArr = new byte[o(endIndex - startIndex)];
        n(source, bArr, 0, startIndex, endIndex);
        return bArr;
    }

    private a(boolean z11, boolean z12, int i11, b bVar) {
        this.isUrlSafe = z11;
        this.isMimeScheme = z12;
        this.mimeLineLength = i11;
        this.paddingOption = bVar;
        if (z11 && z12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.mimeGroupsPerLine = i11 / 4;
    }
}
