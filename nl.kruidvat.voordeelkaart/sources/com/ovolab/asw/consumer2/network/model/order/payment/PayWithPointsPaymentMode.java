package com.ovolab.asw.consumer2.network.model.order.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PayWithPointsPaymentMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0018\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010#J\u0012\u0010*\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0094\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b.\u0010 J\u0010\u0010/\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b/\u0010\u001cJ\u001a\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b8\u0010 R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b;\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b>\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b?\u0010\u001eR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b@\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bB\u0010+¨\u0006C"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsPaymentMode;", "Landroid/os/Parcelable;", "", "active", "", "code", OTUXParamsKeys.OT_UX_DESCRIPTION, "", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "entries", "integrationType", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "logo", "name", "onlinePayment", "Lcom/ovolab/asw/consumer2/network/model/Price;", "paymentModeValues", "", "position", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component7", "component8", "component9", "component10", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsPaymentMode;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getActive", "Ljava/lang/String;", "getCode", "getDescription", "Ljava/util/List;", "getEntries", "getIntegrationType", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getLogo", "getName", "getOnlinePayment", "getPaymentModeValues", "Ljava/lang/Integer;", "getPosition", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PayWithPointsPaymentMode implements Parcelable {
    public static final Parcelable.Creator<PayWithPointsPaymentMode> CREATOR = new Creator();

    @SerializedName("active")
    private final Boolean active;

    @SerializedName("code")
    private final String code;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("entries")
    private final List<PayWithPointsEntry> entries;

    @SerializedName("integrationType")
    private final String integrationType;

    @SerializedName("logo")
    private final ImageResource logo;

    @SerializedName("name")
    private final String name;

    @SerializedName("onlinePayment")
    private final Boolean onlinePayment;

    @SerializedName("paymentModeValues")
    private final List<Price> paymentModeValues;

    @SerializedName("position")
    private final Integer position;

    /* JADX INFO: compiled from: PayWithPointsPaymentMode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PayWithPointsPaymentMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithPointsPaymentMode createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList3.add(PayWithPointsEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList3;
            }
            String string3 = parcel.readString();
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList4.add(Price.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList4;
            }
            return new PayWithPointsPaymentMode(boolValueOf, string, string2, arrayList, string3, imageResourceCreateFromParcel, string4, boolValueOf2, arrayList2, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayWithPointsPaymentMode[] newArray(int i11) {
            return new PayWithPointsPaymentMode[i11];
        }
    }

    public PayWithPointsPaymentMode(Boolean bool, String str, String str2, List<PayWithPointsEntry> list, String str3, ImageResource imageResource, String str4, Boolean bool2, List<Price> list2, Integer num) {
        this.active = bool;
        this.code = str;
        this.description = str2;
        this.entries = list;
        this.integrationType = str3;
        this.logo = imageResource;
        this.name = str4;
        this.onlinePayment = bool2;
        this.paymentModeValues = list2;
        this.position = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayWithPointsPaymentMode copy$default(PayWithPointsPaymentMode payWithPointsPaymentMode, Boolean bool, String str, String str2, List list, String str3, ImageResource imageResource, String str4, Boolean bool2, List list2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = payWithPointsPaymentMode.active;
        }
        if ((i11 & 2) != 0) {
            str = payWithPointsPaymentMode.code;
        }
        if ((i11 & 4) != 0) {
            str2 = payWithPointsPaymentMode.description;
        }
        if ((i11 & 8) != 0) {
            list = payWithPointsPaymentMode.entries;
        }
        if ((i11 & 16) != 0) {
            str3 = payWithPointsPaymentMode.integrationType;
        }
        if ((i11 & 32) != 0) {
            imageResource = payWithPointsPaymentMode.logo;
        }
        if ((i11 & 64) != 0) {
            str4 = payWithPointsPaymentMode.name;
        }
        if ((i11 & 128) != 0) {
            bool2 = payWithPointsPaymentMode.onlinePayment;
        }
        if ((i11 & 256) != 0) {
            list2 = payWithPointsPaymentMode.paymentModeValues;
        }
        if ((i11 & 512) != 0) {
            num = payWithPointsPaymentMode.position;
        }
        List list3 = list2;
        Integer num2 = num;
        String str5 = str4;
        Boolean bool3 = bool2;
        String str6 = str3;
        ImageResource imageResource2 = imageResource;
        return payWithPointsPaymentMode.copy(bool, str, str2, list, str6, imageResource2, str5, bool3, list3, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<PayWithPointsEntry> component4() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIntegrationType() {
        return this.integrationType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageResource getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getOnlinePayment() {
        return this.onlinePayment;
    }

    public final List<Price> component9() {
        return this.paymentModeValues;
    }

    public final PayWithPointsPaymentMode copy(Boolean active, String code, String description, List<PayWithPointsEntry> entries, String integrationType, ImageResource logo, String name, Boolean onlinePayment, List<Price> paymentModeValues, Integer position) {
        return new PayWithPointsPaymentMode(active, code, description, entries, integrationType, logo, name, onlinePayment, paymentModeValues, position);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayWithPointsPaymentMode)) {
            return false;
        }
        PayWithPointsPaymentMode payWithPointsPaymentMode = (PayWithPointsPaymentMode) other;
        return s.e(this.active, payWithPointsPaymentMode.active) && s.e(this.code, payWithPointsPaymentMode.code) && s.e(this.description, payWithPointsPaymentMode.description) && s.e(this.entries, payWithPointsPaymentMode.entries) && s.e(this.integrationType, payWithPointsPaymentMode.integrationType) && s.e(this.logo, payWithPointsPaymentMode.logo) && s.e(this.name, payWithPointsPaymentMode.name) && s.e(this.onlinePayment, payWithPointsPaymentMode.onlinePayment) && s.e(this.paymentModeValues, payWithPointsPaymentMode.paymentModeValues) && s.e(this.position, payWithPointsPaymentMode.position);
    }

    public final Boolean getActive() {
        return this.active;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<PayWithPointsEntry> getEntries() {
        return this.entries;
    }

    public final String getIntegrationType() {
        return this.integrationType;
    }

    public final ImageResource getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOnlinePayment() {
        return this.onlinePayment;
    }

    public final List<Price> getPaymentModeValues() {
        return this.paymentModeValues;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public int hashCode() {
        Boolean bool = this.active;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PayWithPointsEntry> list = this.entries;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.integrationType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageResource imageResource = this.logo;
        int iHashCode6 = (iHashCode5 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.onlinePayment;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Price> list2 = this.paymentModeValues;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.position;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PayWithPointsPaymentMode(active=" + this.active + ", code=" + this.code + ", description=" + this.description + ", entries=" + this.entries + ", integrationType=" + this.integrationType + ", logo=" + this.logo + ", name=" + this.name + ", onlinePayment=" + this.onlinePayment + ", paymentModeValues=" + this.paymentModeValues + ", position=" + this.position + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.active;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.code);
        dest.writeString(this.description);
        List<PayWithPointsEntry> list = this.entries;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PayWithPointsEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.integrationType);
        ImageResource imageResource = this.logo;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        Boolean bool2 = this.onlinePayment;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<Price> list2 = this.paymentModeValues;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Price> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.position;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
