package ed0;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import sb0.n6;

/* JADX INFO: compiled from: KVOrderDetailStepUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "Led0/l;", "", "a", "(Ljava/util/List;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    public static final boolean a(List<KVOrderDetailStepUiModel> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((KVOrderDetailStepUiModel) it.next()).getOrderEntryGroup().getType() != n6.FP) {
                return false;
            }
        }
        return true;
    }
}
