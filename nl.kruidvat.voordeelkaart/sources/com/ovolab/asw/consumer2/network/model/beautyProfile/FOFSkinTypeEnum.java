package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileFOF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinTypeEnum;", "", "<init>", "(Ljava/lang/String;I)V", "oily", "combination", "dry", "sensitive", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FOFSkinTypeEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FOFSkinTypeEnum[] $VALUES;
    public static final FOFSkinTypeEnum oily = new FOFSkinTypeEnum("oily", 0);
    public static final FOFSkinTypeEnum combination = new FOFSkinTypeEnum("combination", 1);
    public static final FOFSkinTypeEnum dry = new FOFSkinTypeEnum("dry", 2);
    public static final FOFSkinTypeEnum sensitive = new FOFSkinTypeEnum("sensitive", 3);

    private static final /* synthetic */ FOFSkinTypeEnum[] $values() {
        return new FOFSkinTypeEnum[]{oily, combination, dry, sensitive};
    }

    static {
        FOFSkinTypeEnum[] fOFSkinTypeEnumArr$values = $values();
        $VALUES = fOFSkinTypeEnumArr$values;
        $ENTRIES = b.a(fOFSkinTypeEnumArr$values);
    }

    private FOFSkinTypeEnum(String str, int i11) {
    }

    public static a<FOFSkinTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static FOFSkinTypeEnum valueOf(String str) {
        return (FOFSkinTypeEnum) Enum.valueOf(FOFSkinTypeEnum.class, str);
    }

    public static FOFSkinTypeEnum[] values() {
        return (FOFSkinTypeEnum[]) $VALUES.clone();
    }
}
