package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfLayout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfLayout;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BOXED", "DEFAULT", "STACKED", "MINI_TILE", "HORIZONTAL", "BOUTIQUE", "BOUTIQUE_PRODUCT", "DIGITAL_SAVINGS_OVERVIEW_ACTIVE", "DIGITAL_SAVINGS_OVERVIEW_HYBRID", "DIGITAL_SAVINGS_OVERVIEW_INACTIVE", "CLUB_OFFERS", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfLayout {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ GandalfLayout[] $VALUES;
    private final String value;
    public static final GandalfLayout BOXED = new GandalfLayout("BOXED", 0, "boxed");
    public static final GandalfLayout DEFAULT = new GandalfLayout("DEFAULT", 1, "default");
    public static final GandalfLayout STACKED = new GandalfLayout("STACKED", 2, "stacked");
    public static final GandalfLayout MINI_TILE = new GandalfLayout("MINI_TILE", 3, "mini_tile");
    public static final GandalfLayout HORIZONTAL = new GandalfLayout("HORIZONTAL", 4, "horizontal");
    public static final GandalfLayout BOUTIQUE = new GandalfLayout("BOUTIQUE", 5, "boutique");
    public static final GandalfLayout BOUTIQUE_PRODUCT = new GandalfLayout("BOUTIQUE_PRODUCT", 6, "boutique_product");
    public static final GandalfLayout DIGITAL_SAVINGS_OVERVIEW_ACTIVE = new GandalfLayout("DIGITAL_SAVINGS_OVERVIEW_ACTIVE", 7, "digital_savings_overview_saving_redeeming");
    public static final GandalfLayout DIGITAL_SAVINGS_OVERVIEW_HYBRID = new GandalfLayout("DIGITAL_SAVINGS_OVERVIEW_HYBRID", 8, "digital_savings_overview_only_redeeming");
    public static final GandalfLayout DIGITAL_SAVINGS_OVERVIEW_INACTIVE = new GandalfLayout("DIGITAL_SAVINGS_OVERVIEW_INACTIVE", 9, "digital_savings_overview_inactive");
    public static final GandalfLayout CLUB_OFFERS = new GandalfLayout("CLUB_OFFERS", 10, "clubacties");

    private static final /* synthetic */ GandalfLayout[] $values() {
        return new GandalfLayout[]{BOXED, DEFAULT, STACKED, MINI_TILE, HORIZONTAL, BOUTIQUE, BOUTIQUE_PRODUCT, DIGITAL_SAVINGS_OVERVIEW_ACTIVE, DIGITAL_SAVINGS_OVERVIEW_HYBRID, DIGITAL_SAVINGS_OVERVIEW_INACTIVE, CLUB_OFFERS};
    }

    static {
        GandalfLayout[] gandalfLayoutArr$values = $values();
        $VALUES = gandalfLayoutArr$values;
        $ENTRIES = b.a(gandalfLayoutArr$values);
    }

    private GandalfLayout(String str, int i11, String str2) {
        this.value = str2;
    }

    public static a<GandalfLayout> getEntries() {
        return $ENTRIES;
    }

    public static GandalfLayout valueOf(String str) {
        return (GandalfLayout) Enum.valueOf(GandalfLayout.class, str);
    }

    public static GandalfLayout[] values() {
        return (GandalfLayout[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
