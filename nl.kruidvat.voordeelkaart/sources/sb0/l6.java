package sb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckoutDeliveryModesUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lsb0/l6;", "", "", "prefix", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "PICKUP_IN_STORE", "HOME_DELIVERY", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l6 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ l6[] $VALUES;
    private final String prefix;
    public static final l6 PICKUP_IN_STORE = new l6("PICKUP_IN_STORE", 0, "DPS-GENERIC-CCS-FULL-ALLOCATION");
    public static final l6 HOME_DELIVERY = new l6("HOME_DELIVERY", 1, "DPS-GENERIC-HDS-FULL-ALLOCATION");

    static {
        l6[] l6VarArrA = a();
        $VALUES = l6VarArrA;
        $ENTRIES = r30.b.a(l6VarArrA);
    }

    private l6(String str, int i11, String str2) {
        this.prefix = str2;
    }

    private static final /* synthetic */ l6[] a() {
        return new l6[]{PICKUP_IN_STORE, HOME_DELIVERY};
    }

    public static l6 valueOf(String str) {
        return (l6) Enum.valueOf(l6.class, str);
    }

    public static l6[] values() {
        return (l6[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }
}
