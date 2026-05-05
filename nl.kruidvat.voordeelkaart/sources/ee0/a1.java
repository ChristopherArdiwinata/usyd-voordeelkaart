package ee0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ModifierExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lee0/a1;", "", "<init>", "(Ljava/lang/String;I)V", "HEIGHT", "WIDTH", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;
    public static final a1 HEIGHT = new a1("HEIGHT", 0);
    public static final a1 WIDTH = new a1("WIDTH", 1);

    static {
        a1[] a1VarArrA = a();
        $VALUES = a1VarArrA;
        $ENTRIES = r30.b.a(a1VarArrA);
    }

    private a1(String str, int i11) {
    }

    private static final /* synthetic */ a1[] a() {
        return new a1[]{HEIGHT, WIDTH};
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }
}
