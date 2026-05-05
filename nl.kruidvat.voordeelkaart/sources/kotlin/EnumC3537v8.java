package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lv3/v8;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3537v8 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3537v8[] $VALUES;
    public static final EnumC3537v8 Short = new EnumC3537v8("Short", 0);
    public static final EnumC3537v8 Long = new EnumC3537v8("Long", 1);
    public static final EnumC3537v8 Indefinite = new EnumC3537v8("Indefinite", 2);

    static {
        EnumC3537v8[] enumC3537v8ArrA = a();
        $VALUES = enumC3537v8ArrA;
        $ENTRIES = b.a(enumC3537v8ArrA);
    }

    private EnumC3537v8(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3537v8[] a() {
        return new EnumC3537v8[]{Short, Long, Indefinite};
    }

    public static EnumC3537v8 valueOf(String str) {
        return (EnumC3537v8) Enum.valueOf(EnumC3537v8.class, str);
    }

    public static EnumC3537v8[] values() {
        return (EnumC3537v8[]) $VALUES.clone();
    }
}
