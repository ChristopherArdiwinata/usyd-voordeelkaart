package x60;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0017\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u001c\u001a#\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001e\u001a#\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010\u001e\u001a#\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b#\u0010\u001c\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b$\u0010\u001e\u001a)\u0010(\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010,\u001a;\u00103\u001a\u00020\u0010*\u00020\u00062\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0010H\u0000¢\u0006\u0004\b3\u00104\u001a#\u00106\u001a\u00020\u0010*\u00020\u00062\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\u0010*\u00020\u00062\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b8\u00107\u001a#\u00109\u001a\u00020\u0010*\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b9\u0010:\u001a#\u0010;\u001a\u00020\u0010*\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b;\u0010:\u001a-\u0010<\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b<\u0010=\u001a-\u0010>\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\b>\u0010=\u001a=\u0010@\u001a\u00020\t*\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00102\b\b\u0002\u0010?\u001a\u00020\u0010H\u0002¢\u0006\u0004\b@\u0010A\u001aG\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0000\u0018\u00010D*\u00020\u00062\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00000B2\u0006\u0010%\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\u00020\t*\u00020\u00062\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\bG\u0010H\u001a-\u0010J\u001a\u00020\t*\u00020\u00062\u0006\u0010I\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\bJ\u0010K\u001a-\u0010L\u001a\u00020\t*\u00020\u00062\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\bL\u0010H\u001a-\u0010M\u001a\u00020\t*\u00020\u00062\u0006\u0010I\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u0010¢\u0006\u0004\bM\u0010K\u001a&\u0010N\u001a\u00020\u0010*\u00020\u00062\u0006\u00100\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\bN\u0010:\u001a&\u0010O\u001a\u00020\u0010*\u00020\u00062\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\bO\u00107\u001a?\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00130R*\u00020\u00062\u0006\u0010P\u001a\u00020\u00012\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u00102\b\b\u0002\u0010Q\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010T\u001aG\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00130R*\u00020\u00062\u000e\u0010P\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000U2\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u00102\b\b\u0002\u0010Q\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010W\u001a\u0017\u0010Y\u001a\u00020X2\u0006\u0010Q\u001a\u00020\tH\u0000¢\u0006\u0004\bY\u0010Z\u001a?\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\u00062\u0012\u0010P\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000U\"\u00020\u00002\b\b\u0002\u00102\u001a\u00020\u00102\b\b\u0002\u0010Q\u001a\u00020\t¢\u0006\u0004\b\\\u0010]\u001a7\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\u00062\n\u0010P\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u00102\b\b\u0002\u0010Q\u001a\u00020\t¢\u0006\u0004\b^\u0010_\u001a1\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\tH\u0002¢\u0006\u0004\b`\u0010a\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00000R*\u00020\u0006¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00000[*\u00020\u0006¢\u0006\u0004\bd\u0010e\u001a\u0015\u0010f\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0007¢\u0006\u0004\bf\u0010g\"\u0015\u0010j\u001a\u00020\u0013*\u00020\u00068F¢\u0006\u0006\u001a\u0004\bh\u0010i\"\u0015\u0010m\u001a\u00020\t*\u00020\u00068F¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006n"}, d2 = {"", "", "", "chars", "n1", "(Ljava/lang/String;[C)Ljava/lang/String;", "", "m1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "length", "padChar", "y0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "z0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "q0", "(Ljava/lang/CharSequence;)Z", "Lf40/g;", "range", "V0", "(Ljava/lang/String;Lf40/g;)Ljava/lang/String;", "U0", "(Ljava/lang/CharSequence;Lf40/g;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "e1", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "f1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "W0", "X0", "i1", "j1", "a1", "b1", "startIndex", "endIndex", "replacement", "J0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "H0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "I0", "thisOffset", "other", "otherOffset", "ignoreCase", "G0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "Q0", "(Ljava/lang/CharSequence;CZ)Z", "c0", "R0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "d0", "p0", "(Ljava/lang/CharSequence;[CIZ)I", "v0", "last", "l0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Ll30/s;", "g0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Ll30/s;", "j0", "(Ljava/lang/CharSequence;CIZ)I", "string", "k0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "r0", "s0", "Z", "Y", "delimiters", "limit", "Lw60/h;", "A0", "(Ljava/lang/CharSequence;[CIZI)Lw60/h;", "", "B0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lw60/h;", "Ll30/j0;", "K0", "(I)V", "", "M0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "L0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "N0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "w0", "(Ljava/lang/CharSequence;)Lw60/h;", "x0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "l1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "h0", "(Ljava/lang/CharSequence;)Lf40/g;", "indices", "i0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class g0 extends d0 {

    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x60/g0$a", "Lw60/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements w60.h<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f86139a;

        public a(CharSequence charSequence) {
            this.f86139a = charSequence;
        }

        @Override // w60.h
        public Iterator<String> iterator() {
            return new h(this.f86139a);
        }
    }

    private static final w60.h<f40.g> A0(CharSequence charSequence, final char[] cArr, int i11, final boolean z11, int i12) {
        K0(i12);
        return new e(charSequence, i11, i12, new z30.p() { // from class: x60.e0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return g0.E0(cArr, z11, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    private static final w60.h<f40.g> B0(CharSequence charSequence, String[] strArr, int i11, final boolean z11, int i12) {
        K0(i12);
        final List listF = kotlin.collections.n.f(strArr);
        return new e(charSequence, i11, i12, new z30.p() { // from class: x60.f0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return g0.F0(listF, z11, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    static /* synthetic */ w60.h C0(CharSequence charSequence, char[] cArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return A0(charSequence, cArr, i11, z11, i12);
    }

    static /* synthetic */ w60.h D0(CharSequence charSequence, String[] strArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return B0(charSequence, strArr, i11, z11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.s E0(char[] cArr, boolean z11, CharSequence DelimitedRangesSequence, int i11) {
        kotlin.jvm.internal.s.i(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iP0 = p0(DelimitedRangesSequence, cArr, i11, z11);
        if (iP0 < 0) {
            return null;
        }
        return l30.z.a(Integer.valueOf(iP0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.s F0(List list, boolean z11, CharSequence DelimitedRangesSequence, int i11) {
        kotlin.jvm.internal.s.i(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        l30.s<Integer, String> sVarG0 = g0(DelimitedRangesSequence, list, i11, z11, false);
        if (sVarG0 != null) {
            return l30.z.a(sVarG0.c(), Integer.valueOf(sVarG0.d().length()));
        }
        return null;
    }

    public static final boolean G0(CharSequence charSequence, int i11, CharSequence other, int i12, int i13, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        if (i12 < 0 || i11 < 0 || i11 > charSequence.length() - i13 || i12 > other.length() - i13) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!c.d(charSequence.charAt(i11 + i14), other.charAt(i12 + i14), z11)) {
                return false;
            }
        }
        return true;
    }

    public static String H0(String str, CharSequence prefix) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        if (!T0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String I0(String str, CharSequence suffix) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(suffix, "suffix");
        if (!f0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence J0(CharSequence charSequence, int i11, int i12, CharSequence replacement) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(replacement, "replacement");
        if (i12 >= i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i11);
            kotlin.jvm.internal.s.h(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i12, charSequence.length());
            kotlin.jvm.internal.s.h(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i12 + ") is less than start index (" + i11 + ").");
    }

    public static final void K0(int i11) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i11).toString());
    }

    public static final List<String> L0(CharSequence charSequence, char[] delimiters, boolean z11, int i11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return N0(charSequence, String.valueOf(delimiters[0]), z11, i11);
        }
        Iterable iterableZ = w60.k.z(C0(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterableZ, 10));
        Iterator it = iterableZ.iterator();
        while (it.hasNext()) {
            arrayList.add(U0(charSequence, (f40.g) it.next()));
        }
        return arrayList;
    }

    public static final List<String> M0(CharSequence charSequence, String[] delimiters, boolean z11, int i11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return N0(charSequence, str, z11, i11);
            }
        }
        Iterable iterableZ = w60.k.z(D0(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterableZ, 10));
        Iterator it = iterableZ.iterator();
        while (it.hasNext()) {
            arrayList.add(U0(charSequence, (f40.g) it.next()));
        }
        return arrayList;
    }

    private static final List<String> N0(CharSequence charSequence, String str, boolean z11, int i11) {
        K0(i11);
        int length = 0;
        int iK0 = k0(charSequence, str, 0, z11);
        if (iK0 == -1 || i11 == 1) {
            return kotlin.collections.u.e(charSequence.toString());
        }
        boolean z12 = i11 > 0;
        ArrayList arrayList = new ArrayList(z12 ? f40.k.j(i11, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iK0).toString());
            length = str.length() + iK0;
            if (z12 && arrayList.size() == i11 - 1) {
                break;
            }
            iK0 = k0(charSequence, str, length, z11);
        } while (iK0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List O0(CharSequence charSequence, char[] cArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return L0(charSequence, cArr, z11, i11);
    }

    public static /* synthetic */ List P0(CharSequence charSequence, String[] strArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return M0(charSequence, strArr, z11, i11);
    }

    public static final boolean Q0(CharSequence charSequence, char c11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return charSequence.length() > 0 && c.d(charSequence.charAt(0), c11, z11);
    }

    public static final boolean R0(CharSequence charSequence, CharSequence prefix, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(prefix, "prefix");
        return (!z11 && (charSequence instanceof String) && (prefix instanceof String)) ? d0.V((String) charSequence, (String) prefix, false, 2, null) : G0(charSequence, 0, prefix, 0, prefix.length(), z11);
    }

    public static /* synthetic */ boolean S0(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return Q0(charSequence, c11, z11);
    }

    public static /* synthetic */ boolean T0(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return R0(charSequence, charSequence2, z11);
    }

    public static final String U0(CharSequence charSequence, f40.g range) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.d().intValue() + 1).toString();
    }

    public static String V0(String str, f40.g range) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(range, "range");
        String strSubstring = str.substring(range.getStart().intValue(), range.d().intValue() + 1);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String W0(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iN0 = n0(str, c11, 0, false, 6, null);
        if (iN0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iN0 + 1, str.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String X0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(delimiter, "delimiter");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iO0 = o0(str, delimiter, 0, false, 6, null);
        if (iO0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iO0 + delimiter.length(), str.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean Y(CharSequence charSequence, char c11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return n0(charSequence, c11, 0, z11, 2, null) >= 0;
    }

    public static /* synthetic */ String Y0(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return W0(str, c11, str2);
    }

    public static boolean Z(CharSequence charSequence, CharSequence other, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(other, "other");
        return other instanceof String ? o0(charSequence, (String) other, 0, z11, 2, null) >= 0 : m0(charSequence, other, 0, charSequence.length(), z11, false, 16, null) >= 0;
    }

    public static /* synthetic */ String Z0(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return X0(str, str2, str3);
    }

    public static /* synthetic */ boolean a0(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return Y(charSequence, c11, z11);
    }

    public static String a1(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iT0 = t0(str, c11, 0, false, 6, null);
        if (iT0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iT0 + 1, str.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean b0(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return Z(charSequence, charSequence2, z11);
    }

    public static final String b1(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(delimiter, "delimiter");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iU0 = u0(str, delimiter, 0, false, 6, null);
        if (iU0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iU0 + delimiter.length(), str.length());
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean c0(CharSequence charSequence, char c11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return charSequence.length() > 0 && c.d(charSequence.charAt(i0(charSequence)), c11, z11);
    }

    public static /* synthetic */ String c1(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return a1(str, c11, str2);
    }

    public static final boolean d0(CharSequence charSequence, CharSequence suffix, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(suffix, "suffix");
        return (!z11 && (charSequence instanceof String) && (suffix instanceof String)) ? d0.G((String) charSequence, (String) suffix, false, 2, null) : G0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z11);
    }

    public static /* synthetic */ String d1(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return b1(str, str2, str3);
    }

    public static /* synthetic */ boolean e0(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c0(charSequence, c11, z11);
    }

    public static final String e1(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iN0 = n0(str, c11, 0, false, 6, null);
        if (iN0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iN0);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean f0(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return d0(charSequence, charSequence2, z11);
    }

    public static final String f1(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(delimiter, "delimiter");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iO0 = o0(str, delimiter, 0, false, 6, null);
        if (iO0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iO0);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final l30.s<Integer, String> g0(CharSequence charSequence, Collection<String> collection, int i11, boolean z11, boolean z12) {
        CharSequence charSequence2;
        Object next;
        boolean z13;
        Object next2;
        if (!z11 && collection.size() == 1) {
            String str = (String) kotlin.collections.u.S0(collection);
            int iO0 = !z12 ? o0(charSequence, str, i11, false, 4, null) : u0(charSequence, str, i11, false, 4, null);
            if (iO0 < 0) {
                return null;
            }
            return l30.z.a(Integer.valueOf(iO0), str);
        }
        CharSequence charSequence3 = charSequence;
        f40.e gVar = !z12 ? new f40.g(f40.k.f(i11, 0), charSequence3.length()) : f40.k.t(f40.k.j(i11, i0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iF = gVar.getFirst();
            int iG = gVar.getLast();
            int iH = gVar.getStep();
            if ((iH > 0 && iF <= iG) || (iH < 0 && iG <= iF)) {
                int i12 = iF;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z13 = z11;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z13 = z11;
                        if (d0.J(str2, 0, (String) charSequence3, i12, str2.length(), z13)) {
                            break;
                        }
                        z11 = z13;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i12 == iG) {
                            break;
                        }
                        i12 += iH;
                        z11 = z13;
                    } else {
                        return l30.z.a(Integer.valueOf(i12), str3);
                    }
                }
            }
        } else {
            boolean z14 = z11;
            int iF2 = gVar.getFirst();
            int iG2 = gVar.getLast();
            int iH2 = gVar.getStep();
            if ((iH2 > 0 && iF2 <= iG2) || (iH2 < 0 && iG2 <= iF2)) {
                int i13 = iF2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z15 = z14;
                        charSequence2 = charSequence3;
                        z14 = z15;
                        if (G0(str4, 0, charSequence2, i13, str4.length(), z15)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i13 == iG2) {
                            break;
                        }
                        i13 += iH2;
                        charSequence3 = charSequence2;
                    } else {
                        return l30.z.a(Integer.valueOf(i13), str5);
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String g1(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return e1(str, c11, str2);
    }

    public static f40.g h0(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return new f40.g(0, charSequence.length() - 1);
    }

    public static /* synthetic */ String h1(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return f1(str, str2, str3);
    }

    public static int i0(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static String i1(String str, char c11, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iT0 = t0(str, c11, 0, false, 6, null);
        if (iT0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iT0);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int j0(CharSequence charSequence, char c11, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? p0(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).indexOf(c11, i11);
    }

    public static String j1(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(delimiter, "delimiter");
        kotlin.jvm.internal.s.i(missingDelimiterValue, "missingDelimiterValue");
        int iU0 = u0(str, delimiter, 0, false, 6, null);
        if (iU0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iU0);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static int k0(CharSequence charSequence, String string, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(string, "string");
        return (z11 || !(charSequence instanceof String)) ? m0(charSequence, string, i11, charSequence.length(), z11, false, 16, null) : ((String) charSequence).indexOf(string, i11);
    }

    public static /* synthetic */ String k1(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return i1(str, c11, str2);
    }

    private static final int l0(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12) {
        f40.e gVar = !z12 ? new f40.g(f40.k.f(i11, 0), f40.k.j(i12, charSequence.length())) : f40.k.t(f40.k.j(i11, i0(charSequence)), f40.k.f(i12, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iF = gVar.getFirst();
            int iG = gVar.getLast();
            int iH = gVar.getStep();
            if ((iH <= 0 || iF > iG) && (iH >= 0 || iG > iF)) {
                return -1;
            }
            int i13 = iF;
            while (true) {
                String str = (String) charSequence2;
                boolean z13 = z11;
                if (d0.J(str, 0, (String) charSequence, i13, str.length(), z13)) {
                    return i13;
                }
                if (i13 == iG) {
                    return -1;
                }
                i13 += iH;
                z11 = z13;
            }
        } else {
            boolean z14 = z11;
            int iF2 = gVar.getFirst();
            int iG2 = gVar.getLast();
            int iH2 = gVar.getStep();
            if ((iH2 <= 0 || iF2 > iG2) && (iH2 >= 0 || iG2 > iF2)) {
                return -1;
            }
            int i14 = iF2;
            while (true) {
                boolean z15 = z14;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z14 = z15;
                if (G0(charSequence4, 0, charSequence3, i14, charSequence2.length(), z15)) {
                    return i14;
                }
                if (i14 == iG2) {
                    return -1;
                }
                i14 += iH2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static Boolean l1(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (kotlin.jvm.internal.s.e(str, "true")) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.s.e(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    static /* synthetic */ int m0(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z12 = false;
        }
        return l0(charSequence, charSequence2, i11, i12, z11, z12);
    }

    public static CharSequence m1(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zC = b.c(charSequence.charAt(!z11 ? i11 : length));
            if (z11) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    public static /* synthetic */ int n0(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return j0(charSequence, c11, i11, z11);
    }

    public static String n1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(chars, "chars");
        int length = str.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!kotlin.collections.n.a0(chars, str.charAt(i11))) {
                charSequenceSubSequence = str.subSequence(i11, str.length());
                break;
            }
            i11++;
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ int o0(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return k0(charSequence, str, i11, z11);
    }

    public static final int p0(CharSequence charSequence, char[] chars, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.n.S0(chars), i11);
        }
        int iF = f40.k.f(i11, 0);
        int iI0 = i0(charSequence);
        if (iF > iI0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iF);
            for (char c11 : chars) {
                if (c.d(c11, cCharAt, z11)) {
                    return iF;
                }
            }
            if (iF == iI0) {
                return -1;
            }
            iF++;
        }
    }

    public static boolean q0(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!b.c(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    public static final int r0(CharSequence charSequence, char c11, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? v0(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).lastIndexOf(c11, i11);
    }

    public static final int s0(CharSequence charSequence, String string, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(string, "string");
        return (z11 || !(charSequence instanceof String)) ? l0(charSequence, string, i11, 0, z11, true) : ((String) charSequence).lastIndexOf(string, i11);
    }

    public static /* synthetic */ int t0(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = i0(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return r0(charSequence, c11, i11, z11);
    }

    public static /* synthetic */ int u0(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = i0(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return s0(charSequence, str, i11, z11);
    }

    public static final int v0(CharSequence charSequence, char[] chars, int i11, boolean z11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        kotlin.jvm.internal.s.i(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.n.S0(chars), i11);
        }
        for (int iJ = f40.k.j(i11, i0(charSequence)); -1 < iJ; iJ--) {
            char cCharAt = charSequence.charAt(iJ);
            for (char c11 : chars) {
                if (c.d(c11, cCharAt, z11)) {
                    return iJ;
                }
            }
        }
        return -1;
    }

    public static final w60.h<String> w0(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return new a(charSequence);
    }

    public static List<String> x0(CharSequence charSequence) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        return w60.k.Z(w0(charSequence));
    }

    public static final CharSequence y0(CharSequence charSequence, int i11, char c11) {
        kotlin.jvm.internal.s.i(charSequence, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException("Desired length " + i11 + " is less than zero.");
        }
        if (i11 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i11);
        int length = i11 - charSequence.length();
        int i12 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c11);
                if (i12 == length) {
                    break;
                }
                i12++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String z0(String str, int i11, char c11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return y0(str, i11, c11).toString();
    }
}
