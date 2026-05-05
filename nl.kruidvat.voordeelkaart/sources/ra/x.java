package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: NetworkType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lra/x;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_REQUIRED", "CONNECTED", "UNMETERED", "NOT_ROAMING", "METERED", "TEMPORARILY_UNMETERED", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;
    public static final x NOT_REQUIRED = new x("NOT_REQUIRED", 0);
    public static final x CONNECTED = new x("CONNECTED", 1);
    public static final x UNMETERED = new x("UNMETERED", 2);
    public static final x NOT_ROAMING = new x("NOT_ROAMING", 3);
    public static final x METERED = new x("METERED", 4);
    public static final x TEMPORARILY_UNMETERED = new x("TEMPORARILY_UNMETERED", 5);

    static {
        x[] xVarArrA = a();
        $VALUES = xVarArrA;
        $ENTRIES = r30.b.a(xVarArrA);
    }

    private x(String str, int i11) {
    }

    private static final /* synthetic */ x[] a() {
        return new x[]{NOT_REQUIRED, CONNECTED, UNMETERED, NOT_ROAMING, METERED, TEMPORARILY_UNMETERED};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
