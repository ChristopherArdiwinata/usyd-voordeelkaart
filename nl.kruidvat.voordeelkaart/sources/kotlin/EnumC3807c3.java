package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z3.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lz3/c3;", "", "<init>", "(Ljava/lang/String;I)V", "Invalid", "Cancelled", "InitialPending", "RecomposePending", "Recomposing", "ApplyPending", "Applied", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3807c3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3807c3[] $VALUES;
    public static final EnumC3807c3 Invalid = new EnumC3807c3("Invalid", 0);
    public static final EnumC3807c3 Cancelled = new EnumC3807c3("Cancelled", 1);
    public static final EnumC3807c3 InitialPending = new EnumC3807c3("InitialPending", 2);
    public static final EnumC3807c3 RecomposePending = new EnumC3807c3("RecomposePending", 3);
    public static final EnumC3807c3 Recomposing = new EnumC3807c3("Recomposing", 4);
    public static final EnumC3807c3 ApplyPending = new EnumC3807c3("ApplyPending", 5);
    public static final EnumC3807c3 Applied = new EnumC3807c3("Applied", 6);

    static {
        EnumC3807c3[] enumC3807c3ArrA = a();
        $VALUES = enumC3807c3ArrA;
        $ENTRIES = b.a(enumC3807c3ArrA);
    }

    private EnumC3807c3(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3807c3[] a() {
        return new EnumC3807c3[]{Invalid, Cancelled, InitialPending, RecomposePending, Recomposing, ApplyPending, Applied};
    }

    public static EnumC3807c3 valueOf(String str) {
        return (EnumC3807c3) Enum.valueOf(EnumC3807c3.class, str);
    }

    public static EnumC3807c3[] values() {
        return (EnumC3807c3[]) $VALUES.clone();
    }
}
