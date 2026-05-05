package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfGridLayoutComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfGridLayoutComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfBlockSlotsComponents", "", "blockSlotsComponents", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGandalfBlockSlotsComponents", "()Ljava/util/List;", "getBlockSlotsComponents", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfGridLayoutComponent extends GandalfComponent {

    @SerializedName("blockSlotsComponents")
    private final String blockSlotsComponents;

    @SerializedName("gandalfBlockSlotsComponents")
    private final List<GandalfComponent> gandalfBlockSlotsComponents;

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfGridLayoutComponent(List<? extends GandalfComponent> list, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfBlockSlotsComponents = list;
        this.blockSlotsComponents = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfGridLayoutComponent copy$default(GandalfGridLayoutComponent gandalfGridLayoutComponent, List list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfGridLayoutComponent.gandalfBlockSlotsComponents;
        }
        if ((i11 & 2) != 0) {
            str = gandalfGridLayoutComponent.blockSlotsComponents;
        }
        return gandalfGridLayoutComponent.copy(list, str);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfBlockSlotsComponents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBlockSlotsComponents() {
        return this.blockSlotsComponents;
    }

    public final GandalfGridLayoutComponent copy(List<? extends GandalfComponent> gandalfBlockSlotsComponents, String blockSlotsComponents) {
        return new GandalfGridLayoutComponent(gandalfBlockSlotsComponents, blockSlotsComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfGridLayoutComponent)) {
            return false;
        }
        GandalfGridLayoutComponent gandalfGridLayoutComponent = (GandalfGridLayoutComponent) other;
        return s.e(this.gandalfBlockSlotsComponents, gandalfGridLayoutComponent.gandalfBlockSlotsComponents) && s.e(this.blockSlotsComponents, gandalfGridLayoutComponent.blockSlotsComponents);
    }

    public final String getBlockSlotsComponents() {
        return this.blockSlotsComponents;
    }

    public final List<GandalfComponent> getGandalfBlockSlotsComponents() {
        return this.gandalfBlockSlotsComponents;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfBlockSlotsComponents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.blockSlotsComponents;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GandalfGridLayoutComponent(gandalfBlockSlotsComponents=" + this.gandalfBlockSlotsComponents + ", blockSlotsComponents=" + this.blockSlotsComponents + ')';
    }
}
