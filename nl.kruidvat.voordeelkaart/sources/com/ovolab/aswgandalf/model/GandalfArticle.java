package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfArticle.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfArticle;", "", "categoryText", "", "imageUrls", "Lcom/ovolab/aswgandalf/model/GandalfThumbnail;", "text", "url", "excerpt", "<init>", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfThumbnail;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryText", "()Ljava/lang/String;", "getImageUrls", "()Lcom/ovolab/aswgandalf/model/GandalfThumbnail;", "getText", "getUrl", "getExcerpt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfArticle {

    @SerializedName("categoryText")
    private final String categoryText;

    @SerializedName("excerpt")
    private final String excerpt;

    @SerializedName("imageUrls")
    private final GandalfThumbnail imageUrls;

    @SerializedName("text")
    private final String text;

    @SerializedName("url")
    private final String url;

    public GandalfArticle(String str, GandalfThumbnail gandalfThumbnail, String str2, String str3, String str4) {
        this.categoryText = str;
        this.imageUrls = gandalfThumbnail;
        this.text = str2;
        this.url = str3;
        this.excerpt = str4;
    }

    public static /* synthetic */ GandalfArticle copy$default(GandalfArticle gandalfArticle, String str, GandalfThumbnail gandalfThumbnail, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfArticle.categoryText;
        }
        if ((i11 & 2) != 0) {
            gandalfThumbnail = gandalfArticle.imageUrls;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfArticle.text;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfArticle.url;
        }
        if ((i11 & 16) != 0) {
            str4 = gandalfArticle.excerpt;
        }
        String str5 = str4;
        String str6 = str2;
        return gandalfArticle.copy(str, gandalfThumbnail, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryText() {
        return this.categoryText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GandalfThumbnail getImageUrls() {
        return this.imageUrls;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExcerpt() {
        return this.excerpt;
    }

    public final GandalfArticle copy(String categoryText, GandalfThumbnail imageUrls, String text, String url, String excerpt) {
        return new GandalfArticle(categoryText, imageUrls, text, url, excerpt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfArticle)) {
            return false;
        }
        GandalfArticle gandalfArticle = (GandalfArticle) other;
        return s.e(this.categoryText, gandalfArticle.categoryText) && s.e(this.imageUrls, gandalfArticle.imageUrls) && s.e(this.text, gandalfArticle.text) && s.e(this.url, gandalfArticle.url) && s.e(this.excerpt, gandalfArticle.excerpt);
    }

    public final String getCategoryText() {
        return this.categoryText;
    }

    public final String getExcerpt() {
        return this.excerpt;
    }

    public final GandalfThumbnail getImageUrls() {
        return this.imageUrls;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.categoryText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GandalfThumbnail gandalfThumbnail = this.imageUrls;
        int iHashCode2 = (iHashCode + (gandalfThumbnail == null ? 0 : gandalfThumbnail.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.excerpt;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GandalfArticle(categoryText=" + this.categoryText + ", imageUrls=" + this.imageUrls + ", text=" + this.text + ", url=" + this.url + ", excerpt=" + this.excerpt + ')';
    }
}
