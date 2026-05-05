package sf;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdyenLogLevel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lsf/a;", "", "", "priority", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "ASSERT", "NONE", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int priority;
    public static final a VERBOSE = new a("VERBOSE", 0, 2);
    public static final a DEBUG = new a("DEBUG", 1, 3);
    public static final a INFO = new a("INFO", 2, 4);
    public static final a WARN = new a("WARN", 3, 5);
    public static final a ERROR = new a("ERROR", 4, 6);
    public static final a ASSERT = new a("ASSERT", 5, 7);
    public static final a NONE = new a("NONE", 6, 100);

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
    }

    private a(String str, int i11, int i12) {
        this.priority = i12;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{VERBOSE, DEBUG, INFO, WARN, ERROR, ASSERT, NONE};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }
}
