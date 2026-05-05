package k60;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e1 extends o2 implements o60.k, o60.l {
    public e1() {
        super(null);
    }

    /* JADX INFO: renamed from: T0 */
    public abstract e1 Q0(boolean z11);

    /* JADX INFO: renamed from: U0 */
    public abstract e1 S0(t1 t1Var);

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Iterator<q40.c> it = getAnnotations().iterator();
        while (it.hasNext()) {
            x60.r.q(sb2, "[", v50.n.O(v50.n.f80202k, it.next(), null, 2, null), "] ");
        }
        sb2.append(M0());
        if (!K0().isEmpty()) {
            kotlin.collections.g0.z0(K0(), sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "<", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ">" : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null);
        }
        if (N0()) {
            sb2.append("?");
        }
        return sb2.toString();
    }
}
