package bz;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: enumHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lbz/e;", "", "<init>", "(Ljava/lang/String;I)V", "homepage", "profile", "plp", "pdp", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e homepage = new e("homepage", 0);
    public static final e profile = new e("profile", 1);
    public static final e plp = new e("plp", 2);
    public static final e pdp = new e("pdp", 3);

    static {
        e[] eVarArrA = a();
        $VALUES = eVarArrA;
        $ENTRIES = r30.b.a(eVarArrA);
    }

    private e(String str, int i11) {
    }

    private static final /* synthetic */ e[] a() {
        return new e[]{homepage, profile, plp, pdp};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
