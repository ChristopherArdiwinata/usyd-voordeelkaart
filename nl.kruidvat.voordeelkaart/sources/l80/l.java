package l80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sb0.DeliverySlotUiModel;

/* JADX INFO: compiled from: ViewDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ll80/l;", "Lh80/a;", "Lsb0/z6;", "deliverySlot", "<init>", "(Lsb0/z6;)V", "b", "Lsb0/z6;", "a", "()Lsb0/z6;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliverySlotUiModel deliverySlot;

    public l(DeliverySlotUiModel deliverySlot) {
        s.i(deliverySlot, "deliverySlot");
        this.deliverySlot = deliverySlot;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeliverySlotUiModel getDeliverySlot() {
        return this.deliverySlot;
    }
}
