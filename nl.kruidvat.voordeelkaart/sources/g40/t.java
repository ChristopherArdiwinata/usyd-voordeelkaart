package g40;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KVisibility.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lg40/t;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "PROTECTED", "INTERNAL", "PRIVATE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    public static final t PUBLIC = new t("PUBLIC", 0);
    public static final t PROTECTED = new t("PROTECTED", 1);
    public static final t INTERNAL = new t("INTERNAL", 2);
    public static final t PRIVATE = new t("PRIVATE", 3);

    static {
        t[] tVarArrA = a();
        $VALUES = tVarArrA;
        $ENTRIES = r30.b.a(tVarArrA);
    }

    private t(String str, int i11) {
    }

    private static final /* synthetic */ t[] a() {
        return new t[]{PUBLIC, PROTECTED, INTERNAL, PRIVATE};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
