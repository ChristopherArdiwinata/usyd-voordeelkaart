package ed0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderStatus.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Led0/i;", "", "", "statusName", "", "singleDescription", "multipleDescription", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "I", "d", "()I", "c", "WAITING", "SHIPPED", "DELIVERY_COMPLETED", "COMPLETED", "CANCELLED", "READY_FOR_PICKUP", "PICKUP_COMPLETE", "UNKNOWN", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    private final int multipleDescription;
    private final int singleDescription;
    private final String statusName;
    public static final i WAITING = new i("WAITING", 0, "WAITING", nl.kruidvat.voordeelkaart.R.string.single_consignment_waiting, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_waiting);
    public static final i SHIPPED = new i("SHIPPED", 1, "SHIPPED", nl.kruidvat.voordeelkaart.R.string.single_consignment_shipped, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_shipped);
    public static final i DELIVERY_COMPLETED = new i("DELIVERY_COMPLETED", 2, "DELIVERY_COMPLETED", nl.kruidvat.voordeelkaart.R.string.single_consignment_delivery_completed, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_delivery_completed);
    public static final i COMPLETED = new i("COMPLETED", 3, "COMPLETED", nl.kruidvat.voordeelkaart.R.string.single_consignment_completed, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_completed);
    public static final i CANCELLED = new i("CANCELLED", 4, "CANCELLED", nl.kruidvat.voordeelkaart.R.string.single_consignment_cancelled, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_cancelled);
    public static final i READY_FOR_PICKUP = new i("READY_FOR_PICKUP", 5, "READY_FOR_PICKUP", nl.kruidvat.voordeelkaart.R.string.single_consignment_ready_for_pickup, nl.kruidvat.voordeelkaart.R.string.single_consignment_ready_for_pickup);
    public static final i PICKUP_COMPLETE = new i("PICKUP_COMPLETE", 6, "PICKUP_COMPLETE", nl.kruidvat.voordeelkaart.R.string.single_consignment_pickup_complete, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_pickup_complete);
    public static final i UNKNOWN = new i("UNKNOWN", 7, "UNKNOWN", nl.kruidvat.voordeelkaart.R.string.single_consignment_unknown, nl.kruidvat.voordeelkaart.R.string.multiple_consignments_unknown);

    static {
        i[] iVarArrA = a();
        $VALUES = iVarArrA;
        $ENTRIES = r30.b.a(iVarArrA);
    }

    private i(String str, int i11, String str2, int i12, int i13) {
        this.statusName = str2;
        this.singleDescription = i12;
        this.multipleDescription = i13;
    }

    private static final /* synthetic */ i[] a() {
        return new i[]{WAITING, SHIPPED, DELIVERY_COMPLETED, COMPLETED, CANCELLED, READY_FOR_PICKUP, PICKUP_COMPLETE, UNKNOWN};
    }

    public static r30.a<i> b() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMultipleDescription() {
        return this.multipleDescription;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getSingleDescription() {
        return this.singleDescription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getStatusName() {
        return this.statusName;
    }
}
