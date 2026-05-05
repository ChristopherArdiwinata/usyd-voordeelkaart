package l30;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ll30/q;", "", "<init>", "(Ljava/lang/String;I)V", "SYNCHRONIZED", "PUBLICATION", "NONE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q SYNCHRONIZED = new q("SYNCHRONIZED", 0);
    public static final q PUBLICATION = new q("PUBLICATION", 1);
    public static final q NONE = new q("NONE", 2);

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = r30.b.a(qVarArrA);
    }

    private q(String str, int i11) {
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{SYNCHRONIZED, PUBLICATION, NONE};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
