package l50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l FORCE_FLEXIBILITY = new l("FORCE_FLEXIBILITY", 0);
    public static final l NULLABLE = new l("NULLABLE", 1);
    public static final l NOT_NULL = new l("NOT_NULL", 2);

    static {
        l[] lVarArrA = a();
        $VALUES = lVarArrA;
        $ENTRIES = r30.b.a(lVarArrA);
    }

    private l(String str, int i11) {
    }

    private static final /* synthetic */ l[] a() {
        return new l[]{FORCE_FLEXIBILITY, NULLABLE, NOT_NULL};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
