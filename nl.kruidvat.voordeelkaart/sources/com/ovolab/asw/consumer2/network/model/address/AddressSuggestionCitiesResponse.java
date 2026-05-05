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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestionCitiesResponse;", "", "cities", "", "", "<init>", "(Ljava/util/List;)V", "getCities", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressSuggestionCitiesResponse {

    @SerializedName("cities")
    private final List<String> cities;

    public AddressSuggestionCitiesResponse(List<String> list) {
        this.cities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressSuggestionCitiesResponse copy$default(AddressSuggestionCitiesResponse addressSuggestionCitiesResponse, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = addressSuggestionCitiesResponse.cities;
        }
        return addressSuggestionCitiesResponse.copy(list);
    }

    public final List<String> component1() {
        return this.cities;
    }

    public final AddressSuggestionCitiesResponse copy(List<String> cities) {
        return new AddressSuggestionCitiesResponse(cities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AddressSuggestionCitiesResponse) && s.e(this.cities, ((AddressSuggestionCitiesResponse) other).cities);
    }

    public final List<String> getCities() {
        return this.cities;
    }

    public int hashCode() {
        List<String> list = this.cities;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "AddressSuggestionCitiesResponse(cities=" + this.cities + ')';
    }
}
