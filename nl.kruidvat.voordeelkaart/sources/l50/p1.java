package l50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TypeComponentPosition.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p1[] $VALUES;
    public static final p1 FLEXIBLE_LOWER = new p1("FLEXIBLE_LOWER", 0);
    public static final p1 FLEXIBLE_UPPER = new p1("FLEXIBLE_UPPER", 1);
    public static final p1 INFLEXIBLE = new p1("INFLEXIBLE", 2);

    static {
        p1[] p1VarArrA = a();
        $VALUES = p1VarArrA;
        $ENTRIES = r30.b.a(p1VarArrA);
    }

    private p1(String str, int i11) {
    }

    private static final /* synthetic */ p1[] a() {
        return new p1[]{FLEXIBLE_LOWER, FLEXIBLE_UPPER, INFLEXIBLE};
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }
}
