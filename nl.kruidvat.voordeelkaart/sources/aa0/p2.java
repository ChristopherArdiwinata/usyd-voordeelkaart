package aa0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KVUrlManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Laa0/p2;", "", "<init>", "(Ljava/lang/String;I)V", "EXTRA_KORTING", "BABYVORDEEL", "UNSPECIFIED", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p2[] $VALUES;
    public static final p2 EXTRA_KORTING = new p2("EXTRA_KORTING", 0);
    public static final p2 BABYVORDEEL = new p2("BABYVORDEEL", 1);
    public static final p2 UNSPECIFIED = new p2("UNSPECIFIED", 2);

    static {
        p2[] p2VarArrA = a();
        $VALUES = p2VarArrA;
        $ENTRIES = r30.b.a(p2VarArrA);
    }

    private p2(String str, int i11) {
    }

    private static final /* synthetic */ p2[] a() {
        return new p2[]{EXTRA_KORTING, BABYVORDEEL, UNSPECIFIED};
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) $VALUES.clone();
    }
}
