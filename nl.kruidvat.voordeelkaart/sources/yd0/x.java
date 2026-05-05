package yd0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StoreAvailableDeliveryOption.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lyd0/x;", "", "<init>", "(Ljava/lang/String;I)V", "CCS", "CCT", "CCE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;
    public static final x CCS = new x("CCS", 0);
    public static final x CCT = new x("CCT", 1);
    public static final x CCE = new x("CCE", 2);

    static {
        x[] xVarArrA = a();
        $VALUES = xVarArrA;
        $ENTRIES = r30.b.a(xVarArrA);
    }

    private x(String str, int i11) {
    }

    private static final /* synthetic */ x[] a() {
        return new x[]{CCS, CCT, CCE};
    }

    public static r30.a<x> b() {
        return $ENTRIES;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
