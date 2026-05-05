package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p3.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lp3/z3;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2799z3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2799z3[] $VALUES;
    public static final EnumC2799z3 Short = new EnumC2799z3("Short", 0);
    public static final EnumC2799z3 Long = new EnumC2799z3("Long", 1);
    public static final EnumC2799z3 Indefinite = new EnumC2799z3("Indefinite", 2);

    static {
        EnumC2799z3[] enumC2799z3ArrA = a();
        $VALUES = enumC2799z3ArrA;
        $ENTRIES = b.a(enumC2799z3ArrA);
    }

    private EnumC2799z3(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2799z3[] a() {
        return new EnumC2799z3[]{Short, Long, Indefinite};
    }

    public static EnumC2799z3 valueOf(String str) {
        return (EnumC2799z3) Enum.valueOf(EnumC2799z3.class, str);
    }

    public static EnumC2799z3[] values() {
        return (EnumC2799z3[]) $VALUES.clone();
    }
}
