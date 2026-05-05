package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfDigitalSavingsOverviewComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0015¨\u0006#"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsOverviewComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "gandalfNestedComponents", "", "content", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsOverviewComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getGandalfNestedComponents", "Ljava/lang/String;", "getContent", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfDigitalSavingsOverviewComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfDigitalSavingsOverviewComponent> CREATOR = new Creator();

    @SerializedName("content")
    private final String content;

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfDigitalSavingsComponent> gandalfNestedComponents;

    /* JADX INFO: compiled from: GandalfDigitalSavingsOverviewComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfDigitalSavingsOverviewComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsOverviewComponent createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(GandalfDigitalSavingsComponent.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new GandalfDigitalSavingsOverviewComponent(arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsOverviewComponent[] newArray(int i11) {
            return new GandalfDigitalSavingsOverviewComponent[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfDigitalSavingsOverviewComponent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfDigitalSavingsOverviewComponent copy$default(GandalfDigitalSavingsOverviewComponent gandalfDigitalSavingsOverviewComponent, List list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfDigitalSavingsOverviewComponent.gandalfNestedComponents;
        }
        if ((i11 & 2) != 0) {
            str = gandalfDigitalSavingsOverviewComponent.content;
        }
        return gandalfDigitalSavingsOverviewComponent.copy(list, str);
    }

    public final List<GandalfDigitalSavingsComponent> component1() {
        return this.gandalfNestedComponents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final GandalfDigitalSavingsOverviewComponent copy(List<GandalfDigitalSavingsComponent> gandalfNestedComponents, String content) {
        return new GandalfDigitalSavingsOverviewComponent(gandalfNestedComponents, content);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfDigitalSavingsOverviewComponent)) {
            return false;
        }
        GandalfDigitalSavingsOverviewComponent gandalfDigitalSavingsOverviewComponent = (GandalfDigitalSavingsOverviewComponent) other;
        return s.e(this.gandalfNestedComponents, gandalfDigitalSavingsOverviewComponent.gandalfNestedComponents) && s.e(this.content, gandalfDigitalSavingsOverviewComponent.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final List<GandalfDigitalSavingsComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public int hashCode() {
        List<GandalfDigitalSavingsComponent> list = this.gandalfNestedComponents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GandalfDigitalSavingsOverviewComponent(gandalfNestedComponents=" + this.gandalfNestedComponents + ", content=" + this.content + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<GandalfDigitalSavingsComponent> list = this.gandalfNestedComponents;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<GandalfDigitalSavingsComponent> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.content);
    }

    public GandalfDigitalSavingsOverviewComponent(List<GandalfDigitalSavingsComponent> list, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfNestedComponents = list;
        this.content = str;
    }

    public /* synthetic */ GandalfDigitalSavingsOverviewComponent(List list, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str);
    }
}
