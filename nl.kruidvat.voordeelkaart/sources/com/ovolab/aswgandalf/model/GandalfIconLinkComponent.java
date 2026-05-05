package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfIconLinkComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "icon", "Lcom/ovolab/aswgandalf/model/GandalfIconComponent;", "iconLink", "linkName", "", "localizedUrl", "urlLink", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfIconComponent;Lcom/ovolab/aswgandalf/model/GandalfIconComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/ovolab/aswgandalf/model/GandalfIconComponent;", "getIconLink", "getLinkName", "()Ljava/lang/String;", "getLocalizedUrl", "getUrlLink", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfIconLinkComponent extends GandalfComponent {

    @SerializedName("icon")
    private final GandalfIconComponent icon;

    @SerializedName("iconLink")
    private final GandalfIconComponent iconLink;

    @SerializedName("linkName")
    private final String linkName;

    @SerializedName("localizedUrl")
    private final String localizedUrl;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfIconLinkComponent(GandalfIconComponent gandalfIconComponent, GandalfIconComponent gandalfIconComponent2, String str, String str2, String str3) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.icon = gandalfIconComponent;
        this.iconLink = gandalfIconComponent2;
        this.linkName = str;
        this.localizedUrl = str2;
        this.urlLink = str3;
    }

    public static /* synthetic */ GandalfIconLinkComponent copy$default(GandalfIconLinkComponent gandalfIconLinkComponent, GandalfIconComponent gandalfIconComponent, GandalfIconComponent gandalfIconComponent2, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfIconComponent = gandalfIconLinkComponent.icon;
        }
        if ((i11 & 2) != 0) {
            gandalfIconComponent2 = gandalfIconLinkComponent.iconLink;
        }
        if ((i11 & 4) != 0) {
            str = gandalfIconLinkComponent.linkName;
        }
        if ((i11 & 8) != 0) {
            str2 = gandalfIconLinkComponent.localizedUrl;
        }
        if ((i11 & 16) != 0) {
            str3 = gandalfIconLinkComponent.urlLink;
        }
        String str4 = str3;
        String str5 = str;
        return gandalfIconLinkComponent.copy(gandalfIconComponent, gandalfIconComponent2, str5, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfIconComponent getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GandalfIconComponent getIconLink() {
        return this.iconLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public final GandalfIconLinkComponent copy(GandalfIconComponent icon, GandalfIconComponent iconLink, String linkName, String localizedUrl, String urlLink) {
        return new GandalfIconLinkComponent(icon, iconLink, linkName, localizedUrl, urlLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfIconLinkComponent)) {
            return false;
        }
        GandalfIconLinkComponent gandalfIconLinkComponent = (GandalfIconLinkComponent) other;
        return s.e(this.icon, gandalfIconLinkComponent.icon) && s.e(this.iconLink, gandalfIconLinkComponent.iconLink) && s.e(this.linkName, gandalfIconLinkComponent.linkName) && s.e(this.localizedUrl, gandalfIconLinkComponent.localizedUrl) && s.e(this.urlLink, gandalfIconLinkComponent.urlLink);
    }

    public final GandalfIconComponent getIcon() {
        return this.icon;
    }

    public final GandalfIconComponent getIconLink() {
        return this.iconLink;
    }

    public final String getLinkName() {
        return this.linkName;
    }

    public final String getLocalizedUrl() {
        return this.localizedUrl;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        GandalfIconComponent gandalfIconComponent = this.icon;
        int iHashCode = (gandalfIconComponent == null ? 0 : gandalfIconComponent.hashCode()) * 31;
        GandalfIconComponent gandalfIconComponent2 = this.iconLink;
        int iHashCode2 = (iHashCode + (gandalfIconComponent2 == null ? 0 : gandalfIconComponent2.hashCode())) * 31;
        String str = this.linkName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localizedUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlLink;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfIconLinkComponent(icon=" + this.icon + ", iconLink=" + this.iconLink + ", linkName=" + this.linkName + ", localizedUrl=" + this.localizedUrl + ", urlLink=" + this.urlLink + ')';
    }

    public /* synthetic */ GandalfIconLinkComponent(GandalfIconComponent gandalfIconComponent, GandalfIconComponent gandalfIconComponent2, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfIconComponent, gandalfIconComponent2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3);
    }
}
