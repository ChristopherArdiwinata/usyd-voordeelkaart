package k2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ComposePlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lk2/d;", "", "", "featureName", "", "default", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Z", "getDefault", "()Z", "Companion", "a", "StrongSkipping", "IntrinsicRemember", "OptimizeNonSkippingGroups", "PausableComposition", "kotlin-compose-compiler-plugin"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private final boolean default;
    private final String featureName;
    public static final d StrongSkipping = new d("StrongSkipping", 0, "StrongSkipping", true);
    public static final d IntrinsicRemember = new d("IntrinsicRemember", 1, "IntrinsicRemember", true);
    public static final d OptimizeNonSkippingGroups = new d("OptimizeNonSkippingGroups", 2, "OptimizeNonSkippingGroups", true);
    public static final d PausableComposition = new d("PausableComposition", 3, "PausableComposition", true);

    static {
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = r30.b.a(dVarArrA);
        INSTANCE = new Companion(null);
    }

    private d(String str, int i11, String str2, boolean z11) {
        this.featureName = str2;
        this.default = z11;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{StrongSkipping, IntrinsicRemember, OptimizeNonSkippingGroups, PausableComposition};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFeatureName() {
        return this.featureName;
    }
}
