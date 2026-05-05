package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfBrand.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBrand;", "", "category", "Lcom/ovolab/aswgandalf/model/GandalfCategory;", "code", "", "name", "brandUrl", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfCategory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Lcom/ovolab/aswgandalf/model/GandalfCategory;", "getCode", "()Ljava/lang/String;", "getName", "getBrandUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfBrand {

    @SerializedName("brandUrl")
    private final String brandUrl;

    @SerializedName("category")
    private final GandalfCategory category;

    @SerializedName("code")
    private final String code;

    @SerializedName("name")
    private final String name;

    public GandalfBrand(GandalfCategory gandalfCategory, String str, String str2, String str3) {
        this.category = gandalfCategory;
        this.code = str;
        this.name = str2;
        this.brandUrl = str3;
    }

    public static /* synthetic */ GandalfBrand copy$default(GandalfBrand gandalfBrand, GandalfCategory gandalfCategory, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfCategory = gandalfBrand.category;
        }
        if ((i11 & 2) != 0) {
            str = gandalfBrand.code;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfBrand.name;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfBrand.brandUrl;
        }
        return gandalfBrand.copy(gandalfCategory, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBrandUrl() {
        return this.brandUrl;
    }

    public final GandalfBrand copy(GandalfCategory category, String code, String name, String brandUrl) {
        return new GandalfBrand(category, code, name, brandUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfBrand)) {
            return false;
        }
        GandalfBrand gandalfBrand = (GandalfBrand) other;
        return s.e(this.category, gandalfBrand.category) && s.e(this.code, gandalfBrand.code) && s.e(this.name, gandalfBrand.name) && s.e(this.brandUrl, gandalfBrand.brandUrl);
    }

    public final String getBrandUrl() {
        return this.brandUrl;
    }

    public final GandalfCategory getCategory() {
        return this.category;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        GandalfCategory gandalfCategory = this.category;
        int iHashCode = (gandalfCategory == null ? 0 : gandalfCategory.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.brandUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfBrand(category=" + this.category + ", code=" + this.code + ", name=" + this.name + ", brandUrl=" + this.brandUrl + ')';
    }
}
