package k50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: javaElements.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 SOURCE = new d0("SOURCE", 0);
    public static final d0 BINARY = new d0("BINARY", 1);

    static {
        d0[] d0VarArrA = a();
        $VALUES = d0VarArrA;
        $ENTRIES = r30.b.a(d0VarArrA);
    }

    private d0(String str, int i11) {
    }

    private static final /* synthetic */ d0[] a() {
        return new d0[]{SOURCE, BINARY};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }
}
