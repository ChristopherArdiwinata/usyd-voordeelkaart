package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lc3/t2;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Selection", "Cursor", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t2 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ t2[] $VALUES;
    public static final t2 None = new t2("None", 0);
    public static final t2 Selection = new t2("Selection", 1);
    public static final t2 Cursor = new t2("Cursor", 2);

    static {
        t2[] t2VarArrA = a();
        $VALUES = t2VarArrA;
        $ENTRIES = b.a(t2VarArrA);
    }

    private t2(String str, int i11) {
    }

    private static final /* synthetic */ t2[] a() {
        return new t2[]{None, Selection, Cursor};
    }

    public static t2 valueOf(String str) {
        return (t2) Enum.valueOf(t2.class, str);
    }

    public static t2[] values() {
        return (t2[]) $VALUES.clone();
    }
}
