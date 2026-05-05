package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersonalInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u0017J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010\"J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010\"J\u0012\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010)J\u0082\u0001\u0010+\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b-\u0010\"R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\"R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b2\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b3\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b4\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b5\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b6\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b8\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b\u000e\u0010)¨\u00069"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/user/Child;", "children", "", "dateOfBirth", EContextPaymentMethod.FIRST_NAME, EContextPaymentMethod.LAST_NAME, "maritalStatus", "middleName", "pregnancyDueDate", "", "pregnant", "isBabyClubAllowed", "<init>", "([Lcom/ovolab/asw/consumer2/network/model/user/Child;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "()[Lcom/ovolab/asw/consumer2/network/model/user/Child;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "copy", "([Lcom/ovolab/asw/consumer2/network/model/user/Child;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "toString", "[Lcom/ovolab/asw/consumer2/network/model/user/Child;", "getChildren", "Ljava/lang/String;", "getDateOfBirth", "getFirstName", "getLastName", "getMaritalStatus", "getMiddleName", "getPregnancyDueDate", "Ljava/lang/Boolean;", "getPregnant", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PersonalInformation implements Parcelable {
    public static final Parcelable.Creator<PersonalInformation> CREATOR = new Creator();

    @SerializedName("children")
    private final Child[] children;

    @SerializedName("dateOfBirth")
    private final String dateOfBirth;

    @SerializedName(EContextPaymentMethod.FIRST_NAME)
    private final String firstName;

    @SerializedName("isBabyClubAllowed")
    private final Boolean isBabyClubAllowed;

    @SerializedName(EContextPaymentMethod.LAST_NAME)
    private final String lastName;

    @SerializedName("maritalStatus")
    private final String maritalStatus;

    @SerializedName("middleName")
    private final String middleName;

    @SerializedName("pregnancyDueDate")
    private final String pregnancyDueDate;

    @SerializedName("pregnant")
    private final Boolean pregnant;

    /* JADX INFO: compiled from: PersonalInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PersonalInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PersonalInformation createFromParcel(Parcel parcel) {
            Child[] childArr;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                childArr = null;
            } else {
                int i11 = parcel.readInt();
                Child[] childArr2 = new Child[i11];
                for (int i12 = 0; i12 != i11; i12++) {
                    childArr2[i12] = Child.CREATOR.createFromParcel(parcel);
                }
                childArr = childArr2;
            }
            return new PersonalInformation(childArr, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PersonalInformation[] newArray(int i11) {
            return new PersonalInformation[i11];
        }
    }

    public PersonalInformation(Child[] childArr, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2) {
        this.children = childArr;
        this.dateOfBirth = str;
        this.firstName = str2;
        this.lastName = str3;
        this.maritalStatus = str4;
        this.middleName = str5;
        this.pregnancyDueDate = str6;
        this.pregnant = bool;
        this.isBabyClubAllowed = bool2;
    }

    public static /* synthetic */ PersonalInformation copy$default(PersonalInformation personalInformation, Child[] childArr, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            childArr = personalInformation.children;
        }
        if ((i11 & 2) != 0) {
            str = personalInformation.dateOfBirth;
        }
        if ((i11 & 4) != 0) {
            str2 = personalInformation.firstName;
        }
        if ((i11 & 8) != 0) {
            str3 = personalInformation.lastName;
        }
        if ((i11 & 16) != 0) {
            str4 = personalInformation.maritalStatus;
        }
        if ((i11 & 32) != 0) {
            str5 = personalInformation.middleName;
        }
        if ((i11 & 64) != 0) {
            str6 = personalInformation.pregnancyDueDate;
        }
        if ((i11 & 128) != 0) {
            bool = personalInformation.pregnant;
        }
        if ((i11 & 256) != 0) {
            bool2 = personalInformation.isBabyClubAllowed;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return personalInformation.copy(childArr, str, str10, str3, str9, str7, str8, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Child[] getChildren() {
        return this.children;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaritalStatus() {
        return this.maritalStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPregnancyDueDate() {
        return this.pregnancyDueDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getPregnant() {
        return this.pregnant;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsBabyClubAllowed() {
        return this.isBabyClubAllowed;
    }

    public final PersonalInformation copy(Child[] children, String dateOfBirth, String firstName, String lastName, String maritalStatus, String middleName, String pregnancyDueDate, Boolean pregnant, Boolean isBabyClubAllowed) {
        return new PersonalInformation(children, dateOfBirth, firstName, lastName, maritalStatus, middleName, pregnancyDueDate, pregnant, isBabyClubAllowed);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!s.e(PersonalInformation.class, other != null ? other.getClass() : null)) {
            return false;
        }
        s.g(other, "null cannot be cast to non-null type com.ovolab.asw.consumer2.network.model.user.PersonalInformation");
        PersonalInformation personalInformation = (PersonalInformation) other;
        Child[] childArr = this.children;
        if (childArr != null) {
            Child[] childArr2 = personalInformation.children;
            if (childArr2 == null || !Arrays.equals(childArr, childArr2)) {
                return false;
            }
        } else if (personalInformation.children != null) {
            return false;
        }
        return s.e(this.dateOfBirth, personalInformation.dateOfBirth) && s.e(this.firstName, personalInformation.firstName) && s.e(this.lastName, personalInformation.lastName) && s.e(this.maritalStatus, personalInformation.maritalStatus) && s.e(this.middleName, personalInformation.middleName) && s.e(this.pregnancyDueDate, personalInformation.pregnancyDueDate) && s.e(this.pregnant, personalInformation.pregnant) && s.e(this.isBabyClubAllowed, personalInformation.isBabyClubAllowed);
    }

    public final Child[] getChildren() {
        return this.children;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getMaritalStatus() {
        return this.maritalStatus;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getPregnancyDueDate() {
        return this.pregnancyDueDate;
    }

    public final Boolean getPregnant() {
        return this.pregnant;
    }

    public int hashCode() {
        Child[] childArr = this.children;
        int iHashCode = (childArr != null ? Arrays.hashCode(childArr) : 0) * 31;
        String str = this.dateOfBirth;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.firstName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.lastName;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.maritalStatus;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.middleName;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.pregnancyDueDate;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Boolean bool = this.pregnant;
        int iHashCode8 = (iHashCode7 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.isBabyClubAllowed;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isBabyClubAllowed() {
        return this.isBabyClubAllowed;
    }

    public String toString() {
        return "PersonalInformation(children=" + Arrays.toString(this.children) + ", dateOfBirth=" + this.dateOfBirth + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", maritalStatus=" + this.maritalStatus + ", middleName=" + this.middleName + ", pregnancyDueDate=" + this.pregnancyDueDate + ", pregnant=" + this.pregnant + ", isBabyClubAllowed=" + this.isBabyClubAllowed + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Child[] childArr = this.children;
        if (childArr == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            int length = childArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                childArr[i11].writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.dateOfBirth);
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.maritalStatus);
        dest.writeString(this.middleName);
        dest.writeString(this.pregnancyDueDate);
        Boolean bool = this.pregnant;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isBabyClubAllowed;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }
}
