package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfNestedTabComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J|\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0019J\u0010\u0010&\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b&\u0010\u0011J\u001a\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b0\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b2\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b3\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b4\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b5\u0010\u0019¨\u00066"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfNestedTabComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "modifiedtime", "", "container", "tabType", "forceNonAjaxWithRestriction", "customCssClass", "ajax", "synchronizationBlocked", "nestedImages", "nestedComponents", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfNestedTabComponent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModifiedtime", "Ljava/lang/Boolean;", "getContainer", "getTabType", "getForceNonAjaxWithRestriction", "getCustomCssClass", "getAjax", "getSynchronizationBlocked", "getNestedImages", "getNestedComponents", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfNestedTabComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfNestedTabComponent> CREATOR = new Creator();

    @SerializedName("ajax")
    private final Boolean ajax;

    @SerializedName("container")
    private final Boolean container;

    @SerializedName("customCssClass")
    private final String customCssClass;

    @SerializedName("forceNonAjaxWithRestriction")
    private final Boolean forceNonAjaxWithRestriction;

    @SerializedName("modifiedtime")
    private final String modifiedtime;

    @SerializedName("nestedComponents")
    private final String nestedComponents;

    @SerializedName("nestedImages")
    private final String nestedImages;

    @SerializedName("synchronizationBlocked")
    private final Boolean synchronizationBlocked;

    @SerializedName("tabType")
    private final String tabType;

    /* JADX INFO: compiled from: GandalfNestedTabComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfNestedTabComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfNestedTabComponent createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new GandalfNestedTabComponent(string, boolValueOf, string2, boolValueOf2, string3, boolValueOf3, boolValueOf4, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfNestedTabComponent[] newArray(int i11) {
            return new GandalfNestedTabComponent[i11];
        }
    }

    public GandalfNestedTabComponent(String str, Boolean bool, String str2, Boolean bool2, String str3, Boolean bool3, Boolean bool4, String str4, String str5) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.modifiedtime = str;
        this.container = bool;
        this.tabType = str2;
        this.forceNonAjaxWithRestriction = bool2;
        this.customCssClass = str3;
        this.ajax = bool3;
        this.synchronizationBlocked = bool4;
        this.nestedImages = str4;
        this.nestedComponents = str5;
    }

    public static /* synthetic */ GandalfNestedTabComponent copy$default(GandalfNestedTabComponent gandalfNestedTabComponent, String str, Boolean bool, String str2, Boolean bool2, String str3, Boolean bool3, Boolean bool4, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfNestedTabComponent.modifiedtime;
        }
        if ((i11 & 2) != 0) {
            bool = gandalfNestedTabComponent.container;
        }
        if ((i11 & 4) != 0) {
            str2 = gandalfNestedTabComponent.tabType;
        }
        if ((i11 & 8) != 0) {
            bool2 = gandalfNestedTabComponent.forceNonAjaxWithRestriction;
        }
        if ((i11 & 16) != 0) {
            str3 = gandalfNestedTabComponent.customCssClass;
        }
        if ((i11 & 32) != 0) {
            bool3 = gandalfNestedTabComponent.ajax;
        }
        if ((i11 & 64) != 0) {
            bool4 = gandalfNestedTabComponent.synchronizationBlocked;
        }
        if ((i11 & 128) != 0) {
            str4 = gandalfNestedTabComponent.nestedImages;
        }
        if ((i11 & 256) != 0) {
            str5 = gandalfNestedTabComponent.nestedComponents;
        }
        String str6 = str4;
        String str7 = str5;
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        String str8 = str3;
        String str9 = str2;
        return gandalfNestedTabComponent.copy(str, bool, str9, bool2, str8, bool5, bool6, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModifiedtime() {
        return this.modifiedtime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getContainer() {
        return this.container;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabType() {
        return this.tabType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getForceNonAjaxWithRestriction() {
        return this.forceNonAjaxWithRestriction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomCssClass() {
        return this.customCssClass;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAjax() {
        return this.ajax;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSynchronizationBlocked() {
        return this.synchronizationBlocked;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNestedImages() {
        return this.nestedImages;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNestedComponents() {
        return this.nestedComponents;
    }

    public final GandalfNestedTabComponent copy(String modifiedtime, Boolean container, String tabType, Boolean forceNonAjaxWithRestriction, String customCssClass, Boolean ajax, Boolean synchronizationBlocked, String nestedImages, String nestedComponents) {
        return new GandalfNestedTabComponent(modifiedtime, container, tabType, forceNonAjaxWithRestriction, customCssClass, ajax, synchronizationBlocked, nestedImages, nestedComponents);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfNestedTabComponent)) {
            return false;
        }
        GandalfNestedTabComponent gandalfNestedTabComponent = (GandalfNestedTabComponent) other;
        return s.e(this.modifiedtime, gandalfNestedTabComponent.modifiedtime) && s.e(this.container, gandalfNestedTabComponent.container) && s.e(this.tabType, gandalfNestedTabComponent.tabType) && s.e(this.forceNonAjaxWithRestriction, gandalfNestedTabComponent.forceNonAjaxWithRestriction) && s.e(this.customCssClass, gandalfNestedTabComponent.customCssClass) && s.e(this.ajax, gandalfNestedTabComponent.ajax) && s.e(this.synchronizationBlocked, gandalfNestedTabComponent.synchronizationBlocked) && s.e(this.nestedImages, gandalfNestedTabComponent.nestedImages) && s.e(this.nestedComponents, gandalfNestedTabComponent.nestedComponents);
    }

    public final Boolean getAjax() {
        return this.ajax;
    }

    public final Boolean getContainer() {
        return this.container;
    }

    public final String getCustomCssClass() {
        return this.customCssClass;
    }

    public final Boolean getForceNonAjaxWithRestriction() {
        return this.forceNonAjaxWithRestriction;
    }

    public final String getModifiedtime() {
        return this.modifiedtime;
    }

    public final String getNestedComponents() {
        return this.nestedComponents;
    }

    public final String getNestedImages() {
        return this.nestedImages;
    }

    public final Boolean getSynchronizationBlocked() {
        return this.synchronizationBlocked;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public int hashCode() {
        String str = this.modifiedtime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.container;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.tabType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.forceNonAjaxWithRestriction;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.customCssClass;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.ajax;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.synchronizationBlocked;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str4 = this.nestedImages;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nestedComponents;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "GandalfNestedTabComponent(modifiedtime=" + this.modifiedtime + ", container=" + this.container + ", tabType=" + this.tabType + ", forceNonAjaxWithRestriction=" + this.forceNonAjaxWithRestriction + ", customCssClass=" + this.customCssClass + ", ajax=" + this.ajax + ", synchronizationBlocked=" + this.synchronizationBlocked + ", nestedImages=" + this.nestedImages + ", nestedComponents=" + this.nestedComponents + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.modifiedtime);
        Boolean bool = this.container;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.tabType);
        Boolean bool2 = this.forceNonAjaxWithRestriction;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.customCssClass);
        Boolean bool3 = this.ajax;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.synchronizationBlocked;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.nestedImages);
        dest.writeString(this.nestedComponents);
    }
}
