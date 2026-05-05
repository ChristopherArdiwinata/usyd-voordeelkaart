package v2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv2/c0;", "", "a", "(Lv2/c0;)I", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {
    public static final int a(c0 c0Var) {
        List<r> listK = c0Var.k();
        if (listK.isEmpty()) {
            return 0;
        }
        int size = listK.size();
        int iA = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iA += listK.get(i11).a();
        }
        return (iA / listK.size()) + c0Var.j();
    }
}
