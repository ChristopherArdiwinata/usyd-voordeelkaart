package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ExistingPeriodicWorkPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lra/i;", "", "<init>", "(Ljava/lang/String;I)V", "REPLACE", "KEEP", "UPDATE", "CANCEL_AND_REENQUEUE", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;

    @l30.e
    public static final i REPLACE = new i("REPLACE", 0);
    public static final i KEEP = new i("KEEP", 1);
    public static final i UPDATE = new i("UPDATE", 2);
    public static final i CANCEL_AND_REENQUEUE = new i("CANCEL_AND_REENQUEUE", 3);

    static {
        i[] iVarArrA = a();
        $VALUES = iVarArrA;
        $ENTRIES = r30.b.a(iVarArrA);
    }

    private i(String str, int i11) {
    }

    private static final /* synthetic */ i[] a() {
        return new i[]{REPLACE, KEEP, UPDATE, CANCEL_AND_REENQUEUE};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
