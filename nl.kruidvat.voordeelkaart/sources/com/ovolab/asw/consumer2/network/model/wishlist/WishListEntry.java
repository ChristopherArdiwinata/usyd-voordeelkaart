package com.ovolab.asw.consumer2.network.model.wishlist;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WishListEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJX\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u001a\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001f¨\u00062"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "Landroid/os/Parcelable;", "", "addedDate", "comments", "", "has", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "wants", "", "reserved", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAddedDate", "getComments", "Ljava/lang/Integer;", "getHas", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "getWants", "Ljava/lang/Boolean;", "getReserved", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishListEntry implements Parcelable {
    public static final Parcelable.Creator<WishListEntry> CREATOR = new Creator();

    @SerializedName("addedDate")
    private final String addedDate;

    @SerializedName("comments")
    private final String comments;

    @SerializedName("has")
    private final Integer has;

    @SerializedName("product")
    private final Product product;

    @SerializedName("reserved")
    private final Boolean reserved;

    @SerializedName("wants")
    private final Integer wants;

    /* JADX INFO: compiled from: WishListEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<WishListEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishListEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Boolean boolValueOf = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Product productCreateFromParcel = parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel);
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new WishListEntry(string, string2, numValueOf, productCreateFromParcel, numValueOf2, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishListEntry[] newArray(int i11) {
            return new WishListEntry[i11];
        }
    }

    public WishListEntry(String str, String str2, Integer num, Product product, Integer num2, Boolean bool) {
        this.addedDate = str;
        this.comments = str2;
        this.has = num;
        this.product = product;
        this.wants = num2;
        this.reserved = bool;
    }

    public static /* synthetic */ WishListEntry copy$default(WishListEntry wishListEntry, String str, String str2, Integer num, Product product, Integer num2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wishListEntry.addedDate;
        }
        if ((i11 & 2) != 0) {
            str2 = wishListEntry.comments;
        }
        if ((i11 & 4) != 0) {
            num = wishListEntry.has;
        }
        if ((i11 & 8) != 0) {
            product = wishListEntry.product;
        }
        if ((i11 & 16) != 0) {
            num2 = wishListEntry.wants;
        }
        if ((i11 & 32) != 0) {
            bool = wishListEntry.reserved;
        }
        Integer num3 = num2;
        Boolean bool2 = bool;
        return wishListEntry.copy(str, str2, num, product, num3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddedDate() {
        return this.addedDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHas() {
        return this.has;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWants() {
        return this.wants;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getReserved() {
        return this.reserved;
    }

    public final WishListEntry copy(String addedDate, String comments, Integer has, Product product, Integer wants, Boolean reserved) {
        return new WishListEntry(addedDate, comments, has, product, wants, reserved);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishListEntry)) {
            return false;
        }
        WishListEntry wishListEntry = (WishListEntry) other;
        return s.e(this.addedDate, wishListEntry.addedDate) && s.e(this.comments, wishListEntry.comments) && s.e(this.has, wishListEntry.has) && s.e(this.product, wishListEntry.product) && s.e(this.wants, wishListEntry.wants) && s.e(this.reserved, wishListEntry.reserved);
    }

    public final String getAddedDate() {
        return this.addedDate;
    }

    public final String getComments() {
        return this.comments;
    }

    public final Integer getHas() {
        return this.has;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final Boolean getReserved() {
        return this.reserved;
    }

    public final Integer getWants() {
        return this.wants;
    }

    public int hashCode() {
        String str = this.addedDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.comments;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.has;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Product product = this.product;
        int iHashCode4 = (iHashCode3 + (product == null ? 0 : product.hashCode())) * 31;
        Integer num2 = this.wants;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.reserved;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "WishListEntry(addedDate=" + this.addedDate + ", comments=" + this.comments + ", has=" + this.has + ", product=" + this.product + ", wants=" + this.wants + ", reserved=" + this.reserved + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.addedDate);
        dest.writeString(this.comments);
        Integer num = this.has;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Product product = this.product;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        Integer num2 = this.wants;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.reserved;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
