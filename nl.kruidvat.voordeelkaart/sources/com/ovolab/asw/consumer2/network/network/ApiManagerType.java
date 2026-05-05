package com.ovolab.asw.consumer2.network.network;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ApiManagerType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/ApiManagerType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "GUEST", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiManagerType {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ ApiManagerType[] $VALUES;
    public static final ApiManagerType DEFAULT = new ApiManagerType("DEFAULT", 0);
    public static final ApiManagerType GUEST = new ApiManagerType("GUEST", 1);

    private static final /* synthetic */ ApiManagerType[] $values() {
        return new ApiManagerType[]{DEFAULT, GUEST};
    }

    static {
        ApiManagerType[] apiManagerTypeArr$values = $values();
        $VALUES = apiManagerTypeArr$values;
        $ENTRIES = r30.b.a(apiManagerTypeArr$values);
    }

    private ApiManagerType(String str, int i11) {
    }

    public static r30.a<ApiManagerType> getEntries() {
        return $ENTRIES;
    }

    public static ApiManagerType valueOf(String str) {
        return (ApiManagerType) Enum.valueOf(ApiManagerType.class, str);
    }

    public static ApiManagerType[] values() {
        return (ApiManagerType[]) $VALUES.clone();
    }
}
