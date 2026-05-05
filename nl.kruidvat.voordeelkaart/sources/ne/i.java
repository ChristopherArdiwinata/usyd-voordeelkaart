package ne;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KCPAuthVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lne/i;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW", "HIDE", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i SHOW = new i("SHOW", 0);
    public static final i HIDE = new i("HIDE", 1);

    static {
        i[] iVarArrA = a();
        $VALUES = iVarArrA;
        $ENTRIES = r30.b.a(iVarArrA);
    }

    private i(String str, int i11) {
    }

    private static final /* synthetic */ i[] a() {
        return new i[]{SHOW, HIDE};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
