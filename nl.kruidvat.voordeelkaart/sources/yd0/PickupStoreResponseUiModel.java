package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse;
import com.ovolab.asw.consumer2.network.model.store.PromisedTimeslot;
import j$.time.LocalDate;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DateTimeFormatterBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: yd0.v, reason: from toString */
/* JADX INFO: compiled from: PickupStoreResponseUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u000fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b%\u0010\u0010R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010/\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u0019\u00108\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u0010R\u0019\u0010;\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b:\u0010\u0010R\u0019\u0010?\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b\"\u0010>R\u0017\u0010A\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b@\u0010#\u001a\u0004\b+\u0010\u0010¨\u0006B"}, d2 = {"Lyd0/v;", "", "Landroid/content/Context;", "context", "Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "pickupStoreResponse", "", "fallbackMinDays", "fallbackMaxDays", "<init>", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "e", "()Ljava/util/List;", "a", "()Ljava/lang/String;", "Lyd0/x;", "b", "()Lyd0/x;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "d", "()Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "c", "Ljava/lang/String;", "getFallbackMinDays", "getFallbackMaxDays", "Lyd0/v$a;", "Lyd0/v$a;", "getPickupState", "()Lyd0/v$a;", "pickupState", "f", "Z", "g", "()Z", "isSelectable", "Ljava/util/List;", "expressDeliveryPromises", "h", "nextDayDeliveryPromises", "i", "standardDeliveryPromises", "j", "getStoreName", "storeName", "k", "getStoreCode", "storeCode", "l", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "()Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "firstOrDeliveryPromise", "m", "storeNormalizedName", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PickupStoreResponseUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final PickupStoreResponse pickupStoreResponse;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String fallbackMinDays;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String fallbackMaxDays;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a pickupState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isSelectable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<DeliveryPromise> expressDeliveryPromises;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<DeliveryPromise> nextDayDeliveryPromises;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<DeliveryPromise> standardDeliveryPromises;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String storeName;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String storeCode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final DeliveryPromise firstOrDeliveryPromise;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final String storeNormalizedName;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yd0.v$a */
    /* JADX INFO: compiled from: PickupStoreResponseUiModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lyd0/v$a;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "FALLBACK", "MAX_LYING_PACKAGES", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a AVAILABLE = new a("AVAILABLE", 0);
        public static final a FALLBACK = new a("FALLBACK", 1);
        public static final a MAX_LYING_PACKAGES = new a("MAX_LYING_PACKAGES", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{AVAILABLE, FALLBACK, MAX_LYING_PACKAGES};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: yd0.v$b */
    /* JADX INFO: compiled from: PickupStoreResponseUiModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90721a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.MAX_LYING_PACKAGES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f90721a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PickupStoreResponseUiModel(android.content.Context r4, com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse r5, java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd0.PickupStoreResponseUiModel.<init>(android.content.Context, com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse, java.lang.String, java.lang.String):void");
    }

    private final List<DeliveryPromise> e() {
        return kotlin.collections.u.P0(kotlin.collections.u.P0(this.expressDeliveryPromises, this.nextDayDeliveryPromises), this.standardDeliveryPromises);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String a() {
        String deliveryOption;
        PromisedTimeslot promisedTimeslot;
        String fromTime;
        LocalDate localDate;
        int i11 = b.f90721a[this.pickupState.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                String string = this.context.getString(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_cc_pickup_promise_title, this.fallbackMinDays, this.fallbackMaxDays);
                kotlin.jvm.internal.s.h(string, "getString(...)");
                String upperCase = string.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
                return upperCase;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String string2 = this.context.getString(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_click_and_collect_max_lying_packages_label);
            kotlin.jvm.internal.s.h(string2, "getString(...)");
            String upperCase2 = string2.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(upperCase2, "toUpperCase(...)");
            return upperCase2;
        }
        DeliveryPromise deliveryPromise = this.firstOrDeliveryPromise;
        if (deliveryPromise != null && (deliveryOption = deliveryPromise.getDeliveryOption()) != null) {
            switch (deliveryOption.hashCode()) {
                case 66533:
                    if (deliveryOption.equals("CCE")) {
                        return this.context.getString(nl.kruidvat.voordeelkaart.R.string.express_pickup);
                    }
                    break;
                case 66547:
                    if (!deliveryOption.equals("CCS") || (promisedTimeslot = deliveryPromise.getPromisedTimeslot()) == null || (fromTime = promisedTimeslot.getFromTime()) == null || (localDate = LocalDate.parse(fromTime, DateTimeFormatter.ISO_DATE_TIME)) == null) {
                        return null;
                    }
                    String str = new DateTimeFormatterBuilder().appendPattern("dd MMMM").toFormatter(Locale.getDefault()).format(localDate);
                    Context context = this.context;
                    kotlin.jvm.internal.s.f(str);
                    String upperCase3 = str.toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.s.h(upperCase3, "toUpperCase(...)");
                    return context.getString(nl.kruidvat.voordeelkaart.R.string.standard_pickup, upperCase3);
                case 66548:
                    if (deliveryOption.equals("CCT")) {
                        return this.context.getString(nl.kruidvat.voordeelkaart.R.string.morning_pickup);
                    }
                    break;
            }
        }
        return null;
    }

    public final x b() {
        List<DeliveryPromise> list = this.expressDeliveryPromises;
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!kotlin.jvm.internal.s.e(((DeliveryPromise) it.next()).getPromiseStatus(), "NO_ALLOCATION")) {
                    return x.CCE;
                }
            }
        }
        List<DeliveryPromise> list2 = this.nextDayDeliveryPromises;
        if (list2 == null || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.s.e(((DeliveryPromise) it2.next()).getPromiseStatus(), "NO_ALLOCATION")) {
                    return x.CCT;
                }
            }
        }
        return x.CCS;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DeliveryPromise getFirstOrDeliveryPromise() {
        return this.firstOrDeliveryPromise;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PickupStoreResponse getPickupStoreResponse() {
        return this.pickupStoreResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupStoreResponseUiModel)) {
            return false;
        }
        PickupStoreResponseUiModel pickupStoreResponseUiModel = (PickupStoreResponseUiModel) other;
        return kotlin.jvm.internal.s.e(this.context, pickupStoreResponseUiModel.context) && kotlin.jvm.internal.s.e(this.pickupStoreResponse, pickupStoreResponseUiModel.pickupStoreResponse) && kotlin.jvm.internal.s.e(this.fallbackMinDays, pickupStoreResponseUiModel.fallbackMinDays) && kotlin.jvm.internal.s.e(this.fallbackMaxDays, pickupStoreResponseUiModel.fallbackMaxDays);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStoreNormalizedName() {
        return this.storeNormalizedName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.pickupStoreResponse.hashCode()) * 31;
        String str = this.fallbackMinDays;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fallbackMaxDays;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PickupStoreResponseUiModel(context=" + this.context + ", pickupStoreResponse=" + this.pickupStoreResponse + ", fallbackMinDays=" + this.fallbackMinDays + ", fallbackMaxDays=" + this.fallbackMaxDays + ")";
    }
}
