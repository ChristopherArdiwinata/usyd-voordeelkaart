package y40;

import q50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Modifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ g0[] $VALUES;
    private final z40.d flag;
    public static final g0 INTERNAL = new g0("INTERNAL", 0, 0);
    public static final g0 PRIVATE = new g0("PRIVATE", 1, 1);
    public static final g0 PROTECTED = new g0("PROTECTED", 2, 2);
    public static final g0 PUBLIC = new g0("PUBLIC", 3, 3);
    public static final g0 PRIVATE_TO_THIS = new g0("PRIVATE_TO_THIS", 4, 4);
    public static final g0 LOCAL = new g0("LOCAL", 5, 5);

    static {
        g0[] g0VarArrA = a();
        $VALUES = g0VarArrA;
        $ENTRIES = r30.b.a(g0VarArrA);
    }

    private g0(String str, int i11, int i12) {
        b.d<o50.y> VISIBILITY = q50.b.f62475d;
        kotlin.jvm.internal.s.h(VISIBILITY, "VISIBILITY");
        this.flag = new z40.d(VISIBILITY, i12);
    }

    private static final /* synthetic */ g0[] a() {
        return new g0[]{INTERNAL, PRIVATE, PROTECTED, PUBLIC, PRIVATE_TO_THIS, LOCAL};
    }

    public static r30.a<g0> b() {
        return $ENTRIES;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) $VALUES.clone();
    }

    public final z40.d c() {
        return this.flag;
    }
}
