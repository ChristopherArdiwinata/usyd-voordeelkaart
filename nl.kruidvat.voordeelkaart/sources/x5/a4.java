package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextRange.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"", "Lx5/z3;", "range", "", "e", "(Ljava/lang/CharSequence;J)Ljava/lang/String;", "", "start", "end", "b", "(II)J", "index", "a", "(I)J", "minimumValue", "maximumValue", "c", "(JII)J", "", "d", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a4 {
    public static final long a(int i11) {
        return b(i11, i11);
    }

    public static final long b(int i11, int i12) {
        return z3.c(d(i11, i12));
    }

    public static final long c(long j11, int i11, int i12) {
        int iN = z3.n(j11);
        if (iN < i11) {
            iN = i11;
        }
        if (iN > i12) {
            iN = i12;
        }
        int i13 = z3.i(j11);
        if (i13 >= i11) {
            i11 = i13;
        }
        if (i11 <= i12) {
            i12 = i11;
        }
        return (iN == z3.n(j11) && i12 == z3.i(j11)) ? j11 : b(iN, i12);
    }

    private static final long d(int i11, int i12) {
        if (!(i11 >= 0 && i12 >= 0)) {
            d6.a.a("start and end cannot be negative. [start: " + i11 + ", end: " + i12 + ']');
        }
        return (((long) i12) & 4294967295L) | (((long) i11) << 32);
    }

    public static final String e(CharSequence charSequence, long j11) {
        return charSequence.subSequence(z3.l(j11), z3.k(j11)).toString();
    }
}
