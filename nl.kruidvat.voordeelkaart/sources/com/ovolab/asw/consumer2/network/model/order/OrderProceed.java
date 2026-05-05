package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.PrivacyCommunicationChannels;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderProceed.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0004+,-.B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0019¨\u0006/"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "gdprServiceInformation", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;", "additionalPaymentParameters", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$LegalInfo;", "legalInformation", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;", "component3", "()Ljava/util/List;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "getGdprServiceInformation", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;", "getAdditionalPaymentParameters", "Ljava/util/List;", "getLegalInformation", "GDPRInfo", "AdditionalPaymentParameters", "AdditionalPaymentParametersEntry", "LegalInfo", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderProceed implements Parcelable {
    public static final Parcelable.Creator<OrderProceed> CREATOR = new Creator();

    @SerializedName("additionalPaymentParameters")
    private final AdditionalPaymentParameters additionalPaymentParameters;

    @SerializedName("gdprServiceInformation")
    private final GDPRInfo gdprServiceInformation;

    @SerializedName("legalInformation")
    private final List<LegalInfo> legalInformation;

    /* JADX INFO: compiled from: OrderProceed.kt */
    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0013R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0015¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;", "Landroid/os/Parcelable;", "", "paymentId", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParametersEntry;", "entry", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParameters;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPaymentId", "Ljava/util/List;", "getEntry", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AdditionalPaymentParameters implements Parcelable {
        public static final Parcelable.Creator<AdditionalPaymentParameters> CREATOR = new Creator();

        @SerializedName("entry")
        private final List<AdditionalPaymentParametersEntry> entry;

        @SerializedName("paymentId")
        private final String paymentId;

        /* JADX INFO: compiled from: OrderProceed.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<AdditionalPaymentParameters> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdditionalPaymentParameters createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                s.i(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        arrayList2.add(AdditionalPaymentParametersEntry.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new AdditionalPaymentParameters(string, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdditionalPaymentParameters[] newArray(int i11) {
                return new AdditionalPaymentParameters[i11];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AdditionalPaymentParameters() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AdditionalPaymentParameters copy$default(AdditionalPaymentParameters additionalPaymentParameters, String str, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = additionalPaymentParameters.paymentId;
            }
            if ((i11 & 2) != 0) {
                list = additionalPaymentParameters.entry;
            }
            return additionalPaymentParameters.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPaymentId() {
            return this.paymentId;
        }

        public final List<AdditionalPaymentParametersEntry> component2() {
            return this.entry;
        }

        public final AdditionalPaymentParameters copy(String paymentId, List<AdditionalPaymentParametersEntry> entry) {
            return new AdditionalPaymentParameters(paymentId, entry);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdditionalPaymentParameters)) {
                return false;
            }
            AdditionalPaymentParameters additionalPaymentParameters = (AdditionalPaymentParameters) other;
            return s.e(this.paymentId, additionalPaymentParameters.paymentId) && s.e(this.entry, additionalPaymentParameters.entry);
        }

        public final List<AdditionalPaymentParametersEntry> getEntry() {
            return this.entry;
        }

        public final String getPaymentId() {
            return this.paymentId;
        }

        public int hashCode() {
            String str = this.paymentId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<AdditionalPaymentParametersEntry> list = this.entry;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "AdditionalPaymentParameters(paymentId=" + this.paymentId + ", entry=" + this.entry + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.paymentId);
            List<AdditionalPaymentParametersEntry> list = this.entry;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AdditionalPaymentParametersEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }

        public AdditionalPaymentParameters(String str, List<AdditionalPaymentParametersEntry> list) {
            this.paymentId = str;
            this.entry = list;
        }

        public /* synthetic */ AdditionalPaymentParameters(String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: OrderProceed.kt */
    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParametersEntry;", "Landroid/os/Parcelable;", "", "key", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$AdditionalPaymentParametersEntry;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "getValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AdditionalPaymentParametersEntry implements Parcelable {
        public static final Parcelable.Creator<AdditionalPaymentParametersEntry> CREATOR = new Creator();

        @SerializedName("key")
        private final String key;

        @SerializedName("value")
        private final String value;

        /* JADX INFO: compiled from: OrderProceed.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<AdditionalPaymentParametersEntry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdditionalPaymentParametersEntry createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new AdditionalPaymentParametersEntry(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AdditionalPaymentParametersEntry[] newArray(int i11) {
                return new AdditionalPaymentParametersEntry[i11];
            }
        }

        public AdditionalPaymentParametersEntry(String key, String value) {
            s.i(key, "key");
            s.i(value, "value");
            this.key = key;
            this.value = value;
        }

        public static /* synthetic */ AdditionalPaymentParametersEntry copy$default(AdditionalPaymentParametersEntry additionalPaymentParametersEntry, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = additionalPaymentParametersEntry.key;
            }
            if ((i11 & 2) != 0) {
                str2 = additionalPaymentParametersEntry.value;
            }
            return additionalPaymentParametersEntry.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final AdditionalPaymentParametersEntry copy(String key, String value) {
            s.i(key, "key");
            s.i(value, "value");
            return new AdditionalPaymentParametersEntry(key, value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdditionalPaymentParametersEntry)) {
                return false;
            }
            AdditionalPaymentParametersEntry additionalPaymentParametersEntry = (AdditionalPaymentParametersEntry) other;
            return s.e(this.key, additionalPaymentParametersEntry.key) && s.e(this.value, additionalPaymentParametersEntry.value);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        public String toString() {
            return "AdditionalPaymentParametersEntry(key=" + this.key + ", value=" + this.value + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.key);
            dest.writeString(this.value);
        }
    }

    /* JADX INFO: compiled from: OrderProceed.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OrderProceed> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderProceed createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            GDPRInfo gDPRInfoCreateFromParcel = GDPRInfo.CREATOR.createFromParcel(parcel);
            AdditionalPaymentParameters additionalPaymentParametersCreateFromParcel = AdditionalPaymentParameters.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(LegalInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new OrderProceed(gDPRInfoCreateFromParcel, additionalPaymentParametersCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderProceed[] newArray(int i11) {
            return new OrderProceed[i11];
        }
    }

    /* JADX INFO: compiled from: OrderProceed.kt */
    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJH\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b-\u0010\u001a¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "Landroid/os/Parcelable;", "", "dataProtectionAccepted", "marketingCommAccepted", "Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "privacyCommunicationChannels", "privacyPolicyAccepted", "termsCheck", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;ZZ)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "component4", "()Z", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;ZZ)Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$GDPRInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getDataProtectionAccepted", "getMarketingCommAccepted", "Lcom/ovolab/asw/consumer2/network/model/PrivacyCommunicationChannels;", "getPrivacyCommunicationChannels", "Z", "getPrivacyPolicyAccepted", "getTermsCheck", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class GDPRInfo implements Parcelable {
        public static final Parcelable.Creator<GDPRInfo> CREATOR = new Creator();

        @SerializedName("dataProtectionAccepted")
        private final Boolean dataProtectionAccepted;

        @SerializedName("marketingCommAccepted")
        private final Boolean marketingCommAccepted;

        @SerializedName("privacyCommunicationChannels")
        private final PrivacyCommunicationChannels privacyCommunicationChannels;

        @SerializedName("privacyPolicyAccepted")
        private final boolean privacyPolicyAccepted;

        @SerializedName("termsCheck")
        private final boolean termsCheck;

        /* JADX INFO: compiled from: OrderProceed.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<GDPRInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GDPRInfo createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                boolean z11;
                Boolean bool;
                boolean z12;
                s.i(parcel, "parcel");
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                if (parcel.readInt() == 0) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                }
                PrivacyCommunicationChannels privacyCommunicationChannelsCreateFromParcel = parcel.readInt() != 0 ? PrivacyCommunicationChannels.CREATOR.createFromParcel(parcel) : null;
                if (parcel.readInt() != 0) {
                    z11 = false;
                    bool = boolValueOf2;
                    z12 = true;
                } else {
                    z11 = false;
                    bool = boolValueOf2;
                    z12 = false;
                }
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                return new GDPRInfo(boolValueOf, bool, privacyCommunicationChannelsCreateFromParcel, z12, z11);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GDPRInfo[] newArray(int i11) {
                return new GDPRInfo[i11];
            }
        }

        public GDPRInfo() {
            this(null, null, null, false, false, 31, null);
        }

        public static /* synthetic */ GDPRInfo copy$default(GDPRInfo gDPRInfo, Boolean bool, Boolean bool2, PrivacyCommunicationChannels privacyCommunicationChannels, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bool = gDPRInfo.dataProtectionAccepted;
            }
            if ((i11 & 2) != 0) {
                bool2 = gDPRInfo.marketingCommAccepted;
            }
            if ((i11 & 4) != 0) {
                privacyCommunicationChannels = gDPRInfo.privacyCommunicationChannels;
            }
            if ((i11 & 8) != 0) {
                z11 = gDPRInfo.privacyPolicyAccepted;
            }
            if ((i11 & 16) != 0) {
                z12 = gDPRInfo.termsCheck;
            }
            boolean z13 = z12;
            PrivacyCommunicationChannels privacyCommunicationChannels2 = privacyCommunicationChannels;
            return gDPRInfo.copy(bool, bool2, privacyCommunicationChannels2, z11, z13);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getDataProtectionAccepted() {
            return this.dataProtectionAccepted;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getMarketingCommAccepted() {
            return this.marketingCommAccepted;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PrivacyCommunicationChannels getPrivacyCommunicationChannels() {
            return this.privacyCommunicationChannels;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPrivacyPolicyAccepted() {
            return this.privacyPolicyAccepted;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getTermsCheck() {
            return this.termsCheck;
        }

        public final GDPRInfo copy(Boolean dataProtectionAccepted, Boolean marketingCommAccepted, PrivacyCommunicationChannels privacyCommunicationChannels, boolean privacyPolicyAccepted, boolean termsCheck) {
            return new GDPRInfo(dataProtectionAccepted, marketingCommAccepted, privacyCommunicationChannels, privacyPolicyAccepted, termsCheck);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GDPRInfo)) {
                return false;
            }
            GDPRInfo gDPRInfo = (GDPRInfo) other;
            return s.e(this.dataProtectionAccepted, gDPRInfo.dataProtectionAccepted) && s.e(this.marketingCommAccepted, gDPRInfo.marketingCommAccepted) && s.e(this.privacyCommunicationChannels, gDPRInfo.privacyCommunicationChannels) && this.privacyPolicyAccepted == gDPRInfo.privacyPolicyAccepted && this.termsCheck == gDPRInfo.termsCheck;
        }

        public final Boolean getDataProtectionAccepted() {
            return this.dataProtectionAccepted;
        }

        public final Boolean getMarketingCommAccepted() {
            return this.marketingCommAccepted;
        }

        public final PrivacyCommunicationChannels getPrivacyCommunicationChannels() {
            return this.privacyCommunicationChannels;
        }

        public final boolean getPrivacyPolicyAccepted() {
            return this.privacyPolicyAccepted;
        }

        public final boolean getTermsCheck() {
            return this.termsCheck;
        }

        public int hashCode() {
            Boolean bool = this.dataProtectionAccepted;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.marketingCommAccepted;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            PrivacyCommunicationChannels privacyCommunicationChannels = this.privacyCommunicationChannels;
            return ((((iHashCode2 + (privacyCommunicationChannels != null ? privacyCommunicationChannels.hashCode() : 0)) * 31) + Boolean.hashCode(this.privacyPolicyAccepted)) * 31) + Boolean.hashCode(this.termsCheck);
        }

        public String toString() {
            return "GDPRInfo(dataProtectionAccepted=" + this.dataProtectionAccepted + ", marketingCommAccepted=" + this.marketingCommAccepted + ", privacyCommunicationChannels=" + this.privacyCommunicationChannels + ", privacyPolicyAccepted=" + this.privacyPolicyAccepted + ", termsCheck=" + this.termsCheck + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            Boolean bool = this.dataProtectionAccepted;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool.booleanValue() ? 1 : 0);
            }
            Boolean bool2 = this.marketingCommAccepted;
            if (bool2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool2.booleanValue() ? 1 : 0);
            }
            PrivacyCommunicationChannels privacyCommunicationChannels = this.privacyCommunicationChannels;
            if (privacyCommunicationChannels == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                privacyCommunicationChannels.writeToParcel(dest, flags);
            }
            dest.writeInt(this.privacyPolicyAccepted ? 1 : 0);
            dest.writeInt(this.termsCheck ? 1 : 0);
        }

        public GDPRInfo(Boolean bool, Boolean bool2, PrivacyCommunicationChannels privacyCommunicationChannels, boolean z11, boolean z12) {
            this.dataProtectionAccepted = bool;
            this.marketingCommAccepted = bool2;
            this.privacyCommunicationChannels = privacyCommunicationChannels;
            this.privacyPolicyAccepted = z11;
            this.termsCheck = z12;
        }

        public /* synthetic */ GDPRInfo(Boolean bool, Boolean bool2, PrivacyCommunicationChannels privacyCommunicationChannels, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : bool2, (i11 & 4) != 0 ? null : privacyCommunicationChannels, (i11 & 8) != 0 ? true : z11, (i11 & 16) != 0 ? true : z12);
        }
    }

    /* JADX INFO: compiled from: OrderProceed.kt */
    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$LegalInfo;", "Landroid/os/Parcelable;", "", "name", "", "accepted", "<init>", "(Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/ovolab/asw/consumer2/network/model/order/OrderProceed$LegalInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Z", "getAccepted", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class LegalInfo implements Parcelable {
        public static final Parcelable.Creator<LegalInfo> CREATOR = new Creator();

        @SerializedName("accepted")
        private final boolean accepted;

        @SerializedName("name")
        private final String name;

        /* JADX INFO: compiled from: OrderProceed.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<LegalInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LegalInfo createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new LegalInfo(parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LegalInfo[] newArray(int i11) {
                return new LegalInfo[i11];
            }
        }

        public LegalInfo(String name, boolean z11) {
            s.i(name, "name");
            this.name = name;
            this.accepted = z11;
        }

        public static /* synthetic */ LegalInfo copy$default(LegalInfo legalInfo, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = legalInfo.name;
            }
            if ((i11 & 2) != 0) {
                z11 = legalInfo.accepted;
            }
            return legalInfo.copy(str, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final LegalInfo copy(String name, boolean accepted) {
            s.i(name, "name");
            return new LegalInfo(name, accepted);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalInfo)) {
                return false;
            }
            LegalInfo legalInfo = (LegalInfo) other;
            return s.e(this.name, legalInfo.name) && this.accepted == legalInfo.accepted;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "LegalInfo(name=" + this.name + ", accepted=" + this.accepted + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            dest.writeString(this.name);
            dest.writeInt(this.accepted ? 1 : 0);
        }
    }

    public OrderProceed() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderProceed copy$default(OrderProceed orderProceed, GDPRInfo gDPRInfo, AdditionalPaymentParameters additionalPaymentParameters, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gDPRInfo = orderProceed.gdprServiceInformation;
        }
        if ((i11 & 2) != 0) {
            additionalPaymentParameters = orderProceed.additionalPaymentParameters;
        }
        if ((i11 & 4) != 0) {
            list = orderProceed.legalInformation;
        }
        return orderProceed.copy(gDPRInfo, additionalPaymentParameters, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdditionalPaymentParameters getAdditionalPaymentParameters() {
        return this.additionalPaymentParameters;
    }

    public final List<LegalInfo> component3() {
        return this.legalInformation;
    }

    public final OrderProceed copy(GDPRInfo gdprServiceInformation, AdditionalPaymentParameters additionalPaymentParameters, List<LegalInfo> legalInformation) {
        s.i(gdprServiceInformation, "gdprServiceInformation");
        s.i(additionalPaymentParameters, "additionalPaymentParameters");
        return new OrderProceed(gdprServiceInformation, additionalPaymentParameters, legalInformation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProceed)) {
            return false;
        }
        OrderProceed orderProceed = (OrderProceed) other;
        return s.e(this.gdprServiceInformation, orderProceed.gdprServiceInformation) && s.e(this.additionalPaymentParameters, orderProceed.additionalPaymentParameters) && s.e(this.legalInformation, orderProceed.legalInformation);
    }

    public final AdditionalPaymentParameters getAdditionalPaymentParameters() {
        return this.additionalPaymentParameters;
    }

    public final GDPRInfo getGdprServiceInformation() {
        return this.gdprServiceInformation;
    }

    public final List<LegalInfo> getLegalInformation() {
        return this.legalInformation;
    }

    public int hashCode() {
        int iHashCode = ((this.gdprServiceInformation.hashCode() * 31) + this.additionalPaymentParameters.hashCode()) * 31;
        List<LegalInfo> list = this.legalInformation;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "OrderProceed(gdprServiceInformation=" + this.gdprServiceInformation + ", additionalPaymentParameters=" + this.additionalPaymentParameters + ", legalInformation=" + this.legalInformation + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        this.gdprServiceInformation.writeToParcel(dest, flags);
        this.additionalPaymentParameters.writeToParcel(dest, flags);
        List<LegalInfo> list = this.legalInformation;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<LegalInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public OrderProceed(GDPRInfo gdprServiceInformation, AdditionalPaymentParameters additionalPaymentParameters, List<LegalInfo> list) {
        s.i(gdprServiceInformation, "gdprServiceInformation");
        s.i(additionalPaymentParameters, "additionalPaymentParameters");
        this.gdprServiceInformation = gdprServiceInformation;
        this.additionalPaymentParameters = additionalPaymentParameters;
        this.legalInformation = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OrderProceed(GDPRInfo gDPRInfo, AdditionalPaymentParameters additionalPaymentParameters, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new GDPRInfo(null, null, null, false, false, 31, null) : gDPRInfo, (i11 & 2) != 0 ? new AdditionalPaymentParameters(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : additionalPaymentParameters, (i11 & 4) != 0 ? null : list);
    }
}
