package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfColoredBannerCarouselItemComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfColoredBannerCarouselItemComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "media", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "url", "", "localizedURLLink", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;Ljava/lang/String;)V", "getMedia", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getUrl", "()Ljava/lang/String;", "getLocalizedURLLink", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfColoredBannerCarouselItemComponent extends GandalfComponent {

    @SerializedName("localizedURLLink")
    private final String localizedURLLink;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("url")
    private final String url;

    public GandalfColoredBannerCarouselItemComponent(GandalfImage gandalfImage, String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.media = gandalfImage;
        this.url = str;
        this.localizedURLLink = str2;
    }

    public static /* synthetic */ GandalfColoredBannerCarouselItemComponent copy$default(GandalfColoredBannerCarouselItemComponent gandalfColoredBannerCarouselItemComponent, GandalfImage gandalfImage, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfImage = gandalfColoredBannerCarouselItemComponent.media;
        }
        if ((i11 & 2) != 0) {
            str = gandalfColoredBannerCarouselItemComponent.url;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfColoredBannerCarouselItemComponent.localizedURLLink;
        }
        return gandalfColoredBannerCarouselItemComponent.copy(gandalfImage, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfImage getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalizedURLLink() {
        return this.localizedURLLink;
    }

    public final GandalfColoredBannerCarouselItemComponent copy(GandalfImage media, String url, String localizedURLLink) {
        return new GandalfColoredBannerCarouselItemComponent(media, url, localizedURLLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfColoredBannerCarouselItemComponent)) {
            return false;
        }
        GandalfColoredBannerCarouselItemComponent gandalfColoredBannerCarouselItemComponent = (GandalfColoredBannerCarouselItemComponent) other;
        return s.e(this.media, gandalfColoredBannerCarouselItemComponent.media) && s.e(this.url, gandalfColoredBannerCarouselItemComponent.url) && s.e(this.localizedURLLink, gandalfColoredBannerCarouselItemComponent.localizedURLLink);
    }

    public final String getLocalizedURLLink() {
        return this.localizedURLLink;
    }

    public final GandalfImage getMedia() {
        return this.media;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        GandalfImage gandalfImage = this.media;
        int iHashCode = (gandalfImage == null ? 0 : gandalfImage.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.localizedURLLink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfColoredBannerCarouselItemComponent(media=" + this.media + ", url=" + this.url + ", localizedURLLink=" + this.localizedURLLink + ')';
    }

    public /* synthetic */ GandalfColoredBannerCarouselItemComponent(GandalfImage gandalfImage, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfImage, str, (i11 & 4) != 0 ? null : str2);
    }
}
