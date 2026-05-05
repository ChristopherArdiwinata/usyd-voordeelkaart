package sb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeliveryOrderEntryGroupUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lsb0/n6;", "", "<init>", "(Ljava/lang/String;I)V", "FP", "TP", "DIGITAL", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n6 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ n6[] $VALUES;
    public static final n6 FP = new n6("FP", 0);
    public static final n6 TP = new n6("TP", 1);
    public static final n6 DIGITAL = new n6("DIGITAL", 2);

    static {
        n6[] n6VarArrA = a();
        $VALUES = n6VarArrA;
        $ENTRIES = r30.b.a(n6VarArrA);
    }

    private n6(String str, int i11) {
    }

    private static final /* synthetic */ n6[] a() {
        return new n6[]{FP, TP, DIGITAL};
    }

    public static n6 valueOf(String str) {
        return (n6) Enum.valueOf(n6.class, str);
    }

    public static n6[] values() {
        return (n6[]) $VALUES.clone();
    }
}
