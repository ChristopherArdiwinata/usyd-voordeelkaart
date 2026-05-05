package com.ovolab.asw.consumer2.network.model.address;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AddressSuggestionResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR \u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionNeighborhoodsResponse;", "", "city", "", "country", "district", "language", "neighborhoods", "", "province", "region", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getDistrict", "getLanguage", "getNeighborhoods", "()Ljava/util/List;", "getProvince", "getRegion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressSuggestionNeighborhoodsResponse {

    @SerializedName("city")
    private final String city;

    @SerializedName("country")
    private final String country;

    @SerializedName("district")
    private final String district;

    @SerializedName("language")
    private final String language;

    @SerializedName("neighborhoods")
    private final List<String> neighborhoods;

    @SerializedName("province")
    private final String province;

    @SerializedName("region")
    private final String region;

    public AddressSuggestionNeighborhoodsResponse(String str, String str2, String str3, String str4, List<String> list, String str5, String str6) {
        this.city = str;
        this.country = str2;
        this.district = str3;
        this.language = str4;
        this.neighborhoods = list;
        this.province = str5;
        this.region = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressSuggestionNeighborhoodsResponse copy$default(AddressSuggestionNeighborhoodsResponse addressSuggestionNeighborhoodsResponse, String str, String str2, String str3, String str4, List list, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addressSuggestionNeighborhoodsResponse.city;
        }
        if ((i11 & 2) != 0) {
            str2 = addressSuggestionNeighborhoodsResponse.country;
        }
        if ((i11 & 4) != 0) {
            str3 = addressSuggestionNeighborhoodsResponse.district;
        }
        if ((i11 & 8) != 0) {
            str4 = addressSuggestionNeighborhoodsResponse.language;
        }
        if ((i11 & 16) != 0) {
            list = addressSuggestionNeighborhoodsResponse.neighborhoods;
        }
        if ((i11 & 32) != 0) {
            str5 = addressSuggestionNeighborhoodsResponse.province;
        }
        if ((i11 & 64) != 0) {
            str6 = addressSuggestionNeighborhoodsResponse.region;
        }
        String str7 = str5;
        String str8 = str6;
        List list2 = list;
        String str9 = str3;
        return addressSuggestionNeighborhoodsResponse.copy(str, str2, str9, str4, list2, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDistrict() {
        return this.district;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final List<String> component5() {
        return this.neighborhoods;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public final AddressSuggestionNeighborhoodsResponse copy(String city, String country, String district, String language, List<String> neighborhoods, String province, String region) {
        return new AddressSuggestionNeighborhoodsResponse(city, country, district, language, neighborhoods, province, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressSuggestionNeighborhoodsResponse)) {
            return false;
        }
        AddressSuggestionNeighborhoodsResponse addressSuggestionNeighborhoodsResponse = (AddressSuggestionNeighborhoodsResponse) other;
        return s.e(this.city, addressSuggestionNeighborhoodsResponse.city) && s.e(this.country, addressSuggestionNeighborhoodsResponse.country) && s.e(this.district, addressSuggestionNeighborhoodsResponse.district) && s.e(this.language, addressSuggestionNeighborhoodsResponse.language) && s.e(this.neighborhoods, addressSuggestionNeighborhoodsResponse.neighborhoods) && s.e(this.province, addressSuggestionNeighborhoodsResponse.province) && s.e(this.region, addressSuggestionNeighborhoodsResponse.region);
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDistrict() {
        return this.district;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final List<String> getNeighborhoods() {
        return this.neighborhoods;
    }

    public final String getProvince() {
        return this.province;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.country;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.district;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.language;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.neighborhoods;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.province;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.region;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "AddressSuggestionNeighborhoodsResponse(city=" + this.city + ", country=" + this.country + ", district=" + this.district + ", language=" + this.language + ", neighborhoods=" + this.neighborhoods + ", province=" + this.province + ", region=" + this.region + ')';
    }
}
