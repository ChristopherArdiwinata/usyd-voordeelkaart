package p40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Modality.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    public static final a Companion;
    public static final e0 FINAL = new e0("FINAL", 0);
    public static final e0 SEALED = new e0("SEALED", 1);
    public static final e0 OPEN = new e0("OPEN", 2);
    public static final e0 ABSTRACT = new e0("ABSTRACT", 3);

    /* JADX INFO: compiled from: Modality.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e0 a(boolean z11, boolean z12, boolean z13) {
            return z11 ? e0.SEALED : z12 ? e0.ABSTRACT : z13 ? e0.OPEN : e0.FINAL;
        }

        private a() {
        }
    }

    static {
        e0[] e0VarArrA = a();
        $VALUES = e0VarArrA;
        $ENTRIES = r30.b.a(e0VarArrA);
        Companion = new a(null);
    }

    private e0(String str, int i11) {
    }

    private static final /* synthetic */ e0[] a() {
        return new e0[]{FINAL, SEALED, OPEN, ABSTRACT};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }
}
