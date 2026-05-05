package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CountdownUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lie0/m;", "", "<init>", "(Ljava/lang/String;I)V", "ONCE", "WEEKLY", "MONTHLY", "YEARLY", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m ONCE = new m("ONCE", 0);
    public static final m WEEKLY = new m("WEEKLY", 1);
    public static final m MONTHLY = new m("MONTHLY", 2);
    public static final m YEARLY = new m("YEARLY", 3);

    static {
        m[] mVarArrA = a();
        $VALUES = mVarArrA;
        $ENTRIES = r30.b.a(mVarArrA);
    }

    private m(String str, int i11) {
    }

    private static final /* synthetic */ m[] a() {
        return new m[]{ONCE, WEEKLY, MONTHLY, YEARLY};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }
}
