package sb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckoutType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lsb0/h5;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "PICKUP", "DELIVERY", "NONE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h5 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ h5[] $VALUES;
    private final String code;
    public static final h5 PICKUP = new h5("PICKUP", 0, "PICKUP_IN_STORE");
    public static final h5 DELIVERY = new h5("DELIVERY", 1, "HOME");
    public static final h5 NONE = new h5("NONE", 2, "");

    static {
        h5[] h5VarArrA = a();
        $VALUES = h5VarArrA;
        $ENTRIES = r30.b.a(h5VarArrA);
    }

    private h5(String str, int i11, String str2) {
        this.code = str2;
    }

    private static final /* synthetic */ h5[] a() {
        return new h5[]{PICKUP, DELIVERY, NONE};
    }

    public static r30.a<h5> c() {
        return $ENTRIES;
    }

    public static h5 valueOf(String str) {
        return (h5) Enum.valueOf(h5.class, str);
    }

    public static h5[] values() {
        return (h5[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCode() {
        return this.code;
    }
}
