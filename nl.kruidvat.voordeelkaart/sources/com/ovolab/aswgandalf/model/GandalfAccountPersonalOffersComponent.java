package com.ovolab.aswgandalf.model;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfAccountPersonalOffersComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "gandalfCategoryOffersComponentId", "", "components", "", "Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "showBabyClubBackground", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getGandalfCategoryOffersComponentId", "()Ljava/lang/String;", "getComponents", "()Ljava/util/List;", "setComponents", "(Ljava/util/List;)V", "getShowBabyClubBackground", "()Z", "setShowBabyClubBackground", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfAccountPersonalOffersComponent extends GandalfComponent {
    private List<GandalfPersonalOffersComponent> components;

    @SerializedName("gandalfCategoryOffersComponentId")
    private final String gandalfCategoryOffersComponentId;
    private boolean showBabyClubBackground;

    public GandalfAccountPersonalOffersComponent() {
        this(null, null, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfAccountPersonalOffersComponent copy$default(GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent, String str, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfAccountPersonalOffersComponent.gandalfCategoryOffersComponentId;
        }
        if ((i11 & 2) != 0) {
            list = gandalfAccountPersonalOffersComponent.components;
        }
        if ((i11 & 4) != 0) {
            z11 = gandalfAccountPersonalOffersComponent.showBabyClubBackground;
        }
        return gandalfAccountPersonalOffersComponent.copy(str, list, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGandalfCategoryOffersComponentId() {
        return this.gandalfCategoryOffersComponentId;
    }

    public final List<GandalfPersonalOffersComponent> component2() {
        return this.components;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowBabyClubBackground() {
        return this.showBabyClubBackground;
    }

    public final GandalfAccountPersonalOffersComponent copy(String gandalfCategoryOffersComponentId, List<GandalfPersonalOffersComponent> components, boolean showBabyClubBackground) {
        return new GandalfAccountPersonalOffersComponent(gandalfCategoryOffersComponentId, components, showBabyClubBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfAccountPersonalOffersComponent)) {
            return false;
        }
        GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent = (GandalfAccountPersonalOffersComponent) other;
        return s.e(this.gandalfCategoryOffersComponentId, gandalfAccountPersonalOffersComponent.gandalfCategoryOffersComponentId) && s.e(this.components, gandalfAccountPersonalOffersComponent.components) && this.showBabyClubBackground == gandalfAccountPersonalOffersComponent.showBabyClubBackground;
    }

    public final List<GandalfPersonalOffersComponent> getComponents() {
        return this.components;
    }

    public final String getGandalfCategoryOffersComponentId() {
        return this.gandalfCategoryOffersComponentId;
    }

    public final boolean getShowBabyClubBackground() {
        return this.showBabyClubBackground;
    }

    public int hashCode() {
        String str = this.gandalfCategoryOffersComponentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<GandalfPersonalOffersComponent> list = this.components;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.showBabyClubBackground);
    }

    public final void setComponents(List<GandalfPersonalOffersComponent> list) {
        this.components = list;
    }

    public final void setShowBabyClubBackground(boolean z11) {
        this.showBabyClubBackground = z11;
    }

    public String toString() {
        return "GandalfAccountPersonalOffersComponent(gandalfCategoryOffersComponentId=" + this.gandalfCategoryOffersComponentId + ", components=" + this.components + ", showBabyClubBackground=" + this.showBabyClubBackground + ')';
    }

    public GandalfAccountPersonalOffersComponent(String str, List<GandalfPersonalOffersComponent> list, boolean z11) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfCategoryOffersComponentId = str;
        this.components = list;
        this.showBabyClubBackground = z11;
    }

    public /* synthetic */ GandalfAccountPersonalOffersComponent(String str, List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? u.n() : list, (i11 & 4) != 0 ? false : z11);
    }
}
