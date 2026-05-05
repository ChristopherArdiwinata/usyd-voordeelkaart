package y40;

import o50.c;
import q50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Modifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    private final z40.d flag;
    public static final b CLASS = new b("CLASS", 0, 0);
    public static final b INTERFACE = new b("INTERFACE", 1, 1);
    public static final b ENUM_CLASS = new b("ENUM_CLASS", 2, 2);
    public static final b ENUM_ENTRY = new b("ENUM_ENTRY", 3, 3);
    public static final b ANNOTATION_CLASS = new b("ANNOTATION_CLASS", 4, 4);
    public static final b OBJECT = new b("OBJECT", 5, 5);
    public static final b COMPANION_OBJECT = new b("COMPANION_OBJECT", 6, 6);

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
    }

    private b(String str, int i11, int i12) {
        b.d<c.EnumC0877c> CLASS_KIND = q50.b.f62477f;
        kotlin.jvm.internal.s.h(CLASS_KIND, "CLASS_KIND");
        this.flag = new z40.d(CLASS_KIND, i12);
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{CLASS, INTERFACE, ENUM_CLASS, ENUM_ENTRY, ANNOTATION_CLASS, OBJECT, COMPANION_OBJECT};
    }

    public static r30.a<b> b() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final z40.d c() {
        return this.flag;
    }
}
