package ac;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lac/h;", "", "<init>", "(Ljava/lang/String;I)V", "MEMORY_CACHE", "MEMORY", "DISK", "NETWORK", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h MEMORY_CACHE = new h("MEMORY_CACHE", 0);
    public static final h MEMORY = new h("MEMORY", 1);
    public static final h DISK = new h("DISK", 2);
    public static final h NETWORK = new h("NETWORK", 3);

    static {
        h[] hVarArrA = a();
        $VALUES = hVarArrA;
        $ENTRIES = r30.b.a(hVarArrA);
    }

    private h(String str, int i11) {
    }

    private static final /* synthetic */ h[] a() {
        return new h[]{MEMORY_CACHE, MEMORY, DISK, NETWORK};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
