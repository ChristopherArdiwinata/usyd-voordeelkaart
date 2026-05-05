package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ExistingWorkPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lra/j;", "", "<init>", "(Ljava/lang/String;I)V", "REPLACE", "KEEP", "APPEND", "APPEND_OR_REPLACE", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j REPLACE = new j("REPLACE", 0);
    public static final j KEEP = new j("KEEP", 1);
    public static final j APPEND = new j("APPEND", 2);
    public static final j APPEND_OR_REPLACE = new j("APPEND_OR_REPLACE", 3);

    static {
        j[] jVarArrA = a();
        $VALUES = jVarArrA;
        $ENTRIES = r30.b.a(jVarArrA);
    }

    private j(String str, int i11) {
    }

    private static final /* synthetic */ j[] a() {
        return new j[]{REPLACE, KEEP, APPEND, APPEND_OR_REPLACE};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
