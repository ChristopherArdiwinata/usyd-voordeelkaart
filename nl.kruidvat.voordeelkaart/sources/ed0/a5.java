package ed0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderStatus.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Led0/a5;", "", "", "statusName", "", "singleDescription", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "I", "c", "()I", "CREATED", "WAITING", "NOT_SHIPPED", "PARTIALLY_SHIPPED", "SHIPPED", "PARTLY_DELIVERED", "COMPLETED", "DELIVERY_COMPLETED", "DELIVERED", "READY_FOR_PICKUP", "RECEIVED_AT_STORE", "PICKUP_COMPLETE", "CANCELLED", "UNDETERMINED", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a5 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a5[] $VALUES;
    private final int singleDescription;
    private final String statusName;
    public static final a5 CREATED = new a5("CREATED", 0, "created", nl.kruidvat.voordeelkaart.R.string.order_created);
    public static final a5 WAITING = new a5("WAITING", 1, "waiting", nl.kruidvat.voordeelkaart.R.string.order_waiting);
    public static final a5 NOT_SHIPPED = new a5("NOT_SHIPPED", 2, "not_shipped", nl.kruidvat.voordeelkaart.R.string.order_not_shipped);
    public static final a5 PARTIALLY_SHIPPED = new a5("PARTIALLY_SHIPPED", 3, "partlyShipped", nl.kruidvat.voordeelkaart.R.string.order_partially_shipped);
    public static final a5 SHIPPED = new a5("SHIPPED", 4, "shipped", nl.kruidvat.voordeelkaart.R.string.order_shipped);
    public static final a5 PARTLY_DELIVERED = new a5("PARTLY_DELIVERED", 5, "partlyDelivered", nl.kruidvat.voordeelkaart.R.string.order_partially_delivered);
    public static final a5 COMPLETED = new a5("COMPLETED", 6, "completed", nl.kruidvat.voordeelkaart.R.string.order_completed);
    public static final a5 DELIVERY_COMPLETED = new a5("DELIVERY_COMPLETED", 7, "delivery_completed", nl.kruidvat.voordeelkaart.R.string.order_completed);
    public static final a5 DELIVERED = new a5("DELIVERED", 8, "delivered", nl.kruidvat.voordeelkaart.R.string.order_delivered);
    public static final a5 READY_FOR_PICKUP = new a5("READY_FOR_PICKUP", 9, "ready_for_pickup", nl.kruidvat.voordeelkaart.R.string.order_ready_for_pickup);
    public static final a5 RECEIVED_AT_STORE = new a5("RECEIVED_AT_STORE", 10, "received_at_store", nl.kruidvat.voordeelkaart.R.string.order_received_at_store);
    public static final a5 PICKUP_COMPLETE = new a5("PICKUP_COMPLETE", 11, "pickup_complete", nl.kruidvat.voordeelkaart.R.string.order_pickup_completed);
    public static final a5 CANCELLED = new a5("CANCELLED", 12, "cancelled", nl.kruidvat.voordeelkaart.R.string.order_cancelled);
    public static final a5 UNDETERMINED = new a5("UNDETERMINED", 13, "undetermined", nl.kruidvat.voordeelkaart.R.string.order_undetermined);

    static {
        a5[] a5VarArrA = a();
        $VALUES = a5VarArrA;
        $ENTRIES = r30.b.a(a5VarArrA);
    }

    private a5(String str, int i11, String str2, int i12) {
        this.statusName = str2;
        this.singleDescription = i12;
    }

    private static final /* synthetic */ a5[] a() {
        return new a5[]{CREATED, WAITING, NOT_SHIPPED, PARTIALLY_SHIPPED, SHIPPED, PARTLY_DELIVERED, COMPLETED, DELIVERY_COMPLETED, DELIVERED, READY_FOR_PICKUP, RECEIVED_AT_STORE, PICKUP_COMPLETE, CANCELLED, UNDETERMINED};
    }

    public static r30.a<a5> b() {
        return $ENTRIES;
    }

    public static a5 valueOf(String str) {
        return (a5) Enum.valueOf(a5.class, str);
    }

    public static a5[] values() {
        return (a5[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSingleDescription() {
        return this.singleDescription;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatusName() {
        return this.statusName;
    }
}
