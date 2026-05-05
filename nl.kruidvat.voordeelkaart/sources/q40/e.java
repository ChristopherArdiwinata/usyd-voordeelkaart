package q40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnnotationUseSiteTarget.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    private final String renderName;
    public static final e ALL = new e("ALL", 0, null, 1, null);
    public static final e FIELD = new e("FIELD", 1, null, 1, null);
    public static final e FILE = new e("FILE", 2, null, 1, null);
    public static final e PROPERTY = new e("PROPERTY", 3, null, 1, null);
    public static final e PROPERTY_GETTER = new e("PROPERTY_GETTER", 4, "get");
    public static final e PROPERTY_SETTER = new e("PROPERTY_SETTER", 5, "set");
    public static final e RECEIVER = new e("RECEIVER", 6, null, 1, null);
    public static final e CONSTRUCTOR_PARAMETER = new e("CONSTRUCTOR_PARAMETER", 7, "param");
    public static final e SETTER_PARAMETER = new e("SETTER_PARAMETER", 8, "setparam");
    public static final e PROPERTY_DELEGATE_FIELD = new e("PROPERTY_DELEGATE_FIELD", 9, "delegate");

    static {
        e[] eVarArrA = a();
        $VALUES = eVarArrA;
        $ENTRIES = r30.b.a(eVarArrA);
    }

    private e(String str, int i11, String str2) {
        this.renderName = str2 == null ? s60.a.f(name()) : str2;
    }

    private static final /* synthetic */ e[] a() {
        return new e[]{ALL, FIELD, FILE, PROPERTY, PROPERTY_GETTER, PROPERTY_SETTER, RECEIVER, CONSTRUCTOR_PARAMETER, SETTER_PARAMETER, PROPERTY_DELEGATE_FIELD};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final String b() {
        return this.renderName;
    }

    /* synthetic */ e(String str, int i11, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, (i12 & 1) != 0 ? null : str2);
    }
}
