package com.ovolab.criteo.request;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import r00.b;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u00ad\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006<"}, d2 = {"Lcom/ovolab/criteo/request/CriteoDeliveryViewItemQuery;", "Lcom/ovolab/criteo/request/CriteoDeliveryRequest;", "availability", "", "block", "criteoPartnerId", "customerId", "eventType", "item", "parentItem", "listPrice", "", "pageId", "price", "retailerVisitorId", "noLog", "filters", "deviceId", "deviceIdType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvailability", "()Ljava/lang/String;", "getBlock", "getCriteoPartnerId", "getCustomerId", "getDeviceId", "getDeviceIdType", "getEventType", "getFilters", "getItem", "getListPrice", "()D", "getNoLog", "getPageId", "getParentItem", "getPrice", "getRetailerVisitorId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoDeliveryViewItemQuery extends CriteoDeliveryRequest {
    private final String availability;
    private final String block;

    @SerializedName("criteo-partner-id")
    private final String criteoPartnerId;

    @SerializedName("customer-id")
    private final String customerId;

    @SerializedName("device-id")
    private final String deviceId;

    @SerializedName("device-id-type")
    private final String deviceIdType;

    @SerializedName("event-type")
    private final String eventType;

    @SerializedName("filters")
    private final String filters;

    @SerializedName("item")
    private final String item;

    @SerializedName("list-price")
    private final double listPrice;

    @SerializedName("nolog")
    private final String noLog;

    @SerializedName("page-id")
    private final String pageId;

    @SerializedName("parent-item")
    private final String parentItem;

    @SerializedName("price")
    private final double price;

    @SerializedName("retailer-visitor-id")
    private final String retailerVisitorId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CriteoDeliveryViewItemQuery(String availability, String block, String criteoPartnerId, String str, String eventType, String item, String str2, double d11, String pageId, double d12, String str3, String str4, String str5, String str6, String str7) {
        super(null);
        s.i(availability, "availability");
        s.i(block, "block");
        s.i(criteoPartnerId, "criteoPartnerId");
        s.i(eventType, "eventType");
        s.i(item, "item");
        s.i(pageId, "pageId");
        this.availability = availability;
        this.block = block;
        this.criteoPartnerId = criteoPartnerId;
        this.customerId = str;
        this.eventType = eventType;
        this.item = item;
        this.parentItem = str2;
        this.listPrice = d11;
        this.pageId = pageId;
        this.price = d12;
        this.retailerVisitorId = str3;
        this.noLog = str4;
        this.filters = str5;
        this.deviceId = str6;
        this.deviceIdType = str7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvailability() {
        return this.availability;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRetailerVisitorId() {
        return this.retailerVisitorId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNoLog() {
        return this.noLog;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFilters() {
        return this.filters;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDeviceIdType() {
        return this.deviceIdType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCriteoPartnerId() {
        return this.criteoPartnerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getParentItem() {
        return this.parentItem;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getListPrice() {
        return this.listPrice;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    public final CriteoDeliveryViewItemQuery copy(String availability, String block, String criteoPartnerId, String customerId, String eventType, String item, String parentItem, double listPrice, String pageId, double price, String retailerVisitorId, String noLog, String filters, String deviceId, String deviceIdType) {
        s.i(availability, "availability");
        s.i(block, "block");
        s.i(criteoPartnerId, "criteoPartnerId");
        s.i(eventType, "eventType");
        s.i(item, "item");
        s.i(pageId, "pageId");
        return new CriteoDeliveryViewItemQuery(availability, block, criteoPartnerId, customerId, eventType, item, parentItem, listPrice, pageId, price, retailerVisitorId, noLog, filters, deviceId, deviceIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoDeliveryViewItemQuery)) {
            return false;
        }
        CriteoDeliveryViewItemQuery criteoDeliveryViewItemQuery = (CriteoDeliveryViewItemQuery) other;
        return s.e(this.availability, criteoDeliveryViewItemQuery.availability) && s.e(this.block, criteoDeliveryViewItemQuery.block) && s.e(this.criteoPartnerId, criteoDeliveryViewItemQuery.criteoPartnerId) && s.e(this.customerId, criteoDeliveryViewItemQuery.customerId) && s.e(this.eventType, criteoDeliveryViewItemQuery.eventType) && s.e(this.item, criteoDeliveryViewItemQuery.item) && s.e(this.parentItem, criteoDeliveryViewItemQuery.parentItem) && Double.compare(this.listPrice, criteoDeliveryViewItemQuery.listPrice) == 0 && s.e(this.pageId, criteoDeliveryViewItemQuery.pageId) && Double.compare(this.price, criteoDeliveryViewItemQuery.price) == 0 && s.e(this.retailerVisitorId, criteoDeliveryViewItemQuery.retailerVisitorId) && s.e(this.noLog, criteoDeliveryViewItemQuery.noLog) && s.e(this.filters, criteoDeliveryViewItemQuery.filters) && s.e(this.deviceId, criteoDeliveryViewItemQuery.deviceId) && s.e(this.deviceIdType, criteoDeliveryViewItemQuery.deviceIdType);
    }

    public final String getAvailability() {
        return this.availability;
    }

    public final String getBlock() {
        return this.block;
    }

    public final String getCriteoPartnerId() {
        return this.criteoPartnerId;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceIdType() {
        return this.deviceIdType;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getFilters() {
        return this.filters;
    }

    public final String getItem() {
        return this.item;
    }

    public final double getListPrice() {
        return this.listPrice;
    }

    public final String getNoLog() {
        return this.noLog;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getParentItem() {
        return this.parentItem;
    }

    public final double getPrice() {
        return this.price;
    }

    public final String getRetailerVisitorId() {
        return this.retailerVisitorId;
    }

    public int hashCode() {
        int iA = b.a(this.criteoPartnerId, b.a(this.block, this.availability.hashCode() * 31, 31), 31);
        String str = this.customerId;
        int iA2 = b.a(this.item, b.a(this.eventType, (iA + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.parentItem;
        int iHashCode = (Double.hashCode(this.price) + b.a(this.pageId, (Double.hashCode(this.listPrice) + ((iA2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31)) * 31;
        String str3 = this.retailerVisitorId;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noLog;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.filters;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceId;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceIdType;
        return iHashCode5 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "CriteoDeliveryViewItemQuery(availability=" + this.availability + ", block=" + this.block + ", criteoPartnerId=" + this.criteoPartnerId + ", customerId=" + this.customerId + ", eventType=" + this.eventType + ", item=" + this.item + ", parentItem=" + this.parentItem + ", listPrice=" + this.listPrice + ", pageId=" + this.pageId + ", price=" + this.price + ", retailerVisitorId=" + this.retailerVisitorId + ", noLog=" + this.noLog + ", filters=" + this.filters + ", deviceId=" + this.deviceId + ", deviceIdType=" + this.deviceIdType + ')';
    }

    public /* synthetic */ CriteoDeliveryViewItemQuery(String str, String str2, String str3, String str4, String str5, String str6, String str7, double d11, String str8, double d12, String str9, String str10, String str11, String str12, String str13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? d.R2 : str, (i11 & 2) != 0 ? d.R2 : str2, str3, (i11 & 8) != 0 ? null : str4, str5, str6, str7, d11, str8, d12, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10, (i11 & 4096) != 0 ? null : str11, (i11 & 8192) != 0 ? null : str12, (i11 & 16384) != 0 ? null : str13);
    }
}
