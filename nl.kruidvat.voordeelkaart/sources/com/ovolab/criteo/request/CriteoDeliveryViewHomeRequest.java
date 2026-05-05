package com.ovolab.criteo.request;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r00.b;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006("}, d2 = {"Lcom/ovolab/criteo/request/CriteoDeliveryViewHomeRequest;", "Lcom/ovolab/criteo/request/CriteoDeliveryRequest;", "block", "", "criteoPartnerId", "customerId", "eventType", "pageId", "retailerVisitorId", "noLog", "deviceId", "deviceIdType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlock", "()Ljava/lang/String;", "getCriteoPartnerId", "getCustomerId", "getDeviceId", "getDeviceIdType", "getEventType", "getNoLog", "getPageId", "getRetailerVisitorId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CriteoDeliveryViewHomeRequest extends CriteoDeliveryRequest {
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

    @SerializedName("nolog")
    private final String noLog;

    @SerializedName("page-id")
    private final String pageId;

    @SerializedName("retailer-visitor-id")
    private final String retailerVisitorId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CriteoDeliveryViewHomeRequest(String block, String str, String str2, String eventType, String pageId, String str3, String str4, String str5, String str6) {
        super(null);
        s.i(block, "block");
        s.i(eventType, "eventType");
        s.i(pageId, "pageId");
        this.block = block;
        this.criteoPartnerId = str;
        this.customerId = str2;
        this.eventType = eventType;
        this.pageId = pageId;
        this.retailerVisitorId = str3;
        this.noLog = str4;
        this.deviceId = str5;
        this.deviceIdType = str6;
    }

    public static /* synthetic */ CriteoDeliveryViewHomeRequest copy$default(CriteoDeliveryViewHomeRequest criteoDeliveryViewHomeRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = criteoDeliveryViewHomeRequest.block;
        }
        if ((i11 & 2) != 0) {
            str2 = criteoDeliveryViewHomeRequest.criteoPartnerId;
        }
        if ((i11 & 4) != 0) {
            str3 = criteoDeliveryViewHomeRequest.customerId;
        }
        if ((i11 & 8) != 0) {
            str4 = criteoDeliveryViewHomeRequest.eventType;
        }
        if ((i11 & 16) != 0) {
            str5 = criteoDeliveryViewHomeRequest.pageId;
        }
        if ((i11 & 32) != 0) {
            str6 = criteoDeliveryViewHomeRequest.retailerVisitorId;
        }
        if ((i11 & 64) != 0) {
            str7 = criteoDeliveryViewHomeRequest.noLog;
        }
        if ((i11 & 128) != 0) {
            str8 = criteoDeliveryViewHomeRequest.deviceId;
        }
        if ((i11 & 256) != 0) {
            str9 = criteoDeliveryViewHomeRequest.deviceIdType;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return criteoDeliveryViewHomeRequest.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCriteoPartnerId() {
        return this.criteoPartnerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRetailerVisitorId() {
        return this.retailerVisitorId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNoLog() {
        return this.noLog;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceIdType() {
        return this.deviceIdType;
    }

    public final CriteoDeliveryViewHomeRequest copy(String block, String criteoPartnerId, String customerId, String eventType, String pageId, String retailerVisitorId, String noLog, String deviceId, String deviceIdType) {
        s.i(block, "block");
        s.i(eventType, "eventType");
        s.i(pageId, "pageId");
        return new CriteoDeliveryViewHomeRequest(block, criteoPartnerId, customerId, eventType, pageId, retailerVisitorId, noLog, deviceId, deviceIdType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriteoDeliveryViewHomeRequest)) {
            return false;
        }
        CriteoDeliveryViewHomeRequest criteoDeliveryViewHomeRequest = (CriteoDeliveryViewHomeRequest) other;
        return s.e(this.block, criteoDeliveryViewHomeRequest.block) && s.e(this.criteoPartnerId, criteoDeliveryViewHomeRequest.criteoPartnerId) && s.e(this.customerId, criteoDeliveryViewHomeRequest.customerId) && s.e(this.eventType, criteoDeliveryViewHomeRequest.eventType) && s.e(this.pageId, criteoDeliveryViewHomeRequest.pageId) && s.e(this.retailerVisitorId, criteoDeliveryViewHomeRequest.retailerVisitorId) && s.e(this.noLog, criteoDeliveryViewHomeRequest.noLog) && s.e(this.deviceId, criteoDeliveryViewHomeRequest.deviceId) && s.e(this.deviceIdType, criteoDeliveryViewHomeRequest.deviceIdType);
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

    public final String getNoLog() {
        return this.noLog;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getRetailerVisitorId() {
        return this.retailerVisitorId;
    }

    public int hashCode() {
        int iHashCode = this.block.hashCode() * 31;
        String str = this.criteoPartnerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customerId;
        int iA = b.a(this.pageId, b.a(this.eventType, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.retailerVisitorId;
        int iHashCode3 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noLog;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceIdType;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CriteoDeliveryViewHomeRequest(block=" + this.block + ", criteoPartnerId=" + this.criteoPartnerId + ", customerId=" + this.customerId + ", eventType=" + this.eventType + ", pageId=" + this.pageId + ", retailerVisitorId=" + this.retailerVisitorId + ", noLog=" + this.noLog + ", deviceId=" + this.deviceId + ", deviceIdType=" + this.deviceIdType + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ CriteoDeliveryViewHomeRequest(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            java.lang.String r2 = "0"
        L6:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto Lc
            r3 = r0
        Lc:
            r12 = r11 & 4
            if (r12 == 0) goto L11
            r4 = r0
        L11:
            r12 = r11 & 32
            if (r12 == 0) goto L16
            r7 = r0
        L16:
            r12 = r11 & 64
            if (r12 == 0) goto L1b
            r8 = r0
        L1b:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L20
            r9 = r0
        L20:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L2f
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L39
        L2f:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L39:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.criteo.request.CriteoDeliveryViewHomeRequest.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
