package fc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BecomeMemberState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lfc0/y0;", "", "<init>", "(Ljava/lang/String;I)V", "OPT_IN", "CAMERA", "MANUAL", "ACTIVATING", "ACTIVATED", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ y0[] $VALUES;
    public static final y0 OPT_IN = new y0("OPT_IN", 0);
    public static final y0 CAMERA = new y0("CAMERA", 1);
    public static final y0 MANUAL = new y0("MANUAL", 2);
    public static final y0 ACTIVATING = new y0("ACTIVATING", 3);
    public static final y0 ACTIVATED = new y0("ACTIVATED", 4);

    static {
        y0[] y0VarArrA = a();
        $VALUES = y0VarArrA;
        $ENTRIES = r30.b.a(y0VarArrA);
    }

    private y0(String str, int i11) {
    }

    private static final /* synthetic */ y0[] a() {
        return new y0[]{OPT_IN, CAMERA, MANUAL, ACTIVATING, ACTIVATED};
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) $VALUES.clone();
    }
}
