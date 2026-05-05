package com.ovolab.asw.consumer2.network.model.order.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PaymentMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\"J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b1\u00100J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b2\u0010-J°\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\"J\u0010\u00106\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b6\u0010 J\u001a\u00109\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b=\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010>\u001a\u0004\b?\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010@\u001a\u0004\bA\u0010'R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\bB\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\bC\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010D\u001a\u0004\bE\u0010+R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010-R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bH\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u00100R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010I\u001a\u0004\bK\u00100R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010F\u001a\u0004\bL\u0010-¨\u0006M"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "Landroid/os/Parcelable;", "", "code", OTUXParamsKeys.OT_UX_DESCRIPTION, "", "enabled", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "logo", "name", "onlinePayment", "", "position", "", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsEntry;", "entries", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMethod;", "paymentMethods", "", "maximumAllowedAmount", "minimumAllowedAmount", "Lcom/ovolab/asw/consumer2/network/model/order/payment/SupportedCountry;", "supportedBillingCountries", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Ljava/util/List;", "component9", "component10", "()Ljava/lang/Double;", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getDescription", "Ljava/lang/Boolean;", "getEnabled", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getLogo", "getName", "getOnlinePayment", "Ljava/lang/Integer;", "getPosition", "Ljava/util/List;", "getEntries", "getPaymentMethods", "Ljava/lang/Double;", "getMaximumAllowedAmount", "getMinimumAllowedAmount", "getSupportedBillingCountries", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PaymentMode implements Parcelable {
    public static final Parcelable.Creator<PaymentMode> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("enabled")
    private final Boolean enabled;

    @SerializedName("entries")
    private final List<PayWithPointsEntry> entries;

    @SerializedName("logo")
    private final ImageResource logo;

    @SerializedName("maximumAllowedAmount")
    private final Double maximumAllowedAmount;

    @SerializedName("minimumAllowedAmount")
    private final Double minimumAllowedAmount;

    @SerializedName("name")
    private final String name;

    @SerializedName("onlinePayment")
    private final Boolean onlinePayment;

    @SerializedName("paymentMethods")
    private final List<PaymentMethod> paymentMethods;

    @SerializedName("position")
    private final Integer position;

    @SerializedName("supportedBillingCountries")
    private final List<SupportedCountry> supportedBillingCountries;

    /* JADX INFO: compiled from: PaymentMode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PaymentMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentMode createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList4.add(PayWithPointsEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList4;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList5.add(PaymentMethod.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList5;
            }
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(SupportedCountry.CREATOR.createFromParcel(parcel));
                }
            }
            return new PaymentMode(string, string2, boolValueOf, imageResourceCreateFromParcel, string3, boolValueOf2, numValueOf, arrayList, arrayList2, dValueOf, dValueOf2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentMode[] newArray(int i11) {
            return new PaymentMode[i11];
        }
    }

    public PaymentMode(String code, String str, Boolean bool, ImageResource imageResource, String str2, Boolean bool2, Integer num, List<PayWithPointsEntry> list, List<PaymentMethod> list2, Double d11, Double d12, List<SupportedCountry> list3) {
        s.i(code, "code");
        this.code = code;
        this.description = str;
        this.enabled = bool;
        this.logo = imageResource;
        this.name = str2;
        this.onlinePayment = bool2;
        this.position = num;
        this.entries = list;
        this.paymentMethods = list2;
        this.maximumAllowedAmount = d11;
        this.minimumAllowedAmount = d12;
        this.supportedBillingCountries = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentMode copy$default(PaymentMode paymentMode, String str, String str2, Boolean bool, ImageResource imageResource, String str3, Boolean bool2, Integer num, List list, List list2, Double d11, Double d12, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paymentMode.code;
        }
        if ((i11 & 2) != 0) {
            str2 = paymentMode.description;
        }
        if ((i11 & 4) != 0) {
            bool = paymentMode.enabled;
        }
        if ((i11 & 8) != 0) {
            imageResource = paymentMode.logo;
        }
        if ((i11 & 16) != 0) {
            str3 = paymentMode.name;
        }
        if ((i11 & 32) != 0) {
            bool2 = paymentMode.onlinePayment;
        }
        if ((i11 & 64) != 0) {
            num = paymentMode.position;
        }
        if ((i11 & 128) != 0) {
            list = paymentMode.entries;
        }
        if ((i11 & 256) != 0) {
            list2 = paymentMode.paymentMethods;
        }
        if ((i11 & 512) != 0) {
            d11 = paymentMode.maximumAllowedAmount;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            d12 = paymentMode.minimumAllowedAmount;
        }
        if ((i11 & 2048) != 0) {
            list3 = paymentMode.supportedBillingCountries;
        }
        Double d13 = d12;
        List list4 = list3;
        List list5 = list2;
        Double d14 = d11;
        Integer num2 = num;
        List list6 = list;
        String str4 = str3;
        Boolean bool3 = bool2;
        return paymentMode.copy(str, str2, bool, imageResource, str4, bool3, num2, list6, list5, d14, d13, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getMaximumAllowedAmount() {
        return this.maximumAllowedAmount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getMinimumAllowedAmount() {
        return this.minimumAllowedAmount;
    }

    public final List<SupportedCountry> component12() {
        return this.supportedBillingCountries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageResource getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getOnlinePayment() {
        return this.onlinePayment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    public final List<PayWithPointsEntry> component8() {
        return this.entries;
    }

    public final List<PaymentMethod> component9() {
        return this.paymentMethods;
    }

    public final PaymentMode copy(String code, String description, Boolean enabled, ImageResource logo, String name, Boolean onlinePayment, Integer position, List<PayWithPointsEntry> entries, List<PaymentMethod> paymentMethods, Double maximumAllowedAmount, Double minimumAllowedAmount, List<SupportedCountry> supportedBillingCountries) {
        s.i(code, "code");
        return new PaymentMode(code, description, enabled, logo, name, onlinePayment, position, entries, paymentMethods, maximumAllowedAmount, minimumAllowedAmount, supportedBillingCountries);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMode)) {
            return false;
        }
        PaymentMode paymentMode = (PaymentMode) other;
        return s.e(this.code, paymentMode.code) && s.e(this.description, paymentMode.description) && s.e(this.enabled, paymentMode.enabled) && s.e(this.logo, paymentMode.logo) && s.e(this.name, paymentMode.name) && s.e(this.onlinePayment, paymentMode.onlinePayment) && s.e(this.position, paymentMode.position) && s.e(this.entries, paymentMode.entries) && s.e(this.paymentMethods, paymentMode.paymentMethods) && s.e(this.maximumAllowedAmount, paymentMode.maximumAllowedAmount) && s.e(this.minimumAllowedAmount, paymentMode.minimumAllowedAmount) && s.e(this.supportedBillingCountries, paymentMode.supportedBillingCountries);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<PayWithPointsEntry> getEntries() {
        return this.entries;
    }

    public final ImageResource getLogo() {
        return this.logo;
    }

    public final Double getMaximumAllowedAmount() {
        return this.maximumAllowedAmount;
    }

    public final Double getMinimumAllowedAmount() {
        return this.minimumAllowedAmount;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOnlinePayment() {
        return this.onlinePayment;
    }

    public final List<PaymentMethod> getPaymentMethods() {
        return this.paymentMethods;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final List<SupportedCountry> getSupportedBillingCountries() {
        return this.supportedBillingCountries;
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        ImageResource imageResource = this.logo;
        int iHashCode4 = (iHashCode3 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.onlinePayment;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.position;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        List<PayWithPointsEntry> list = this.entries;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<PaymentMethod> list2 = this.paymentMethods;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Double d11 = this.maximumAllowedAmount;
        int iHashCode10 = (iHashCode9 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.minimumAllowedAmount;
        int iHashCode11 = (iHashCode10 + (d12 == null ? 0 : d12.hashCode())) * 31;
        List<SupportedCountry> list3 = this.supportedBillingCountries;
        return iHashCode11 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "PaymentMode(code=" + this.code + ", description=" + this.description + ", enabled=" + this.enabled + ", logo=" + this.logo + ", name=" + this.name + ", onlinePayment=" + this.onlinePayment + ", position=" + this.position + ", entries=" + this.entries + ", paymentMethods=" + this.paymentMethods + ", maximumAllowedAmount=" + this.maximumAllowedAmount + ", minimumAllowedAmount=" + this.minimumAllowedAmount + ", supportedBillingCountries=" + this.supportedBillingCountries + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.description);
        Boolean bool = this.enabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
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
        Integer num = this.position;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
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
        List<PaymentMethod> list2 = this.paymentMethods;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<PaymentMethod> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Double d11 = this.maximumAllowedAmount;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.minimumAllowedAmount;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        List<SupportedCountry> list3 = this.supportedBillingCountries;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<SupportedCountry> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ PaymentMode(String str, String str2, Boolean bool, ImageResource imageResource, String str3, Boolean bool2, Integer num, List list, List list2, Double d11, Double d12, List list3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bool, imageResource, str3, bool2, num, list, (i11 & 256) != 0 ? null : list2, (i11 & 512) != 0 ? null : d11, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : d12, (i11 & 2048) != 0 ? null : list3);
    }
}
