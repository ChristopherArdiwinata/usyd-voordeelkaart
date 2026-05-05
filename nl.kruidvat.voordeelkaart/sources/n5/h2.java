package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TraversableNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ln5/h2;", "", "<init>", "(Ljava/lang/String;I)V", "ContinueTraversal", "SkipSubtreeAndContinueTraversal", "CancelTraversal", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ h2[] $VALUES;
    public static final h2 ContinueTraversal = new h2("ContinueTraversal", 0);
    public static final h2 SkipSubtreeAndContinueTraversal = new h2("SkipSubtreeAndContinueTraversal", 1);
    public static final h2 CancelTraversal = new h2("CancelTraversal", 2);

    static {
        h2[] h2VarArrA = a();
        $VALUES = h2VarArrA;
        $ENTRIES = r30.b.a(h2VarArrA);
    }

    private h2(String str, int i11) {
    }

    private static final /* synthetic */ h2[] a() {
        return new h2[]{ContinueTraversal, SkipSubtreeAndContinueTraversal, CancelTraversal};
    }

    public static h2 valueOf(String str) {
        return (h2) Enum.valueOf(h2.class, str);
    }

    public static h2[] values() {
        return (h2[]) $VALUES.clone();
    }
}
