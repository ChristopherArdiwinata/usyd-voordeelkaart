package m60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ErrorEntity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private final String debugText;
    public static final b ERROR_CLASS = new b("ERROR_CLASS", 0, "<Error class: %s>");
    public static final b ERROR_FUNCTION = new b("ERROR_FUNCTION", 1, "<Error function>");
    public static final b ERROR_SCOPE = new b("ERROR_SCOPE", 2, "<Error scope>");
    public static final b ERROR_MODULE = new b("ERROR_MODULE", 3, "<Error module>");
    public static final b ERROR_PROPERTY = new b("ERROR_PROPERTY", 4, "<Error property>");
    public static final b ERROR_TYPE = new b("ERROR_TYPE", 5, "[Error type: %s]");
    public static final b PARENT_OF_ERROR_SCOPE = new b("PARENT_OF_ERROR_SCOPE", 6, "<Fake parent for error lexical scope>");

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
    }

    private b(String str, int i11, String str2) {
        this.debugText = str2;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{ERROR_CLASS, ERROR_FUNCTION, ERROR_SCOPE, ERROR_MODULE, ERROR_PROPERTY, ERROR_TYPE, PARENT_OF_ERROR_SCOPE};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final String b() {
        return this.debugText;
    }
}
