package q40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KotlinRetention.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q RUNTIME = new q("RUNTIME", 0);
    public static final q BINARY = new q("BINARY", 1);
    public static final q SOURCE = new q("SOURCE", 2);

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = r30.b.a(qVarArrA);
    }

    private q(String str, int i11) {
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{RUNTIME, BINARY, SOURCE};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
