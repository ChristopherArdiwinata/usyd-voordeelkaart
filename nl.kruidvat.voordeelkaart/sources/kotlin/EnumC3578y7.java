package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lv3/y7;", "", "<init>", "(Ljava/lang/String;I)V", "THUMB", "TRACK", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class EnumC3578y7 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3578y7[] $VALUES;
    public static final EnumC3578y7 THUMB = new EnumC3578y7("THUMB", 0);
    public static final EnumC3578y7 TRACK = new EnumC3578y7("TRACK", 1);

    static {
        EnumC3578y7[] enumC3578y7ArrA = a();
        $VALUES = enumC3578y7ArrA;
        $ENTRIES = b.a(enumC3578y7ArrA);
    }

    private EnumC3578y7(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3578y7[] a() {
        return new EnumC3578y7[]{THUMB, TRACK};
    }

    public static EnumC3578y7 valueOf(String str) {
        return (EnumC3578y7) Enum.valueOf(EnumC3578y7.class, str);
    }

    public static EnumC3578y7[] values() {
        return (EnumC3578y7[]) $VALUES.clone();
    }
}
