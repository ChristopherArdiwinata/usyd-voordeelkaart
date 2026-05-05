package com.ovolab.asw.consumer2.network.model.offer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MarketplaceBuyBoxOffer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u001a\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0017¨\u0006("}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceBuyBoxOffer;", "Landroid/os/Parcelable;", "", "quantity", "Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceOfferProduct;", "product", "", "multiGwp", "<init>", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceOfferProduct;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceOfferProduct;", "component3", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceOfferProduct;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceBuyBoxOffer;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getQuantity", "Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceOfferProduct;", "getProduct", "Ljava/lang/Boolean;", "getMultiGwp", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MarketplaceBuyBoxOffer implements Parcelable {
    public static final Parcelable.Creator<MarketplaceBuyBoxOffer> CREATOR = new Creator();

    @SerializedName("multiGwp")
    private final Boolean multiGwp;

    @SerializedName("product")
    private final MarketplaceOfferProduct product;

    @SerializedName("quantity")
    private final Integer quantity;

    /* JADX INFO: compiled from: MarketplaceBuyBoxOffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MarketplaceBuyBoxOffer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketplaceBuyBoxOffer createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            Boolean boolValueOf = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            MarketplaceOfferProduct marketplaceOfferProductCreateFromParcel = parcel.readInt() == 0 ? null : MarketplaceOfferProduct.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new MarketplaceBuyBoxOffer(numValueOf, marketplaceOfferProductCreateFromParcel, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MarketplaceBuyBoxOffer[] newArray(int i11) {
            return new MarketplaceBuyBoxOffer[i11];
        }
    }

    public MarketplaceBuyBoxOffer() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MarketplaceBuyBoxOffer copy$default(MarketplaceBuyBoxOffer marketplaceBuyBoxOffer, Integer num, MarketplaceOfferProduct marketplaceOfferProduct, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = marketplaceBuyBoxOffer.quantity;
        }
        if ((i11 & 2) != 0) {
            marketplaceOfferProduct = marketplaceBuyBoxOffer.product;
        }
        if ((i11 & 4) != 0) {
            bool = marketplaceBuyBoxOffer.multiGwp;
        }
        return marketplaceBuyBoxOffer.copy(num, marketplaceOfferProduct, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MarketplaceOfferProduct getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getMultiGwp() {
        return this.multiGwp;
    }

    public final MarketplaceBuyBoxOffer copy(Integer quantity, MarketplaceOfferProduct product, Boolean multiGwp) {
        return new MarketplaceBuyBoxOffer(quantity, product, multiGwp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketplaceBuyBoxOffer)) {
            return false;
        }
        MarketplaceBuyBoxOffer marketplaceBuyBoxOffer = (MarketplaceBuyBoxOffer) other;
        return s.e(this.quantity, marketplaceBuyBoxOffer.quantity) && s.e(this.product, marketplaceBuyBoxOffer.product) && s.e(this.multiGwp, marketplaceBuyBoxOffer.multiGwp);
    }

    public final Boolean getMultiGwp() {
        return this.multiGwp;
    }

    public final MarketplaceOfferProduct getProduct() {
        return this.product;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        Integer num = this.quantity;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        MarketplaceOfferProduct marketplaceOfferProduct = this.product;
        int iHashCode2 = (iHashCode + (marketplaceOfferProduct == null ? 0 : marketplaceOfferProduct.hashCode())) * 31;
        Boolean bool = this.multiGwp;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "MarketplaceBuyBoxOffer(quantity=" + this.quantity + ", product=" + this.product + ", multiGwp=" + this.multiGwp + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.quantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        MarketplaceOfferProduct marketplaceOfferProduct = this.product;
        if (marketplaceOfferProduct == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            marketplaceOfferProduct.writeToParcel(dest, flags);
        }
        Boolean bool = this.multiGwp;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public MarketplaceBuyBoxOffer(Integer num, MarketplaceOfferProduct marketplaceOfferProduct, Boolean bool) {
        this.quantity = num;
        this.product = marketplaceOfferProduct;
        this.multiGwp = bool;
    }

    public /* synthetic */ MarketplaceBuyBoxOffer(Integer num, MarketplaceOfferProduct marketplaceOfferProduct, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : marketplaceOfferProduct, (i11 & 4) != 0 ? null : bool);
    }
}
