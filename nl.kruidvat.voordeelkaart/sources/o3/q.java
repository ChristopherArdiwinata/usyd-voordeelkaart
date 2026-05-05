package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lo3/q;", "", "<init>", "(Ljava/lang/String;I)V", "Up", "Drag", "Timeout", "Cancel", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class q {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q Up = new q("Up", 0);
    public static final q Drag = new q("Drag", 1);
    public static final q Timeout = new q("Timeout", 2);
    public static final q Cancel = new q("Cancel", 3);

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = r30.b.a(qVarArrA);
    }

    private q(String str, int i11) {
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{Up, Drag, Timeout, Cancel};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
