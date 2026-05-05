package w3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lw3/n1;", "", "<init>", "(Ljava/lang/String;I)V", "Focused", "UnfocusedEmpty", "UnfocusedNotEmpty", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ n1[] $VALUES;
    public static final n1 Focused = new n1("Focused", 0);
    public static final n1 UnfocusedEmpty = new n1("UnfocusedEmpty", 1);
    public static final n1 UnfocusedNotEmpty = new n1("UnfocusedNotEmpty", 2);

    static {
        n1[] n1VarArrA = a();
        $VALUES = n1VarArrA;
        $ENTRIES = r30.b.a(n1VarArrA);
    }

    private n1(String str, int i11) {
    }

    private static final /* synthetic */ n1[] a() {
        return new n1[]{Focused, UnfocusedEmpty, UnfocusedNotEmpty};
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) $VALUES.clone();
    }
}
