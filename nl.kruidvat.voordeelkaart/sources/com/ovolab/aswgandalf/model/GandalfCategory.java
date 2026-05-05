package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfCategory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCategory;", "", "code", "", "image", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "name", "url", "<init>", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getImage", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "getName", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfCategory {

    @SerializedName("code")
    private final String code;

    @SerializedName("image")
    private final GandalfImage image;

    @SerializedName("name")
    private final String name;

    @SerializedName("url")
    private final String url;

    public GandalfCategory(String str, GandalfImage gandalfImage, String str2, String str3) {
        this.code = str;
        this.image = gandalfImage;
        this.name = str2;
        this.url = str3;
    }

    public static /* synthetic */ GandalfCategory copy$default(GandalfCategory gandalfCategory, String str, GandalfImage gandalfImage, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfCategory.code;
        }
        if ((i11 & 2) != 0) {
            gandalfImage = gandalfCategory.image;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfCategory.name;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfCategory.url;
        }
        return gandalfCategory.copy(str, gandalfImage, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GandalfImage getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final GandalfCategory copy(String code, GandalfImage image, String name, String url) {
        return new GandalfCategory(code, image, name, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfCategory)) {
            return false;
        }
        GandalfCategory gandalfCategory = (GandalfCategory) other;
        return s.e(this.code, gandalfCategory.code) && s.e(this.image, gandalfCategory.image) && s.e(this.name, gandalfCategory.name) && s.e(this.url, gandalfCategory.url);
    }

    public final String getCode() {
        return this.code;
    }

    public final GandalfImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GandalfImage gandalfImage = this.image;
        int iHashCode2 = (iHashCode + (gandalfImage == null ? 0 : gandalfImage.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfCategory(code=" + this.code + ", image=" + this.image + ", name=" + this.name + ", url=" + this.url + ')';
    }
}
