package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 LANGUAGE_VERSION = new d0("LANGUAGE_VERSION", 0);
    public static final d0 COMPILER_VERSION = new d0("COMPILER_VERSION", 1);
    public static final d0 API_VERSION = new d0("API_VERSION", 2);
    public static final d0 UNKNOWN = new d0("UNKNOWN", 3);

    static {
        d0[] d0VarArrA = a();
        $VALUES = d0VarArrA;
        $ENTRIES = r30.b.a(d0VarArrA);
    }

    private d0(String str, int i11) {
    }

    private static final /* synthetic */ d0[] a() {
        return new d0[]{LANGUAGE_VERSION, COMPILER_VERSION, API_VERSION, UNKNOWN};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }
}
