package com.ovolab.asw.consumer2.network.model.address;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/SuggestionDecision;", "decision", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "errors", "", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "suggestedAddresses", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/SuggestionDecision;Lcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/SuggestionDecision;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "component3", "()Ljava/util/List;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/SuggestionDecision;Lcom/ovolab/asw/consumer2/network/model/error/ApiError;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/address/AddressSuggestion;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/SuggestionDecision;", "getDecision", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getErrors", "Ljava/util/List;", "getSuggestedAddresses", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressSuggestion implements Parcelable {
    public static final Parcelable.Creator<AddressSuggestion> CREATOR = new Creator();

    @SerializedName("decision")
    private final SuggestionDecision decision;

    @SerializedName("errors")
    private final ApiError errors;

    @SerializedName("suggestedAddresses")
    private final List<Address> suggestedAddresses;

    /* JADX INFO: compiled from: Address.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AddressSuggestion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressSuggestion createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            SuggestionDecision suggestionDecisionCreateFromParcel = parcel.readInt() == 0 ? null : SuggestionDecision.CREATOR.createFromParcel(parcel);
            ApiError apiErrorCreateFromParcel = parcel.readInt() == 0 ? null : ApiError.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(Address.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new AddressSuggestion(suggestionDecisionCreateFromParcel, apiErrorCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressSuggestion[] newArray(int i11) {
            return new AddressSuggestion[i11];
        }
    }

    public AddressSuggestion() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressSuggestion copy$default(AddressSuggestion addressSuggestion, SuggestionDecision suggestionDecision, ApiError apiError, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            suggestionDecision = addressSuggestion.decision;
        }
        if ((i11 & 2) != 0) {
            apiError = addressSuggestion.errors;
        }
        if ((i11 & 4) != 0) {
            list = addressSuggestion.suggestedAddresses;
        }
        return addressSuggestion.copy(suggestionDecision, apiError, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SuggestionDecision getDecision() {
        return this.decision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ApiError getErrors() {
        return this.errors;
    }

    public final List<Address> component3() {
        return this.suggestedAddresses;
    }

    public final AddressSuggestion copy(SuggestionDecision decision, ApiError errors, List<Address> suggestedAddresses) {
        return new AddressSuggestion(decision, errors, suggestedAddresses);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressSuggestion)) {
            return false;
        }
        AddressSuggestion addressSuggestion = (AddressSuggestion) other;
        return this.decision == addressSuggestion.decision && s.e(this.errors, addressSuggestion.errors) && s.e(this.suggestedAddresses, addressSuggestion.suggestedAddresses);
    }

    public final SuggestionDecision getDecision() {
        return this.decision;
    }

    public final ApiError getErrors() {
        return this.errors;
    }

    public final List<Address> getSuggestedAddresses() {
        return this.suggestedAddresses;
    }

    public int hashCode() {
        SuggestionDecision suggestionDecision = this.decision;
        int iHashCode = (suggestionDecision == null ? 0 : suggestionDecision.hashCode()) * 31;
        ApiError apiError = this.errors;
        int iHashCode2 = (iHashCode + (apiError == null ? 0 : apiError.hashCode())) * 31;
        List<Address> list = this.suggestedAddresses;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AddressSuggestion(decision=" + this.decision + ", errors=" + this.errors + ", suggestedAddresses=" + this.suggestedAddresses + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        SuggestionDecision suggestionDecision = this.decision;
        if (suggestionDecision == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            suggestionDecision.writeToParcel(dest, flags);
        }
        ApiError apiError = this.errors;
        if (apiError == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            apiError.writeToParcel(dest, flags);
        }
        List<Address> list = this.suggestedAddresses;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<Address> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public AddressSuggestion(SuggestionDecision suggestionDecision, ApiError apiError, List<Address> list) {
        this.decision = suggestionDecision;
        this.errors = apiError;
        this.suggestedAddresses = list;
    }

    public /* synthetic */ AddressSuggestion(SuggestionDecision suggestionDecision, ApiError apiError, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : suggestionDecision, (i11 & 2) != 0 ? null : apiError, (i11 & 4) != 0 ? null : list);
    }
}
