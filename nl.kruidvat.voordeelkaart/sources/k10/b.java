package k10;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CheckQueueData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lk10/b;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "ACTIVE", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @SerializedName("waiting")
    public static final b WAITING = new b("WAITING", 0);

    @SerializedName("active")
    public static final b ACTIVE = new b("ACTIVE", 1);

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = r30.b.a(bVarArrA);
    }

    private b(String str, int i11) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{WAITING, ACTIVE};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
