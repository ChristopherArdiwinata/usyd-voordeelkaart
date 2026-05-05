package x60;

import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"", "", "p1", "(Ljava/lang/CharSequence;)C", "q1", "", "", "n", "o1", "(Ljava/lang/String;I)Ljava/lang/String;", "r1", "s1", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class i0 extends h0 {
    public static final String o1(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(f40.k.j(i11, str.length()));
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    public static char p1(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(g0.i0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char q1(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static String r1(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(0, f40.k.j(i11, str.length()));
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    public static String s1(String str, int i11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (i11 >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - f40.k.j(i11, length));
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }
}
