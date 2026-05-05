package d50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnnotationQualifierApplicabilityType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private final String javaTarget;
    public static final c METHOD_RETURN_TYPE = new c("METHOD_RETURN_TYPE", 0, "METHOD");
    public static final c VALUE_PARAMETER = new c("VALUE_PARAMETER", 1, "PARAMETER");
    public static final c FIELD = new c("FIELD", 2, "FIELD");
    public static final c TYPE_USE = new c("TYPE_USE", 3, "TYPE_USE");
    public static final c TYPE_PARAMETER_BOUNDS = new c("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");
    public static final c TYPE_PARAMETER = new c("TYPE_PARAMETER", 5, "TYPE_PARAMETER");

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
    }

    private c(String str, int i11, String str2) {
        this.javaTarget = str2;
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{METHOD_RETURN_TYPE, VALUE_PARAMETER, FIELD, TYPE_USE, TYPE_PARAMETER_BOUNDS, TYPE_PARAMETER};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final String b() {
        return this.javaTarget;
    }
}
