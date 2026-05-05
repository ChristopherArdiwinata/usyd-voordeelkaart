package nl.kruidvat.customer.app.model.deeplinks;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeepLinkScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkTab;", "", "<init>", "(Ljava/lang/String;I)V", "kvclub", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DeepLinkTab {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ DeepLinkTab[] $VALUES;
    public static final DeepLinkTab kvclub = new DeepLinkTab("kvclub", 0);

    private static final /* synthetic */ DeepLinkTab[] $values() {
        return new DeepLinkTab[]{kvclub};
    }

    static {
        DeepLinkTab[] deepLinkTabArr$values = $values();
        $VALUES = deepLinkTabArr$values;
        $ENTRIES = b.a(deepLinkTabArr$values);
    }

    private DeepLinkTab(String str, int i11) {
    }

    public static a<DeepLinkTab> getEntries() {
        return $ENTRIES;
    }

    public static DeepLinkTab valueOf(String str) {
        return (DeepLinkTab) Enum.valueOf(DeepLinkTab.class, str);
    }

    public static DeepLinkTab[] values() {
        return (DeepLinkTab[]) $VALUES.clone();
    }
}
