package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileOSA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutineEnum;", "", "<init>", "(Ljava/lang/String;I)V", "_basic", "_advanced", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OSASkinRoutineEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ OSASkinRoutineEnum[] $VALUES;
    public static final OSASkinRoutineEnum _basic = new OSASkinRoutineEnum("_basic", 0);
    public static final OSASkinRoutineEnum _advanced = new OSASkinRoutineEnum("_advanced", 1);

    private static final /* synthetic */ OSASkinRoutineEnum[] $values() {
        return new OSASkinRoutineEnum[]{_basic, _advanced};
    }

    static {
        OSASkinRoutineEnum[] oSASkinRoutineEnumArr$values = $values();
        $VALUES = oSASkinRoutineEnumArr$values;
        $ENTRIES = b.a(oSASkinRoutineEnumArr$values);
    }

    private OSASkinRoutineEnum(String str, int i11) {
    }

    public static a<OSASkinRoutineEnum> getEntries() {
        return $ENTRIES;
    }

    public static OSASkinRoutineEnum valueOf(String str) {
        return (OSASkinRoutineEnum) Enum.valueOf(OSASkinRoutineEnum.class, str);
    }

    public static OSASkinRoutineEnum[] values() {
        return (OSASkinRoutineEnum[]) $VALUES.clone();
    }
}
