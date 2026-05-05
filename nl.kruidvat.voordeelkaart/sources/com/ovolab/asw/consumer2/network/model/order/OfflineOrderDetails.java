package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OfflineOrderDetails.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J@\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;", "Landroid/os/Parcelable;", "", "receiptNumber", "shortCode", "storeNumber", "tillNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/OfflineOrderDetails;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReceiptNumber", "getShortCode", "getStoreNumber", "getTillNumber", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OfflineOrderDetails implements Parcelable {
    public static final Parcelable.Creator<OfflineOrderDetails> CREATOR = new Creator();

    @SerializedName("receiptNumber")
    private final String receiptNumber;

    @SerializedName("shortCode")
    private final String shortCode;

    @SerializedName("storeNumber")
    private final String storeNumber;

    @SerializedName("tillNumber")
    private final String tillNumber;

    /* JADX INFO: compiled from: OfflineOrderDetails.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OfflineOrderDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineOrderDetails createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new OfflineOrderDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OfflineOrderDetails[] newArray(int i11) {
            return new OfflineOrderDetails[i11];
        }
    }

    public OfflineOrderDetails() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ OfflineOrderDetails copy$default(OfflineOrderDetails offlineOrderDetails, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = offlineOrderDetails.receiptNumber;
        }
        if ((i11 & 2) != 0) {
            str2 = offlineOrderDetails.shortCode;
        }
        if ((i11 & 4) != 0) {
            str3 = offlineOrderDetails.storeNumber;
        }
        if ((i11 & 8) != 0) {
            str4 = offlineOrderDetails.tillNumber;
        }
        return offlineOrderDetails.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReceiptNumber() {
        return this.receiptNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShortCode() {
        return this.shortCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStoreNumber() {
        return this.storeNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTillNumber() {
        return this.tillNumber;
    }

    public final OfflineOrderDetails copy(String receiptNumber, String shortCode, String storeNumber, String tillNumber) {
        return new OfflineOrderDetails(receiptNumber, shortCode, storeNumber, tillNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineOrderDetails)) {
            return false;
        }
        OfflineOrderDetails offlineOrderDetails = (OfflineOrderDetails) other;
        return s.e(this.receiptNumber, offlineOrderDetails.receiptNumber) && s.e(this.shortCode, offlineOrderDetails.shortCode) && s.e(this.storeNumber, offlineOrderDetails.storeNumber) && s.e(this.tillNumber, offlineOrderDetails.tillNumber);
    }

    public final String getReceiptNumber() {
        return this.receiptNumber;
    }

    public final String getShortCode() {
        return this.shortCode;
    }

    public final String getStoreNumber() {
        return this.storeNumber;
    }

    public final String getTillNumber() {
        return this.tillNumber;
    }

    public int hashCode() {
        String str = this.receiptNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shortCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.storeNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tillNumber;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "OfflineOrderDetails(receiptNumber=" + this.receiptNumber + ", shortCode=" + this.shortCode + ", storeNumber=" + this.storeNumber + ", tillNumber=" + this.tillNumber + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.receiptNumber);
        dest.writeString(this.shortCode);
        dest.writeString(this.storeNumber);
        dest.writeString(this.tillNumber);
    }

    public OfflineOrderDetails(String str, String str2, String str3, String str4) {
        this.receiptNumber = str;
        this.shortCode = str2;
        this.storeNumber = str3;
        this.tillNumber = str4;
    }

    public /* synthetic */ OfflineOrderDetails(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4);
    }
}
