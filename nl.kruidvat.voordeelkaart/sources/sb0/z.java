package sb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckoutDestinations.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lsb0/z;", "", "", "destination", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "COMPLETE_PROFILE", "CHECKOUT_PAGE", "MISSING_PRODUCTS_FOR_PICKUP", "MISSING_PROMOTIONS", "PAYMENT", "ORDER_CONFIRMATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    private final String destination;
    public static final z COMPLETE_PROFILE = new z("COMPLETE_PROFILE", 0, "COMPLETE_PROFILE");
    public static final z CHECKOUT_PAGE = new z("CHECKOUT_PAGE", 1, "CHECKOUT_PAGE");
    public static final z MISSING_PRODUCTS_FOR_PICKUP = new z("MISSING_PRODUCTS_FOR_PICKUP", 2, "MISSING_PRODUCTS_FOR_PICKUP");
    public static final z MISSING_PROMOTIONS = new z("MISSING_PROMOTIONS", 3, "MISSING_PROMOTIONS");
    public static final z PAYMENT = new z("PAYMENT", 4, "PAYMENT/{checkoutType}");
    public static final z ORDER_CONFIRMATION = new z("ORDER_CONFIRMATION", 5, "ORDER_CONFIRMATION");

    static {
        z[] zVarArrA = a();
        $VALUES = zVarArrA;
        $ENTRIES = r30.b.a(zVarArrA);
    }

    private z(String str, int i11, String str2) {
        this.destination = str2;
    }

    private static final /* synthetic */ z[] a() {
        return new z[]{COMPLETE_PROFILE, CHECKOUT_PAGE, MISSING_PRODUCTS_FOR_PICKUP, MISSING_PROMOTIONS, PAYMENT, ORDER_CONFIRMATION};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }
}
