package uz;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfUIRewardType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Luz/d;", "", "<init>", "(Ljava/lang/String;I)V", "NEW_PRICE", "AMOUNT_OFF", "PERCENT_DISCOUNT", "PERCENT_OFF", "FREE_ITEM", "EARN_POINTS", "COUPON", "TARGET_MESSAGE", "GWP", "XPLUSONE", "DISCOUNT", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d NEW_PRICE = new d("NEW_PRICE", 0);
    public static final d AMOUNT_OFF = new d("AMOUNT_OFF", 1);
    public static final d PERCENT_DISCOUNT = new d("PERCENT_DISCOUNT", 2);
    public static final d PERCENT_OFF = new d("PERCENT_OFF", 3);
    public static final d FREE_ITEM = new d("FREE_ITEM", 4);
    public static final d EARN_POINTS = new d("EARN_POINTS", 5);
    public static final d COUPON = new d("COUPON", 6);
    public static final d TARGET_MESSAGE = new d("TARGET_MESSAGE", 7);
    public static final d GWP = new d("GWP", 8);
    public static final d XPLUSONE = new d("XPLUSONE", 9);
    public static final d DISCOUNT = new d("DISCOUNT", 10);

    static {
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = r30.b.a(dVarArrA);
    }

    private d(String str, int i11) {
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{NEW_PRICE, AMOUNT_OFF, PERCENT_DISCOUNT, PERCENT_OFF, FREE_ITEM, EARN_POINTS, COUPON, TARGET_MESSAGE, GWP, XPLUSONE, DISCOUNT};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
