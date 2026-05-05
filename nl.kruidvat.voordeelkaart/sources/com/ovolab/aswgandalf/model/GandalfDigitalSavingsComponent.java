package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfDigitalSavingsComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "gandalfPageEntity", "", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "gandalfProductsAdditionalInformation", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "component2", "()Ljava/util/List;", "copy", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;Ljava/util/List;)Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "getGandalfPageEntity", "Ljava/util/List;", "getGandalfProductsAdditionalInformation", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfDigitalSavingsComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfDigitalSavingsComponent> CREATOR = new Creator();

    @SerializedName("gandalfPageEntity")
    private final GandalfDigitalSavings gandalfPageEntity;

    @SerializedName("gandalfProductsAdditionalInformation")
    private final List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation;

    /* JADX INFO: compiled from: GandalfDigitalSavingsComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfDigitalSavingsComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            GandalfDigitalSavings gandalfDigitalSavingsCreateFromParcel = parcel.readInt() == 0 ? null : GandalfDigitalSavings.CREATOR.createFromParcel(parcel);
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(GandalfProductsAdditionalInformation.CREATOR.createFromParcel(parcel));
            }
            return new GandalfDigitalSavingsComponent(gandalfDigitalSavingsCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsComponent[] newArray(int i11) {
            return new GandalfDigitalSavingsComponent[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfDigitalSavingsComponent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfDigitalSavingsComponent copy$default(GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent, GandalfDigitalSavings gandalfDigitalSavings, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfDigitalSavings = gandalfDigitalSavingsComponent.gandalfPageEntity;
        }
        if ((i11 & 2) != 0) {
            list = gandalfDigitalSavingsComponent.gandalfProductsAdditionalInformation;
        }
        return gandalfDigitalSavingsComponent.copy(gandalfDigitalSavings, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfDigitalSavings getGandalfPageEntity() {
        return this.gandalfPageEntity;
    }

    public final List<GandalfProductsAdditionalInformation> component2() {
        return this.gandalfProductsAdditionalInformation;
    }

    public final GandalfDigitalSavingsComponent copy(GandalfDigitalSavings gandalfPageEntity, List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation) {
        s.i(gandalfProductsAdditionalInformation, "gandalfProductsAdditionalInformation");
        return new GandalfDigitalSavingsComponent(gandalfPageEntity, gandalfProductsAdditionalInformation);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfDigitalSavingsComponent)) {
            return false;
        }
        GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent = (GandalfDigitalSavingsComponent) other;
        return s.e(this.gandalfPageEntity, gandalfDigitalSavingsComponent.gandalfPageEntity) && s.e(this.gandalfProductsAdditionalInformation, gandalfDigitalSavingsComponent.gandalfProductsAdditionalInformation);
    }

    public final GandalfDigitalSavings getGandalfPageEntity() {
        return this.gandalfPageEntity;
    }

    public final List<GandalfProductsAdditionalInformation> getGandalfProductsAdditionalInformation() {
        return this.gandalfProductsAdditionalInformation;
    }

    public int hashCode() {
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfPageEntity;
        return ((gandalfDigitalSavings == null ? 0 : gandalfDigitalSavings.hashCode()) * 31) + this.gandalfProductsAdditionalInformation.hashCode();
    }

    public String toString() {
        return "GandalfDigitalSavingsComponent(gandalfPageEntity=" + this.gandalfPageEntity + ", gandalfProductsAdditionalInformation=" + this.gandalfProductsAdditionalInformation + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfPageEntity;
        if (gandalfDigitalSavings == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfDigitalSavings.writeToParcel(dest, flags);
        }
        List<GandalfProductsAdditionalInformation> list = this.gandalfProductsAdditionalInformation;
        dest.writeInt(list.size());
        Iterator<GandalfProductsAdditionalInformation> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GandalfDigitalSavingsComponent(GandalfDigitalSavings gandalfDigitalSavings, List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        s.i(gandalfProductsAdditionalInformation, "gandalfProductsAdditionalInformation");
        this.gandalfPageEntity = gandalfDigitalSavings;
        this.gandalfProductsAdditionalInformation = gandalfProductsAdditionalInformation;
    }

    public /* synthetic */ GandalfDigitalSavingsComponent(GandalfDigitalSavings gandalfDigitalSavings, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfDigitalSavings, (i11 & 2) != 0 ? u.n() : list);
    }
}
