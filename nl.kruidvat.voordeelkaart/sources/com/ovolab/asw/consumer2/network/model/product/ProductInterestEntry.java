package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductInterestEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestEntry;", "Landroid/os/Parcelable;", "", "dateAdded", "expirationDate", "Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "interestType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/InterestType;)Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestEntry;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDateAdded", "getExpirationDate", "Lcom/ovolab/asw/consumer2/network/model/product/InterestType;", "getInterestType", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductInterestEntry implements Parcelable {
    public static final Parcelable.Creator<ProductInterestEntry> CREATOR = new Creator();

    @SerializedName("dateAdded")
    private final String dateAdded;

    @SerializedName("expirationDate")
    private final String expirationDate;

    @SerializedName("interestType")
    private final InterestType interestType;

    /* JADX INFO: compiled from: ProductInterestEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductInterestEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInterestEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ProductInterestEntry(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : InterestType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductInterestEntry[] newArray(int i11) {
            return new ProductInterestEntry[i11];
        }
    }

    public ProductInterestEntry(String str, String str2, InterestType interestType) {
        this.dateAdded = str;
        this.expirationDate = str2;
        this.interestType = interestType;
    }

    public static /* synthetic */ ProductInterestEntry copy$default(ProductInterestEntry productInterestEntry, String str, String str2, InterestType interestType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = productInterestEntry.dateAdded;
        }
        if ((i11 & 2) != 0) {
            str2 = productInterestEntry.expirationDate;
        }
        if ((i11 & 4) != 0) {
            interestType = productInterestEntry.interestType;
        }
        return productInterestEntry.copy(str, str2, interestType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateAdded() {
        return this.dateAdded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InterestType getInterestType() {
        return this.interestType;
    }

    public final ProductInterestEntry copy(String dateAdded, String expirationDate, InterestType interestType) {
        return new ProductInterestEntry(dateAdded, expirationDate, interestType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInterestEntry)) {
            return false;
        }
        ProductInterestEntry productInterestEntry = (ProductInterestEntry) other;
        return s.e(this.dateAdded, productInterestEntry.dateAdded) && s.e(this.expirationDate, productInterestEntry.expirationDate) && this.interestType == productInterestEntry.interestType;
    }

    public final String getDateAdded() {
        return this.dateAdded;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final InterestType getInterestType() {
        return this.interestType;
    }

    public int hashCode() {
        String str = this.dateAdded;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expirationDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        InterestType interestType = this.interestType;
        return iHashCode2 + (interestType != null ? interestType.hashCode() : 0);
    }

    public String toString() {
        return "ProductInterestEntry(dateAdded=" + this.dateAdded + ", expirationDate=" + this.expirationDate + ", interestType=" + this.interestType + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.dateAdded);
        dest.writeString(this.expirationDate);
        InterestType interestType = this.interestType;
        if (interestType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(interestType.name());
        }
    }
}
