package w2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.EnumC2622y1;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lw2/h0;", "", "a", "(Lw2/h0;)I", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    public static final int a(h0 h0Var) {
        boolean z11 = h0Var.e() == EnumC2622y1.Vertical;
        List<q> listK = h0Var.k();
        if (listK.isEmpty()) {
            return 0;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < listK.size()) {
            int iB = b(z11, h0Var, i11);
            if (iB == -1) {
                i11++;
            } else {
                int iMax = 0;
                while (i11 < listK.size() && b(z11, h0Var, i11) == iB) {
                    iMax = Math.max(iMax, (int) (z11 ? listK.get(i11).b() & 4294967295L : listK.get(i11).b() >> 32));
                    i11++;
                }
                i12 += iMax;
                i13++;
            }
        }
        return (i12 / i13) + h0Var.j();
    }

    private static final int b(boolean z11, h0 h0Var, int i11) {
        return z11 ? h0Var.k().get(i11).a() : h0Var.k().get(i11).h();
    }
}
