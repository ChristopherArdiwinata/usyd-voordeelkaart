package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PreferencesInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJR\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0018J\u0010\u0010#\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b#\u0010\u0016J\u001a\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001aR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001f¨\u00061"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "Landroid/os/Parcelable;", "", "communicationMethod", "", "dismissedBirthDatePopup", "", "Lcom/ovolab/asw/consumer2/network/model/user/Interest;", "interests", "newsletter", "Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "receiveOffers", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/util/List;", "component4", "component5", "()Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;)Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCommunicationMethod", "Ljava/lang/Boolean;", "getDismissedBirthDatePopup", "Ljava/util/List;", "getInterests", "getNewsletter", "Lcom/ovolab/asw/consumer2/network/model/user/OfferFrequency;", "getReceiveOffers", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PreferencesInformation implements Parcelable {
    public static final Parcelable.Creator<PreferencesInformation> CREATOR = new Creator();

    @SerializedName("communicationMethod")
    private final String communicationMethod;

    @SerializedName("dismissedBirthDatePopup")
    private final Boolean dismissedBirthDatePopup;

    @SerializedName("interests")
    private final List<Interest> interests;

    @SerializedName("newsletter")
    private final Boolean newsletter;

    @SerializedName("receiveOffers")
    private final OfferFrequency receiveOffers;

    /* JADX INFO: compiled from: PreferencesInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PreferencesInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PreferencesInformation createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Interest.CREATOR.createFromParcel(parcel));
                }
            }
            return new PreferencesInformation(string, boolValueOf, arrayList, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? OfferFrequency.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PreferencesInformation[] newArray(int i11) {
            return new PreferencesInformation[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreferencesInformation(String str, Boolean bool, List<? extends Interest> list, Boolean bool2, OfferFrequency offerFrequency) {
        this.communicationMethod = str;
        this.dismissedBirthDatePopup = bool;
        this.interests = list;
        this.newsletter = bool2;
        this.receiveOffers = offerFrequency;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferencesInformation copy$default(PreferencesInformation preferencesInformation, String str, Boolean bool, List list, Boolean bool2, OfferFrequency offerFrequency, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = preferencesInformation.communicationMethod;
        }
        if ((i11 & 2) != 0) {
            bool = preferencesInformation.dismissedBirthDatePopup;
        }
        if ((i11 & 4) != 0) {
            list = preferencesInformation.interests;
        }
        if ((i11 & 8) != 0) {
            bool2 = preferencesInformation.newsletter;
        }
        if ((i11 & 16) != 0) {
            offerFrequency = preferencesInformation.receiveOffers;
        }
        OfferFrequency offerFrequency2 = offerFrequency;
        List list2 = list;
        return preferencesInformation.copy(str, bool, list2, bool2, offerFrequency2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCommunicationMethod() {
        return this.communicationMethod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getDismissedBirthDatePopup() {
        return this.dismissedBirthDatePopup;
    }

    public final List<Interest> component3() {
        return this.interests;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getNewsletter() {
        return this.newsletter;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferFrequency getReceiveOffers() {
        return this.receiveOffers;
    }

    public final PreferencesInformation copy(String communicationMethod, Boolean dismissedBirthDatePopup, List<? extends Interest> interests, Boolean newsletter, OfferFrequency receiveOffers) {
        return new PreferencesInformation(communicationMethod, dismissedBirthDatePopup, interests, newsletter, receiveOffers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferencesInformation)) {
            return false;
        }
        PreferencesInformation preferencesInformation = (PreferencesInformation) other;
        return s.e(this.communicationMethod, preferencesInformation.communicationMethod) && s.e(this.dismissedBirthDatePopup, preferencesInformation.dismissedBirthDatePopup) && s.e(this.interests, preferencesInformation.interests) && s.e(this.newsletter, preferencesInformation.newsletter) && this.receiveOffers == preferencesInformation.receiveOffers;
    }

    public final String getCommunicationMethod() {
        return this.communicationMethod;
    }

    public final Boolean getDismissedBirthDatePopup() {
        return this.dismissedBirthDatePopup;
    }

    public final List<Interest> getInterests() {
        return this.interests;
    }

    public final Boolean getNewsletter() {
        return this.newsletter;
    }

    public final OfferFrequency getReceiveOffers() {
        return this.receiveOffers;
    }

    public int hashCode() {
        String str = this.communicationMethod;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.dismissedBirthDatePopup;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Interest> list = this.interests;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.newsletter;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        OfferFrequency offerFrequency = this.receiveOffers;
        return iHashCode4 + (offerFrequency != null ? offerFrequency.hashCode() : 0);
    }

    public String toString() {
        return "PreferencesInformation(communicationMethod=" + this.communicationMethod + ", dismissedBirthDatePopup=" + this.dismissedBirthDatePopup + ", interests=" + this.interests + ", newsletter=" + this.newsletter + ", receiveOffers=" + this.receiveOffers + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.communicationMethod);
        Boolean bool = this.dismissedBirthDatePopup;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<Interest> list = this.interests;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Interest> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool2 = this.newsletter;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        OfferFrequency offerFrequency = this.receiveOffers;
        if (offerFrequency == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offerFrequency.writeToParcel(dest, flags);
        }
    }
}
