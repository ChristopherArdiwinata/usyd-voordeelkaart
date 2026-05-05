package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class z {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    public static final z INVARIANT = new z("INVARIANT", 0);
    public static final z IN = new z("IN", 1);
    public static final z OUT = new z("OUT", 2);

    static {
        z[] zVarArrA = a();
        $VALUES = zVarArrA;
        $ENTRIES = r30.b.a(zVarArrA);
    }

    private z(String str, int i11) {
    }

    private static final /* synthetic */ z[] a() {
        return new z[]{INVARIANT, IN, OUT};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }
}
