package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Contracts.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n AT_MOST_ONCE = new n("AT_MOST_ONCE", 0);
    public static final n EXACTLY_ONCE = new n("EXACTLY_ONCE", 1);
    public static final n AT_LEAST_ONCE = new n("AT_LEAST_ONCE", 2);

    static {
        n[] nVarArrA = a();
        $VALUES = nVarArrA;
        $ENTRIES = r30.b.a(nVarArrA);
    }

    private n(String str, int i11) {
    }

    private static final /* synthetic */ n[] a() {
        return new n[]{AT_MOST_ONCE, EXACTLY_ONCE, AT_LEAST_ONCE};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
