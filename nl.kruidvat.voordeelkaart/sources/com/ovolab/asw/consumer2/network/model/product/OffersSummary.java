package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OffersSummary.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;", "bestOffer", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;)Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;", "getBestOffer", "BestOffer", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OffersSummary implements Parcelable {
    public static final Parcelable.Creator<OffersSummary> CREATOR = new Creator();

    @SerializedName("bestOffer")
    private final BestOffer bestOffer;

    /* JADX INFO: compiled from: OffersSummary.kt */
    @Keep
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!Jp\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010\u001dJ\u0010\u0010%\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b2\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b3\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010!¨\u00066"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "minShippingPrice", "originPrice", "price", "totalPrice", "", "shopName", "shopId", "code", "", "deliveryLeadTime", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "()Ljava/lang/Integer;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary$BestOffer;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getMinShippingPrice", "getOriginPrice", "getPrice", "getTotalPrice", "Ljava/lang/String;", "getShopName", "getShopId", "getCode", "Ljava/lang/Integer;", "getDeliveryLeadTime", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class BestOffer implements Parcelable {
        public static final Parcelable.Creator<BestOffer> CREATOR = new Creator();

        @SerializedName("code")
        private final String code;

        @SerializedName("deliveryLeadTime")
        private final Integer deliveryLeadTime;

        @SerializedName("minShippingPrice")
        private final Price minShippingPrice;

        @SerializedName("originPrice")
        private final Price originPrice;

        @SerializedName("price")
        private final Price price;

        @SerializedName("shopId")
        private final String shopId;

        @SerializedName("shopName")
        private final String shopName;

        @SerializedName("totalPrice")
        private final Price totalPrice;

        /* JADX INFO: compiled from: OffersSummary.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<BestOffer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BestOffer createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new BestOffer(parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BestOffer[] newArray(int i11) {
                return new BestOffer[i11];
            }
        }

        public BestOffer() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public static /* synthetic */ BestOffer copy$default(BestOffer bestOffer, Price price, Price price2, Price price3, Price price4, String str, String str2, String str3, Integer num, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                price = bestOffer.minShippingPrice;
            }
            if ((i11 & 2) != 0) {
                price2 = bestOffer.originPrice;
            }
            if ((i11 & 4) != 0) {
                price3 = bestOffer.price;
            }
            if ((i11 & 8) != 0) {
                price4 = bestOffer.totalPrice;
            }
            if ((i11 & 16) != 0) {
                str = bestOffer.shopName;
            }
            if ((i11 & 32) != 0) {
                str2 = bestOffer.shopId;
            }
            if ((i11 & 64) != 0) {
                str3 = bestOffer.code;
            }
            if ((i11 & 128) != 0) {
                num = bestOffer.deliveryLeadTime;
            }
            String str4 = str3;
            Integer num2 = num;
            String str5 = str;
            String str6 = str2;
            return bestOffer.copy(price, price2, price3, price4, str5, str6, str4, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Price getMinShippingPrice() {
            return this.minShippingPrice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Price getOriginPrice() {
            return this.originPrice;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Price getTotalPrice() {
            return this.totalPrice;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getShopName() {
            return this.shopName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getShopId() {
            return this.shopId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getDeliveryLeadTime() {
            return this.deliveryLeadTime;
        }

        public final BestOffer copy(Price minShippingPrice, Price originPrice, Price price, Price totalPrice, String shopName, String shopId, String code, Integer deliveryLeadTime) {
            return new BestOffer(minShippingPrice, originPrice, price, totalPrice, shopName, shopId, code, deliveryLeadTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BestOffer)) {
                return false;
            }
            BestOffer bestOffer = (BestOffer) other;
            return s.e(this.minShippingPrice, bestOffer.minShippingPrice) && s.e(this.originPrice, bestOffer.originPrice) && s.e(this.price, bestOffer.price) && s.e(this.totalPrice, bestOffer.totalPrice) && s.e(this.shopName, bestOffer.shopName) && s.e(this.shopId, bestOffer.shopId) && s.e(this.code, bestOffer.code) && s.e(this.deliveryLeadTime, bestOffer.deliveryLeadTime);
        }

        public final String getCode() {
            return this.code;
        }

        public final Integer getDeliveryLeadTime() {
            return this.deliveryLeadTime;
        }

        public final Price getMinShippingPrice() {
            return this.minShippingPrice;
        }

        public final Price getOriginPrice() {
            return this.originPrice;
        }

        public final Price getPrice() {
            return this.price;
        }

        public final String getShopId() {
            return this.shopId;
        }

        public final String getShopName() {
            return this.shopName;
        }

        public final Price getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            Price price = this.minShippingPrice;
            int iHashCode = (price == null ? 0 : price.hashCode()) * 31;
            Price price2 = this.originPrice;
            int iHashCode2 = (iHashCode + (price2 == null ? 0 : price2.hashCode())) * 31;
            Price price3 = this.price;
            int iHashCode3 = (iHashCode2 + (price3 == null ? 0 : price3.hashCode())) * 31;
            Price price4 = this.totalPrice;
            int iHashCode4 = (iHashCode3 + (price4 == null ? 0 : price4.hashCode())) * 31;
            String str = this.shopName;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.shopId;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.code;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.deliveryLeadTime;
            return iHashCode7 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "BestOffer(minShippingPrice=" + this.minShippingPrice + ", originPrice=" + this.originPrice + ", price=" + this.price + ", totalPrice=" + this.totalPrice + ", shopName=" + this.shopName + ", shopId=" + this.shopId + ", code=" + this.code + ", deliveryLeadTime=" + this.deliveryLeadTime + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            Price price = this.minShippingPrice;
            if (price == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                price.writeToParcel(dest, flags);
            }
            Price price2 = this.originPrice;
            if (price2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                price2.writeToParcel(dest, flags);
            }
            Price price3 = this.price;
            if (price3 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                price3.writeToParcel(dest, flags);
            }
            Price price4 = this.totalPrice;
            if (price4 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                price4.writeToParcel(dest, flags);
            }
            dest.writeString(this.shopName);
            dest.writeString(this.shopId);
            dest.writeString(this.code);
            Integer num = this.deliveryLeadTime;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
        }

        public BestOffer(Price price, Price price2, Price price3, Price price4, String str, String str2, String str3, Integer num) {
            this.minShippingPrice = price;
            this.originPrice = price2;
            this.price = price3;
            this.totalPrice = price4;
            this.shopName = str;
            this.shopId = str2;
            this.code = str3;
            this.deliveryLeadTime = num;
        }

        public /* synthetic */ BestOffer(Price price, Price price2, Price price3, Price price4, String str, String str2, String str3, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : price, (i11 & 2) != 0 ? null : price2, (i11 & 4) != 0 ? null : price3, (i11 & 8) != 0 ? null : price4, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? null : str2, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: OffersSummary.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OffersSummary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OffersSummary createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new OffersSummary(parcel.readInt() == 0 ? null : BestOffer.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OffersSummary[] newArray(int i11) {
            return new OffersSummary[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OffersSummary() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OffersSummary copy$default(OffersSummary offersSummary, BestOffer bestOffer, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bestOffer = offersSummary.bestOffer;
        }
        return offersSummary.copy(bestOffer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BestOffer getBestOffer() {
        return this.bestOffer;
    }

    public final OffersSummary copy(BestOffer bestOffer) {
        return new OffersSummary(bestOffer);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OffersSummary) && s.e(this.bestOffer, ((OffersSummary) other).bestOffer);
    }

    public final BestOffer getBestOffer() {
        return this.bestOffer;
    }

    public int hashCode() {
        BestOffer bestOffer = this.bestOffer;
        if (bestOffer == null) {
            return 0;
        }
        return bestOffer.hashCode();
    }

    public String toString() {
        return "OffersSummary(bestOffer=" + this.bestOffer + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        BestOffer bestOffer = this.bestOffer;
        if (bestOffer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bestOffer.writeToParcel(dest, flags);
        }
    }

    public OffersSummary(BestOffer bestOffer) {
        this.bestOffer = bestOffer;
    }

    public /* synthetic */ OffersSummary(BestOffer bestOffer, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bestOffer);
    }
}
