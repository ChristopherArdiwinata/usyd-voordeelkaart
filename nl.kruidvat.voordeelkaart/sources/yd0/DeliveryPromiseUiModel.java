package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.JsonObject;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.ItemPromise;
import com.ovolab.asw.consumer2.network.model.store.PromisedTimeslot;
import j$.time.LocalDate;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C1429j;
import kotlin.Metadata;
import sb0.z5;

/* JADX INFO: renamed from: yd0.t, reason: from toString */
/* JADX INFO: compiled from: DeliveryPromiseUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010+\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010-\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b,\u0010%¨\u0006."}, d2 = {"Lyd0/t;", "", "Landroid/content/Context;", "context", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "deliveryPromise", "", "isSelected", "isEnabled", "<init>", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;ZZ)V", "", "d", "()Ljava/lang/String;", "c", "g", "Lcom/google/gson/JsonObject;", "f", "()Lcom/google/gson/JsonObject;", "a", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;ZZ)Lyd0/t;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "e", "()Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "Z", "k", "()Z", "j", "Lyd0/x;", "Lyd0/x;", "h", "()Lyd0/x;", "deliveryType", "i", "hasMissingProduct", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryPromiseUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliveryPromise deliveryPromise;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x deliveryType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean hasMissingProduct;

    public DeliveryPromiseUiModel(Context context, DeliveryPromise deliveryPromise, boolean z11, boolean z12) {
        x next;
        boolean z13;
        List<ItemPromise> itemPromises;
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(deliveryPromise, "deliveryPromise");
        this.context = context;
        this.deliveryPromise = deliveryPromise;
        this.isSelected = z11;
        this.isEnabled = z12;
        Iterator<x> it = x.b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String strName = next.name();
            String deliveryOption = this.deliveryPromise.getDeliveryOption();
            String upperCase = (deliveryOption == null ? "" : deliveryOption).toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
            if (kotlin.jvm.internal.s.e(strName, upperCase)) {
                break;
            }
        }
        this.deliveryType = next;
        if (!kotlin.collections.u.h0(kotlin.collections.u.q("CCT", "CCE"), this.deliveryPromise.getDeliveryOption()) || (itemPromises = this.deliveryPromise.getItemPromises()) == null || itemPromises.isEmpty()) {
            z13 = false;
        } else {
            for (ItemPromise itemPromise : itemPromises) {
                if (!kotlin.jvm.internal.s.e(itemPromise.getPromisableQuantity(), itemPromise.getRequestedQuantity())) {
                    z13 = true;
                    break;
                }
            }
            z13 = false;
        }
        this.hasMissingProduct = z13;
    }

    public static /* synthetic */ DeliveryPromiseUiModel b(DeliveryPromiseUiModel deliveryPromiseUiModel, Context context, DeliveryPromise deliveryPromise, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            context = deliveryPromiseUiModel.context;
        }
        if ((i11 & 2) != 0) {
            deliveryPromise = deliveryPromiseUiModel.deliveryPromise;
        }
        if ((i11 & 4) != 0) {
            z11 = deliveryPromiseUiModel.isSelected;
        }
        if ((i11 & 8) != 0) {
            z12 = deliveryPromiseUiModel.isEnabled;
        }
        return deliveryPromiseUiModel.a(context, deliveryPromise, z11, z12);
    }

    public final DeliveryPromiseUiModel a(Context context, DeliveryPromise deliveryPromise, boolean isSelected, boolean isEnabled) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(deliveryPromise, "deliveryPromise");
        return new DeliveryPromiseUiModel(context, deliveryPromise, isSelected, isEnabled);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r0 = r0.getFromTime();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c() {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd0.DeliveryPromiseUiModel.c():java.lang.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String d() {
        String fromTime;
        String deliveryOption = this.deliveryPromise.getDeliveryOption();
        if (deliveryOption == null) {
            return "";
        }
        switch (deliveryOption.hashCode()) {
            case 66533:
                return !deliveryOption.equals("CCE") ? "" : this.context.getString(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_delivery_promise_selector_click_and_collect_express_title_label);
            case 66547:
                if (!deliveryOption.equals("CCS")) {
                    return "";
                }
                PromisedTimeslot promisedTimeslot = this.deliveryPromise.getPromisedTimeslot();
                if (promisedTimeslot == null || (fromTime = promisedTimeslot.getFromTime()) == null) {
                    return null;
                }
                try {
                    TemporalAccessor temporalAccessor = DateTimeFormatter.ISO_DATE_TIME.parse(fromTime);
                    long jBetween = ChronoUnit.DAYS.between(C1429j.b(), LocalDate.from(temporalAccessor));
                    fromTime = jBetween == 1 ? this.context.getString(nl.kruidvat.voordeelkaart.R.string.store_tomorrow_morning) : jBetween == 2 ? this.context.getString(nl.kruidvat.voordeelkaart.R.string.store_day_after_tomorrow) : new DateTimeFormatterBuilder().appendPattern("d MMMM").toFormatter(Locale.getDefault()).withZone(C1429j.a()).format(temporalAccessor);
                    break;
                } catch (Exception unused) {
                }
                return this.context.getString(nl.kruidvat.voordeelkaart.R.string.store_delivery_promise_day, fromTime);
            case 66548:
                return !deliveryOption.equals("CCT") ? "" : this.context.getString(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_delivery_promise_selector_click_and_collect_tomorrow_title_label);
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DeliveryPromise getDeliveryPromise() {
        return this.deliveryPromise;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryPromiseUiModel)) {
            return false;
        }
        DeliveryPromiseUiModel deliveryPromiseUiModel = (DeliveryPromiseUiModel) other;
        return kotlin.jvm.internal.s.e(this.context, deliveryPromiseUiModel.context) && kotlin.jvm.internal.s.e(this.deliveryPromise, deliveryPromiseUiModel.deliveryPromise) && this.isSelected == deliveryPromiseUiModel.isSelected && this.isEnabled == deliveryPromiseUiModel.isEnabled;
    }

    public final JsonObject f() {
        String deliveryOption = this.deliveryPromise.getDeliveryOption();
        String id2 = this.deliveryPromise.getId();
        Boolean fallback = this.deliveryPromise.getFallback();
        boolean zBooleanValue = fallback != null ? fallback.booleanValue() : false;
        PromisedTimeslot promisedTimeslot = this.deliveryPromise.getPromisedTimeslot();
        String fromTime = promisedTimeslot != null ? promisedTimeslot.getFromTime() : null;
        PromisedTimeslot promisedTimeslot2 = this.deliveryPromise.getPromisedTimeslot();
        return z5.a(deliveryOption, id2, zBooleanValue, fromTime, promisedTimeslot2 != null ? promisedTimeslot2.getToTime() : null);
    }

    public final String g() {
        Double deliveryCost = this.deliveryPromise.getDeliveryCost();
        if (deliveryCost == null) {
            return null;
        }
        return kotlin.jvm.internal.s.b(deliveryCost, 0.0d) ? this.context.getString(nl.kruidvat.voordeelkaart.R.string.summary_gratis) : new BigDecimal(deliveryCost.doubleValue()).setScale(2, RoundingMode.HALF_UP).toString();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final x getDeliveryType() {
        return this.deliveryType;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.deliveryPromise.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isEnabled);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getHasMissingProduct() {
        return this.hasMissingProduct;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "DeliveryPromiseUiModel(context=" + this.context + ", deliveryPromise=" + this.deliveryPromise + ", isSelected=" + this.isSelected + ", isEnabled=" + this.isEnabled + ")";
    }
}
