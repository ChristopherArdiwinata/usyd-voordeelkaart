package we;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CardValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lwe/c;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "VALID_NOT_REQUIRED", "INVALID_TOO_FAR_IN_THE_FUTURE", "INVALID_TOO_OLD", "INVALID_OTHER_REASON", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c VALID = new c("VALID", 0);
    public static final c VALID_NOT_REQUIRED = new c("VALID_NOT_REQUIRED", 1);
    public static final c INVALID_TOO_FAR_IN_THE_FUTURE = new c("INVALID_TOO_FAR_IN_THE_FUTURE", 2);
    public static final c INVALID_TOO_OLD = new c("INVALID_TOO_OLD", 3);
    public static final c INVALID_OTHER_REASON = new c("INVALID_OTHER_REASON", 4);

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
    }

    private c(String str, int i11) {
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{VALID, VALID_NOT_REQUIRED, INVALID_TOO_FAR_IN_THE_FUTURE, INVALID_TOO_OLD, INVALID_OTHER_REASON};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
