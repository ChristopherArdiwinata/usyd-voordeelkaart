package com.ovolab.asw.consumer2.network.model.wishlist;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Wishlist.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "Landroid/os/Parcelable;", "", "", "messages", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "status", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getMessages", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "Ljava/lang/String;", "getStatus", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishlistResponse implements Parcelable {
    public static final Parcelable.Creator<WishlistResponse> CREATOR = new Creator();

    @SerializedName("messages")
    private final List<String> messages;

    @SerializedName("product")
    private final Product product;

    @SerializedName("status")
    private final String status;

    /* JADX INFO: compiled from: Wishlist.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<WishlistResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishlistResponse createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new WishlistResponse(parcel.createStringArrayList(), parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishlistResponse[] newArray(int i11) {
            return new WishlistResponse[i11];
        }
    }

    public WishlistResponse(List<String> list, Product product, String str) {
        this.messages = list;
        this.product = product;
        this.status = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WishlistResponse copy$default(WishlistResponse wishlistResponse, List list, Product product, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = wishlistResponse.messages;
        }
        if ((i11 & 2) != 0) {
            product = wishlistResponse.product;
        }
        if ((i11 & 4) != 0) {
            str = wishlistResponse.status;
        }
        return wishlistResponse.copy(list, product, str);
    }

    public final List<String> component1() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final WishlistResponse copy(List<String> messages, Product product, String status) {
        return new WishlistResponse(messages, product, status);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistResponse)) {
            return false;
        }
        WishlistResponse wishlistResponse = (WishlistResponse) other;
        return s.e(this.messages, wishlistResponse.messages) && s.e(this.product, wishlistResponse.product) && s.e(this.status, wishlistResponse.status);
    }

    public final List<String> getMessages() {
        return this.messages;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<String> list = this.messages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Product product = this.product;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        String str = this.status;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WishlistResponse(messages=" + this.messages + ", product=" + this.product + ", status=" + this.status + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeStringList(this.messages);
        Product product = this.product;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        dest.writeString(this.status);
    }
}
