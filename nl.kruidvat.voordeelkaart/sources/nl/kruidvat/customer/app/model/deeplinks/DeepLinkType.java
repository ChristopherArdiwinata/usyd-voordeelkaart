package nl.kruidvat.customer.app.model.deeplinks;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeepLinkType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnl/kruidvat/customer/app/model/deeplinks/DeepLinkType;", "", "<init>", "(Ljava/lang/String;I)V", "appScreen", "appTab", "gandalfScreen", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DeepLinkType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ DeepLinkType[] $VALUES;
    public static final DeepLinkType appScreen = new DeepLinkType("appScreen", 0);
    public static final DeepLinkType appTab = new DeepLinkType("appTab", 1);
    public static final DeepLinkType gandalfScreen = new DeepLinkType("gandalfScreen", 2);

    private static final /* synthetic */ DeepLinkType[] $values() {
        return new DeepLinkType[]{appScreen, appTab, gandalfScreen};
    }

    static {
        DeepLinkType[] deepLinkTypeArr$values = $values();
        $VALUES = deepLinkTypeArr$values;
        $ENTRIES = b.a(deepLinkTypeArr$values);
    }

    private DeepLinkType(String str, int i11) {
    }

    public static a<DeepLinkType> getEntries() {
        return $ENTRIES;
    }

    public static DeepLinkType valueOf(String str) {
        return (DeepLinkType) Enum.valueOf(DeepLinkType.class, str);
    }

    public static DeepLinkType[] values() {
        return (DeepLinkType[]) $VALUES.clone();
    }
}
