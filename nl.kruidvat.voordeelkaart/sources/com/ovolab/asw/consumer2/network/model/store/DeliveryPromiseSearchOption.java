package com.ovolab.asw.consumer2.network.model.store;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeliveryPromiseSearchOption.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromiseSearchOption;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SEARCH", "CLOSEST_STORES", DeliveryModeDataForLocationType.STANDARD, "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DeliveryPromiseSearchOption {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ DeliveryPromiseSearchOption[] $VALUES;
    private final String value;
    public static final DeliveryPromiseSearchOption SEARCH = new DeliveryPromiseSearchOption("SEARCH", 0, "search");
    public static final DeliveryPromiseSearchOption CLOSEST_STORES = new DeliveryPromiseSearchOption("CLOSEST_STORES", 1, "closest");
    public static final DeliveryPromiseSearchOption STANDARD = new DeliveryPromiseSearchOption(DeliveryModeDataForLocationType.STANDARD, 2, "standard");

    private static final /* synthetic */ DeliveryPromiseSearchOption[] $values() {
        return new DeliveryPromiseSearchOption[]{SEARCH, CLOSEST_STORES, STANDARD};
    }

    static {
        DeliveryPromiseSearchOption[] deliveryPromiseSearchOptionArr$values = $values();
        $VALUES = deliveryPromiseSearchOptionArr$values;
        $ENTRIES = b.a(deliveryPromiseSearchOptionArr$values);
    }

    private DeliveryPromiseSearchOption(String str, int i11, String str2) {
        this.value = str2;
    }

    public static a<DeliveryPromiseSearchOption> getEntries() {
        return $ENTRIES;
    }

    public static DeliveryPromiseSearchOption valueOf(String str) {
        return (DeliveryPromiseSearchOption) Enum.valueOf(DeliveryPromiseSearchOption.class, str);
    }

    public static DeliveryPromiseSearchOption[] values() {
        return (DeliveryPromiseSearchOption[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
