package v50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f0[] $VALUES;
    public static final f0 ALL = new f0("ALL", 0);
    public static final f0 ONLY_NON_SYNTHESIZED = new f0("ONLY_NON_SYNTHESIZED", 1);
    public static final f0 NONE = new f0("NONE", 2);

    static {
        f0[] f0VarArrA = a();
        $VALUES = f0VarArrA;
        $ENTRIES = r30.b.a(f0VarArrA);
    }

    private f0(String str, int i11) {
    }

    private static final /* synthetic */ f0[] a() {
        return new f0[]{ALL, ONLY_NON_SYNTHESIZED, NONE};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) $VALUES.clone();
    }
}
