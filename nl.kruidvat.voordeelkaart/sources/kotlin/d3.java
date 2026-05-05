package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfb0/d3;", "", "<init>", "(Ljava/lang/String;I)V", "SHARE", "DELETE_ALL", "RESET_OFFLINE", "DELETE_SELECTED_OFFLINE", "ORDER_CONFIRMATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ d3[] $VALUES;
    public static final d3 SHARE = new d3("SHARE", 0);
    public static final d3 DELETE_ALL = new d3("DELETE_ALL", 1);
    public static final d3 RESET_OFFLINE = new d3("RESET_OFFLINE", 2);
    public static final d3 DELETE_SELECTED_OFFLINE = new d3("DELETE_SELECTED_OFFLINE", 3);
    public static final d3 ORDER_CONFIRMATION = new d3("ORDER_CONFIRMATION", 4);

    static {
        d3[] d3VarArrA = a();
        $VALUES = d3VarArrA;
        $ENTRIES = b.a(d3VarArrA);
    }

    private d3(String str, int i11) {
    }

    private static final /* synthetic */ d3[] a() {
        return new d3[]{SHARE, DELETE_ALL, RESET_OFFLINE, DELETE_SELECTED_OFFLINE, ORDER_CONFIRMATION};
    }

    public static d3 valueOf(String str) {
        return (d3) Enum.valueOf(d3.class, str);
    }

    public static d3[] values() {
        return (d3[]) $VALUES.clone();
    }
}
