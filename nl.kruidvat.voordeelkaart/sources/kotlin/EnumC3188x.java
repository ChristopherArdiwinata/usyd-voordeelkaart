package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: tb0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVCartButtons.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ltb0/x;", "", "<init>", "(Ljava/lang/String;I)V", "COMPACT", "FULL", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class EnumC3188x {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3188x[] $VALUES;
    public static final EnumC3188x COMPACT = new EnumC3188x("COMPACT", 0);
    public static final EnumC3188x FULL = new EnumC3188x("FULL", 1);

    static {
        EnumC3188x[] enumC3188xArrA = a();
        $VALUES = enumC3188xArrA;
        $ENTRIES = b.a(enumC3188xArrA);
    }

    private EnumC3188x(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3188x[] a() {
        return new EnumC3188x[]{COMPACT, FULL};
    }

    public static EnumC3188x valueOf(String str) {
        return (EnumC3188x) Enum.valueOf(EnumC3188x.class, str);
    }

    public static EnumC3188x[] values() {
        return (EnumC3188x[]) $VALUES.clone();
    }
}
