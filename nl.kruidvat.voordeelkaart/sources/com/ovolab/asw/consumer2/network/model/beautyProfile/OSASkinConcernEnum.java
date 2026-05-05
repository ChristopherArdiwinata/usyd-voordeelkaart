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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinConcernEnum;", "", "<init>", "(Ljava/lang/String;I)V", "crows_feet", "dull_tired", "redness", "visible_pores", "puffy_eyes", "dark_circles", "eyebags", "wrinkles", "sagging_skin", "acne", "eczema", "rocasea", "cuperose", "hyperpigmentation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OSASkinConcernEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ OSASkinConcernEnum[] $VALUES;
    public static final OSASkinConcernEnum crows_feet = new OSASkinConcernEnum("crows_feet", 0);
    public static final OSASkinConcernEnum dull_tired = new OSASkinConcernEnum("dull_tired", 1);
    public static final OSASkinConcernEnum redness = new OSASkinConcernEnum("redness", 2);
    public static final OSASkinConcernEnum visible_pores = new OSASkinConcernEnum("visible_pores", 3);
    public static final OSASkinConcernEnum puffy_eyes = new OSASkinConcernEnum("puffy_eyes", 4);
    public static final OSASkinConcernEnum dark_circles = new OSASkinConcernEnum("dark_circles", 5);
    public static final OSASkinConcernEnum eyebags = new OSASkinConcernEnum("eyebags", 6);
    public static final OSASkinConcernEnum wrinkles = new OSASkinConcernEnum("wrinkles", 7);
    public static final OSASkinConcernEnum sagging_skin = new OSASkinConcernEnum("sagging_skin", 8);
    public static final OSASkinConcernEnum acne = new OSASkinConcernEnum("acne", 9);
    public static final OSASkinConcernEnum eczema = new OSASkinConcernEnum("eczema", 10);
    public static final OSASkinConcernEnum rocasea = new OSASkinConcernEnum("rocasea", 11);
    public static final OSASkinConcernEnum cuperose = new OSASkinConcernEnum("cuperose", 12);
    public static final OSASkinConcernEnum hyperpigmentation = new OSASkinConcernEnum("hyperpigmentation", 13);

    private static final /* synthetic */ OSASkinConcernEnum[] $values() {
        return new OSASkinConcernEnum[]{crows_feet, dull_tired, redness, visible_pores, puffy_eyes, dark_circles, eyebags, wrinkles, sagging_skin, acne, eczema, rocasea, cuperose, hyperpigmentation};
    }

    static {
        OSASkinConcernEnum[] oSASkinConcernEnumArr$values = $values();
        $VALUES = oSASkinConcernEnumArr$values;
        $ENTRIES = b.a(oSASkinConcernEnumArr$values);
    }

    private OSASkinConcernEnum(String str, int i11) {
    }

    public static a<OSASkinConcernEnum> getEntries() {
        return $ENTRIES;
    }

    public static OSASkinConcernEnum valueOf(String str) {
        return (OSASkinConcernEnum) Enum.valueOf(OSASkinConcernEnum.class, str);
    }

    public static OSASkinConcernEnum[] values() {
        return (OSASkinConcernEnum[]) $VALUES.clone();
    }
}
