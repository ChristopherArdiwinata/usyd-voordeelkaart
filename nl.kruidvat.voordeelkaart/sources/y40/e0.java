package y40;

import q50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Modifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    private final z40.d flag;
    public static final e0 DECLARATION = new e0("DECLARATION", 0, 0);
    public static final e0 FAKE_OVERRIDE = new e0("FAKE_OVERRIDE", 1, 1);
    public static final e0 DELEGATION = new e0("DELEGATION", 2, 2);
    public static final e0 SYNTHESIZED = new e0("SYNTHESIZED", 3, 3);

    static {
        e0[] e0VarArrA = a();
        $VALUES = e0VarArrA;
        $ENTRIES = r30.b.a(e0VarArrA);
    }

    private e0(String str, int i11, int i12) {
        b.d<o50.k> MEMBER_KIND = q50.b.f62488q;
        kotlin.jvm.internal.s.h(MEMBER_KIND, "MEMBER_KIND");
        this.flag = new z40.d(MEMBER_KIND, i12);
    }

    private static final /* synthetic */ e0[] a() {
        return new e0[]{DECLARATION, FAKE_OVERRIDE, DELEGATION, SYNTHESIZED};
    }

    public static r30.a<e0> b() {
        return $ENTRIES;
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }

    public final z40.d c() {
        return this.flag;
    }
}
