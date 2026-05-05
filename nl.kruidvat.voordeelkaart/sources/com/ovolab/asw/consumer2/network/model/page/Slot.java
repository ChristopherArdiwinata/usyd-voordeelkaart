package com.ovolab.asw.consumer2.network.model.page;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Slot.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/Slot;", "", "components", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;", "position", "", "slotId", "slotShared", "", "slotStatus", "slotUuid", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getComponents", "()Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;", "getPosition", "()Ljava/lang/String;", "getSlotId", "getSlotShared", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSlotStatus", "getSlotUuid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/ovolab/asw/consumer2/network/model/page/ComponentList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/Slot;", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Slot {

    @SerializedName("components")
    private final ComponentList components;

    @SerializedName("position")
    private final String position;

    @SerializedName("slotId")
    private final String slotId;

    @SerializedName("slotShared")
    private final Boolean slotShared;

    @SerializedName("slotStatus")
    private final String slotStatus;

    @SerializedName("slotUuid")
    private final String slotUuid;

    public Slot(ComponentList componentList, String str, String str2, Boolean bool, String str3, String str4) {
        this.components = componentList;
        this.position = str;
        this.slotId = str2;
        this.slotShared = bool;
        this.slotStatus = str3;
        this.slotUuid = str4;
    }

    public static /* synthetic */ Slot copy$default(Slot slot, ComponentList componentList, String str, String str2, Boolean bool, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            componentList = slot.components;
        }
        if ((i11 & 2) != 0) {
            str = slot.position;
        }
        if ((i11 & 4) != 0) {
            str2 = slot.slotId;
        }
        if ((i11 & 8) != 0) {
            bool = slot.slotShared;
        }
        if ((i11 & 16) != 0) {
            str3 = slot.slotStatus;
        }
        if ((i11 & 32) != 0) {
            str4 = slot.slotUuid;
        }
        String str5 = str3;
        String str6 = str4;
        return slot.copy(componentList, str, str2, bool, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ComponentList getComponents() {
        return this.components;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSlotShared() {
        return this.slotShared;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlotStatus() {
        return this.slotStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSlotUuid() {
        return this.slotUuid;
    }

    public final Slot copy(ComponentList components, String position, String slotId, Boolean slotShared, String slotStatus, String slotUuid) {
        return new Slot(components, position, slotId, slotShared, slotStatus, slotUuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Slot)) {
            return false;
        }
        Slot slot = (Slot) other;
        return s.e(this.components, slot.components) && s.e(this.position, slot.position) && s.e(this.slotId, slot.slotId) && s.e(this.slotShared, slot.slotShared) && s.e(this.slotStatus, slot.slotStatus) && s.e(this.slotUuid, slot.slotUuid);
    }

    public final ComponentList getComponents() {
        return this.components;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public final Boolean getSlotShared() {
        return this.slotShared;
    }

    public final String getSlotStatus() {
        return this.slotStatus;
    }

    public final String getSlotUuid() {
        return this.slotUuid;
    }

    public int hashCode() {
        ComponentList componentList = this.components;
        int iHashCode = (componentList == null ? 0 : componentList.hashCode()) * 31;
        String str = this.position;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.slotId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.slotShared;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.slotStatus;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.slotUuid;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Slot(components=" + this.components + ", position=" + this.position + ", slotId=" + this.slotId + ", slotShared=" + this.slotShared + ", slotStatus=" + this.slotStatus + ", slotUuid=" + this.slotUuid + ')';
    }
}
