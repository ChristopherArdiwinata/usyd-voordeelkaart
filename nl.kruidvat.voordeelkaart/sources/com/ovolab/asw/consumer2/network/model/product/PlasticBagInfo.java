package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.payment.Tax;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PlasticBagInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ@\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u001c¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PlasticBagInfo;", "Landroid/os/Parcelable;", "", "configuratorType", "Lcom/ovolab/asw/consumer2/network/model/Price;", "price", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "tax", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;)Lcom/ovolab/asw/consumer2/network/model/product/PlasticBagInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConfiguratorType", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPrice", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "getTax", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PlasticBagInfo implements Parcelable {
    public static final Parcelable.Creator<PlasticBagInfo> CREATOR = new Creator();

    @SerializedName("configuratorType")
    private final String configuratorType;

    @SerializedName("price")
    private final Price price;

    @SerializedName("product")
    private final Product product;

    @SerializedName("tax")
    private final Tax tax;

    /* JADX INFO: compiled from: PlasticBagInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PlasticBagInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlasticBagInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PlasticBagInfo(parcel.readString(), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Tax.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlasticBagInfo[] newArray(int i11) {
            return new PlasticBagInfo[i11];
        }
    }

    public PlasticBagInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PlasticBagInfo copy$default(PlasticBagInfo plasticBagInfo, String str, Price price, Product product, Tax tax, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = plasticBagInfo.configuratorType;
        }
        if ((i11 & 2) != 0) {
            price = plasticBagInfo.price;
        }
        if ((i11 & 4) != 0) {
            product = plasticBagInfo.product;
        }
        if ((i11 & 8) != 0) {
            tax = plasticBagInfo.tax;
        }
        return plasticBagInfo.copy(str, price, product, tax);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfiguratorType() {
        return this.configuratorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Tax getTax() {
        return this.tax;
    }

    public final PlasticBagInfo copy(String configuratorType, Price price, Product product, Tax tax) {
        return new PlasticBagInfo(configuratorType, price, product, tax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlasticBagInfo)) {
            return false;
        }
        PlasticBagInfo plasticBagInfo = (PlasticBagInfo) other;
        return s.e(this.configuratorType, plasticBagInfo.configuratorType) && s.e(this.price, plasticBagInfo.price) && s.e(this.product, plasticBagInfo.product) && s.e(this.tax, plasticBagInfo.tax);
    }

    public final String getConfiguratorType() {
        return this.configuratorType;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final Tax getTax() {
        return this.tax;
    }

    public int hashCode() {
        String str = this.configuratorType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Price price = this.price;
        int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
        Product product = this.product;
        int iHashCode3 = (iHashCode2 + (product == null ? 0 : product.hashCode())) * 31;
        Tax tax = this.tax;
        return iHashCode3 + (tax != null ? tax.hashCode() : 0);
    }

    public String toString() {
        return "PlasticBagInfo(configuratorType=" + this.configuratorType + ", price=" + this.price + ", product=" + this.product + ", tax=" + this.tax + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.configuratorType);
        Price price = this.price;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Product product = this.product;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        Tax tax = this.tax;
        if (tax == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tax.writeToParcel(dest, flags);
        }
    }

    public PlasticBagInfo(String str, Price price, Product product, Tax tax) {
        this.configuratorType = str;
        this.price = price;
        this.product = product;
        this.tax = tax;
    }

    public /* synthetic */ PlasticBagInfo(String str, Price price, Product product, Tax tax, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : price, (i11 & 4) != 0 ? null : product, (i11 & 8) != 0 ? null : tax);
    }
}
