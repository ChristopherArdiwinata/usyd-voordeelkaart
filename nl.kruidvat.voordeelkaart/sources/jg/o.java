package jg;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DropInBottomSheetToolbar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ljg/o;", "", "<init>", "(Ljava/lang/String;I)V", "BACK_BUTTON", "CLOSE_BUTTON", "NO_BUTTON", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o BACK_BUTTON = new o("BACK_BUTTON", 0);
    public static final o CLOSE_BUTTON = new o("CLOSE_BUTTON", 1);
    public static final o NO_BUTTON = new o("NO_BUTTON", 2);

    static {
        o[] oVarArrA = a();
        $VALUES = oVarArrA;
        $ENTRIES = r30.b.a(oVarArrA);
    }

    private o(String str, int i11) {
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{BACK_BUTTON, CLOSE_BUTTON, NO_BUTTON};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}
