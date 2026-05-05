package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeactivateCustomerForm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;", "Landroid/os/Parcelable;", "", "terminationReason", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTerminationReason", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeactivateCustomerForm implements Parcelable {
    public static final Parcelable.Creator<DeactivateCustomerForm> CREATOR = new Creator();

    @SerializedName("terminationReason")
    private final String terminationReason;

    /* JADX INFO: compiled from: DeactivateCustomerForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeactivateCustomerForm> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeactivateCustomerForm createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new DeactivateCustomerForm(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeactivateCustomerForm[] newArray(int i11) {
            return new DeactivateCustomerForm[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeactivateCustomerForm() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DeactivateCustomerForm copy$default(DeactivateCustomerForm deactivateCustomerForm, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deactivateCustomerForm.terminationReason;
        }
        return deactivateCustomerForm.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTerminationReason() {
        return this.terminationReason;
    }

    public final DeactivateCustomerForm copy(String terminationReason) {
        s.i(terminationReason, "terminationReason");
        return new DeactivateCustomerForm(terminationReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeactivateCustomerForm) && s.e(this.terminationReason, ((DeactivateCustomerForm) other).terminationReason);
    }

    public final String getTerminationReason() {
        return this.terminationReason;
    }

    public int hashCode() {
        return this.terminationReason.hashCode();
    }

    public String toString() {
        return "DeactivateCustomerForm(terminationReason=" + this.terminationReason + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.terminationReason);
    }

    public DeactivateCustomerForm(String terminationReason) {
        s.i(terminationReason, "terminationReason");
        this.terminationReason = terminationReason;
    }

    public /* synthetic */ DeactivateCustomerForm(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "CUSTOMER_SUPPORT" : str);
    }
}
