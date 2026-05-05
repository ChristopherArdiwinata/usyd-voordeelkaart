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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionDistrictsResponse;", "", "city", "", "districts", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCity", "()Ljava/lang/String;", "getDistricts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressSuggestionDistrictsResponse {

    @SerializedName("cities")
    private final String city;

    @SerializedName("districts")
    private final List<String> districts;

    public AddressSuggestionDistrictsResponse(String str, List<String> list) {
        this.city = str;
        this.districts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressSuggestionDistrictsResponse copy$default(AddressSuggestionDistrictsResponse addressSuggestionDistrictsResponse, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = addressSuggestionDistrictsResponse.city;
        }
        if ((i11 & 2) != 0) {
            list = addressSuggestionDistrictsResponse.districts;
        }
        return addressSuggestionDistrictsResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    public final List<String> component2() {
        return this.districts;
    }

    public final AddressSuggestionDistrictsResponse copy(String city, List<String> districts) {
        return new AddressSuggestionDistrictsResponse(city, districts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressSuggestionDistrictsResponse)) {
            return false;
        }
        AddressSuggestionDistrictsResponse addressSuggestionDistrictsResponse = (AddressSuggestionDistrictsResponse) other;
        return s.e(this.city, addressSuggestionDistrictsResponse.city) && s.e(this.districts, addressSuggestionDistrictsResponse.districts);
    }

    public final String getCity() {
        return this.city;
    }

    public final List<String> getDistricts() {
        return this.districts;
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.districts;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AddressSuggestionDistrictsResponse(city=" + this.city + ", districts=" + this.districts + ')';
    }
}
