package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileHC.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum;", "", "<init>", "(Ljava/lang/String;I)V", "black", "brunette", "light_brown", "natural_redhead", "blonde", "light_blonde", "platinum", "gray", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class HCCurrentColorEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ HCCurrentColorEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final HCCurrentColorEnum black = new HCCurrentColorEnum("black", 0);
    public static final HCCurrentColorEnum brunette = new HCCurrentColorEnum("brunette", 1);
    public static final HCCurrentColorEnum light_brown = new HCCurrentColorEnum("light_brown", 2);
    public static final HCCurrentColorEnum natural_redhead = new HCCurrentColorEnum("natural_redhead", 3);
    public static final HCCurrentColorEnum blonde = new HCCurrentColorEnum("blonde", 4);
    public static final HCCurrentColorEnum light_blonde = new HCCurrentColorEnum("light_blonde", 5);
    public static final HCCurrentColorEnum platinum = new HCCurrentColorEnum("platinum", 6);
    public static final HCCurrentColorEnum gray = new HCCurrentColorEnum("gray", 7);

    /* JADX INFO: compiled from: BeautyProfileHC.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum$Companion;", "", "<init>", "()V", "getHCCurrentColorFromValue", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/HCCurrentColorEnum;", "string", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final HCCurrentColorEnum getHCCurrentColorFromValue(String string) {
            if (string == null) {
                return null;
            }
            switch (string.hashCode()) {
                case -1386154518:
                    if (string.equals("blonde")) {
                        return HCCurrentColorEnum.blonde;
                    }
                    return null;
                case 3181155:
                    if (string.equals("gray")) {
                        return HCCurrentColorEnum.gray;
                    }
                    return null;
                case 9198555:
                    if (string.equals("natural_redhead")) {
                        return HCCurrentColorEnum.natural_redhead;
                    }
                    return null;
                case 93818879:
                    if (string.equals("black")) {
                        return HCCurrentColorEnum.black;
                    }
                    return null;
                case 547247561:
                    if (string.equals("brunette")) {
                        return HCCurrentColorEnum.brunette;
                    }
                    return null;
                case 921827635:
                    if (string.equals("light_blonde")) {
                        return HCCurrentColorEnum.light_blonde;
                    }
                    return null;
                case 1874772524:
                    if (string.equals("platinum")) {
                        return HCCurrentColorEnum.platinum;
                    }
                    return null;
                case 2108125389:
                    if (string.equals("light_brown")) {
                        return HCCurrentColorEnum.light_brown;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HCCurrentColorEnum[] $values() {
        return new HCCurrentColorEnum[]{black, brunette, light_brown, natural_redhead, blonde, light_blonde, platinum, gray};
    }

    static {
        HCCurrentColorEnum[] hCCurrentColorEnumArr$values = $values();
        $VALUES = hCCurrentColorEnumArr$values;
        $ENTRIES = b.a(hCCurrentColorEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private HCCurrentColorEnum(String str, int i11) {
    }

    public static a<HCCurrentColorEnum> getEntries() {
        return $ENTRIES;
    }

    public static HCCurrentColorEnum valueOf(String str) {
        return (HCCurrentColorEnum) Enum.valueOf(HCCurrentColorEnum.class, str);
    }

    public static HCCurrentColorEnum[] values() {
        return (HCCurrentColorEnum[]) $VALUES.clone();
    }
}
