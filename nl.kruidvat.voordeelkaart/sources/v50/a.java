package v50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;
    public static final a NO_ARGUMENTS = new a("NO_ARGUMENTS", 0, false, false, 3, null);
    public static final a UNLESS_EMPTY = new a("UNLESS_EMPTY", 1, true, false, 2, null);
    public static final a ALWAYS_PARENTHESIZED = new a("ALWAYS_PARENTHESIZED", 2, true, true);

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
    }

    private a(String str, int i11, boolean z11, boolean z12) {
        this.includeAnnotationArguments = z11;
        this.includeEmptyAnnotationArguments = z12;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{NO_ARGUMENTS, UNLESS_EMPTY, ALWAYS_PARENTHESIZED};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final boolean b() {
        return this.includeAnnotationArguments;
    }

    public final boolean c() {
        return this.includeEmptyAnnotationArguments;
    }

    /* synthetic */ a(String str, int i11, boolean z11, boolean z12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, (i12 & 1) != 0 ? false : z11, (i12 & 2) != 0 ? false : z12);
    }
}
