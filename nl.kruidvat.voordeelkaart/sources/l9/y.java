package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LoadType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ll9/y;", "", "<init>", "(Ljava/lang/String;I)V", "REFRESH", "PREPEND", "APPEND", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;
    public static final y REFRESH = new y("REFRESH", 0);
    public static final y PREPEND = new y("PREPEND", 1);
    public static final y APPEND = new y("APPEND", 2);

    static {
        y[] yVarArrA = a();
        $VALUES = yVarArrA;
        $ENTRIES = r30.b.a(yVarArrA);
    }

    private y(String str, int i11) {
    }

    private static final /* synthetic */ y[] a() {
        return new y[]{REFRESH, PREPEND, APPEND};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }
}
