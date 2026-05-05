package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfBannerBlockSlotComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBannerBlockSlotComponent;", "Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent;", "banner", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "content", "", "gridLayoutsComponents", "urlLink", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBanner", "()Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "getContent", "()Ljava/lang/String;", "getGridLayoutsComponents", "getUrlLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfBannerBlockSlotComponent extends GandalfBlockSlotComponent {

    @SerializedName("banner")
    private final GandalfPromoBannerComponent banner;

    @SerializedName("content")
    private final String content;

    @SerializedName("gridLayoutsComponents")
    private final String gridLayoutsComponents;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfBannerBlockSlotComponent(GandalfPromoBannerComponent gandalfPromoBannerComponent, String str, String str2, String str3) {
        this.banner = gandalfPromoBannerComponent;
        this.content = str;
        this.gridLayoutsComponents = str2;
        this.urlLink = str3;
    }

    public static /* synthetic */ GandalfBannerBlockSlotComponent copy$default(GandalfBannerBlockSlotComponent gandalfBannerBlockSlotComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfPromoBannerComponent = gandalfBannerBlockSlotComponent.banner;
        }
        if ((i11 & 2) != 0) {
            str = gandalfBannerBlockSlotComponent.content;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfBannerBlockSlotComponent.gridLayoutsComponents;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfBannerBlockSlotComponent.urlLink;
        }
        return gandalfBannerBlockSlotComponent.copy(gandalfPromoBannerComponent, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfPromoBannerComponent getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGridLayoutsComponents() {
        return this.gridLayoutsComponents;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public final GandalfBannerBlockSlotComponent copy(GandalfPromoBannerComponent banner, String content, String gridLayoutsComponents, String urlLink) {
        return new GandalfBannerBlockSlotComponent(banner, content, gridLayoutsComponents, urlLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfBannerBlockSlotComponent)) {
            return false;
        }
        GandalfBannerBlockSlotComponent gandalfBannerBlockSlotComponent = (GandalfBannerBlockSlotComponent) other;
        return s.e(this.banner, gandalfBannerBlockSlotComponent.banner) && s.e(this.content, gandalfBannerBlockSlotComponent.content) && s.e(this.gridLayoutsComponents, gandalfBannerBlockSlotComponent.gridLayoutsComponents) && s.e(this.urlLink, gandalfBannerBlockSlotComponent.urlLink);
    }

    public final GandalfPromoBannerComponent getBanner() {
        return this.banner;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGridLayoutsComponents() {
        return this.gridLayoutsComponents;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        GandalfPromoBannerComponent gandalfPromoBannerComponent = this.banner;
        int iHashCode = (gandalfPromoBannerComponent == null ? 0 : gandalfPromoBannerComponent.hashCode()) * 31;
        String str = this.content;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gridLayoutsComponents;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlLink;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfBannerBlockSlotComponent(banner=" + this.banner + ", content=" + this.content + ", gridLayoutsComponents=" + this.gridLayoutsComponents + ", urlLink=" + this.urlLink + ')';
    }

    public /* synthetic */ GandalfBannerBlockSlotComponent(GandalfPromoBannerComponent gandalfPromoBannerComponent, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfPromoBannerComponent, str, str2, (i11 & 8) != 0 ? null : str3);
    }
}
