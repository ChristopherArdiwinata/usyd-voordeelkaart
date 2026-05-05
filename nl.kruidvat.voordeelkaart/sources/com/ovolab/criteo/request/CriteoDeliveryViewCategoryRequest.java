package com.ovolab.criteo.request;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r00.b;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J¡\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00067"}, d2 = {"Lcom/ovolab/criteo/request/CriteoDeliveryViewCategoryRequest;", "Lcom/ovolab/criteo/request/CriteoDeliveryRequest;", "block", "", "category", "criteoPartnerId", "customerId", "eventType", "filters", "item", "listSize", "pageId", "pageNumber", "retailerVisitorId", "noLog", "deviceId", "deviceIdType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlock", "()Ljava/lang/String;", "getCategory", "getCriteoPartnerId", "getCustomerId", "getDeviceId", "getDeviceIdType", "getEventType", "getFilters", "getItem", "getListSize", "getNoLog", "getPageId", "getPageNumber", "getRetailerVisitorId", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoDeliveryViewCategoryRequest extends CriteoDeliveryRequest {
    private final String block;

    @SerializedName("category")
    private final String category;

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

    @SerializedName("list-size")
    private final String listSize;

    @SerializedName("nolog")
    private final String noLog;

    @SerializedName("page-id")
    private final String pageId;

    @SerializedName("page-number")
    private final String pageNumber;

    @SerializedName("retailer-visitor-id")
    private final String retailerVisitorId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CriteoDeliveryViewCategoryRequest(String block, String category, String criteoPartnerId, String str, String eventType, String str2, String item, String listSize, String pageId, String pageNumber, String str3, String str4, String str5, String str6) {
        super(null);
        s.i(block, "block");
        s.i(category, "category");
        s.i(criteoPartnerId, "criteoPartnerId");
        s.i(eventType, "eventType");
        s.i(item, "item");
        s.i(listSize, "listSize");
        s.i(pageId, "pageId");
        s.i(pageNumber, "pageNumber");
        this.block = block;
        this.category = category;
        this.criteoPartnerId = criteoPartnerId;
        this.customerId = str;
        this.eventType = eventType;
        this.filters = str2;
        this.item = item;
        this.listSize = listSize;
        this.pageId = pageId;
        this.pageNumber = pageNumber;
        this.retailerVisitorId = str3;
        this.noLog = str4;
        this.deviceId = str5;
        this.deviceIdType = str6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPageNumber() {
        return this.pageNumber;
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
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDeviceIdType() {
        return this.deviceIdType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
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
    public final String getFilters() {
        return this.filters;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getListSize() {
        return this.listSize;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    public final CriteoDeliveryViewCategoryRequest copy(String block, String category, String criteoPartnerId, String customerId, String eventType, String filters, String item, String listSize, String pageId, String pageNumber, String retailerVisitorId, String noLog, String deviceId, String deviceIdType) {
        s.i(block, "block");
        s.i(category, "category");
        s.i(criteoPartnerId, "criteoPartnerId");
        s.i(eventType, "eventType");
        s.i(item, "item");
        s.i(listSize, "listSize");
        s.i(pageId, "pageId");
        s.i(pageNumber, "pageNumber");
        return new CriteoDeliveryViewCategoryRequest(block, category, criteoPartnerId, customerId, eventType, filters, item, listSize, pageId, pageNumber, retailerVisitorId, noLog, deviceId, deviceIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoDeliveryViewCategoryRequest)) {
            return false;
        }
        CriteoDeliveryViewCategoryRequest criteoDeliveryViewCategoryRequest = (CriteoDeliveryViewCategoryRequest) other;
        return s.e(this.block, criteoDeliveryViewCategoryRequest.block) && s.e(this.category, criteoDeliveryViewCategoryRequest.category) && s.e(this.criteoPartnerId, criteoDeliveryViewCategoryRequest.criteoPartnerId) && s.e(this.customerId, criteoDeliveryViewCategoryRequest.customerId) && s.e(this.eventType, criteoDeliveryViewCategoryRequest.eventType) && s.e(this.filters, criteoDeliveryViewCategoryRequest.filters) && s.e(this.item, criteoDeliveryViewCategoryRequest.item) && s.e(this.listSize, criteoDeliveryViewCategoryRequest.listSize) && s.e(this.pageId, criteoDeliveryViewCategoryRequest.pageId) && s.e(this.pageNumber, criteoDeliveryViewCategoryRequest.pageNumber) && s.e(this.retailerVisitorId, criteoDeliveryViewCategoryRequest.retailerVisitorId) && s.e(this.noLog, criteoDeliveryViewCategoryRequest.noLog) && s.e(this.deviceId, criteoDeliveryViewCategoryRequest.deviceId) && s.e(this.deviceIdType, criteoDeliveryViewCategoryRequest.deviceIdType);
    }

    public final String getBlock() {
        return this.block;
    }

    public final String getCategory() {
        return this.category;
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

    public final String getListSize() {
        return this.listSize;
    }

    public final String getNoLog() {
        return this.noLog;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageNumber() {
        return this.pageNumber;
    }

    public final String getRetailerVisitorId() {
        return this.retailerVisitorId;
    }

    public int hashCode() {
        int iA = b.a(this.criteoPartnerId, b.a(this.category, this.block.hashCode() * 31, 31), 31);
        String str = this.customerId;
        int iA2 = b.a(this.eventType, (iA + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.filters;
        int iA3 = b.a(this.pageNumber, b.a(this.pageId, b.a(this.listSize, b.a(this.item, (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31), 31);
        String str3 = this.retailerVisitorId;
        int iHashCode = (iA3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noLog;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceIdType;
        return iHashCode3 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CriteoDeliveryViewCategoryRequest(block=" + this.block + ", category=" + this.category + ", criteoPartnerId=" + this.criteoPartnerId + ", customerId=" + this.customerId + ", eventType=" + this.eventType + ", filters=" + this.filters + ", item=" + this.item + ", listSize=" + this.listSize + ", pageId=" + this.pageId + ", pageNumber=" + this.pageNumber + ", retailerVisitorId=" + this.retailerVisitorId + ", noLog=" + this.noLog + ", deviceId=" + this.deviceId + ", deviceIdType=" + this.deviceIdType + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ CriteoDeliveryViewCategoryRequest(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
        /*
            r17 = this;
            r0 = r32
            r1 = r0 & 1
            if (r1 == 0) goto La
            java.lang.String r1 = "0"
            r3 = r1
            goto Lc
        La:
            r3 = r18
        Lc:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L13
            r6 = r2
            goto L15
        L13:
            r6 = r21
        L15:
            r1 = r0 & 32
            if (r1 == 0) goto L1b
            r8 = r2
            goto L1d
        L1b:
            r8 = r23
        L1d:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L23
            r13 = r2
            goto L25
        L23:
            r13 = r28
        L25:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2b
            r14 = r2
            goto L2d
        L2b:
            r14 = r29
        L2d:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L33
            r15 = r2
            goto L35
        L33:
            r15 = r30
        L35:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L4c
            r16 = r2
            r4 = r19
            r5 = r20
            r7 = r22
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r2 = r17
            goto L5e
        L4c:
            r16 = r31
            r2 = r17
            r4 = r19
            r5 = r20
            r7 = r22
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
        L5e:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.request.CriteoDeliveryViewCategoryRequest.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
