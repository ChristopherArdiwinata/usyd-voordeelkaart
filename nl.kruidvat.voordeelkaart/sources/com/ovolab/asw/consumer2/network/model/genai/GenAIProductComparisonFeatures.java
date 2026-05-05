package com.ovolab.asw.consumer2.network.model.genai;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenAIProductComparison.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonFeatures;", "", "pricePerUnit", "", "rating", "Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonRating;", "intensity", "fragranceNotes", "scentFamily", "longevity", "sillage", "occasionSuitability", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonRating;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPricePerUnit", "()Ljava/lang/String;", "getRating", "()Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonRating;", "getIntensity", "getFragranceNotes", "getScentFamily", "getLongevity", "getSillage", "getOccasionSuitability", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GenAIProductComparisonFeatures {

    @SerializedName("fragranceNotes")
    private final String fragranceNotes;

    @SerializedName("intensity")
    private final String intensity;

    @SerializedName("longevity")
    private final String longevity;

    @SerializedName("occasionSuitability")
    private final String occasionSuitability;

    @SerializedName("pricePerUnit")
    private final String pricePerUnit;

    @SerializedName("rating")
    private final GenAIProductComparisonRating rating;

    @SerializedName("scentFamily")
    private final String scentFamily;

    @SerializedName("sillage")
    private final String sillage;

    public GenAIProductComparisonFeatures(String str, GenAIProductComparisonRating genAIProductComparisonRating, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.pricePerUnit = str;
        this.rating = genAIProductComparisonRating;
        this.intensity = str2;
        this.fragranceNotes = str3;
        this.scentFamily = str4;
        this.longevity = str5;
        this.sillage = str6;
        this.occasionSuitability = str7;
    }

    public static /* synthetic */ GenAIProductComparisonFeatures copy$default(GenAIProductComparisonFeatures genAIProductComparisonFeatures, String str, GenAIProductComparisonRating genAIProductComparisonRating, String str2, String str3, String str4, String str5, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = genAIProductComparisonFeatures.pricePerUnit;
        }
        if ((i11 & 2) != 0) {
            genAIProductComparisonRating = genAIProductComparisonFeatures.rating;
        }
        if ((i11 & 4) != 0) {
            str2 = genAIProductComparisonFeatures.intensity;
        }
        if ((i11 & 8) != 0) {
            str3 = genAIProductComparisonFeatures.fragranceNotes;
        }
        if ((i11 & 16) != 0) {
            str4 = genAIProductComparisonFeatures.scentFamily;
        }
        if ((i11 & 32) != 0) {
            str5 = genAIProductComparisonFeatures.longevity;
        }
        if ((i11 & 64) != 0) {
            str6 = genAIProductComparisonFeatures.sillage;
        }
        if ((i11 & 128) != 0) {
            str7 = genAIProductComparisonFeatures.occasionSuitability;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return genAIProductComparisonFeatures.copy(str, genAIProductComparisonRating, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenAIProductComparisonRating getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIntensity() {
        return this.intensity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFragranceNotes() {
        return this.fragranceNotes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScentFamily() {
        return this.scentFamily;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLongevity() {
        return this.longevity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSillage() {
        return this.sillage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOccasionSuitability() {
        return this.occasionSuitability;
    }

    public final GenAIProductComparisonFeatures copy(String pricePerUnit, GenAIProductComparisonRating rating, String intensity, String fragranceNotes, String scentFamily, String longevity, String sillage, String occasionSuitability) {
        return new GenAIProductComparisonFeatures(pricePerUnit, rating, intensity, fragranceNotes, scentFamily, longevity, sillage, occasionSuitability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenAIProductComparisonFeatures)) {
            return false;
        }
        GenAIProductComparisonFeatures genAIProductComparisonFeatures = (GenAIProductComparisonFeatures) other;
        return s.e(this.pricePerUnit, genAIProductComparisonFeatures.pricePerUnit) && s.e(this.rating, genAIProductComparisonFeatures.rating) && s.e(this.intensity, genAIProductComparisonFeatures.intensity) && s.e(this.fragranceNotes, genAIProductComparisonFeatures.fragranceNotes) && s.e(this.scentFamily, genAIProductComparisonFeatures.scentFamily) && s.e(this.longevity, genAIProductComparisonFeatures.longevity) && s.e(this.sillage, genAIProductComparisonFeatures.sillage) && s.e(this.occasionSuitability, genAIProductComparisonFeatures.occasionSuitability);
    }

    public final String getFragranceNotes() {
        return this.fragranceNotes;
    }

    public final String getIntensity() {
        return this.intensity;
    }

    public final String getLongevity() {
        return this.longevity;
    }

    public final String getOccasionSuitability() {
        return this.occasionSuitability;
    }

    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final GenAIProductComparisonRating getRating() {
        return this.rating;
    }

    public final String getScentFamily() {
        return this.scentFamily;
    }

    public final String getSillage() {
        return this.sillage;
    }

    public int hashCode() {
        String str = this.pricePerUnit;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GenAIProductComparisonRating genAIProductComparisonRating = this.rating;
        int iHashCode2 = (iHashCode + (genAIProductComparisonRating == null ? 0 : genAIProductComparisonRating.hashCode())) * 31;
        String str2 = this.intensity;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fragranceNotes;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scentFamily;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.longevity;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sillage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.occasionSuitability;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "GenAIProductComparisonFeatures(pricePerUnit=" + this.pricePerUnit + ", rating=" + this.rating + ", intensity=" + this.intensity + ", fragranceNotes=" + this.fragranceNotes + ", scentFamily=" + this.scentFamily + ", longevity=" + this.longevity + ", sillage=" + this.sillage + ", occasionSuitability=" + this.occasionSuitability + ')';
    }
}
