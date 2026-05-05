package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCategoryCarouselItemComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategoryCarouselItemComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "category", "", "categoryUrl", "media", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "urlLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getCategoryUrl", "getMedia", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getUrlLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCategoryCarouselItemComponent extends GandalfComponent {

    @SerializedName("category")
    private final String category;

    @SerializedName("categoryUrl")
    private final String categoryUrl;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("urlLink")
    private final String urlLink;

    public GandalfCategoryCarouselItemComponent(String str, String str2, GandalfImage gandalfImage, String str3) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.category = str;
        this.categoryUrl = str2;
        this.media = gandalfImage;
        this.urlLink = str3;
    }

    public static /* synthetic */ GandalfCategoryCarouselItemComponent copy$default(GandalfCategoryCarouselItemComponent gandalfCategoryCarouselItemComponent, String str, String str2, GandalfImage gandalfImage, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfCategoryCarouselItemComponent.category;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfCategoryCarouselItemComponent.categoryUrl;
        }
        if ((i11 & 4) != 0) {
            gandalfImage = gandalfCategoryCarouselItemComponent.media;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfCategoryCarouselItemComponent.urlLink;
        }
        return gandalfCategoryCarouselItemComponent.copy(str, str2, gandalfImage, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryUrl() {
        return this.categoryUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GandalfImage getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public final GandalfCategoryCarouselItemComponent copy(String category, String categoryUrl, GandalfImage media, String urlLink) {
        return new GandalfCategoryCarouselItemComponent(category, categoryUrl, media, urlLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfCategoryCarouselItemComponent)) {
            return false;
        }
        GandalfCategoryCarouselItemComponent gandalfCategoryCarouselItemComponent = (GandalfCategoryCarouselItemComponent) other;
        return s.e(this.category, gandalfCategoryCarouselItemComponent.category) && s.e(this.categoryUrl, gandalfCategoryCarouselItemComponent.categoryUrl) && s.e(this.media, gandalfCategoryCarouselItemComponent.media) && s.e(this.urlLink, gandalfCategoryCarouselItemComponent.urlLink);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCategoryUrl() {
        return this.categoryUrl;
    }

    public final GandalfImage getMedia() {
        return this.media;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.categoryUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        GandalfImage gandalfImage = this.media;
        int iHashCode3 = (iHashCode2 + (gandalfImage == null ? 0 : gandalfImage.hashCode())) * 31;
        String str3 = this.urlLink;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfCategoryCarouselItemComponent(category=" + this.category + ", categoryUrl=" + this.categoryUrl + ", media=" + this.media + ", urlLink=" + this.urlLink + ')';
    }
}
