package k60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Variance.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p2[] $VALUES;
    public static final p2 INVARIANT = new p2("INVARIANT", 0, "", true, true, 0);
    public static final p2 IN_VARIANCE = new p2("IN_VARIANCE", 1, "in", true, false, -1);
    public static final p2 OUT_VARIANCE = new p2("OUT_VARIANCE", 2, "out", false, true, 1);
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final String label;
    private final int superpositionFactor;

    static {
        p2[] p2VarArrA = a();
        $VALUES = p2VarArrA;
        $ENTRIES = r30.b.a(p2VarArrA);
    }

    private p2(String str, int i11, String str2, boolean z11, boolean z12, int i12) {
        this.label = str2;
        this.allowsInPosition = z11;
        this.allowsOutPosition = z12;
        this.superpositionFactor = i12;
    }

    private static final /* synthetic */ p2[] a() {
        return new p2[]{INVARIANT, IN_VARIANCE, OUT_VARIANCE};
    }

    public static p2 valueOf(String str) {
        return (p2) Enum.valueOf(p2.class, str);
    }

    public static p2[] values() {
        return (p2[]) $VALUES.clone();
    }

    public final boolean b() {
        return this.allowsOutPosition;
    }

    public final String c() {
        return this.label;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.label;
    }
}
