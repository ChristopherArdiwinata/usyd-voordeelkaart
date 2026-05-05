package ff;

import com.adyen.threeds2.R;
import ff.a;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ErrorEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lff/i;", "", "Lff/a$a$a;", "errorType", "", "errorCode", "<init>", "(Ljava/lang/String;ILff/a$a$a;Ljava/lang/String;)V", "Lff/a$a$a;", "c", "()Lff/a$a$a;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "REDIRECT_FAILED", "REDIRECT_PARSE_FAILED", "ENCRYPTION", "THIRD_PARTY", "API_PAYMENTS", "API_THREEDS2", "API_PUBLIC_KEY", "API_NATIVE_REDIRECT", "THREEDS2_TOKEN_MISSING", "THREEDS2_TOKEN_DECODING", "THREEDS2_FINGERPRINT_CREATION", "THREEDS2_TRANSACTION_CREATION", "THREEDS2_TRANSACTION_MISSING", "THREEDS2_FINGERPRINT_HANDLING", "THREEDS2_CHALLENGE_HANDLING", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i API_NATIVE_REDIRECT;
    public static final i API_PAYMENTS;
    public static final i API_PUBLIC_KEY;
    public static final i API_THREEDS2;
    public static final i ENCRYPTION;
    public static final i REDIRECT_FAILED;
    public static final i REDIRECT_PARSE_FAILED;
    public static final i THIRD_PARTY;
    public static final i THREEDS2_CHALLENGE_HANDLING;
    public static final i THREEDS2_FINGERPRINT_CREATION;
    public static final i THREEDS2_FINGERPRINT_HANDLING;
    public static final i THREEDS2_TOKEN_DECODING;
    public static final i THREEDS2_TOKEN_MISSING;
    public static final i THREEDS2_TRANSACTION_CREATION;
    public static final i THREEDS2_TRANSACTION_MISSING;
    private final String errorCode;
    private final a.Error.EnumC0415a errorType;

    static {
        a.Error.EnumC0415a enumC0415a = a.Error.EnumC0415a.REDIRECT;
        REDIRECT_FAILED = new i("REDIRECT_FAILED", 0, enumC0415a, "600");
        REDIRECT_PARSE_FAILED = new i("REDIRECT_PARSE_FAILED", 1, enumC0415a, "601");
        ENCRYPTION = new i("ENCRYPTION", 2, a.Error.EnumC0415a.INTERNAL, "610");
        THIRD_PARTY = new i("THIRD_PARTY", 3, a.Error.EnumC0415a.THIRD_PARTY, "611");
        a.Error.EnumC0415a enumC0415a2 = a.Error.EnumC0415a.API_ERROR;
        API_PAYMENTS = new i("API_PAYMENTS", 4, enumC0415a2, "620");
        API_THREEDS2 = new i("API_THREEDS2", 5, enumC0415a2, "622");
        API_PUBLIC_KEY = new i("API_PUBLIC_KEY", 6, enumC0415a2, "625");
        API_NATIVE_REDIRECT = new i("API_NATIVE_REDIRECT", 7, enumC0415a2, "626");
        a.Error.EnumC0415a enumC0415a3 = a.Error.EnumC0415a.THREEDS2;
        THREEDS2_TOKEN_MISSING = new i("THREEDS2_TOKEN_MISSING", 8, enumC0415a3, "701");
        THREEDS2_TOKEN_DECODING = new i("THREEDS2_TOKEN_DECODING", 9, enumC0415a3, "704");
        THREEDS2_FINGERPRINT_CREATION = new i("THREEDS2_FINGERPRINT_CREATION", 10, enumC0415a3, "705");
        THREEDS2_TRANSACTION_CREATION = new i("THREEDS2_TRANSACTION_CREATION", 11, enumC0415a3, "706");
        THREEDS2_TRANSACTION_MISSING = new i("THREEDS2_TRANSACTION_MISSING", 12, enumC0415a3, "707");
        THREEDS2_FINGERPRINT_HANDLING = new i("THREEDS2_FINGERPRINT_HANDLING", 13, enumC0415a3, "708");
        THREEDS2_CHALLENGE_HANDLING = new i("THREEDS2_CHALLENGE_HANDLING", 14, enumC0415a3, "709");
        i[] iVarArrA = a();
        $VALUES = iVarArrA;
        $ENTRIES = r30.b.a(iVarArrA);
    }

    private i(String str, int i11, a.Error.EnumC0415a enumC0415a, String str2) {
        this.errorType = enumC0415a;
        this.errorCode = str2;
    }

    private static final /* synthetic */ i[] a() {
        return new i[]{REDIRECT_FAILED, REDIRECT_PARSE_FAILED, ENCRYPTION, THIRD_PARTY, API_PAYMENTS, API_THREEDS2, API_PUBLIC_KEY, API_NATIVE_REDIRECT, THREEDS2_TOKEN_MISSING, THREEDS2_TOKEN_DECODING, THREEDS2_FINGERPRINT_CREATION, THREEDS2_TRANSACTION_CREATION, THREEDS2_TRANSACTION_MISSING, THREEDS2_FINGERPRINT_HANDLING, THREEDS2_CHALLENGE_HANDLING};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a.Error.EnumC0415a getErrorType() {
        return this.errorType;
    }
}
