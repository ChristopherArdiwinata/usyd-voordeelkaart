package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileOSA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinTypeEnum;", "", "<init>", "(Ljava/lang/String;I)V", Constants.NORMAL, "dry", "oily", "sensitive", "combination", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OSASkinTypeEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ OSASkinTypeEnum[] $VALUES;
    public static final OSASkinTypeEnum normal = new OSASkinTypeEnum(Constants.NORMAL, 0);
    public static final OSASkinTypeEnum dry = new OSASkinTypeEnum("dry", 1);
    public static final OSASkinTypeEnum oily = new OSASkinTypeEnum("oily", 2);
    public static final OSASkinTypeEnum sensitive = new OSASkinTypeEnum("sensitive", 3);
    public static final OSASkinTypeEnum combination = new OSASkinTypeEnum("combination", 4);

    private static final /* synthetic */ OSASkinTypeEnum[] $values() {
        return new OSASkinTypeEnum[]{normal, dry, oily, sensitive, combination};
    }

    static {
        OSASkinTypeEnum[] oSASkinTypeEnumArr$values = $values();
        $VALUES = oSASkinTypeEnumArr$values;
        $ENTRIES = b.a(oSASkinTypeEnumArr$values);
    }

    private OSASkinTypeEnum(String str, int i11) {
    }

    public static a<OSASkinTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static OSASkinTypeEnum valueOf(String str) {
        return (OSASkinTypeEnum) Enum.valueOf(OSASkinTypeEnum.class, str);
    }

    public static OSASkinTypeEnum[] values() {
        return (OSASkinTypeEnum[]) $VALUES.clone();
    }
}
