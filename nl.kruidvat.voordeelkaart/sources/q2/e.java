package q2;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import w2.h0;

/* JADX INFO: compiled from: LazyGridSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\"\u0018\u0010\n\u001a\u00020\u0003*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lw2/q;", "Lp2/y1;", "orientation", "", "c", "(Lw2/q;Lp2/y1;)I", "b", "Lw2/h0;", "a", "(Lw2/h0;)I", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final int a(h0 h0Var) {
        return (int) (h0Var.e() == EnumC2622y1.Vertical ? h0Var.a() & 4294967295L : h0Var.a() >> 32);
    }

    public static final int b(w2.q qVar, EnumC2622y1 enumC2622y1) {
        return enumC2622y1 == EnumC2622y1.Vertical ? l6.o.j(qVar.n()) : l6.o.i(qVar.n());
    }

    public static final int c(w2.q qVar, EnumC2622y1 enumC2622y1) {
        return (int) (enumC2622y1 == EnumC2622y1.Vertical ? qVar.b() & 4294967295L : qVar.b() >> 32);
    }
}
