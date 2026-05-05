package kb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkb0/k2;", "", "<init>", "(Ljava/lang/String;I)V", "TITLE", "SUBTITLE", "DELIVERY_DATE", "PICKUP_ADDRESS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k2[] $VALUES;
    public static final k2 TITLE = new k2("TITLE", 0);
    public static final k2 SUBTITLE = new k2("SUBTITLE", 1);
    public static final k2 DELIVERY_DATE = new k2("DELIVERY_DATE", 2);
    public static final k2 PICKUP_ADDRESS = new k2("PICKUP_ADDRESS", 3);

    static {
        k2[] k2VarArrA = a();
        $VALUES = k2VarArrA;
        $ENTRIES = r30.b.a(k2VarArrA);
    }

    private k2(String str, int i11) {
    }

    private static final /* synthetic */ k2[] a() {
        return new k2[]{TITLE, SUBTITLE, DELIVERY_DATE, PICKUP_ADDRESS};
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) $VALUES.clone();
    }
}
