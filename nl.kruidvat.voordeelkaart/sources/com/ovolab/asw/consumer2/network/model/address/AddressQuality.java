package com.ovolab.asw.consumer2.network.model.address;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AddressQuality.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0014¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;", "qualityCode", "", "manualSkipVerification", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;", "component2", "()Ljava/lang/Boolean;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;", "getQualityCode", "Ljava/lang/Boolean;", "getManualSkipVerification", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AddressQuality implements Parcelable {
    public static final Parcelable.Creator<AddressQuality> CREATOR = new Creator();

    @SerializedName("manualSkipVerification")
    private final Boolean manualSkipVerification;

    @SerializedName("addressQualityCode")
    private final AddressQualityCode qualityCode;

    /* JADX INFO: compiled from: AddressQuality.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AddressQuality> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressQuality createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Boolean boolValueOf = null;
            AddressQualityCode addressQualityCodeCreateFromParcel = parcel.readInt() == 0 ? null : AddressQualityCode.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AddressQuality(addressQualityCodeCreateFromParcel, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressQuality[] newArray(int i11) {
            return new AddressQuality[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddressQuality() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AddressQuality copy$default(AddressQuality addressQuality, AddressQualityCode addressQualityCode, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            addressQualityCode = addressQuality.qualityCode;
        }
        if ((i11 & 2) != 0) {
            bool = addressQuality.manualSkipVerification;
        }
        return addressQuality.copy(addressQualityCode, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AddressQualityCode getQualityCode() {
        return this.qualityCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getManualSkipVerification() {
        return this.manualSkipVerification;
    }

    public final AddressQuality copy(AddressQualityCode qualityCode, Boolean manualSkipVerification) {
        return new AddressQuality(qualityCode, manualSkipVerification);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressQuality)) {
            return false;
        }
        AddressQuality addressQuality = (AddressQuality) other;
        return this.qualityCode == addressQuality.qualityCode && s.e(this.manualSkipVerification, addressQuality.manualSkipVerification);
    }

    public final Boolean getManualSkipVerification() {
        return this.manualSkipVerification;
    }

    public final AddressQualityCode getQualityCode() {
        return this.qualityCode;
    }

    public int hashCode() {
        AddressQualityCode addressQualityCode = this.qualityCode;
        int iHashCode = (addressQualityCode == null ? 0 : addressQualityCode.hashCode()) * 31;
        Boolean bool = this.manualSkipVerification;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "AddressQuality(qualityCode=" + this.qualityCode + ", manualSkipVerification=" + this.manualSkipVerification + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        AddressQualityCode addressQualityCode = this.qualityCode;
        if (addressQualityCode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            addressQualityCode.writeToParcel(dest, flags);
        }
        Boolean bool = this.manualSkipVerification;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public AddressQuality(AddressQualityCode addressQualityCode, Boolean bool) {
        this.qualityCode = addressQualityCode;
        this.manualSkipVerification = bool;
    }

    public /* synthetic */ AddressQuality(AddressQualityCode addressQualityCode, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : addressQualityCode, (i11 & 2) != 0 ? null : bool);
    }
}
