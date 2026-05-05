package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J{\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfResponse;", "", "contentSlots", "Lcom/ovolab/aswgandalf/model/GandalfContentSlots;", "gandalfBuild", "", "gandalfLastUpdate", "gandalfVersion", "typeCode", "uid", "uuid", "gandalfPageProperty", "Lcom/ovolab/aswgandalf/model/GandalfPageProperty;", "gandalfComponentOrder", "", "Lcom/ovolab/aswgandalf/model/GandalfComponentOrder;", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfContentSlots;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfPageProperty;Ljava/util/List;)V", "getContentSlots", "()Lcom/ovolab/aswgandalf/model/GandalfContentSlots;", "getGandalfBuild", "()Ljava/lang/String;", "getGandalfLastUpdate", "getGandalfVersion", "getTypeCode", "getUid", "getUuid", "getGandalfPageProperty", "()Lcom/ovolab/aswgandalf/model/GandalfPageProperty;", "getGandalfComponentOrder", "()Ljava/util/List;", "getComponents", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "segments", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfResponse {

    @SerializedName("contentSlots")
    private final GandalfContentSlots contentSlots;

    @SerializedName("gandalfBuild")
    private final String gandalfBuild;

    @SerializedName("gandalfComponentOrder")
    private final List<GandalfComponentOrder> gandalfComponentOrder;

    @SerializedName("gandalfLastUpdate")
    private final String gandalfLastUpdate;

    @SerializedName("gandalfPageProperty")
    private final GandalfPageProperty gandalfPageProperty;

    @SerializedName("gandalfVersion")
    private final String gandalfVersion;

    @SerializedName("typeCode")
    private final String typeCode;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("uuid")
    private final String uuid;

    public GandalfResponse(GandalfContentSlots gandalfContentSlots, String str, String str2, String str3, String str4, String str5, String str6, GandalfPageProperty gandalfPageProperty, List<GandalfComponentOrder> list) {
        this.contentSlots = gandalfContentSlots;
        this.gandalfBuild = str;
        this.gandalfLastUpdate = str2;
        this.gandalfVersion = str3;
        this.typeCode = str4;
        this.uid = str5;
        this.uuid = str6;
        this.gandalfPageProperty = gandalfPageProperty;
        this.gandalfComponentOrder = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfResponse copy$default(GandalfResponse gandalfResponse, GandalfContentSlots gandalfContentSlots, String str, String str2, String str3, String str4, String str5, String str6, GandalfPageProperty gandalfPageProperty, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfContentSlots = gandalfResponse.contentSlots;
        }
        if ((i11 & 2) != 0) {
            str = gandalfResponse.gandalfBuild;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfResponse.gandalfLastUpdate;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfResponse.gandalfVersion;
        }
        if ((i11 & 16) != 0) {
            str4 = gandalfResponse.typeCode;
        }
        if ((i11 & 32) != 0) {
            str5 = gandalfResponse.uid;
        }
        if ((i11 & 64) != 0) {
            str6 = gandalfResponse.uuid;
        }
        if ((i11 & 128) != 0) {
            gandalfPageProperty = gandalfResponse.gandalfPageProperty;
        }
        if ((i11 & 256) != 0) {
            list = gandalfResponse.gandalfComponentOrder;
        }
        GandalfPageProperty gandalfPageProperty2 = gandalfPageProperty;
        List list2 = list;
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return gandalfResponse.copy(gandalfContentSlots, str, str10, str3, str9, str7, str8, gandalfPageProperty2, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getComponents$default(GandalfResponse gandalfResponse, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        return gandalfResponse.getComponents(list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfContentSlots getContentSlots() {
        return this.contentSlots;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGandalfBuild() {
        return this.gandalfBuild;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGandalfLastUpdate() {
        return this.gandalfLastUpdate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGandalfVersion() {
        return this.gandalfVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTypeCode() {
        return this.typeCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GandalfPageProperty getGandalfPageProperty() {
        return this.gandalfPageProperty;
    }

    public final List<GandalfComponentOrder> component9() {
        return this.gandalfComponentOrder;
    }

    public final GandalfResponse copy(GandalfContentSlots contentSlots, String gandalfBuild, String gandalfLastUpdate, String gandalfVersion, String typeCode, String uid, String uuid, GandalfPageProperty gandalfPageProperty, List<GandalfComponentOrder> gandalfComponentOrder) {
        return new GandalfResponse(contentSlots, gandalfBuild, gandalfLastUpdate, gandalfVersion, typeCode, uid, uuid, gandalfPageProperty, gandalfComponentOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfResponse)) {
            return false;
        }
        GandalfResponse gandalfResponse = (GandalfResponse) other;
        return s.e(this.contentSlots, gandalfResponse.contentSlots) && s.e(this.gandalfBuild, gandalfResponse.gandalfBuild) && s.e(this.gandalfLastUpdate, gandalfResponse.gandalfLastUpdate) && s.e(this.gandalfVersion, gandalfResponse.gandalfVersion) && s.e(this.typeCode, gandalfResponse.typeCode) && s.e(this.uid, gandalfResponse.uid) && s.e(this.uuid, gandalfResponse.uuid) && s.e(this.gandalfPageProperty, gandalfResponse.gandalfPageProperty) && s.e(this.gandalfComponentOrder, gandalfResponse.gandalfComponentOrder);
    }

    public final List<GandalfComponent> getComponents(List<String> segments) {
        List<GandalfContentSlot> contentSlot;
        GandalfContentSlot gandalfContentSlot;
        GandalfComponentContainer components;
        List<GandalfComponent> component;
        List listP0;
        List<GandalfComponent> listFilterBySegments;
        GandalfContentSlots gandalfContentSlots = this.contentSlots;
        return (gandalfContentSlots == null || (contentSlot = gandalfContentSlots.getContentSlot()) == null || (gandalfContentSlot = (GandalfContentSlot) u.u0(contentSlot)) == null || (components = gandalfContentSlot.getComponents()) == null || (component = components.getComponent()) == null || (listP0 = u.p0(component)) == null || (listFilterBySegments = GandalfComponentContainerKt.filterBySegments(listP0, segments)) == null) ? u.n() : listFilterBySegments;
    }

    public final GandalfContentSlots getContentSlots() {
        return this.contentSlots;
    }

    public final String getGandalfBuild() {
        return this.gandalfBuild;
    }

    public final List<GandalfComponentOrder> getGandalfComponentOrder() {
        return this.gandalfComponentOrder;
    }

    public final String getGandalfLastUpdate() {
        return this.gandalfLastUpdate;
    }

    public final GandalfPageProperty getGandalfPageProperty() {
        return this.gandalfPageProperty;
    }

    public final String getGandalfVersion() {
        return this.gandalfVersion;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        GandalfContentSlots gandalfContentSlots = this.contentSlots;
        int iHashCode = (gandalfContentSlots == null ? 0 : gandalfContentSlots.hashCode()) * 31;
        String str = this.gandalfBuild;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gandalfLastUpdate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gandalfVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.typeCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.uid;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uuid;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        GandalfPageProperty gandalfPageProperty = this.gandalfPageProperty;
        int iHashCode8 = (iHashCode7 + (gandalfPageProperty == null ? 0 : gandalfPageProperty.hashCode())) * 31;
        List<GandalfComponentOrder> list = this.gandalfComponentOrder;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GandalfResponse(contentSlots=" + this.contentSlots + ", gandalfBuild=" + this.gandalfBuild + ", gandalfLastUpdate=" + this.gandalfLastUpdate + ", gandalfVersion=" + this.gandalfVersion + ", typeCode=" + this.typeCode + ", uid=" + this.uid + ", uuid=" + this.uuid + ", gandalfPageProperty=" + this.gandalfPageProperty + ", gandalfComponentOrder=" + this.gandalfComponentOrder + ')';
    }

    public /* synthetic */ GandalfResponse(GandalfContentSlots gandalfContentSlots, String str, String str2, String str3, String str4, String str5, String str6, GandalfPageProperty gandalfPageProperty, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gandalfContentSlots, str, str2, str3, str4, str5, str6, gandalfPageProperty, (i11 & 256) != 0 ? null : list);
    }
}
