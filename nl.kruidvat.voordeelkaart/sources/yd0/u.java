package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeliveryPromiseUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\u0005*\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "Landroid/content/Context;", "context", "Lyd0/x;", "preSelection", "Lyd0/t;", "b", "(Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;Landroid/content/Context;Lyd0/x;)Lyd0/t;", "", "a", "(Ljava/util/List;)Lyd0/t;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    public static final DeliveryPromiseUiModel a(List<DeliveryPromiseUiModel> list) {
        Object next;
        kotlin.jvm.internal.s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DeliveryPromiseUiModel) next).getIsSelected()) {
                break;
            }
        }
        return (DeliveryPromiseUiModel) next;
    }

    public static final DeliveryPromiseUiModel b(DeliveryPromise deliveryPromise, Context context, x xVar) {
        kotlin.jvm.internal.s.i(deliveryPromise, "<this>");
        kotlin.jvm.internal.s.i(context, "context");
        return new DeliveryPromiseUiModel(context, deliveryPromise, kotlin.jvm.internal.s.e(deliveryPromise.getDeliveryOption(), xVar != null ? xVar.name() : null), kotlin.jvm.internal.s.e(deliveryPromise.getGrayedOut(), Boolean.FALSE) && !kotlin.jvm.internal.s.e(deliveryPromise.getPromiseStatus(), "NO_ALLOCATION"));
    }
}
