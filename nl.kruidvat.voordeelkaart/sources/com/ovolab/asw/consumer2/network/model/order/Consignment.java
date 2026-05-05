package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010*J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010*J\u0012\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010*J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010*J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010*J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010*J\u0012\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0018\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b;\u00100J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010*J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010*J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010*J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010*J\u0012\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b@\u00104J\u0012\u0010A\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bA\u00104J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010*J\u008c\u0002\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bE\u0010*J\u0010\u0010F\u001a\u00020\"HÖ\u0001¢\u0006\u0004\bF\u0010(J\u001a\u0010I\u001a\u00020\r2\b\u0010H\u001a\u0004\u0018\u00010GHÖ\u0003¢\u0006\u0004\bI\u0010JR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010K\u001a\u0004\bL\u0010*R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010M\u001a\u0004\bN\u0010,R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010O\u001a\u0004\bP\u0010.R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010Q\u001a\u0004\bR\u00100R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010K\u001a\u0004\bS\u0010*R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010K\u001a\u0004\bT\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010U\u001a\u0004\bV\u00104R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010K\u001a\u0004\bW\u0010*R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010K\u001a\u0004\bX\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010K\u001a\u0004\bY\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010K\u001a\u0004\bZ\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010[\u001a\u0004\b\\\u0010:R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Q\u001a\u0004\b]\u00100R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010K\u001a\u0004\b^\u0010*R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010K\u001a\u0004\b_\u0010*R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010K\u001a\u0004\b`\u0010*R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010K\u001a\u0004\ba\u0010*R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010U\u001a\u0004\bb\u00104R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010U\u001a\u0004\bc\u00104R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010K\u001a\u0004\bd\u0010*¨\u0006e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "Landroid/os/Parcelable;", "", "statusDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "shippingAddress", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "deliveryPointOfService", "", "Lcom/ovolab/asw/consumer2/network/model/order/Package;", "packages", "returnNoteUrl", "shippingModeLabel", "", "customerDebited", "einvoiceNumber", "targetShipDate", "code", "status", "Lcom/ovolab/asw/consumer2/network/model/order/Warehouse;", "warehouse", "Lcom/ovolab/asw/consumer2/network/model/order/ConsignmentEntry;", "entries", "trackingUrl", "trackingID", "marketplaceStatus", "marketplaceStatusLabel", "canWriteMessage", "canEvaluate", "statusDisplay", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/Warehouse;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/order/Warehouse;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/Warehouse;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatusDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getShippingAddress", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getDeliveryPointOfService", "Ljava/util/List;", "getPackages", "getReturnNoteUrl", "getShippingModeLabel", "Ljava/lang/Boolean;", "getCustomerDebited", "getEinvoiceNumber", "getTargetShipDate", "getCode", "getStatus", "Lcom/ovolab/asw/consumer2/network/model/order/Warehouse;", "getWarehouse", "getEntries", "getTrackingUrl", "getTrackingID", "getMarketplaceStatus", "getMarketplaceStatusLabel", "getCanWriteMessage", "getCanEvaluate", "getStatusDisplay", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Consignment implements Parcelable {
    public static final Parcelable.Creator<Consignment> CREATOR = new Creator();

    @SerializedName("canEvaluate")
    private final Boolean canEvaluate;

    @SerializedName("canWriteMessage")
    private final Boolean canWriteMessage;

    @SerializedName("code")
    private final String code;

    @SerializedName("customerDebited")
    private final Boolean customerDebited;

    @SerializedName("deliveryPointOfService")
    private final StoreStock deliveryPointOfService;

    @SerializedName("einvoiceNumber")
    private final String einvoiceNumber;

    @SerializedName("entries")
    private final List<ConsignmentEntry> entries;

    @SerializedName("marketplaceStatus")
    private final String marketplaceStatus;

    @SerializedName("marketplaceStatusLabel")
    private final String marketplaceStatusLabel;

    @SerializedName("packages")
    private final List<Package> packages;

    @SerializedName("returnNoteUrl")
    private final String returnNoteUrl;

    @SerializedName("shippingAddress")
    private final Address shippingAddress;

    @SerializedName("shippingModeLabel")
    private final String shippingModeLabel;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusDate")
    private final String statusDate;

    @SerializedName("statusDisplay")
    private final String statusDisplay;

    @SerializedName("targetShipDate")
    private final String targetShipDate;

    @SerializedName("trackingID")
    private final String trackingID;

    @SerializedName("trackingUrl")
    private final String trackingUrl;

    @SerializedName("warehouse")
    private final Warehouse warehouse;

    /* JADX INFO: compiled from: OrderEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Consignment> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Consignment createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            String str;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            StoreStock storeStockCreateFromParcel = parcel.readInt() == 0 ? null : StoreStock.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Package.CREATOR.createFromParcel(parcel));
                }
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            Warehouse warehouseCreateFromParcel = parcel.readInt() == 0 ? null : Warehouse.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                int i14 = 0;
                while (true) {
                    str = string2;
                    if (i14 == i13) {
                        break;
                    }
                    arrayList2.add(ConsignmentEntry.CREATOR.createFromParcel(parcel));
                    i14++;
                    string2 = str;
                }
            } else {
                arrayList2 = null;
                str = string2;
            }
            ArrayList arrayList3 = arrayList2;
            return new Consignment(string, addressCreateFromParcel, storeStockCreateFromParcel, arrayList, str, string3, boolValueOf, string4, string5, string6, string7, warehouseCreateFromParcel, arrayList3, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Consignment[] newArray(int i11) {
            return new Consignment[i11];
        }
    }

    public Consignment(String str, Address address, StoreStock storeStock, List<Package> list, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, Warehouse warehouse, List<ConsignmentEntry> list2, String str8, String str9, String str10, String str11, Boolean bool2, Boolean bool3, String str12) {
        this.statusDate = str;
        this.shippingAddress = address;
        this.deliveryPointOfService = storeStock;
        this.packages = list;
        this.returnNoteUrl = str2;
        this.shippingModeLabel = str3;
        this.customerDebited = bool;
        this.einvoiceNumber = str4;
        this.targetShipDate = str5;
        this.code = str6;
        this.status = str7;
        this.warehouse = warehouse;
        this.entries = list2;
        this.trackingUrl = str8;
        this.trackingID = str9;
        this.marketplaceStatus = str10;
        this.marketplaceStatusLabel = str11;
        this.canWriteMessage = bool2;
        this.canEvaluate = bool3;
        this.statusDisplay = str12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Consignment copy$default(Consignment consignment, String str, Address address, StoreStock storeStock, List list, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, Warehouse warehouse, List list2, String str8, String str9, String str10, String str11, Boolean bool2, Boolean bool3, String str12, int i11, Object obj) {
        String str13;
        Boolean bool4;
        String str14 = (i11 & 1) != 0 ? consignment.statusDate : str;
        Address address2 = (i11 & 2) != 0 ? consignment.shippingAddress : address;
        StoreStock storeStock2 = (i11 & 4) != 0 ? consignment.deliveryPointOfService : storeStock;
        List list3 = (i11 & 8) != 0 ? consignment.packages : list;
        String str15 = (i11 & 16) != 0 ? consignment.returnNoteUrl : str2;
        String str16 = (i11 & 32) != 0 ? consignment.shippingModeLabel : str3;
        Boolean bool5 = (i11 & 64) != 0 ? consignment.customerDebited : bool;
        String str17 = (i11 & 128) != 0 ? consignment.einvoiceNumber : str4;
        String str18 = (i11 & 256) != 0 ? consignment.targetShipDate : str5;
        String str19 = (i11 & 512) != 0 ? consignment.code : str6;
        String str20 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? consignment.status : str7;
        Warehouse warehouse2 = (i11 & 2048) != 0 ? consignment.warehouse : warehouse;
        List list4 = (i11 & 4096) != 0 ? consignment.entries : list2;
        String str21 = (i11 & 8192) != 0 ? consignment.trackingUrl : str8;
        String str22 = str14;
        String str23 = (i11 & 16384) != 0 ? consignment.trackingID : str9;
        String str24 = (i11 & 32768) != 0 ? consignment.marketplaceStatus : str10;
        String str25 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? consignment.marketplaceStatusLabel : str11;
        Boolean bool6 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? consignment.canWriteMessage : bool2;
        Boolean bool7 = (i11 & 262144) != 0 ? consignment.canEvaluate : bool3;
        if ((i11 & 524288) != 0) {
            bool4 = bool7;
            str13 = consignment.statusDisplay;
        } else {
            str13 = str12;
            bool4 = bool7;
        }
        return consignment.copy(str22, address2, storeStock2, list3, str15, str16, bool5, str17, str18, str19, str20, warehouse2, list4, str21, str23, str24, str25, bool6, bool4, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatusDate() {
        return this.statusDate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Warehouse getWarehouse() {
        return this.warehouse;
    }

    public final List<ConsignmentEntry> component13() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTrackingUrl() {
        return this.trackingUrl;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTrackingID() {
        return this.trackingID;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMarketplaceStatus() {
        return this.marketplaceStatus;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMarketplaceStatusLabel() {
        return this.marketplaceStatusLabel;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getCanWriteMessage() {
        return this.canWriteMessage;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getCanEvaluate() {
        return this.canEvaluate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getShippingAddress() {
        return this.shippingAddress;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getStatusDisplay() {
        return this.statusDisplay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    public final List<Package> component4() {
        return this.packages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReturnNoteUrl() {
        return this.returnNoteUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShippingModeLabel() {
        return this.shippingModeLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getCustomerDebited() {
        return this.customerDebited;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEinvoiceNumber() {
        return this.einvoiceNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTargetShipDate() {
        return this.targetShipDate;
    }

    public final Consignment copy(String statusDate, Address shippingAddress, StoreStock deliveryPointOfService, List<Package> packages, String returnNoteUrl, String shippingModeLabel, Boolean customerDebited, String einvoiceNumber, String targetShipDate, String code, String status, Warehouse warehouse, List<ConsignmentEntry> entries, String trackingUrl, String trackingID, String marketplaceStatus, String marketplaceStatusLabel, Boolean canWriteMessage, Boolean canEvaluate, String statusDisplay) {
        return new Consignment(statusDate, shippingAddress, deliveryPointOfService, packages, returnNoteUrl, shippingModeLabel, customerDebited, einvoiceNumber, targetShipDate, code, status, warehouse, entries, trackingUrl, trackingID, marketplaceStatus, marketplaceStatusLabel, canWriteMessage, canEvaluate, statusDisplay);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Consignment)) {
            return false;
        }
        Consignment consignment = (Consignment) other;
        return s.e(this.statusDate, consignment.statusDate) && s.e(this.shippingAddress, consignment.shippingAddress) && s.e(this.deliveryPointOfService, consignment.deliveryPointOfService) && s.e(this.packages, consignment.packages) && s.e(this.returnNoteUrl, consignment.returnNoteUrl) && s.e(this.shippingModeLabel, consignment.shippingModeLabel) && s.e(this.customerDebited, consignment.customerDebited) && s.e(this.einvoiceNumber, consignment.einvoiceNumber) && s.e(this.targetShipDate, consignment.targetShipDate) && s.e(this.code, consignment.code) && s.e(this.status, consignment.status) && s.e(this.warehouse, consignment.warehouse) && s.e(this.entries, consignment.entries) && s.e(this.trackingUrl, consignment.trackingUrl) && s.e(this.trackingID, consignment.trackingID) && s.e(this.marketplaceStatus, consignment.marketplaceStatus) && s.e(this.marketplaceStatusLabel, consignment.marketplaceStatusLabel) && s.e(this.canWriteMessage, consignment.canWriteMessage) && s.e(this.canEvaluate, consignment.canEvaluate) && s.e(this.statusDisplay, consignment.statusDisplay);
    }

    public final Boolean getCanEvaluate() {
        return this.canEvaluate;
    }

    public final Boolean getCanWriteMessage() {
        return this.canWriteMessage;
    }

    public final String getCode() {
        return this.code;
    }

    public final Boolean getCustomerDebited() {
        return this.customerDebited;
    }

    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    public final String getEinvoiceNumber() {
        return this.einvoiceNumber;
    }

    public final List<ConsignmentEntry> getEntries() {
        return this.entries;
    }

    public final String getMarketplaceStatus() {
        return this.marketplaceStatus;
    }

    public final String getMarketplaceStatusLabel() {
        return this.marketplaceStatusLabel;
    }

    public final List<Package> getPackages() {
        return this.packages;
    }

    public final String getReturnNoteUrl() {
        return this.returnNoteUrl;
    }

    public final Address getShippingAddress() {
        return this.shippingAddress;
    }

    public final String getShippingModeLabel() {
        return this.shippingModeLabel;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDate() {
        return this.statusDate;
    }

    public final String getStatusDisplay() {
        return this.statusDisplay;
    }

    public final String getTargetShipDate() {
        return this.targetShipDate;
    }

    public final String getTrackingID() {
        return this.trackingID;
    }

    public final String getTrackingUrl() {
        return this.trackingUrl;
    }

    public final Warehouse getWarehouse() {
        return this.warehouse;
    }

    public int hashCode() {
        String str = this.statusDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.shippingAddress;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        StoreStock storeStock = this.deliveryPointOfService;
        int iHashCode3 = (iHashCode2 + (storeStock == null ? 0 : storeStock.hashCode())) * 31;
        List<Package> list = this.packages;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.returnNoteUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shippingModeLabel;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.customerDebited;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.einvoiceNumber;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.targetShipDate;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.code;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.status;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Warehouse warehouse = this.warehouse;
        int iHashCode12 = (iHashCode11 + (warehouse == null ? 0 : warehouse.hashCode())) * 31;
        List<ConsignmentEntry> list2 = this.entries;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.trackingUrl;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.trackingID;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.marketplaceStatus;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.marketplaceStatusLabel;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.canWriteMessage;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canEvaluate;
        int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str12 = this.statusDisplay;
        return iHashCode19 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "Consignment(statusDate=" + this.statusDate + ", shippingAddress=" + this.shippingAddress + ", deliveryPointOfService=" + this.deliveryPointOfService + ", packages=" + this.packages + ", returnNoteUrl=" + this.returnNoteUrl + ", shippingModeLabel=" + this.shippingModeLabel + ", customerDebited=" + this.customerDebited + ", einvoiceNumber=" + this.einvoiceNumber + ", targetShipDate=" + this.targetShipDate + ", code=" + this.code + ", status=" + this.status + ", warehouse=" + this.warehouse + ", entries=" + this.entries + ", trackingUrl=" + this.trackingUrl + ", trackingID=" + this.trackingID + ", marketplaceStatus=" + this.marketplaceStatus + ", marketplaceStatusLabel=" + this.marketplaceStatusLabel + ", canWriteMessage=" + this.canWriteMessage + ", canEvaluate=" + this.canEvaluate + ", statusDisplay=" + this.statusDisplay + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.statusDate);
        Address address = this.shippingAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        StoreStock storeStock = this.deliveryPointOfService;
        if (storeStock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStock.writeToParcel(dest, flags);
        }
        List<Package> list = this.packages;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Package> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.returnNoteUrl);
        dest.writeString(this.shippingModeLabel);
        Boolean bool = this.customerDebited;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.einvoiceNumber);
        dest.writeString(this.targetShipDate);
        dest.writeString(this.code);
        dest.writeString(this.status);
        Warehouse warehouse = this.warehouse;
        if (warehouse == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            warehouse.writeToParcel(dest, flags);
        }
        List<ConsignmentEntry> list2 = this.entries;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<ConsignmentEntry> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.trackingUrl);
        dest.writeString(this.trackingID);
        dest.writeString(this.marketplaceStatus);
        dest.writeString(this.marketplaceStatusLabel);
        Boolean bool2 = this.canWriteMessage;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.canEvaluate;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.statusDisplay);
    }

    public /* synthetic */ Consignment(String str, Address address, StoreStock storeStock, List list, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, Warehouse warehouse, List list2, String str8, String str9, String str10, String str11, Boolean bool2, Boolean bool3, String str12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : address, (i11 & 4) != 0 ? null : storeStock, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : bool, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? null : str6, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str7, (i11 & 2048) != 0 ? null : warehouse, list2, (i11 & 8192) != 0 ? null : str8, (i11 & 16384) != 0 ? null : str9, (32768 & i11) != 0 ? null : str10, (65536 & i11) != 0 ? null : str11, (131072 & i11) != 0 ? null : bool2, (262144 & i11) != 0 ? null : bool3, (i11 & 524288) != 0 ? null : str12);
    }
}
