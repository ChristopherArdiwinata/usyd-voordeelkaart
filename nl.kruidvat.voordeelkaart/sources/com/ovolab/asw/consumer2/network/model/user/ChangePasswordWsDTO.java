package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ChangePasswordWsDTO.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/ChangePasswordWsDTO;", "Landroid/os/Parcelable;", "", "newPassword", "newPasswordCheck", "oldPassword", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/ChangePasswordWsDTO;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNewPassword", "getNewPasswordCheck", "getOldPassword", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ChangePasswordWsDTO implements Parcelable {
    public static final Parcelable.Creator<ChangePasswordWsDTO> CREATOR = new Creator();

    @SerializedName("newPassword")
    private final String newPassword;

    @SerializedName("newPasswordCheck")
    private final String newPasswordCheck;

    @SerializedName("oldPassword")
    private final String oldPassword;

    /* JADX INFO: compiled from: ChangePasswordWsDTO.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ChangePasswordWsDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChangePasswordWsDTO createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ChangePasswordWsDTO(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ChangePasswordWsDTO[] newArray(int i11) {
            return new ChangePasswordWsDTO[i11];
        }
    }

    public ChangePasswordWsDTO(String newPassword, String newPasswordCheck, String oldPassword) {
        s.i(newPassword, "newPassword");
        s.i(newPasswordCheck, "newPasswordCheck");
        s.i(oldPassword, "oldPassword");
        this.newPassword = newPassword;
        this.newPasswordCheck = newPasswordCheck;
        this.oldPassword = oldPassword;
    }

    public static /* synthetic */ ChangePasswordWsDTO copy$default(ChangePasswordWsDTO changePasswordWsDTO, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = changePasswordWsDTO.newPassword;
        }
        if ((i11 & 2) != 0) {
            str2 = changePasswordWsDTO.newPasswordCheck;
        }
        if ((i11 & 4) != 0) {
            str3 = changePasswordWsDTO.oldPassword;
        }
        return changePasswordWsDTO.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNewPassword() {
        return this.newPassword;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewPasswordCheck() {
        return this.newPasswordCheck;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOldPassword() {
        return this.oldPassword;
    }

    public final ChangePasswordWsDTO copy(String newPassword, String newPasswordCheck, String oldPassword) {
        s.i(newPassword, "newPassword");
        s.i(newPasswordCheck, "newPasswordCheck");
        s.i(oldPassword, "oldPassword");
        return new ChangePasswordWsDTO(newPassword, newPasswordCheck, oldPassword);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePasswordWsDTO)) {
            return false;
        }
        ChangePasswordWsDTO changePasswordWsDTO = (ChangePasswordWsDTO) other;
        return s.e(this.newPassword, changePasswordWsDTO.newPassword) && s.e(this.newPasswordCheck, changePasswordWsDTO.newPasswordCheck) && s.e(this.oldPassword, changePasswordWsDTO.oldPassword);
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final String getNewPasswordCheck() {
        return this.newPasswordCheck;
    }

    public final String getOldPassword() {
        return this.oldPassword;
    }

    public int hashCode() {
        return (((this.newPassword.hashCode() * 31) + this.newPasswordCheck.hashCode()) * 31) + this.oldPassword.hashCode();
    }

    public String toString() {
        return "ChangePasswordWsDTO(newPassword=" + this.newPassword + ", newPasswordCheck=" + this.newPasswordCheck + ", oldPassword=" + this.oldPassword + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.newPassword);
        dest.writeString(this.newPasswordCheck);
        dest.writeString(this.oldPassword);
    }
}
