package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCountdownComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0086\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018¨\u00065"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "backgroundImage", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "responsiveMedia", "Lcom/ovolab/aswgandalf/model/GandalfMobile;", "content", "", "button", "Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "gandalfPushNotification", "", "gandalfTextPushNotification", "gandalfTitlePushNotification", "gandalfTimingEnd", "gandalfGroups", "gandalfReschedule", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfImage;Lcom/ovolab/aswgandalf/model/GandalfMobile;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getResponsiveMedia", "()Lcom/ovolab/aswgandalf/model/GandalfMobile;", "getContent", "()Ljava/lang/String;", "getButton", "()Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;", "getGandalfPushNotification", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGandalfTextPushNotification", "getGandalfTitlePushNotification", "getGandalfTimingEnd", "getGandalfGroups", "getGandalfReschedule", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/ovolab/aswgandalf/model/GandalfImage;Lcom/ovolab/aswgandalf/model/GandalfMobile;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfButtonComponent;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "equals", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCountdownComponent extends GandalfComponent {

    @SerializedName("backgroundImage")
    private final GandalfImage backgroundImage;

    @SerializedName("button")
    private final GandalfButtonComponent button;

    @SerializedName("content")
    private final String content;

    @SerializedName("gandalfGroups")
    private final String gandalfGroups;

    @SerializedName("gandalfPushNotification")
    private final Boolean gandalfPushNotification;

    @SerializedName("gandalfReschedule")
    private final String gandalfReschedule;

    @SerializedName("gandalfTextPushNotification")
    private final String gandalfTextPushNotification;

    @SerializedName("gandalfTimingEnd")
    private final String gandalfTimingEnd;

    @SerializedName("gandalfTitlePushNotification")
    private final String gandalfTitlePushNotification;

    @SerializedName("responsiveMedia")
    private final GandalfMobile responsiveMedia;

    public GandalfCountdownComponent() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ GandalfCountdownComponent copy$default(GandalfCountdownComponent gandalfCountdownComponent, GandalfImage gandalfImage, GandalfMobile gandalfMobile, String str, GandalfButtonComponent gandalfButtonComponent, Boolean bool, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfImage = gandalfCountdownComponent.backgroundImage;
        }
        if ((i11 & 2) != 0) {
            gandalfMobile = gandalfCountdownComponent.responsiveMedia;
        }
        if ((i11 & 4) != 0) {
            str = gandalfCountdownComponent.content;
        }
        if ((i11 & 8) != 0) {
            gandalfButtonComponent = gandalfCountdownComponent.button;
        }
        if ((i11 & 16) != 0) {
            bool = gandalfCountdownComponent.gandalfPushNotification;
        }
        if ((i11 & 32) != 0) {
            str2 = gandalfCountdownComponent.gandalfTextPushNotification;
        }
        if ((i11 & 64) != 0) {
            str3 = gandalfCountdownComponent.gandalfTitlePushNotification;
        }
        if ((i11 & 128) != 0) {
            str4 = gandalfCountdownComponent.gandalfTimingEnd;
        }
        if ((i11 & 256) != 0) {
            str5 = gandalfCountdownComponent.gandalfGroups;
        }
        if ((i11 & 512) != 0) {
            str6 = gandalfCountdownComponent.gandalfReschedule;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        Boolean bool2 = bool;
        String str11 = str2;
        return gandalfCountdownComponent.copy(gandalfImage, gandalfMobile, str, gandalfButtonComponent, bool2, str11, str9, str10, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGandalfReschedule() {
        return this.gandalfReschedule;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GandalfMobile getResponsiveMedia() {
        return this.responsiveMedia;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getGandalfPushNotification() {
        return this.gandalfPushNotification;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGandalfTextPushNotification() {
        return this.gandalfTextPushNotification;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGandalfTitlePushNotification() {
        return this.gandalfTitlePushNotification;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGandalfTimingEnd() {
        return this.gandalfTimingEnd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGandalfGroups() {
        return this.gandalfGroups;
    }

    public final GandalfCountdownComponent copy(GandalfImage backgroundImage, GandalfMobile responsiveMedia, String content, GandalfButtonComponent button, Boolean gandalfPushNotification, String gandalfTextPushNotification, String gandalfTitlePushNotification, String gandalfTimingEnd, String gandalfGroups, String gandalfReschedule) {
        return new GandalfCountdownComponent(backgroundImage, responsiveMedia, content, button, gandalfPushNotification, gandalfTextPushNotification, gandalfTitlePushNotification, gandalfTimingEnd, gandalfGroups, gandalfReschedule);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfCountdownComponent)) {
            return false;
        }
        GandalfCountdownComponent gandalfCountdownComponent = (GandalfCountdownComponent) other;
        return s.e(this.backgroundImage, gandalfCountdownComponent.backgroundImage) && s.e(this.responsiveMedia, gandalfCountdownComponent.responsiveMedia) && s.e(this.content, gandalfCountdownComponent.content) && s.e(this.button, gandalfCountdownComponent.button) && s.e(this.gandalfPushNotification, gandalfCountdownComponent.gandalfPushNotification) && s.e(this.gandalfTextPushNotification, gandalfCountdownComponent.gandalfTextPushNotification) && s.e(this.gandalfTitlePushNotification, gandalfCountdownComponent.gandalfTitlePushNotification) && s.e(this.gandalfTimingEnd, gandalfCountdownComponent.gandalfTimingEnd) && s.e(this.gandalfGroups, gandalfCountdownComponent.gandalfGroups) && s.e(this.gandalfReschedule, gandalfCountdownComponent.gandalfReschedule);
    }

    public final GandalfImage getBackgroundImage() {
        return this.backgroundImage;
    }

    public final GandalfButtonComponent getButton() {
        return this.button;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGandalfGroups() {
        return this.gandalfGroups;
    }

    public final Boolean getGandalfPushNotification() {
        return this.gandalfPushNotification;
    }

    public final String getGandalfReschedule() {
        return this.gandalfReschedule;
    }

    public final String getGandalfTextPushNotification() {
        return this.gandalfTextPushNotification;
    }

    public final String getGandalfTimingEnd() {
        return this.gandalfTimingEnd;
    }

    public final String getGandalfTitlePushNotification() {
        return this.gandalfTitlePushNotification;
    }

    public final GandalfMobile getResponsiveMedia() {
        return this.responsiveMedia;
    }

    public int hashCode() {
        GandalfImage gandalfImage = this.backgroundImage;
        int iHashCode = (gandalfImage == null ? 0 : gandalfImage.hashCode()) * 31;
        GandalfMobile gandalfMobile = this.responsiveMedia;
        int iHashCode2 = (iHashCode + (gandalfMobile == null ? 0 : gandalfMobile.hashCode())) * 31;
        String str = this.content;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GandalfButtonComponent gandalfButtonComponent = this.button;
        int iHashCode4 = (iHashCode3 + (gandalfButtonComponent == null ? 0 : gandalfButtonComponent.hashCode())) * 31;
        Boolean bool = this.gandalfPushNotification;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.gandalfTextPushNotification;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gandalfTitlePushNotification;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gandalfTimingEnd;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gandalfGroups;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gandalfReschedule;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "GandalfCountdownComponent(backgroundImage=" + this.backgroundImage + ", responsiveMedia=" + this.responsiveMedia + ", content=" + this.content + ", button=" + this.button + ", gandalfPushNotification=" + this.gandalfPushNotification + ", gandalfTextPushNotification=" + this.gandalfTextPushNotification + ", gandalfTitlePushNotification=" + this.gandalfTitlePushNotification + ", gandalfTimingEnd=" + this.gandalfTimingEnd + ", gandalfGroups=" + this.gandalfGroups + ", gandalfReschedule=" + this.gandalfReschedule + ')';
    }

    public GandalfCountdownComponent(GandalfImage gandalfImage, GandalfMobile gandalfMobile, String str, GandalfButtonComponent gandalfButtonComponent, Boolean bool, String str2, String str3, String str4, String str5, String str6) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.backgroundImage = gandalfImage;
        this.responsiveMedia = gandalfMobile;
        this.content = str;
        this.button = gandalfButtonComponent;
        this.gandalfPushNotification = bool;
        this.gandalfTextPushNotification = str2;
        this.gandalfTitlePushNotification = str3;
        this.gandalfTimingEnd = str4;
        this.gandalfGroups = str5;
        this.gandalfReschedule = str6;
    }

    public /* synthetic */ GandalfCountdownComponent(GandalfImage gandalfImage, GandalfMobile gandalfMobile, String str, GandalfButtonComponent gandalfButtonComponent, Boolean bool, String str2, String str3, String str4, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfImage, (i11 & 2) != 0 ? null : gandalfMobile, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : gandalfButtonComponent, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : str2, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? null : str6);
    }
}
