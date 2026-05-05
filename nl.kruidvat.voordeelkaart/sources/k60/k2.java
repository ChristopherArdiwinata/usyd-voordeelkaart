package k60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TypeUsage.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k2[] $VALUES;
    public static final k2 SUPERTYPE = new k2("SUPERTYPE", 0);
    public static final k2 COMMON = new k2("COMMON", 1);

    static {
        k2[] k2VarArrA = a();
        $VALUES = k2VarArrA;
        $ENTRIES = r30.b.a(k2VarArrA);
    }

    private k2(String str, int i11) {
    }

    private static final /* synthetic */ k2[] a() {
        return new k2[]{SUPERTYPE, COMMON};
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) $VALUES.clone();
    }
}
