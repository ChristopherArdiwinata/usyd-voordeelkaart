package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/ovolab/criteo/model/CriteoPlacementFormat;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "Companion", "a", "LEADERBOARD", "MEDIUM_RECTANGLE", "MOBILE_LEADERBOARD", "SPONSORED_PRODUCTS", "FLAGSHIP", "COMMERCE_DISPLAY_SPOTLIGHT", "COMMERCE_VIDEO_SPOTLIGHT", "DISLAY_PANEL", "BUTTERFLY", "CUSTOM_DISPLAY_PANEL", "UNKNOWN", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CriteoPlacementFormat {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CriteoPlacementFormat[] $VALUES;
    private final String rawValue;

    @SerializedName("iab_leaderboard")
    public static final CriteoPlacementFormat LEADERBOARD = new CriteoPlacementFormat("LEADERBOARD", 0, "iab_leaderboard");

    @SerializedName("iab_medium_rectangle")
    public static final CriteoPlacementFormat MEDIUM_RECTANGLE = new CriteoPlacementFormat("MEDIUM_RECTANGLE", 1, "iab_medium_rectangle");

    @SerializedName("iab_mobile_leaderboard")
    public static final CriteoPlacementFormat MOBILE_LEADERBOARD = new CriteoPlacementFormat("MOBILE_LEADERBOARD", 2, "custom_iab-mobile-leaderboard");

    @SerializedName("sponsored_products")
    public static final CriteoPlacementFormat SPONSORED_PRODUCTS = new CriteoPlacementFormat("SPONSORED_PRODUCTS", 3, "sponsored_products");

    @SerializedName("FS")
    public static final CriteoPlacementFormat FLAGSHIP = new CriteoPlacementFormat("FLAGSHIP", 4, "FS");

    @SerializedName("CDS")
    public static final CriteoPlacementFormat COMMERCE_DISPLAY_SPOTLIGHT = new CriteoPlacementFormat("COMMERCE_DISPLAY_SPOTLIGHT", 5, "CDS");

    @SerializedName("CVS")
    public static final CriteoPlacementFormat COMMERCE_VIDEO_SPOTLIGHT = new CriteoPlacementFormat("COMMERCE_VIDEO_SPOTLIGHT", 6, "CVS");

    @SerializedName(alternate = {"ST"}, value = "DP")
    public static final CriteoPlacementFormat DISLAY_PANEL = new CriteoPlacementFormat("DISLAY_PANEL", 7, "DP");

    @SerializedName("BF")
    public static final CriteoPlacementFormat BUTTERFLY = new CriteoPlacementFormat("BUTTERFLY", 8, "BF");

    @SerializedName("custom_displaypanel")
    public static final CriteoPlacementFormat CUSTOM_DISPLAY_PANEL = new CriteoPlacementFormat("CUSTOM_DISPLAY_PANEL", 9, "custom_displaypanel");
    public static final CriteoPlacementFormat UNKNOWN = new CriteoPlacementFormat("UNKNOWN", 10, "");

    private static final /* synthetic */ CriteoPlacementFormat[] $values() {
        return new CriteoPlacementFormat[]{LEADERBOARD, MEDIUM_RECTANGLE, MOBILE_LEADERBOARD, SPONSORED_PRODUCTS, FLAGSHIP, COMMERCE_DISPLAY_SPOTLIGHT, COMMERCE_VIDEO_SPOTLIGHT, DISLAY_PANEL, BUTTERFLY, CUSTOM_DISPLAY_PANEL, UNKNOWN};
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.ovolab.criteo.model.CriteoPlacementFormat$a] */
    static {
        CriteoPlacementFormat[] criteoPlacementFormatArr$values = $values();
        $VALUES = criteoPlacementFormatArr$values;
        $ENTRIES = b.a(criteoPlacementFormatArr$values);
        INSTANCE = new Object(null) { // from class: com.ovolab.criteo.model.CriteoPlacementFormat.a
        };
    }

    private CriteoPlacementFormat(String str, int i11, String str2) {
        this.rawValue = str2;
    }

    public static a<CriteoPlacementFormat> getEntries() {
        return $ENTRIES;
    }

    public static CriteoPlacementFormat valueOf(String str) {
        return (CriteoPlacementFormat) Enum.valueOf(CriteoPlacementFormat.class, str);
    }

    public static CriteoPlacementFormat[] values() {
        return (CriteoPlacementFormat[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
