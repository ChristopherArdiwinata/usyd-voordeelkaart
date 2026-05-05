package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p2.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Orientation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lp2/y1;", "", "<init>", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2622y1 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2622y1[] $VALUES;
    public static final EnumC2622y1 Vertical = new EnumC2622y1("Vertical", 0);
    public static final EnumC2622y1 Horizontal = new EnumC2622y1("Horizontal", 1);

    static {
        EnumC2622y1[] enumC2622y1ArrA = a();
        $VALUES = enumC2622y1ArrA;
        $ENTRIES = b.a(enumC2622y1ArrA);
    }

    private EnumC2622y1(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2622y1[] a() {
        return new EnumC2622y1[]{Vertical, Horizontal};
    }

    public static EnumC2622y1 valueOf(String str) {
        return (EnumC2622y1) Enum.valueOf(EnumC2622y1.class, str);
    }

    public static EnumC2622y1[] values() {
        return (EnumC2622y1[]) $VALUES.clone();
    }
}
