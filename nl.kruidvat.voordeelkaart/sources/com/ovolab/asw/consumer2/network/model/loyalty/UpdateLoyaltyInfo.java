package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UpdateLoyaltyInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/UpdateLoyaltyInfo;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "loyaltyEnrollment", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "loyaltyInformation", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;)Lcom/ovolab/asw/consumer2/network/model/loyalty/UpdateLoyaltyInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyEnrollment;", "getLoyaltyEnrollment", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "getLoyaltyInformation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class UpdateLoyaltyInfo implements Parcelable {
    public static final Parcelable.Creator<UpdateLoyaltyInfo> CREATOR = new Creator();
    private final LoyaltyEnrollment loyaltyEnrollment;
    private final LoyaltyInformation loyaltyInformation;

    /* JADX INFO: compiled from: UpdateLoyaltyInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<UpdateLoyaltyInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpdateLoyaltyInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new UpdateLoyaltyInfo(parcel.readInt() == 0 ? null : LoyaltyEnrollment.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? LoyaltyInformation.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpdateLoyaltyInfo[] newArray(int i11) {
            return new UpdateLoyaltyInfo[i11];
        }
    }

    public UpdateLoyaltyInfo(LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation) {
        this.loyaltyEnrollment = loyaltyEnrollment;
        this.loyaltyInformation = loyaltyInformation;
    }

    public static /* synthetic */ UpdateLoyaltyInfo copy$default(UpdateLoyaltyInfo updateLoyaltyInfo, LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            loyaltyEnrollment = updateLoyaltyInfo.loyaltyEnrollment;
        }
        if ((i11 & 2) != 0) {
            loyaltyInformation = updateLoyaltyInfo.loyaltyInformation;
        }
        return updateLoyaltyInfo.copy(loyaltyEnrollment, loyaltyInformation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LoyaltyEnrollment getLoyaltyEnrollment() {
        return this.loyaltyEnrollment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    public final UpdateLoyaltyInfo copy(LoyaltyEnrollment loyaltyEnrollment, LoyaltyInformation loyaltyInformation) {
        return new UpdateLoyaltyInfo(loyaltyEnrollment, loyaltyInformation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateLoyaltyInfo)) {
            return false;
        }
        UpdateLoyaltyInfo updateLoyaltyInfo = (UpdateLoyaltyInfo) other;
        return s.e(this.loyaltyEnrollment, updateLoyaltyInfo.loyaltyEnrollment) && s.e(this.loyaltyInformation, updateLoyaltyInfo.loyaltyInformation);
    }

    public final LoyaltyEnrollment getLoyaltyEnrollment() {
        return this.loyaltyEnrollment;
    }

    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    public int hashCode() {
        LoyaltyEnrollment loyaltyEnrollment = this.loyaltyEnrollment;
        int iHashCode = (loyaltyEnrollment == null ? 0 : loyaltyEnrollment.hashCode()) * 31;
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        return iHashCode + (loyaltyInformation != null ? loyaltyInformation.hashCode() : 0);
    }

    public String toString() {
        return "UpdateLoyaltyInfo(loyaltyEnrollment=" + this.loyaltyEnrollment + ", loyaltyInformation=" + this.loyaltyInformation + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        LoyaltyEnrollment loyaltyEnrollment = this.loyaltyEnrollment;
        if (loyaltyEnrollment == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loyaltyEnrollment.writeToParcel(dest, flags);
        }
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        if (loyaltyInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loyaltyInformation.writeToParcel(dest, flags);
        }
    }
}
