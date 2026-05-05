package v50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g0[] $VALUES;
    public static final g0 PRETTY = new g0("PRETTY", 0);
    public static final g0 DEBUG = new g0("DEBUG", 1);
    public static final g0 NONE = new g0("NONE", 2);

    static {
        g0[] g0VarArrA = a();
        $VALUES = g0VarArrA;
        $ENTRIES = r30.b.a(g0VarArrA);
    }

    private g0(String str, int i11) {
    }

    private static final /* synthetic */ g0[] a() {
        return new g0[]{PRETTY, DEBUG, NONE};
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }
}
