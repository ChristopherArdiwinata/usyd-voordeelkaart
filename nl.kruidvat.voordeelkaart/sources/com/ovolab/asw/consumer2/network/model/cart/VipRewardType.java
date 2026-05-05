package com.ovolab.asw.consumer2.network.model.cart;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Cart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;", "", "<init>", "(Ljava/lang/String;I)V", "PRODUCT", "VOUCHER", "UNKNOWN", "PROMOTION", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class VipRewardType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ VipRewardType[] $VALUES;
    public static final VipRewardType PRODUCT = new VipRewardType("PRODUCT", 0);
    public static final VipRewardType VOUCHER = new VipRewardType("VOUCHER", 1);
    public static final VipRewardType UNKNOWN = new VipRewardType("UNKNOWN", 2);
    public static final VipRewardType PROMOTION = new VipRewardType("PROMOTION", 3);

    private static final /* synthetic */ VipRewardType[] $values() {
        return new VipRewardType[]{PRODUCT, VOUCHER, UNKNOWN, PROMOTION};
    }

    static {
        VipRewardType[] vipRewardTypeArr$values = $values();
        $VALUES = vipRewardTypeArr$values;
        $ENTRIES = b.a(vipRewardTypeArr$values);
    }

    private VipRewardType(String str, int i11) {
    }

    public static a<VipRewardType> getEntries() {
        return $ENTRIES;
    }

    public static VipRewardType valueOf(String str) {
        return (VipRewardType) Enum.valueOf(VipRewardType.class, str);
    }

    public static VipRewardType[] values() {
        return (VipRewardType[]) $VALUES.clone();
    }
}
