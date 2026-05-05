package sb0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.JsonObject;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.C1428i;
import kotlin.C1435p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: sb0.z6, reason: from toString */
/* JADX INFO: compiled from: DeliverySlotUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010'\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0014R\u0017\u0010)\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b(\u0010\u0014R\u0017\u0010+\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b*\u0010\u0014¨\u0006,"}, d2 = {"Lsb0/z6;", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "deliverySlot", "", "hasLowerPrice", "isSelected", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;ZZ)V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/google/gson/JsonObject;", "c", "()Lcom/google/gson/JsonObject;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;ZZ)Lsb0/z6;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "d", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "b", "Z", "i", "()Z", "k", "j", "isFallback", "e", "Ljava/lang/String;", "formattedDate", "f", "formattedDateForTracking", "h", "formattedSlotTime", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliverySlotUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliverySlot deliverySlot;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasLowerPrice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isFallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String formattedDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String formattedDateForTracking;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String formattedSlotTime;

    public DeliverySlotUiModel(DeliverySlot deliverySlot, boolean z11, boolean z12) {
        String str;
        Date date;
        kotlin.jvm.internal.s.i(deliverySlot, "deliverySlot");
        this.deliverySlot = deliverySlot;
        this.hasLowerPrice = z11;
        this.isSelected = z12;
        boolean z13 = deliverySlot.getDeliveryPromise() != null;
        this.isFallback = z13;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EE dd MMM", Locale.getDefault());
        String date2 = deliverySlot.getDate();
        String str2 = null;
        if (date2 != null && (date = simpleDateFormat.parse(date2)) != null) {
            str2 = simpleDateFormat2.format(date);
        }
        this.formattedDate = str2 == null ? "" : str2;
        if (z13) {
            str = "[]";
        } else {
            str = deliverySlot.getDate() + " " + deliverySlot.getFrom() + " " + deliverySlot.getTo();
        }
        this.formattedDateForTracking = str;
        this.formattedSlotTime = deliverySlot.getFrom() + " - " + deliverySlot.getTo();
    }

    public static /* synthetic */ DeliverySlotUiModel b(DeliverySlotUiModel deliverySlotUiModel, DeliverySlot deliverySlot, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            deliverySlot = deliverySlotUiModel.deliverySlot;
        }
        if ((i11 & 2) != 0) {
            z11 = deliverySlotUiModel.hasLowerPrice;
        }
        if ((i11 & 4) != 0) {
            z12 = deliverySlotUiModel.isSelected;
        }
        return deliverySlotUiModel.a(deliverySlot, z11, z12);
    }

    public final DeliverySlotUiModel a(DeliverySlot deliverySlot, boolean hasLowerPrice, boolean isSelected) {
        kotlin.jvm.internal.s.i(deliverySlot, "deliverySlot");
        return new DeliverySlotUiModel(deliverySlot, hasLowerPrice, isSelected);
    }

    public final JsonObject c() {
        String deliveryPromise = this.deliverySlot.getDeliveryPromise();
        if (deliveryPromise == null) {
            return null;
        }
        String deliveryPromiseCode = this.deliverySlot.getDeliveryPromiseCode();
        Boolean fallback = this.deliverySlot.getFallback();
        return z5.a(deliveryPromiseCode, deliveryPromise, fallback != null ? fallback.booleanValue() : false, this.deliverySlot.getFormattedDate(), this.deliverySlot.getFormattedDateEnd());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DeliverySlot getDeliverySlot() {
        return this.deliverySlot;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliverySlotUiModel)) {
            return false;
        }
        DeliverySlotUiModel deliverySlotUiModel = (DeliverySlotUiModel) other;
        return kotlin.jvm.internal.s.e(this.deliverySlot, deliverySlotUiModel.deliverySlot) && this.hasLowerPrice == deliverySlotUiModel.hasLowerPrice && this.isSelected == deliverySlotUiModel.isSelected;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFormattedDateForTracking() {
        return this.formattedDateForTracking;
    }

    public final String g(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        Price price = this.deliverySlot.getPrice();
        if (price == null || kotlin.jvm.internal.s.b(price.getValue(), 0.0d)) {
            String string = context.getString(nl.kruidvat.voordeelkaart.R.string.slot_gratis_price);
            kotlin.jvm.internal.s.f(string);
            return string;
        }
        return C1428i.a().getSymbol() + " " + C1435p.f(price);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getFormattedSlotTime() {
        return this.formattedSlotTime;
    }

    public int hashCode() {
        return (((this.deliverySlot.hashCode() * 31) + Boolean.hashCode(this.hasLowerPrice)) * 31) + Boolean.hashCode(this.isSelected);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getHasLowerPrice() {
        return this.hasLowerPrice;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsFallback() {
        return this.isFallback;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "DeliverySlotUiModel(deliverySlot=" + this.deliverySlot + ", hasLowerPrice=" + this.hasLowerPrice + ", isSelected=" + this.isSelected + ")";
    }

    public /* synthetic */ DeliverySlotUiModel(DeliverySlot deliverySlot, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(deliverySlot, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12);
    }
}
