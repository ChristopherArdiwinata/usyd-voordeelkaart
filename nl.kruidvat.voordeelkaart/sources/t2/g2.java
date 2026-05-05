package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Intrinsic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lt2/g2;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g2[] $VALUES;
    public static final g2 Min = new g2("Min", 0);
    public static final g2 Max = new g2("Max", 1);

    static {
        g2[] g2VarArrA = a();
        $VALUES = g2VarArrA;
        $ENTRIES = r30.b.a(g2VarArrA);
    }

    private g2(String str, int i11) {
    }

    private static final /* synthetic */ g2[] a() {
        return new g2[]{Min, Max};
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) $VALUES.clone();
    }
}
