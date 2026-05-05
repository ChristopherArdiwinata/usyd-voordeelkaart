package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lc3/s2;", "", "<init>", "(Ljava/lang/String;I)V", "Cursor", "SelectionStart", "SelectionEnd", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s2 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ s2[] $VALUES;
    public static final s2 Cursor = new s2("Cursor", 0);
    public static final s2 SelectionStart = new s2("SelectionStart", 1);
    public static final s2 SelectionEnd = new s2("SelectionEnd", 2);

    static {
        s2[] s2VarArrA = a();
        $VALUES = s2VarArrA;
        $ENTRIES = b.a(s2VarArrA);
    }

    private s2(String str, int i11) {
    }

    private static final /* synthetic */ s2[] a() {
        return new s2[]{Cursor, SelectionStart, SelectionEnd};
    }

    public static s2 valueOf(String str) {
        return (s2) Enum.valueOf(s2.class, str);
    }

    public static s2[] values() {
        return (s2[]) $VALUES.clone();
    }
}
