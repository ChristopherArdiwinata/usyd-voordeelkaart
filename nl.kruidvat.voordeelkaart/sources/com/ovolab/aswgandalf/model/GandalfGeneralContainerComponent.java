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

/* JADX INFO: compiled from: GandalfGeneralContainerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJj\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b$\u0010\u0010J\u001a\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b.\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b1\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b2\u0010\u001a¨\u00063"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfGeneralContainerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "gandalfNestedComponents", "", "nestedComponents", "componentsPerRowTablet", "componentsPerRowMobile", "", "container", "effect", "children", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfGeneralContainerComponent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getGandalfNestedComponents", "Ljava/lang/String;", "getNestedComponents", "getComponentsPerRowTablet", "getComponentsPerRowMobile", "Ljava/lang/Boolean;", "getContainer", "getEffect", "getChildren", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfGeneralContainerComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfGeneralContainerComponent> CREATOR = new Creator();

    @SerializedName("children")
    private final String children;

    @SerializedName("componentsPerRowMobile")
    private final String componentsPerRowMobile;

    @SerializedName("componentsPerRowTablet")
    private final String componentsPerRowTablet;

    @SerializedName("container")
    private final Boolean container;

    @SerializedName("effect")
    private final String effect;

    @SerializedName("gandalfNestedComponents")
    private final List<GandalfComponent> gandalfNestedComponents;

    @SerializedName("nestedComponents")
    private final String nestedComponents;

    /* JADX INFO: compiled from: GandalfGeneralContainerComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfGeneralContainerComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfGeneralContainerComponent createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(parcel.readParcelable(GandalfGeneralContainerComponent.class.getClassLoader()));
                }
                arrayList = arrayList2;
            }
            return new GandalfGeneralContainerComponent(arrayList, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfGeneralContainerComponent[] newArray(int i11) {
            return new GandalfGeneralContainerComponent[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfGeneralContainerComponent(List<? extends GandalfComponent> list, String str, String str2, String str3, Boolean bool, String str4, String str5) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfNestedComponents = list;
        this.nestedComponents = str;
        this.componentsPerRowTablet = str2;
        this.componentsPerRowMobile = str3;
        this.container = bool;
        this.effect = str4;
        this.children = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfGeneralContainerComponent copy$default(GandalfGeneralContainerComponent gandalfGeneralContainerComponent, List list, String str, String str2, String str3, Boolean bool, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfGeneralContainerComponent.gandalfNestedComponents;
        }
        if ((i11 & 2) != 0) {
            str = gandalfGeneralContainerComponent.nestedComponents;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfGeneralContainerComponent.componentsPerRowTablet;
        }
        if ((i11 & 8) != 0) {
            str3 = gandalfGeneralContainerComponent.componentsPerRowMobile;
        }
        if ((i11 & 16) != 0) {
            bool = gandalfGeneralContainerComponent.container;
        }
        if ((i11 & 32) != 0) {
            str4 = gandalfGeneralContainerComponent.effect;
        }
        if ((i11 & 64) != 0) {
            str5 = gandalfGeneralContainerComponent.children;
        }
        String str6 = str4;
        String str7 = str5;
        Boolean bool2 = bool;
        String str8 = str2;
        return gandalfGeneralContainerComponent.copy(list, str, str8, str3, bool2, str6, str7);
    }

    public final List<GandalfComponent> component1() {
        return this.gandalfNestedComponents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNestedComponents() {
        return this.nestedComponents;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentsPerRowTablet() {
        return this.componentsPerRowTablet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentsPerRowMobile() {
        return this.componentsPerRowMobile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getContainer() {
        return this.container;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEffect() {
        return this.effect;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getChildren() {
        return this.children;
    }

    public final GandalfGeneralContainerComponent copy(List<? extends GandalfComponent> gandalfNestedComponents, String nestedComponents, String componentsPerRowTablet, String componentsPerRowMobile, Boolean container, String effect, String children) {
        return new GandalfGeneralContainerComponent(gandalfNestedComponents, nestedComponents, componentsPerRowTablet, componentsPerRowMobile, container, effect, children);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfGeneralContainerComponent)) {
            return false;
        }
        GandalfGeneralContainerComponent gandalfGeneralContainerComponent = (GandalfGeneralContainerComponent) other;
        return s.e(this.gandalfNestedComponents, gandalfGeneralContainerComponent.gandalfNestedComponents) && s.e(this.nestedComponents, gandalfGeneralContainerComponent.nestedComponents) && s.e(this.componentsPerRowTablet, gandalfGeneralContainerComponent.componentsPerRowTablet) && s.e(this.componentsPerRowMobile, gandalfGeneralContainerComponent.componentsPerRowMobile) && s.e(this.container, gandalfGeneralContainerComponent.container) && s.e(this.effect, gandalfGeneralContainerComponent.effect) && s.e(this.children, gandalfGeneralContainerComponent.children);
    }

    public final String getChildren() {
        return this.children;
    }

    public final String getComponentsPerRowMobile() {
        return this.componentsPerRowMobile;
    }

    public final String getComponentsPerRowTablet() {
        return this.componentsPerRowTablet;
    }

    public final Boolean getContainer() {
        return this.container;
    }

    public final String getEffect() {
        return this.effect;
    }

    public final List<GandalfComponent> getGandalfNestedComponents() {
        return this.gandalfNestedComponents;
    }

    public final String getNestedComponents() {
        return this.nestedComponents;
    }

    public int hashCode() {
        List<GandalfComponent> list = this.gandalfNestedComponents;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.nestedComponents;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.componentsPerRowTablet;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentsPerRowMobile;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.container;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.effect;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.children;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "GandalfGeneralContainerComponent(gandalfNestedComponents=" + this.gandalfNestedComponents + ", nestedComponents=" + this.nestedComponents + ", componentsPerRowTablet=" + this.componentsPerRowTablet + ", componentsPerRowMobile=" + this.componentsPerRowMobile + ", container=" + this.container + ", effect=" + this.effect + ", children=" + this.children + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<GandalfComponent> list = this.gandalfNestedComponents;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<GandalfComponent> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
        }
        dest.writeString(this.nestedComponents);
        dest.writeString(this.componentsPerRowTablet);
        dest.writeString(this.componentsPerRowMobile);
        Boolean bool = this.container;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.effect);
        dest.writeString(this.children);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GandalfGeneralContainerComponent(List list, String str, String str2, String str3, Boolean bool, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        Boolean bool2;
        String str8;
        String str9;
        String str10;
        list = (i11 & 1) != 0 ? null : list;
        if ((i11 & 2) != 0) {
            str6 = str5;
            str7 = str4;
            bool2 = bool;
            str8 = str3;
            str9 = str2;
            str10 = null;
        } else {
            str6 = str5;
            str7 = str4;
            bool2 = bool;
            str8 = str3;
            str9 = str2;
            str10 = str;
        }
        this(list, str10, str9, str8, bool2, str7, str6);
    }
}
