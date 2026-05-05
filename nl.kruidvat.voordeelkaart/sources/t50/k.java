package t50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FqNamesUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
final class k {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k BEGINNING = new k("BEGINNING", 0);
    public static final k MIDDLE = new k("MIDDLE", 1);
    public static final k AFTER_DOT = new k("AFTER_DOT", 2);

    static {
        k[] kVarArrA = a();
        $VALUES = kVarArrA;
        $ENTRIES = r30.b.a(kVarArrA);
    }

    private k(String str, int i11) {
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{BEGINNING, MIDDLE, AFTER_DOT};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
