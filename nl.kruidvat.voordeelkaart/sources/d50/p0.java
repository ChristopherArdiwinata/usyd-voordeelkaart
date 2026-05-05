package d50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReportLevel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ p0[] $VALUES;
    public static final a Companion;
    private final String description;
    public static final p0 IGNORE = new p0("IGNORE", 0, "ignore");
    public static final p0 WARN = new p0("WARN", 1, "warn");
    public static final p0 STRICT = new p0("STRICT", 2, "strict");

    /* JADX INFO: compiled from: ReportLevel.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        p0[] p0VarArrA = a();
        $VALUES = p0VarArrA;
        $ENTRIES = r30.b.a(p0VarArrA);
        Companion = new a(null);
    }

    private p0(String str, int i11, String str2) {
        this.description = str2;
    }

    private static final /* synthetic */ p0[] a() {
        return new p0[]{IGNORE, WARN, STRICT};
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) $VALUES.clone();
    }

    public final String b() {
        return this.description;
    }

    public final boolean c() {
        return this == IGNORE;
    }

    public final boolean d() {
        return this == WARN;
    }
}
