package l6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LayoutDirection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ll6/u;", "", "<init>", "(Ljava/lang/String;I)V", "Ltr", "Rtl", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u Ltr = new u("Ltr", 0);
    public static final u Rtl = new u("Rtl", 1);

    static {
        u[] uVarArrA = a();
        $VALUES = uVarArrA;
        $ENTRIES = r30.b.a(uVarArrA);
    }

    private u(String str, int i11) {
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{Ltr, Rtl};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
