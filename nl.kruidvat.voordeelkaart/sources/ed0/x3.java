package ed0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderHistoryDestinations.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Led0/x3;", "", "", "destination", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ORDER_HISTORY", "ORDER_DETAILS", "ONLINE_INVOICE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x3 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ x3[] $VALUES;
    private final String destination;
    public static final x3 ORDER_HISTORY = new x3("ORDER_HISTORY", 0, "ORDER_HISTORY");
    public static final x3 ORDER_DETAILS = new x3("ORDER_DETAILS", 1, "ORDER_DETAILS/{orderCode}/{isOnline}");
    public static final x3 ONLINE_INVOICE = new x3("ONLINE_INVOICE", 2, "ONLINE_INVOICE/{invoiceUrl}");

    static {
        x3[] x3VarArrA = a();
        $VALUES = x3VarArrA;
        $ENTRIES = r30.b.a(x3VarArrA);
    }

    private x3(String str, int i11, String str2) {
        this.destination = str2;
    }

    private static final /* synthetic */ x3[] a() {
        return new x3[]{ORDER_HISTORY, ORDER_DETAILS, ONLINE_INVOICE};
    }

    public static x3 valueOf(String str) {
        return (x3) Enum.valueOf(x3.class, str);
    }

    public static x3[] values() {
        return (x3[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }
}
