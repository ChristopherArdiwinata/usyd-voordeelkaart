package ed0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OrderHistoryTab.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Led0/a4;", "", "", OTUXParamsKeys.OT_UX_TITLE, "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "ONLINE", "OFFLINE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a4 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a4[] $VALUES;
    private final int title;
    public static final a4 ONLINE = new a4("ONLINE", 0, nl.kruidvat.voordeelkaart.R.string.online_orders_tab);
    public static final a4 OFFLINE = new a4("OFFLINE", 1, nl.kruidvat.voordeelkaart.R.string.offline_orders_tab);

    static {
        a4[] a4VarArrA = a();
        $VALUES = a4VarArrA;
        $ENTRIES = r30.b.a(a4VarArrA);
    }

    private a4(String str, int i11, int i12) {
        this.title = i12;
    }

    private static final /* synthetic */ a4[] a() {
        return new a4[]{ONLINE, OFFLINE};
    }

    public static r30.a<a4> b() {
        return $ENTRIES;
    }

    public static a4 valueOf(String str) {
        return (a4) Enum.valueOf(a4.class, str);
    }

    public static a4[] values() {
        return (a4[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTitle() {
        return this.title;
    }
}
