package l80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sb0.DeliverySlotUiModel;

/* JADX INFO: compiled from: SelectDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Ll80/j;", "Lh80/a;", "Lsb0/z6;", "deliverySlot", "", "position", "<init>", "(Lsb0/z6;I)V", "b", "Lsb0/z6;", "a", "()Lsb0/z6;", "c", "I", "()I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliverySlotUiModel deliverySlot;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int position;

    public j(DeliverySlotUiModel deliverySlot, int i11) {
        s.i(deliverySlot, "deliverySlot");
        this.deliverySlot = deliverySlot;
        this.position = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeliverySlotUiModel getDeliverySlot() {
        return this.deliverySlot;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPosition() {
        return this.position;
    }
}
