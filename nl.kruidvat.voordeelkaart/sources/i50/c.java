package i50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: JavaTypeFlexibility.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c INFLEXIBLE = new c("INFLEXIBLE", 0);
    public static final c FLEXIBLE_UPPER_BOUND = new c("FLEXIBLE_UPPER_BOUND", 1);
    public static final c FLEXIBLE_LOWER_BOUND = new c("FLEXIBLE_LOWER_BOUND", 2);

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
    }

    private c(String str, int i11) {
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{INFLEXIBLE, FLEXIBLE_UPPER_BOUND, FLEXIBLE_LOWER_BOUND};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
