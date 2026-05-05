package c6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lx5/z3;", "target", "deleted", "a", "(JJ)J", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    public static final long a(long j11, long j12) {
        int iJ;
        int iL = z3.l(j11);
        int iK = z3.k(j11);
        if (z3.p(j12, j11)) {
            if (z3.d(j12, j11)) {
                iL = z3.l(j12);
                iK = iL;
            } else {
                if (z3.d(j11, j12)) {
                    iJ = z3.j(j12);
                } else if (z3.e(j12, iL)) {
                    iL = z3.l(j12);
                    iJ = z3.j(j12);
                } else {
                    iK = z3.l(j12);
                }
                iK -= iJ;
            }
        } else if (iK > z3.l(j12)) {
            iL -= z3.j(j12);
            iJ = z3.j(j12);
            iK -= iJ;
        }
        return a4.b(iL, iK);
    }
}
