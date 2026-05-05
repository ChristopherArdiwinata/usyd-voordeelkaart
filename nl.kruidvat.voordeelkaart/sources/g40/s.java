package g40;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KVariance.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lg40/s;", "", "<init>", "(Ljava/lang/String;I)V", "INVARIANT", "IN", "OUT", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s INVARIANT = new s("INVARIANT", 0);
    public static final s IN = new s("IN", 1);
    public static final s OUT = new s("OUT", 2);

    static {
        s[] sVarArrA = a();
        $VALUES = sVarArrA;
        $ENTRIES = r30.b.a(sVarArrA);
    }

    private s(String str, int i11) {
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{INVARIANT, IN, OUT};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
