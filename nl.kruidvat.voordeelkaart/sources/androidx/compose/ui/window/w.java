package androidx.compose.ui.window;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SecureFlagPolicy.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/window/w;", "", "<init>", "(Ljava/lang/String;I)V", "Inherit", "SecureOn", "SecureOff", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ w[] $VALUES;
    public static final w Inherit = new w("Inherit", 0);
    public static final w SecureOn = new w("SecureOn", 1);
    public static final w SecureOff = new w("SecureOff", 2);

    static {
        w[] wVarArrA = a();
        $VALUES = wVarArrA;
        $ENTRIES = r30.b.a(wVarArrA);
    }

    private w(String str, int i11) {
    }

    private static final /* synthetic */ w[] a() {
        return new w[]{Inherit, SecureOn, SecureOff};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }
}
