package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ll5/x;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2460x {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2460x[] $VALUES;
    public static final EnumC2460x Min = new EnumC2460x("Min", 0);
    public static final EnumC2460x Max = new EnumC2460x("Max", 1);

    static {
        EnumC2460x[] enumC2460xArrA = a();
        $VALUES = enumC2460xArrA;
        $ENTRIES = b.a(enumC2460xArrA);
    }

    private EnumC2460x(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2460x[] a() {
        return new EnumC2460x[]{Min, Max};
    }

    public static EnumC2460x valueOf(String str) {
        return (EnumC2460x) Enum.valueOf(EnumC2460x.class, str);
    }

    public static EnumC2460x[] values() {
        return (EnumC2460x[]) $VALUES.clone();
    }
}
