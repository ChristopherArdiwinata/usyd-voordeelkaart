package qc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MaintenanceType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lqc0/p;", "", "<init>", "(Ljava/lang/String;I)V", "REGULAR_SEASON", "BLACK_FRIDAY", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p REGULAR_SEASON = new p("REGULAR_SEASON", 0);
    public static final p BLACK_FRIDAY = new p("BLACK_FRIDAY", 1);

    static {
        p[] pVarArrA = a();
        $VALUES = pVarArrA;
        $ENTRIES = r30.b.a(pVarArrA);
    }

    private p(String str, int i11) {
    }

    private static final /* synthetic */ p[] a() {
        return new p[]{REGULAR_SEASON, BLACK_FRIDAY};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
