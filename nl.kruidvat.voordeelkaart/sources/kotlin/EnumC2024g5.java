package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fb0.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lfb0/g5;", "", "<init>", "(Ljava/lang/String;I)V", "ONLINE", "OFFLINE", "OFFLINE_MIXED", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2024g5 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2024g5[] $VALUES;
    public static final EnumC2024g5 ONLINE = new EnumC2024g5("ONLINE", 0);
    public static final EnumC2024g5 OFFLINE = new EnumC2024g5("OFFLINE", 1);
    public static final EnumC2024g5 OFFLINE_MIXED = new EnumC2024g5("OFFLINE_MIXED", 2);

    static {
        EnumC2024g5[] enumC2024g5ArrA = a();
        $VALUES = enumC2024g5ArrA;
        $ENTRIES = b.a(enumC2024g5ArrA);
    }

    private EnumC2024g5(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2024g5[] a() {
        return new EnumC2024g5[]{ONLINE, OFFLINE, OFFLINE_MIXED};
    }

    public static a<EnumC2024g5> b() {
        return $ENTRIES;
    }

    public static EnumC2024g5 valueOf(String str) {
        return (EnumC2024g5) Enum.valueOf(EnumC2024g5.class, str);
    }

    public static EnumC2024g5[] values() {
        return (EnumC2024g5[]) $VALUES.clone();
    }
}
