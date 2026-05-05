package com.ovolab.asw.consumer2.network.model.wishlist;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Pagination;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WishlistPaginatedResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistPaginatedResponse;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "wishlist", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "pagination", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;Lcom/ovolab/asw/consumer2/network/model/Pagination;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Pagination;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;Lcom/ovolab/asw/consumer2/network/model/Pagination;)Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistPaginatedResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "getWishlist", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "getPagination", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishlistPaginatedResponse implements Parcelable {
    public static final Parcelable.Creator<WishlistPaginatedResponse> CREATOR = new Creator();

    @SerializedName("pagination")
    private final Pagination pagination;

    @SerializedName("wishlist")
    private final Wishlist wishlist;

    /* JADX INFO: compiled from: WishlistPaginatedResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<WishlistPaginatedResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishlistPaginatedResponse createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new WishlistPaginatedResponse(Wishlist.CREATOR.createFromParcel(parcel), Pagination.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WishlistPaginatedResponse[] newArray(int i11) {
            return new WishlistPaginatedResponse[i11];
        }
    }

    public WishlistPaginatedResponse(Wishlist wishlist, Pagination pagination) {
        s.i(wishlist, "wishlist");
        s.i(pagination, "pagination");
        this.wishlist = wishlist;
        this.pagination = pagination;
    }

    public static /* synthetic */ WishlistPaginatedResponse copy$default(WishlistPaginatedResponse wishlistPaginatedResponse, Wishlist wishlist, Pagination pagination, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            wishlist = wishlistPaginatedResponse.wishlist;
        }
        if ((i11 & 2) != 0) {
            pagination = wishlistPaginatedResponse.pagination;
        }
        return wishlistPaginatedResponse.copy(wishlist, pagination);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Wishlist getWishlist() {
        return this.wishlist;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    public final WishlistPaginatedResponse copy(Wishlist wishlist, Pagination pagination) {
        s.i(wishlist, "wishlist");
        s.i(pagination, "pagination");
        return new WishlistPaginatedResponse(wishlist, pagination);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistPaginatedResponse)) {
            return false;
        }
        WishlistPaginatedResponse wishlistPaginatedResponse = (WishlistPaginatedResponse) other;
        return s.e(this.wishlist, wishlistPaginatedResponse.wishlist) && s.e(this.pagination, wishlistPaginatedResponse.pagination);
    }

    public final Pagination getPagination() {
        return this.pagination;
    }

    public final Wishlist getWishlist() {
        return this.wishlist;
    }

    public int hashCode() {
        return (this.wishlist.hashCode() * 31) + this.pagination.hashCode();
    }

    public String toString() {
        return "WishlistPaginatedResponse(wishlist=" + this.wishlist + ", pagination=" + this.pagination + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        this.wishlist.writeToParcel(dest, flags);
        this.pagination.writeToParcel(dest, flags);
    }
}
