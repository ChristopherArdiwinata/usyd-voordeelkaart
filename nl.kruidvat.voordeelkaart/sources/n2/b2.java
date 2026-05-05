package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ln2/b2;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b2[] $VALUES;
    public static final b2 Default = new b2("Default", 0);
    public static final b2 UserInput = new b2("UserInput", 1);
    public static final b2 PreventUserInput = new b2("PreventUserInput", 2);

    static {
        b2[] b2VarArrA = a();
        $VALUES = b2VarArrA;
        $ENTRIES = r30.b.a(b2VarArrA);
    }

    private b2(String str, int i11) {
    }

    private static final /* synthetic */ b2[] a() {
        return new b2[]{Default, UserInput, PreventUserInput};
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) $VALUES.clone();
    }
}
