package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnimationEndReason.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Li2/g;", "", "<init>", "(Ljava/lang/String;I)V", "BoundReached", "Finished", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g BoundReached = new g("BoundReached", 0);
    public static final g Finished = new g("Finished", 1);

    static {
        g[] gVarArrA = a();
        $VALUES = gVarArrA;
        $ENTRIES = r30.b.a(gVarArrA);
    }

    private g(String str, int i11) {
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{BoundReached, Finished};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
