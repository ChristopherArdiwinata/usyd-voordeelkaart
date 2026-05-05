package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GandalfTemplate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "DEFAULT_PAGE", "LANDING_PAGE", "DIGITAL_SAVINGS_CAMPAIGN", "DIGITAL_SAVINGS_OVERVIEW", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GandalfTemplate {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ GandalfTemplate[] $VALUES;
    private final String code;
    public static final GandalfTemplate DEFAULT_PAGE = new GandalfTemplate("DEFAULT_PAGE", 0, "default");
    public static final GandalfTemplate LANDING_PAGE = new GandalfTemplate("LANDING_PAGE", 1, "fullscreen_landing_page");
    public static final GandalfTemplate DIGITAL_SAVINGS_CAMPAIGN = new GandalfTemplate("DIGITAL_SAVINGS_CAMPAIGN", 2, "digital_savings");
    public static final GandalfTemplate DIGITAL_SAVINGS_OVERVIEW = new GandalfTemplate("DIGITAL_SAVINGS_OVERVIEW", 3, "digital_savings_overview");

    private static final /* synthetic */ GandalfTemplate[] $values() {
        return new GandalfTemplate[]{DEFAULT_PAGE, LANDING_PAGE, DIGITAL_SAVINGS_CAMPAIGN, DIGITAL_SAVINGS_OVERVIEW};
    }

    static {
        GandalfTemplate[] gandalfTemplateArr$values = $values();
        $VALUES = gandalfTemplateArr$values;
        $ENTRIES = b.a(gandalfTemplateArr$values);
    }

    private GandalfTemplate(String str, int i11, String str2) {
        this.code = str2;
    }

    public static a<GandalfTemplate> getEntries() {
        return $ENTRIES;
    }

    public static GandalfTemplate valueOf(String str) {
        return (GandalfTemplate) Enum.valueOf(GandalfTemplate.class, str);
    }

    public static GandalfTemplate[] values() {
        return (GandalfTemplate[]) $VALUES.clone();
    }

    public final String getCode() {
        return this.code;
    }
}
