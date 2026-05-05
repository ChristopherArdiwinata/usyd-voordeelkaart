package i60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeserializedContainerSource.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    public static final r STABLE = new r("STABLE", 0);
    public static final r UNSTABLE = new r("UNSTABLE", 1);

    static {
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = r30.b.a(rVarArrA);
    }

    private r(String str, int i11) {
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{STABLE, UNSTABLE};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
