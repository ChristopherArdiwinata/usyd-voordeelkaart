package aa0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Flavors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Laa0/g;", "", "<init>", "(Ljava/lang/String;I)V", "prod", "s1", "s2", "d1", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g prod = new g("prod", 0);

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final g f1295s1 = new g("s1", 1);

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final g f1296s2 = new g("s2", 2);

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final g f1294d1 = new g("d1", 3);

    static {
        g[] gVarArrA = a();
        $VALUES = gVarArrA;
        $ENTRIES = r30.b.a(gVarArrA);
    }

    private g(String str, int i11) {
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{prod, f1295s1, f1296s2, f1294d1};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
