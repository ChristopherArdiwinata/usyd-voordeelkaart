package com.ovolab.asw.consumer2.network.model.store;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StoreStock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreType;", "", "<init>", "(Ljava/lang/String;I)V", "TpsStore", "OtherStore", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class StoreType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StoreType[] $VALUES;

    @SerializedName("STORE")
    public static final StoreType TpsStore = new StoreType("TpsStore", 0);

    @SerializedName("WITHIN_ANOTHER_STORE")
    public static final StoreType OtherStore = new StoreType("OtherStore", 1);

    private static final /* synthetic */ StoreType[] $values() {
        return new StoreType[]{TpsStore, OtherStore};
    }

    static {
        StoreType[] storeTypeArr$values = $values();
        $VALUES = storeTypeArr$values;
        $ENTRIES = b.a(storeTypeArr$values);
    }

    private StoreType(String str, int i11) {
    }

    public static a<StoreType> getEntries() {
        return $ENTRIES;
    }

    public static StoreType valueOf(String str) {
        return (StoreType) Enum.valueOf(StoreType.class, str);
    }

    public static StoreType[] values() {
        return (StoreType[]) $VALUES.clone();
    }
}
