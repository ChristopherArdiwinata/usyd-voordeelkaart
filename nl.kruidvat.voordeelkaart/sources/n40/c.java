package n40;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import n40.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FunctionClassKind.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final a Companion;
    public static final c Function = new c("Function", 0);
    public static final c SuspendFunction = new c("SuspendFunction", 1);
    public static final c KFunction = new c("KFunction", 2);
    public static final c KSuspendFunction = new c("KSuspendFunction", 3);
    public static final c UNKNOWN = new c("UNKNOWN", 4);

    /* JADX INFO: compiled from: FunctionClassKind.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(f functionTypeKind) {
            s.i(functionTypeKind, "functionTypeKind");
            return s.e(functionTypeKind, f.a.f51085f) ? c.Function : s.e(functionTypeKind, f.d.f51088f) ? c.SuspendFunction : s.e(functionTypeKind, f.b.f51086f) ? c.KFunction : s.e(functionTypeKind, f.c.f51087f) ? c.KSuspendFunction : c.UNKNOWN;
        }

        private a() {
        }
    }

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
        Companion = new a(null);
    }

    private c(String str, int i11) {
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{Function, SuspendFunction, KFunction, KSuspendFunction, UNKNOWN};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
