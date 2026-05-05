package y3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MotionSchemeKeyTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Ly3/u;", "", "<init>", "(Ljava/lang/String;I)V", "DefaultSpatial", "FastSpatial", "SlowSpatial", "DefaultEffects", "FastEffects", "SlowEffects", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u DefaultSpatial = new u("DefaultSpatial", 0);
    public static final u FastSpatial = new u("FastSpatial", 1);
    public static final u SlowSpatial = new u("SlowSpatial", 2);
    public static final u DefaultEffects = new u("DefaultEffects", 3);
    public static final u FastEffects = new u("FastEffects", 4);
    public static final u SlowEffects = new u("SlowEffects", 5);

    static {
        u[] uVarArrA = a();
        $VALUES = uVarArrA;
        $ENTRIES = r30.b.a(uVarArrA);
    }

    private u(String str, int i11) {
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{DefaultSpatial, FastSpatial, SlowSpatial, DefaultEffects, FastEffects, SlowEffects};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
