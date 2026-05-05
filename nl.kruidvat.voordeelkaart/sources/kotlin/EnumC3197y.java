package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tb0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartProductType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ltb0/y;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "LOYALTY", "MULTI_BUY", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3197y {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3197y[] $VALUES;
    public static final EnumC3197y NORMAL = new EnumC3197y("NORMAL", 0);
    public static final EnumC3197y LOYALTY = new EnumC3197y("LOYALTY", 1);
    public static final EnumC3197y MULTI_BUY = new EnumC3197y("MULTI_BUY", 2);

    static {
        EnumC3197y[] enumC3197yArrA = a();
        $VALUES = enumC3197yArrA;
        $ENTRIES = b.a(enumC3197yArrA);
    }

    private EnumC3197y(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3197y[] a() {
        return new EnumC3197y[]{NORMAL, LOYALTY, MULTI_BUY};
    }

    public static EnumC3197y valueOf(String str) {
        return (EnumC3197y) Enum.valueOf(EnumC3197y.class, str);
    }

    public static EnumC3197y[] values() {
        return (EnumC3197y[]) $VALUES.clone();
    }
}
