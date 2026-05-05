package xe;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CashAppPayEnvironment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lxe/e;", "", "<init>", "(Ljava/lang/String;I)V", "SANDBOX", "PRODUCTION", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e SANDBOX = new e("SANDBOX", 0);
    public static final e PRODUCTION = new e("PRODUCTION", 1);

    static {
        e[] eVarArrA = a();
        $VALUES = eVarArrA;
        $ENTRIES = r30.b.a(eVarArrA);
    }

    private e(String str, int i11) {
    }

    private static final /* synthetic */ e[] a() {
        return new e[]{SANDBOX, PRODUCTION};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
