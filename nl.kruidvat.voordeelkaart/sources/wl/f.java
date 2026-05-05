package wl;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import wl.c;

/* JADX INFO: compiled from: UPISelectedMode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwl/c;", "Lwl/e;", "a", "(Lwl/c;)Lwl/e;", "upi_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final e a(c cVar) {
        s.i(cVar, "<this>");
        if (cVar instanceof c.Intent) {
            return e.INTENT;
        }
        if (s.e(cVar, c.b.f84311a)) {
            return e.VPA;
        }
        throw new NoWhenBranchMatchedException();
    }
}
