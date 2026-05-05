package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ReturnRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010&J¦\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010#J\u0010\u00105\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b5\u0010\u001fJ\u001a\u00108\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010!R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b>\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bB\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\bC\u0010&R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bE\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\bF\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bG\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010H\u001a\u0004\bI\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bJ\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\bK\u0010&¨\u0006L"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/ReturnRequest;", "Landroid/os/Parcelable;", "", "cancellable", "", "code", "creationTime", "Lcom/ovolab/asw/consumer2/network/model/Price;", "deliveryCost", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "refundDeliveryCost", "", "Lcom/ovolab/asw/consumer2/network/model/order/ReturnRequestEntry;", "returnEntries", "returnLabelDownloadUrl", "rma", "Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;", "status", "subTotal", "totalPrice", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/Order;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "component10", "()Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;", "component11", "component12", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/order/Order;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/ReturnRequest;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getCancellable", "Ljava/lang/String;", "getCode", "getCreationTime", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getDeliveryCost", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "getOrder", "getRefundDeliveryCost", "Ljava/util/List;", "getReturnEntries", "getReturnLabelDownloadUrl", "getRma", "Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;", "getStatus", "getSubTotal", "getTotalPrice", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReturnRequest implements Parcelable {
    public static final Parcelable.Creator<ReturnRequest> CREATOR = new Creator();

    @SerializedName("cancellable")
    private final Boolean cancellable;

    @SerializedName("code")
    private final String code;

    @SerializedName("creationTime")
    private final String creationTime;

    @SerializedName("deliveryCost")
    private final Price deliveryCost;

    @SerializedName("order")
    private final Order order;

    @SerializedName("refundDeliveryCost")
    private final Price refundDeliveryCost;

    @SerializedName("returnEntries")
    private final List<ReturnRequestEntry> returnEntries;

    @SerializedName("returnLabelDownloadUrl")
    private final String returnLabelDownloadUrl;

    @SerializedName("rma")
    private final String rma;

    @SerializedName("status")
    private final ReturnStatus status;

    @SerializedName("subTotal")
    private final Price subTotal;

    @SerializedName("totalPrice")
    private final Price totalPrice;

    /* JADX INFO: compiled from: ReturnRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ReturnRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturnRequest createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string = parcel.readString();
            String string2 = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Order orderCreateFromParcel = parcel.readInt() == 0 ? null : Order.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel2 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(ReturnRequestEntry.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ReturnRequest(boolValueOf, string, string2, priceCreateFromParcel, orderCreateFromParcel, priceCreateFromParcel2, arrayList, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ReturnStatus.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ReturnRequest[] newArray(int i11) {
            return new ReturnRequest[i11];
        }
    }

    public ReturnRequest() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnRequest copy$default(ReturnRequest returnRequest, Boolean bool, String str, String str2, Price price, Order order, Price price2, List list, String str3, String str4, ReturnStatus returnStatus, Price price3, Price price4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = returnRequest.cancellable;
        }
        if ((i11 & 2) != 0) {
            str = returnRequest.code;
        }
        if ((i11 & 4) != 0) {
            str2 = returnRequest.creationTime;
        }
        if ((i11 & 8) != 0) {
            price = returnRequest.deliveryCost;
        }
        if ((i11 & 16) != 0) {
            order = returnRequest.order;
        }
        if ((i11 & 32) != 0) {
            price2 = returnRequest.refundDeliveryCost;
        }
        if ((i11 & 64) != 0) {
            list = returnRequest.returnEntries;
        }
        if ((i11 & 128) != 0) {
            str3 = returnRequest.returnLabelDownloadUrl;
        }
        if ((i11 & 256) != 0) {
            str4 = returnRequest.rma;
        }
        if ((i11 & 512) != 0) {
            returnStatus = returnRequest.status;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            price3 = returnRequest.subTotal;
        }
        if ((i11 & 2048) != 0) {
            price4 = returnRequest.totalPrice;
        }
        Price price5 = price3;
        Price price6 = price4;
        String str5 = str4;
        ReturnStatus returnStatus2 = returnStatus;
        List list2 = list;
        String str6 = str3;
        Order order2 = order;
        Price price7 = price2;
        return returnRequest.copy(bool, str, str2, price, order2, price7, list2, str6, str5, returnStatus2, price5, price6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getCancellable() {
        return this.cancellable;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ReturnStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Price getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getDeliveryCost() {
        return this.deliveryCost;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Price getRefundDeliveryCost() {
        return this.refundDeliveryCost;
    }

    public final List<ReturnRequestEntry> component7() {
        return this.returnEntries;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReturnLabelDownloadUrl() {
        return this.returnLabelDownloadUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRma() {
        return this.rma;
    }

    public final ReturnRequest copy(Boolean cancellable, String code, String creationTime, Price deliveryCost, Order order, Price refundDeliveryCost, List<ReturnRequestEntry> returnEntries, String returnLabelDownloadUrl, String rma, ReturnStatus status, Price subTotal, Price totalPrice) {
        return new ReturnRequest(cancellable, code, creationTime, deliveryCost, order, refundDeliveryCost, returnEntries, returnLabelDownloadUrl, rma, status, subTotal, totalPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnRequest)) {
            return false;
        }
        ReturnRequest returnRequest = (ReturnRequest) other;
        return s.e(this.cancellable, returnRequest.cancellable) && s.e(this.code, returnRequest.code) && s.e(this.creationTime, returnRequest.creationTime) && s.e(this.deliveryCost, returnRequest.deliveryCost) && s.e(this.order, returnRequest.order) && s.e(this.refundDeliveryCost, returnRequest.refundDeliveryCost) && s.e(this.returnEntries, returnRequest.returnEntries) && s.e(this.returnLabelDownloadUrl, returnRequest.returnLabelDownloadUrl) && s.e(this.rma, returnRequest.rma) && this.status == returnRequest.status && s.e(this.subTotal, returnRequest.subTotal) && s.e(this.totalPrice, returnRequest.totalPrice);
    }

    public final Boolean getCancellable() {
        return this.cancellable;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCreationTime() {
        return this.creationTime;
    }

    public final Price getDeliveryCost() {
        return this.deliveryCost;
    }

    public final Order getOrder() {
        return this.order;
    }

    public final Price getRefundDeliveryCost() {
        return this.refundDeliveryCost;
    }

    public final List<ReturnRequestEntry> getReturnEntries() {
        return this.returnEntries;
    }

    public final String getReturnLabelDownloadUrl() {
        return this.returnLabelDownloadUrl;
    }

    public final String getRma() {
        return this.rma;
    }

    public final ReturnStatus getStatus() {
        return this.status;
    }

    public final Price getSubTotal() {
        return this.subTotal;
    }

    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        Boolean bool = this.cancellable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.creationTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Price price = this.deliveryCost;
        int iHashCode4 = (iHashCode3 + (price == null ? 0 : price.hashCode())) * 31;
        Order order = this.order;
        int iHashCode5 = (iHashCode4 + (order == null ? 0 : order.hashCode())) * 31;
        Price price2 = this.refundDeliveryCost;
        int iHashCode6 = (iHashCode5 + (price2 == null ? 0 : price2.hashCode())) * 31;
        List<ReturnRequestEntry> list = this.returnEntries;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.returnLabelDownloadUrl;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rma;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ReturnStatus returnStatus = this.status;
        int iHashCode10 = (iHashCode9 + (returnStatus == null ? 0 : returnStatus.hashCode())) * 31;
        Price price3 = this.subTotal;
        int iHashCode11 = (iHashCode10 + (price3 == null ? 0 : price3.hashCode())) * 31;
        Price price4 = this.totalPrice;
        return iHashCode11 + (price4 != null ? price4.hashCode() : 0);
    }

    public String toString() {
        return "ReturnRequest(cancellable=" + this.cancellable + ", code=" + this.code + ", creationTime=" + this.creationTime + ", deliveryCost=" + this.deliveryCost + ", order=" + this.order + ", refundDeliveryCost=" + this.refundDeliveryCost + ", returnEntries=" + this.returnEntries + ", returnLabelDownloadUrl=" + this.returnLabelDownloadUrl + ", rma=" + this.rma + ", status=" + this.status + ", subTotal=" + this.subTotal + ", totalPrice=" + this.totalPrice + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.cancellable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.code);
        dest.writeString(this.creationTime);
        Price price = this.deliveryCost;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Order order = this.order;
        if (order == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            order.writeToParcel(dest, flags);
        }
        Price price2 = this.refundDeliveryCost;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        List<ReturnRequestEntry> list = this.returnEntries;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ReturnRequestEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.returnLabelDownloadUrl);
        dest.writeString(this.rma);
        ReturnStatus returnStatus = this.status;
        if (returnStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            returnStatus.writeToParcel(dest, flags);
        }
        Price price3 = this.subTotal;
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
    }

    public ReturnRequest(Boolean bool, String str, String str2, Price price, Order order, Price price2, List<ReturnRequestEntry> list, String str3, String str4, ReturnStatus returnStatus, Price price3, Price price4) {
        this.cancellable = bool;
        this.code = str;
        this.creationTime = str2;
        this.deliveryCost = price;
        this.order = order;
        this.refundDeliveryCost = price2;
        this.returnEntries = list;
        this.returnLabelDownloadUrl = str3;
        this.rma = str4;
        this.status = returnStatus;
        this.subTotal = price3;
        this.totalPrice = price4;
    }

    public /* synthetic */ ReturnRequest(Boolean bool, String str, String str2, Price price, Order order, Price price2, List list, String str3, String str4, ReturnStatus returnStatus, Price price3, Price price4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : price, (i11 & 16) != 0 ? null : order, (i11 & 32) != 0 ? null : price2, (i11 & 64) != 0 ? null : list, (i11 & 128) != 0 ? null : str3, (i11 & 256) != 0 ? null : str4, (i11 & 512) != 0 ? null : returnStatus, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : price3, (i11 & 2048) != 0 ? null : price4);
    }
}
