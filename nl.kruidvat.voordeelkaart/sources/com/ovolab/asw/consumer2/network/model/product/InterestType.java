package com.ovolab.asw.consumer2.network.model.product;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ProductInterestEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "", "<init>", "(Ljava/lang/String;I)V", "BACK_IN_STOCK", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class InterestType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InterestType[] $VALUES;
    public static final InterestType BACK_IN_STOCK = new InterestType("BACK_IN_STOCK", 0);

    private static final /* synthetic */ InterestType[] $values() {
        return new InterestType[]{BACK_IN_STOCK};
    }

    static {
        InterestType[] interestTypeArr$values = $values();
        $VALUES = interestTypeArr$values;
        $ENTRIES = b.a(interestTypeArr$values);
    }

    private InterestType(String str, int i11) {
    }

    public static a<InterestType> getEntries() {
        return $ENTRIES;
    }

    public static InterestType valueOf(String str) {
        return (InterestType) Enum.valueOf(InterestType.class, str);
    }

    public static InterestType[] values() {
        return (InterestType[]) $VALUES.clone();
    }
}
