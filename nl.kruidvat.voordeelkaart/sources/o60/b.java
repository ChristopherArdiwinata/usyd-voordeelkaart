package o60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b FOR_SUBTYPING = new b("FOR_SUBTYPING", 0);
    public static final b FOR_INCORPORATION = new b("FOR_INCORPORATION", 1);
    public static final b FROM_EXPRESSION = new b("FROM_EXPRESSION", 2);

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
    }

    private b(String str, int i11) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{FOR_SUBTYPING, FOR_INCORPORATION, FROM_EXPRESSION};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
