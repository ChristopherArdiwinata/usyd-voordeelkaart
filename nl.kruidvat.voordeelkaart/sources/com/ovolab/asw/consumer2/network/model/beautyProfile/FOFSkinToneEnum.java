package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileFOF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinToneEnum;", "", "<init>", "(Ljava/lang/String;I)V", "deep", "fair", "light", Constants.MEDIUM, "tan", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FOFSkinToneEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FOFSkinToneEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerializedName("5")
    public static final FOFSkinToneEnum deep = new FOFSkinToneEnum("deep", 0);

    @SerializedName("1")
    public static final FOFSkinToneEnum fair = new FOFSkinToneEnum("fair", 1);

    @SerializedName("2")
    public static final FOFSkinToneEnum light = new FOFSkinToneEnum("light", 2);

    @SerializedName("3")
    public static final FOFSkinToneEnum medium = new FOFSkinToneEnum(Constants.MEDIUM, 3);

    @SerializedName("4")
    public static final FOFSkinToneEnum tan = new FOFSkinToneEnum("tan", 4);

    /* JADX INFO: compiled from: BeautyProfileFOF.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinToneEnum$Companion;", "", "<init>", "()V", "getFOFSkinToneFromValue", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinToneEnum;", "string", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final FOFSkinToneEnum getFOFSkinToneFromValue(String string) {
            if (string == null) {
                return null;
            }
            switch (string.hashCode()) {
                case 49:
                    if (string.equals("1")) {
                        return FOFSkinToneEnum.fair;
                    }
                    return null;
                case 50:
                    if (string.equals("2")) {
                        return FOFSkinToneEnum.light;
                    }
                    return null;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    if (string.equals("3")) {
                        return FOFSkinToneEnum.medium;
                    }
                    return null;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    if (string.equals("4")) {
                        return FOFSkinToneEnum.tan;
                    }
                    return null;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    if (string.equals("5")) {
                        return FOFSkinToneEnum.deep;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ FOFSkinToneEnum[] $values() {
        return new FOFSkinToneEnum[]{deep, fair, light, medium, tan};
    }

    static {
        FOFSkinToneEnum[] fOFSkinToneEnumArr$values = $values();
        $VALUES = fOFSkinToneEnumArr$values;
        $ENTRIES = b.a(fOFSkinToneEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private FOFSkinToneEnum(String str, int i11) {
    }

    public static a<FOFSkinToneEnum> getEntries() {
        return $ENTRIES;
    }

    public static FOFSkinToneEnum valueOf(String str) {
        return (FOFSkinToneEnum) Enum.valueOf(FOFSkinToneEnum.class, str);
    }

    public static FOFSkinToneEnum[] values() {
        return (FOFSkinToneEnum[]) $VALUES.clone();
    }
}
