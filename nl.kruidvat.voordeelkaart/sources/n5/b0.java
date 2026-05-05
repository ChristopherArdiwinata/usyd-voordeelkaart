package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Ln5/b0;", "", "<init>", "(Ljava/lang/String;I)V", "LookaheadMeasurement", "LookaheadPlacement", "Measurement", "Placement", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b0[] $VALUES;
    public static final b0 LookaheadMeasurement = new b0("LookaheadMeasurement", 0);
    public static final b0 LookaheadPlacement = new b0("LookaheadPlacement", 1);
    public static final b0 Measurement = new b0("Measurement", 2);
    public static final b0 Placement = new b0("Placement", 3);

    static {
        b0[] b0VarArrA = a();
        $VALUES = b0VarArrA;
        $ENTRIES = r30.b.a(b0VarArrA);
    }

    private b0(String str, int i11) {
    }

    private static final /* synthetic */ b0[] a() {
        return new b0[]{LookaheadMeasurement, LookaheadPlacement, Measurement, Placement};
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) $VALUES.clone();
    }
}
