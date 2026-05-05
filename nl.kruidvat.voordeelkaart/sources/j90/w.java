package j90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import sb0.DeliverySlotUiModel;

/* JADX INFO: compiled from: FirebaseViewDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lj90/w;", "Lf90/a;", "Lsb0/z6;", "deliverySlot", "<init>", "(Lsb0/z6;)V", "", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lsb0/z6;", "getDeliverySlot", "()Lsb0/z6;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliverySlotUiModel deliverySlot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DeliverySlotUiModel deliverySlot) {
        super("view_delivery_slot");
        kotlin.jvm.internal.s.i(deliverySlot, "deliverySlot");
        this.deliverySlot = deliverySlot;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        String lowerCase;
        Double value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "ecommerce");
        g80.b.e(linkedHashMap, "event_category", "HD");
        g80.b.e(linkedHashMap, "event_context", "home_delivery");
        g80.b.e(linkedHashMap, "delivery_time", this.deliverySlot.getFormattedDateForTracking());
        Price price = this.deliverySlot.getDeliverySlot().getPrice();
        g80.b.b(linkedHashMap, "value", Double.valueOf((price == null || (value = price.getValue()) == null) ? 0.0d : value.doubleValue()));
        Boolean fastlane = this.deliverySlot.getDeliverySlot().getFastlane();
        boolean zBooleanValue = fastlane != null ? fastlane.booleanValue() : false;
        if (this.deliverySlot.getIsFallback()) {
            lowerCase = "HD:full";
        } else {
            lowerCase = String.valueOf(zBooleanValue).toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
        }
        g80.b.e(linkedHashMap, "event_label", lowerCase);
        return linkedHashMap;
    }
}
