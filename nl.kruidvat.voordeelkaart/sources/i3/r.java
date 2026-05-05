package i3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Li3/r;", "", "<init>", "(Ljava/lang/String;I)V", "Uninitialized", "Detached", "Attached", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    public static final r Uninitialized = new r("Uninitialized", 0);
    public static final r Detached = new r("Detached", 1);
    public static final r Attached = new r("Attached", 2);

    static {
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = r30.b.a(rVarArrA);
    }

    private r(String str, int i11) {
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{Uninitialized, Detached, Attached};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
