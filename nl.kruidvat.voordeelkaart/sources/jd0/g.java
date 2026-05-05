package jd0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ProductListVisualization.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ljd0/g;", "", "", "itemRowCount", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "SINGLE", "DOUBLE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    private final int itemRowCount;
    public static final g SINGLE = new g("SINGLE", 0, 1);
    public static final g DOUBLE = new g("DOUBLE", 1, 2);

    static {
        g[] gVarArrA = a();
        $VALUES = gVarArrA;
        $ENTRIES = r30.b.a(gVarArrA);
    }

    private g(String str, int i11, int i12) {
        this.itemRowCount = i12;
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{SINGLE, DOUBLE};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getItemRowCount() {
        return this.itemRowCount;
    }
}
