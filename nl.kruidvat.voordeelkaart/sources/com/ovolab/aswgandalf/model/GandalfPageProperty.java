package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfPageProperty.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003Jz\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPageProperty;", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "hybrisPageId", "pageName", "pageTitle", "publishEnd", "publishStart", "template", "schedule", "", "gandalfDigitalSavings", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)V", "getBackgroundColor", "()Ljava/lang/String;", "getHybrisPageId", "getPageName", "getPageTitle", "getPublishEnd", "getPublishStart", "getTemplate", "getSchedule", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGandalfDigitalSavings", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "templateType", "Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "getTemplateType", "()Lcom/ovolab/aswgandalf/model/GandalfTemplate;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)Lcom/ovolab/aswgandalf/model/GandalfPageProperty;", "equals", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfPageProperty {

    @SerializedName(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)
    private final String backgroundColor;

    @SerializedName("gandalfDigitalSavings")
    private final GandalfDigitalSavings gandalfDigitalSavings;

    @SerializedName("hybrisPageId")
    private final String hybrisPageId;

    @SerializedName("pageName")
    private final String pageName;

    @SerializedName("pageTitle")
    private final String pageTitle;

    @SerializedName("publishEnd")
    private final String publishEnd;

    @SerializedName("publishStart")
    private final String publishStart;

    @SerializedName("schedule")
    private final Boolean schedule;

    @SerializedName("template")
    private final String template;

    public GandalfPageProperty(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, GandalfDigitalSavings gandalfDigitalSavings) {
        this.backgroundColor = str;
        this.hybrisPageId = str2;
        this.pageName = str3;
        this.pageTitle = str4;
        this.publishEnd = str5;
        this.publishStart = str6;
        this.template = str7;
        this.schedule = bool;
        this.gandalfDigitalSavings = gandalfDigitalSavings;
    }

    public static /* synthetic */ GandalfPageProperty copy$default(GandalfPageProperty gandalfPageProperty, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, GandalfDigitalSavings gandalfDigitalSavings, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfPageProperty.backgroundColor;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfPageProperty.hybrisPageId;
        }
        if ((i11 & 4) != 0) {
            str3 = gandalfPageProperty.pageName;
        }
        if ((i11 & 8) != 0) {
            str4 = gandalfPageProperty.pageTitle;
        }
        if ((i11 & 16) != 0) {
            str5 = gandalfPageProperty.publishEnd;
        }
        if ((i11 & 32) != 0) {
            str6 = gandalfPageProperty.publishStart;
        }
        if ((i11 & 64) != 0) {
            str7 = gandalfPageProperty.template;
        }
        if ((i11 & 128) != 0) {
            bool = gandalfPageProperty.schedule;
        }
        if ((i11 & 256) != 0) {
            gandalfDigitalSavings = gandalfPageProperty.gandalfDigitalSavings;
        }
        Boolean bool2 = bool;
        GandalfDigitalSavings gandalfDigitalSavings2 = gandalfDigitalSavings;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return gandalfPageProperty.copy(str, str2, str11, str4, str10, str8, str9, bool2, gandalfDigitalSavings2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHybrisPageId() {
        return this.hybrisPageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPublishEnd() {
        return this.publishEnd;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPublishStart() {
        return this.publishStart;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getSchedule() {
        return this.schedule;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public final GandalfPageProperty copy(String backgroundColor, String hybrisPageId, String pageName, String pageTitle, String publishEnd, String publishStart, String template, Boolean schedule, GandalfDigitalSavings gandalfDigitalSavings) {
        return new GandalfPageProperty(backgroundColor, hybrisPageId, pageName, pageTitle, publishEnd, publishStart, template, schedule, gandalfDigitalSavings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfPageProperty)) {
            return false;
        }
        GandalfPageProperty gandalfPageProperty = (GandalfPageProperty) other;
        return s.e(this.backgroundColor, gandalfPageProperty.backgroundColor) && s.e(this.hybrisPageId, gandalfPageProperty.hybrisPageId) && s.e(this.pageName, gandalfPageProperty.pageName) && s.e(this.pageTitle, gandalfPageProperty.pageTitle) && s.e(this.publishEnd, gandalfPageProperty.publishEnd) && s.e(this.publishStart, gandalfPageProperty.publishStart) && s.e(this.template, gandalfPageProperty.template) && s.e(this.schedule, gandalfPageProperty.schedule) && s.e(this.gandalfDigitalSavings, gandalfPageProperty.gandalfDigitalSavings);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public final String getHybrisPageId() {
        return this.hybrisPageId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final String getPublishEnd() {
        return this.publishEnd;
    }

    public final String getPublishStart() {
        return this.publishStart;
    }

    public final Boolean getSchedule() {
        return this.schedule;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final GandalfTemplate getTemplateType() {
        GandalfTemplate next;
        String str = this.template;
        if (str != null) {
            Iterator<GandalfTemplate> it = GandalfTemplate.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(str, next.getCode())) {
                    break;
                }
            }
            GandalfTemplate gandalfTemplate = next;
            if (gandalfTemplate != null) {
                return gandalfTemplate;
            }
        }
        return GandalfTemplate.DEFAULT_PAGE;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hybrisPageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pageTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.publishEnd;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.publishStart;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.template;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.schedule;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfDigitalSavings;
        return iHashCode8 + (gandalfDigitalSavings != null ? gandalfDigitalSavings.hashCode() : 0);
    }

    public String toString() {
        return "GandalfPageProperty(backgroundColor=" + this.backgroundColor + ", hybrisPageId=" + this.hybrisPageId + ", pageName=" + this.pageName + ", pageTitle=" + this.pageTitle + ", publishEnd=" + this.publishEnd + ", publishStart=" + this.publishStart + ", template=" + this.template + ", schedule=" + this.schedule + ", gandalfDigitalSavings=" + this.gandalfDigitalSavings + ')';
    }

    public /* synthetic */ GandalfPageProperty(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, GandalfDigitalSavings gandalfDigitalSavings, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, bool, (i11 & 256) != 0 ? null : gandalfDigitalSavings);
    }
}
