package we;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CardValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lwe/g;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "VALID_HIDDEN", "VALID_OPTIONAL_EMPTY", "INVALID", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g VALID = new g("VALID", 0);
    public static final g VALID_HIDDEN = new g("VALID_HIDDEN", 1);
    public static final g VALID_OPTIONAL_EMPTY = new g("VALID_OPTIONAL_EMPTY", 2);
    public static final g INVALID = new g("INVALID", 3);

    static {
        g[] gVarArrA = a();
        $VALUES = gVarArrA;
        $ENTRIES = r30.b.a(gVarArrA);
    }

    private g(String str, int i11) {
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{VALID, VALID_HIDDEN, VALID_OPTIONAL_EMPTY, INVALID};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
