package x60;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u0000*\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a1\u0010\u001c\u001a\u00020\u0000*\u00020\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010!\u001a\u00020\u0002*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u0005\u001a+\u0010\"\u001a\u00020\u0002*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#\u001a#\u0010%\u001a\u00020\u0002*\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0005\u001a;\u0010)\u001a\u00020\u0002*\u00020\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010-\u001a\u00020\u0000*\u00020+2\u0006\u0010,\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"", "other", "", "ignoreCase", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "M", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "N", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Q", "", "z", "([C)Ljava/lang/String;", "", "startIndex", "endIndex", "A", "([CII)Ljava/lang/String;", "", "B", "([B)Ljava/lang/String;", "throwOnInvalidSequence", "C", "([BIIZ)Ljava/lang/String;", "E", "(Ljava/lang/String;)[B", "prefix", "T", m20.a.f49005b, "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "F", "thisOffset", "otherOffset", "length", "J", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "", "n", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class d0 extends c0 {
    public static String A(char[] cArr, int i11, int i12) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        kotlin.collections.d.INSTANCE.a(i11, i12, cArr.length);
        return new String(cArr, i11, i12 - i11);
    }

    public static String B(byte[] bArr) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        return new String(bArr, d.UTF_8);
    }

    public static final String C(byte[] bArr, int i11, int i12, boolean z11) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        kotlin.collections.d.INSTANCE.a(i11, i12, bArr.length);
        if (!z11) {
            return new String(bArr, i11, i12 - i11, d.UTF_8);
        }
        CharsetDecoder charsetDecoderNewDecoder = d.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i11, i12 - i11)).toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String D(byte[] bArr, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = bArr.length;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return C(bArr, i11, i12, z11);
    }

    public static byte[] E(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        byte[] bytes = str.getBytes(d.UTF_8);
        kotlin.jvm.internal.s.h(bytes, "getBytes(...)");
        return bytes;
    }

    public static boolean F(String str, String suffix, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(suffix, "suffix");
        return !z11 ? str.endsWith(suffix) : J(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean G(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return F(str, str2, z11);
    }

    public static boolean H(String str, String str2, boolean z11) {
        return str == null ? str2 == null : !z11 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean I(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return H(str, str2, z11);
    }

    public static boolean J(String str, int i11, String other, int i12, int i13, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        return !z11 ? str.regionMatches(i11, other, i12, i13) : str.regionMatches(z11, i11, other, i12, i13);
    }

    public static /* synthetic */ boolean K(String str, int i11, String str2, int i12, int i13, boolean z11, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            z11 = false;
        }
        return J(str, i11, str2, i12, i13, z11);
    }

    public static String L(CharSequence charSequence, int i11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i11 + com.modiface.mfecommon.utils.h.f20778d).toString());
        }
        if (i11 == 0) {
            return "";
        }
        int i12 = 1;
        if (i11 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                cArr[i13] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i11);
        if (1 <= i11) {
            while (true) {
                sb2.append(charSequence);
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.s.f(string);
        return string;
    }

    public static final String M(String str, char c11, char c12, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (!z11) {
            String strReplace = str.replace(c11, c12);
            kotlin.jvm.internal.s.h(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (c.d(cCharAt, c11, z11)) {
                cCharAt = c12;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static String N(String str, String oldValue, String newValue, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(oldValue, "oldValue");
        kotlin.jvm.internal.s.i(newValue, "newValue");
        int i11 = 0;
        int iK0 = g0.k0(str, oldValue, 0, z11);
        if (iK0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int iF = f40.k.f(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i11, iK0);
            sb2.append(newValue);
            i11 = iK0 + length;
            if (iK0 >= str.length()) {
                break;
            }
            iK0 = g0.k0(str, oldValue, iK0 + iF, z11);
        } while (iK0 > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String O(String str, char c11, char c12, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return M(str, c11, c12, z11);
    }

    public static /* synthetic */ String P(String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return N(str, str2, str3, z11);
    }

    public static final String Q(String str, String oldValue, String newValue, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(oldValue, "oldValue");
        kotlin.jvm.internal.s.i(newValue, "newValue");
        int iO0 = g0.o0(str, oldValue, 0, z11, 2, null);
        return iO0 < 0 ? str : g0.J0(str, iO0, oldValue.length() + iO0, newValue).toString();
    }

    public static /* synthetic */ String R(String str, String str2, String str3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return Q(str, str2, str3, z11);
    }

    public static boolean S(String str, String prefix, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        return !z11 ? str.startsWith(prefix, i11) : J(str, i11, prefix, 0, prefix.length(), z11);
    }

    public static boolean T(String str, String prefix, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        return !z11 ? str.startsWith(prefix) : J(str, 0, prefix, 0, prefix.length(), z11);
    }

    public static /* synthetic */ boolean U(String str, String str2, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return S(str, str2, i11, z11);
    }

    public static /* synthetic */ boolean V(String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return T(str, str2, z11);
    }

    public static String z(char[] cArr) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        return new String(cArr);
    }
}
