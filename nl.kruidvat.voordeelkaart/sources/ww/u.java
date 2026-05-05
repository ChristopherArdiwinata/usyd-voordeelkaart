package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lww/u;", "Liv/f;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "LOG_ENVIRONMENT_UNKNOWN", "LOG_ENVIRONMENT_AUTOPUSH", "LOG_ENVIRONMENT_STAGING", "LOG_ENVIRONMENT_PROD", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u implements iv.f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    private final int number;
    public static final u LOG_ENVIRONMENT_UNKNOWN = new u("LOG_ENVIRONMENT_UNKNOWN", 0, 0);
    public static final u LOG_ENVIRONMENT_AUTOPUSH = new u("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);
    public static final u LOG_ENVIRONMENT_STAGING = new u("LOG_ENVIRONMENT_STAGING", 2, 2);
    public static final u LOG_ENVIRONMENT_PROD = new u("LOG_ENVIRONMENT_PROD", 3, 3);

    static {
        u[] uVarArrA = a();
        $VALUES = uVarArrA;
        $ENTRIES = r30.b.a(uVarArrA);
    }

    private u(String str, int i11, int i12) {
        this.number = i12;
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{LOG_ENVIRONMENT_UNKNOWN, LOG_ENVIRONMENT_AUTOPUSH, LOG_ENVIRONMENT_STAGING, LOG_ENVIRONMENT_PROD};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    @Override // iv.f
    public int getNumber() {
        return this.number;
    }
}
