package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Li2/b1;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b1[] $VALUES;
    public static final b1 Default = new b1("Default", 0);
    public static final b1 UserInput = new b1("UserInput", 1);
    public static final b1 PreventUserInput = new b1("PreventUserInput", 2);

    static {
        b1[] b1VarArrA = a();
        $VALUES = b1VarArrA;
        $ENTRIES = r30.b.a(b1VarArrA);
    }

    private b1(String str, int i11) {
    }

    private static final /* synthetic */ b1[] a() {
        return new b1[]{Default, UserInput, PreventUserInput};
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) $VALUES.clone();
    }
}
