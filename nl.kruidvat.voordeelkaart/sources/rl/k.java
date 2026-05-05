package rl;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PermissionHandlerExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lrl/k;", "", "<init>", "(Ljava/lang/String;I)V", "PERMISSION_GRANTED", "PERMISSION_DENIED", "PERMISSION_REQUEST_NOT_HANDLED", "WRONG_PERMISSION", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    public static final k PERMISSION_GRANTED = new k("PERMISSION_GRANTED", 0);
    public static final k PERMISSION_DENIED = new k("PERMISSION_DENIED", 1);
    public static final k PERMISSION_REQUEST_NOT_HANDLED = new k("PERMISSION_REQUEST_NOT_HANDLED", 2);
    public static final k WRONG_PERMISSION = new k("WRONG_PERMISSION", 3);

    static {
        k[] kVarArrA = a();
        $VALUES = kVarArrA;
        $ENTRIES = r30.b.a(kVarArrA);
    }

    private k(String str, int i11) {
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{PERMISSION_GRANTED, PERMISSION_DENIED, PERMISSION_REQUEST_NOT_HANDLED, WRONG_PERMISSION};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
