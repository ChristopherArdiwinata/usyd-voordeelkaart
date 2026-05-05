package we;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CardValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lwe/e;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "INVALID_ILLEGAL_CHARACTERS", "INVALID_LUHN_CHECK", "INVALID_TOO_SHORT", "INVALID_TOO_LONG", "INVALID_UNSUPPORTED_BRAND", "INVALID_OTHER_REASON", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e VALID = new e("VALID", 0);
    public static final e INVALID_ILLEGAL_CHARACTERS = new e("INVALID_ILLEGAL_CHARACTERS", 1);
    public static final e INVALID_LUHN_CHECK = new e("INVALID_LUHN_CHECK", 2);
    public static final e INVALID_TOO_SHORT = new e("INVALID_TOO_SHORT", 3);
    public static final e INVALID_TOO_LONG = new e("INVALID_TOO_LONG", 4);
    public static final e INVALID_UNSUPPORTED_BRAND = new e("INVALID_UNSUPPORTED_BRAND", 5);
    public static final e INVALID_OTHER_REASON = new e("INVALID_OTHER_REASON", 6);

    static {
        e[] eVarArrA = a();
        $VALUES = eVarArrA;
        $ENTRIES = r30.b.a(eVarArrA);
    }

    private e(String str, int i11) {
    }

    private static final /* synthetic */ e[] a() {
        return new e[]{VALID, INVALID_ILLEGAL_CHARACTERS, INVALID_LUHN_CHECK, INVALID_TOO_SHORT, INVALID_TOO_LONG, INVALID_UNSUPPORTED_BRAND, INVALID_OTHER_REASON};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
