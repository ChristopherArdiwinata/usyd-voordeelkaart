package kb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lkb0/n1;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE", "DIGITAL", "TP", "FP_TP_DIGITAL", "FP_DIGITAL", "TP_DIGITAL", "FP_TP", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ n1[] $VALUES;
    public static final n1 SINGLE = new n1("SINGLE", 0);
    public static final n1 DIGITAL = new n1("DIGITAL", 1);
    public static final n1 TP = new n1("TP", 2);
    public static final n1 FP_TP_DIGITAL = new n1("FP_TP_DIGITAL", 3);
    public static final n1 FP_DIGITAL = new n1("FP_DIGITAL", 4);
    public static final n1 TP_DIGITAL = new n1("TP_DIGITAL", 5);
    public static final n1 FP_TP = new n1("FP_TP", 6);

    static {
        n1[] n1VarArrA = a();
        $VALUES = n1VarArrA;
        $ENTRIES = r30.b.a(n1VarArrA);
    }

    private n1(String str, int i11) {
    }

    private static final /* synthetic */ n1[] a() {
        return new n1[]{SINGLE, DIGITAL, TP, FP_TP_DIGITAL, FP_DIGITAL, TP_DIGITAL, FP_TP};
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) $VALUES.clone();
    }
}
