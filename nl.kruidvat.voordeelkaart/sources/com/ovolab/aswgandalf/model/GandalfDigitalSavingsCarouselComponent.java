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

/* JADX INFO: compiled from: GandalfDigitalSavingsCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "gandalfNestedComponents", "<init>", "(Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsCarouselComponent;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getGandalfNestedComponents", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfDigitalSavingsCarouselComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfDigitalSavingsCarouselComponent> CREATOR = new Creator();

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfDigitalSavingsComponent> gandalfNestedComponents;

    /* JADX INFO: compiled from: GandalfDigitalSavingsCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfDigitalSavingsCarouselComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsCarouselComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(GandalfDigitalSavingsComponent.CREATOR.createFromParcel(parcel));
            }
            return new GandalfDigitalSavingsCarouselComponent(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsCarouselComponent[] newArray(int i11) {
            return new GandalfDigitalSavingsCarouselComponent[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfDigitalSavingsCarouselComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfDigitalSavingsCarouselComponent copy$default(GandalfDigitalSavingsCarouselComponent gandalfDigitalSavingsCarouselComponent, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfDigitalSavingsCarouselComponent.gandalfNestedComponents;
        }
        return gandalfDigitalSavingsCarouselComponent.copy(list);
    }

    public final List<GandalfDigitalSavingsComponent> component1() {
        return this.gandalfNestedComponents;
    }

    public final GandalfDigitalSavingsCarouselComponent copy(List<GandalfDigitalSavingsComponent> gandalfNestedComponents) {
        s.i(gandalfNestedComponents, "gandalfNestedComponents");
        return new GandalfDigitalSavingsCarouselComponent(gandalfNestedComponents);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfDigitalSavingsCarouselComponent) && s.e(this.gandalfNestedComponents, ((GandalfDigitalSavingsCarouselComponent) other).gandalfNestedComponents);
    }

    public final List<GandalfDigitalSavingsComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public int hashCode() {
        return this.gandalfNestedComponents.hashCode();
    }

    public String toString() {
        return "GandalfDigitalSavingsCarouselComponent(gandalfNestedComponents=" + this.gandalfNestedComponents + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<GandalfDigitalSavingsComponent> list = this.gandalfNestedComponents;
        dest.writeInt(list.size());
        Iterator<GandalfDigitalSavingsComponent> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GandalfDigitalSavingsCarouselComponent(List<GandalfDigitalSavingsComponent> gandalfNestedComponents) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        s.i(gandalfNestedComponents, "gandalfNestedComponents");
        this.gandalfNestedComponents = gandalfNestedComponents;
    }

    public /* synthetic */ GandalfDigitalSavingsCarouselComponent(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? u.n() : list);
    }
}
