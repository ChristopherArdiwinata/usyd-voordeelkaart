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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;", "", "<init>", "(Ljava/lang/String;I)V", "RM_POL", "RM_CSP", "RM_PSH", "RM_LOCKERS", "INPOST_POINT", "INPOST_LOCKER", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BusinessType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ BusinessType[] $VALUES;

    @SerializedName("POL")
    public static final BusinessType RM_POL = new BusinessType("RM_POL", 0);

    @SerializedName("CSP")
    public static final BusinessType RM_CSP = new BusinessType("RM_CSP", 1);

    @SerializedName("PSH")
    public static final BusinessType RM_PSH = new BusinessType("RM_PSH", 2);

    @SerializedName("LOK")
    public static final BusinessType RM_LOCKERS = new BusinessType("RM_LOCKERS", 3);

    @SerializedName("pok; pop")
    public static final BusinessType INPOST_POINT = new BusinessType("INPOST_POINT", 4);

    @SerializedName("parcel_locker")
    public static final BusinessType INPOST_LOCKER = new BusinessType("INPOST_LOCKER", 5);

    private static final /* synthetic */ BusinessType[] $values() {
        return new BusinessType[]{RM_POL, RM_CSP, RM_PSH, RM_LOCKERS, INPOST_POINT, INPOST_LOCKER};
    }

    static {
        BusinessType[] businessTypeArr$values = $values();
        $VALUES = businessTypeArr$values;
        $ENTRIES = b.a(businessTypeArr$values);
    }

    private BusinessType(String str, int i11) {
    }

    public static a<BusinessType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessType valueOf(String str) {
        return (BusinessType) Enum.valueOf(BusinessType.class, str);
    }

    public static BusinessType[] values() {
        return (BusinessType[]) $VALUES.clone();
    }
}
