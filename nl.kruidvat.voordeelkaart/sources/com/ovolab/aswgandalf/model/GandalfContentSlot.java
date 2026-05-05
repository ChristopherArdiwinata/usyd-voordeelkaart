package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfContentSlot.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfContentSlot;", "", "components", "Lcom/ovolab/aswgandalf/model/GandalfComponentContainer;", "name", "", "position", "slotId", "slotUuid", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfComponentContainer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponents", "()Lcom/ovolab/aswgandalf/model/GandalfComponentContainer;", "getName", "()Ljava/lang/String;", "getPosition", "getSlotId", "getSlotUuid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfContentSlot {

    @SerializedName("components")
    private final GandalfComponentContainer components;

    @SerializedName("name")
    private final String name;

    @SerializedName("position")
    private final String position;

    @SerializedName("slotId")
    private final String slotId;

    @SerializedName("slotUuid")
    private final String slotUuid;

    public GandalfContentSlot(GandalfComponentContainer gandalfComponentContainer, String str, String str2, String str3, String str4) {
        this.components = gandalfComponentContainer;
        this.name = str;
        this.position = str2;
        this.slotId = str3;
        this.slotUuid = str4;
    }

    public static /* synthetic */ GandalfContentSlot copy$default(GandalfContentSlot gandalfContentSlot, GandalfComponentContainer gandalfComponentContainer, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfComponentContainer = gandalfContentSlot.components;
        }
        if ((i11 & 2) != 0) {
            str = gandalfContentSlot.name;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfContentSlot.position;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfContentSlot.slotId;
        }
        if ((i11 & 16) != 0) {
            str4 = gandalfContentSlot.slotUuid;
        }
        String str5 = str4;
        String str6 = str2;
        return gandalfContentSlot.copy(gandalfComponentContainer, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfComponentContainer getComponents() {
        return this.components;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlotUuid() {
        return this.slotUuid;
    }

    public final GandalfContentSlot copy(GandalfComponentContainer components, String name, String position, String slotId, String slotUuid) {
        return new GandalfContentSlot(components, name, position, slotId, slotUuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfContentSlot)) {
            return false;
        }
        GandalfContentSlot gandalfContentSlot = (GandalfContentSlot) other;
        return s.e(this.components, gandalfContentSlot.components) && s.e(this.name, gandalfContentSlot.name) && s.e(this.position, gandalfContentSlot.position) && s.e(this.slotId, gandalfContentSlot.slotId) && s.e(this.slotUuid, gandalfContentSlot.slotUuid);
    }

    public final GandalfComponentContainer getComponents() {
        return this.components;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public final String getSlotUuid() {
        return this.slotUuid;
    }

    public int hashCode() {
        GandalfComponentContainer gandalfComponentContainer = this.components;
        int iHashCode = (gandalfComponentContainer == null ? 0 : gandalfComponentContainer.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.position;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slotId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.slotUuid;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GandalfContentSlot(components=" + this.components + ", name=" + this.name + ", position=" + this.position + ", slotId=" + this.slotId + ", slotUuid=" + this.slotUuid + ')';
    }
}
