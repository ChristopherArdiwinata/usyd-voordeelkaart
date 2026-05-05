package y40;

import q50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Modifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f0[] $VALUES;
    private final z40.d flag;
    public static final f0 FINAL = new f0("FINAL", 0, 0);
    public static final f0 OPEN = new f0("OPEN", 1, 1);
    public static final f0 ABSTRACT = new f0("ABSTRACT", 2, 2);
    public static final f0 SEALED = new f0("SEALED", 3, 3);

    static {
        f0[] f0VarArrA = a();
        $VALUES = f0VarArrA;
        $ENTRIES = r30.b.a(f0VarArrA);
    }

    private f0(String str, int i11, int i12) {
        b.d<o50.l> MODALITY = q50.b.f62476e;
        kotlin.jvm.internal.s.h(MODALITY, "MODALITY");
        this.flag = new z40.d(MODALITY, i12);
    }

    private static final /* synthetic */ f0[] a() {
        return new f0[]{FINAL, OPEN, ABSTRACT, SEALED};
    }

    public static r30.a<f0> b() {
        return $ENTRIES;
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) $VALUES.clone();
    }

    public final z40.d c() {
        return this.flag;
    }
}
