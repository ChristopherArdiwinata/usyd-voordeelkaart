package zb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lzb0/g0;", "", "<init>", "(Ljava/lang/String;I)V", "REDEEM", "CARDS", "ABOUT", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g0[] $VALUES;
    public static final g0 REDEEM = new g0("REDEEM", 0);
    public static final g0 CARDS = new g0("CARDS", 1);
    public static final g0 ABOUT = new g0("ABOUT", 2);

    static {
        g0[] g0VarArrA = a();
        $VALUES = g0VarArrA;
        $ENTRIES = r30.b.a(g0VarArrA);
    }

    private g0(String str, int i11) {
    }

    private static final /* synthetic */ g0[] a() {
        return new g0[]{REDEEM, CARDS, ABOUT};
    }

    public static r30.a<g0> b() {
        return $ENTRIES;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }
}
