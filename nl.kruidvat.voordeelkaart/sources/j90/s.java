package j90;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import sb0.DeliverySlotUiModel;

/* JADX INFO: compiled from: FirebaseSelectDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lj90/s;", "Lf90/a;", "Lsb0/z6;", "deliverySlot", "", "position", "<init>", "(Lsb0/z6;I)V", "", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lsb0/z6;", "getDeliverySlot", "()Lsb0/z6;", "c", "I", "getPosition", "()I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliverySlotUiModel deliverySlot;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(DeliverySlotUiModel deliverySlot, int i11) {
        super("select_delivery_slot");
        kotlin.jvm.internal.s.i(deliverySlot, "deliverySlot");
        this.deliverySlot = deliverySlot;
        this.position = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // f90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, g80.a> b() {
        /*
            r3 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = "event_type"
            java.lang.String r2 = "ecommerce"
            g80.b.e(r0, r1, r2)
            java.lang.String r1 = "event_category"
            java.lang.String r2 = "HD"
            g80.b.e(r0, r1, r2)
            sb0.z6 r1 = r3.deliverySlot
            java.lang.String r1 = r1.getFormattedDateForTracking()
            java.lang.String r2 = "delivery_time"
            g80.b.e(r0, r2, r1)
            sb0.z6 r1 = r3.deliverySlot
            com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot r1 = r1.getDeliverySlot()
            com.ovolab.asw.consumer2.network.model.Price r1 = r1.getPrice()
            if (r1 == 0) goto L35
            java.lang.Double r1 = r1.getValue()
            if (r1 == 0) goto L35
            double r1 = r1.doubleValue()
            goto L37
        L35:
            r1 = 0
        L37:
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            java.lang.String r2 = "delivery_value"
            g80.b.b(r0, r2, r1)
            int r1 = r3.position
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "position"
            g80.b.c(r0, r2, r1)
            sb0.z6 r1 = r3.deliverySlot
            boolean r1 = r1.getIsFallback()
            if (r1 == 0) goto L56
            java.lang.String r1 = "HD:full"
            goto L7b
        L56:
            sb0.z6 r1 = r3.deliverySlot
            com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot r1 = r1.getDeliverySlot()
            java.lang.Boolean r1 = r1.getFastlane()
            if (r1 == 0) goto L79
            boolean r1 = r1.booleanValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            if (r1 == 0) goto L79
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.s.h(r1, r2)
            if (r1 != 0) goto L7b
        L79:
            java.lang.String r1 = "false"
        L7b:
            java.lang.String r2 = "event_label"
            g80.b.e(r0, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.s.b():java.util.Map");
    }
}
