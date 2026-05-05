package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinConcernEnum;", "", "<init>", "(Ljava/lang/String;I)V", "pores", "acne", "wrinkles", "redness", "darkcircles", "spots", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FOFSkinConcernEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FOFSkinConcernEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final FOFSkinConcernEnum pores = new FOFSkinConcernEnum("pores", 0);
    public static final FOFSkinConcernEnum acne = new FOFSkinConcernEnum("acne", 1);
    public static final FOFSkinConcernEnum wrinkles = new FOFSkinConcernEnum("wrinkles", 2);
    public static final FOFSkinConcernEnum redness = new FOFSkinConcernEnum("redness", 3);

    @SerializedName("dark circles")
    public static final FOFSkinConcernEnum darkcircles = new FOFSkinConcernEnum("darkcircles", 4);
    public static final FOFSkinConcernEnum spots = new FOFSkinConcernEnum("spots", 5);

    /* JADX INFO: compiled from: BeautyProfileFOF.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinConcernEnum$Companion;", "", "<init>", "()V", "getFOFSkinConcernFromValue", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FOFSkinConcernEnum;", "string", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final FOFSkinConcernEnum getFOFSkinConcernFromValue(String string) {
            if (string == null) {
                return null;
            }
            switch (string.hashCode()) {
                case -1851820273:
                    if (string.equals("wrinkles")) {
                        return FOFSkinConcernEnum.wrinkles;
                    }
                    return null;
                case 2988377:
                    if (string.equals("acne")) {
                        return FOFSkinConcernEnum.acne;
                    }
                    return null;
                case 106853953:
                    if (string.equals("pores")) {
                        return FOFSkinConcernEnum.pores;
                    }
                    return null;
                case 109651889:
                    if (string.equals("spots")) {
                        return FOFSkinConcernEnum.spots;
                    }
                    return null;
                case 1083478632:
                    if (string.equals("redness")) {
                        return FOFSkinConcernEnum.redness;
                    }
                    return null;
                case 1479250681:
                    if (string.equals("dark circles")) {
                        return FOFSkinConcernEnum.darkcircles;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ FOFSkinConcernEnum[] $values() {
        return new FOFSkinConcernEnum[]{pores, acne, wrinkles, redness, darkcircles, spots};
    }

    static {
        FOFSkinConcernEnum[] fOFSkinConcernEnumArr$values = $values();
        $VALUES = fOFSkinConcernEnumArr$values;
        $ENTRIES = b.a(fOFSkinConcernEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private FOFSkinConcernEnum(String str, int i11) {
    }

    public static a<FOFSkinConcernEnum> getEntries() {
        return $ENTRIES;
    }

    public static FOFSkinConcernEnum valueOf(String str) {
        return (FOFSkinConcernEnum) Enum.valueOf(FOFSkinConcernEnum.class, str);
    }

    public static FOFSkinConcernEnum[] values() {
        return (FOFSkinConcernEnum[]) $VALUES.clone();
    }
}
