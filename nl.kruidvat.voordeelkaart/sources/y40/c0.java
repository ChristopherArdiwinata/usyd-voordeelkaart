package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 WARNING = new c0("WARNING", 0);
    public static final c0 ERROR = new c0("ERROR", 1);
    public static final c0 HIDDEN = new c0("HIDDEN", 2);

    static {
        c0[] c0VarArrA = a();
        $VALUES = c0VarArrA;
        $ENTRIES = r30.b.a(c0VarArrA);
    }

    private c0(String str, int i11) {
    }

    private static final /* synthetic */ c0[] a() {
        return new c0[]{WARNING, ERROR, HIDDEN};
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }
}
