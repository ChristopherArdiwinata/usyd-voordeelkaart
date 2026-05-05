package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Contracts.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o RETURNS_CONSTANT = new o("RETURNS_CONSTANT", 0);
    public static final o CALLS = new o("CALLS", 1);
    public static final o RETURNS_NOT_NULL = new o("RETURNS_NOT_NULL", 2);

    static {
        o[] oVarArrA = a();
        $VALUES = oVarArrA;
        $ENTRIES = r30.b.a(oVarArrA);
    }

    private o(String str, int i11) {
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{RETURNS_CONSTANT, CALLS, RETURNS_NOT_NULL};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}
