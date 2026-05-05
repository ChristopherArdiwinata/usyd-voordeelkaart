package v50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    public static final e0 RENDER_OVERRIDE = new e0("RENDER_OVERRIDE", 0);
    public static final e0 RENDER_OPEN = new e0("RENDER_OPEN", 1);
    public static final e0 RENDER_OPEN_OVERRIDE = new e0("RENDER_OPEN_OVERRIDE", 2);

    static {
        e0[] e0VarArrA = a();
        $VALUES = e0VarArrA;
        $ENTRIES = r30.b.a(e0VarArrA);
    }

    private e0(String str, int i11) {
    }

    private static final /* synthetic */ e0[] a() {
        return new e0[]{RENDER_OVERRIDE, RENDER_OPEN, RENDER_OPEN_OVERRIDE};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }
}
