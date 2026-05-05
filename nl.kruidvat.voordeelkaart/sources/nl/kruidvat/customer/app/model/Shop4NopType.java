package nl.kruidvat.customer.app.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Shop4NopType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnl/kruidvat/customer/app/model/Shop4NopType;", "", "<init>", "(Ljava/lang/String;I)V", "ONLINE_FREE_PRODUCTS", "IN_STORE_FREE_PRODUCTS", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Shop4NopType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Shop4NopType[] $VALUES;
    public static final Shop4NopType ONLINE_FREE_PRODUCTS = new Shop4NopType("ONLINE_FREE_PRODUCTS", 0);
    public static final Shop4NopType IN_STORE_FREE_PRODUCTS = new Shop4NopType("IN_STORE_FREE_PRODUCTS", 1);

    private static final /* synthetic */ Shop4NopType[] $values() {
        return new Shop4NopType[]{ONLINE_FREE_PRODUCTS, IN_STORE_FREE_PRODUCTS};
    }

    static {
        Shop4NopType[] shop4NopTypeArr$values = $values();
        $VALUES = shop4NopTypeArr$values;
        $ENTRIES = b.a(shop4NopTypeArr$values);
    }

    private Shop4NopType(String str, int i11) {
    }

    public static a<Shop4NopType> getEntries() {
        return $ENTRIES;
    }

    public static Shop4NopType valueOf(String str) {
        return (Shop4NopType) Enum.valueOf(Shop4NopType.class, str);
    }

    public static Shop4NopType[] values() {
        return (Shop4NopType[]) $VALUES.clone();
    }
}
