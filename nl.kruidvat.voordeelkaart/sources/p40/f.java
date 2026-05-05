package p40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ClassKind.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    private final String codeRepresentation;
    public static final f CLASS = new f("CLASS", 0, "class");
    public static final f INTERFACE = new f("INTERFACE", 1, "interface");
    public static final f ENUM_CLASS = new f("ENUM_CLASS", 2, "enum class");
    public static final f ENUM_ENTRY = new f("ENUM_ENTRY", 3, null);
    public static final f ANNOTATION_CLASS = new f("ANNOTATION_CLASS", 4, "annotation class");
    public static final f OBJECT = new f("OBJECT", 5, "object");

    static {
        f[] fVarArrA = a();
        $VALUES = fVarArrA;
        $ENTRIES = r30.b.a(fVarArrA);
    }

    private f(String str, int i11, String str2) {
        this.codeRepresentation = str2;
    }

    private static final /* synthetic */ f[] a() {
        return new f[]{CLASS, INTERFACE, ENUM_CLASS, ENUM_ENTRY, ANNOTATION_CLASS, OBJECT};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final boolean b() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
