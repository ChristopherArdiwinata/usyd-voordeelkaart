package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfNestedBannerComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ|\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b(\u0010\u0012J\u001a\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b3\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b4\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b5\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b6\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b7\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b8\u0010\u001a¨\u00069"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfNestedBannerComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "modifiedtime", "", "container", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "media", "ajax", "external", "synchronizationBlocked", "externalComponents", "urlLink", "mediaLoadingStrategy", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lcom/ovolab/aswgandalf/model/GandalfImage;", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/aswgandalf/model/GandalfImage;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfNestedBannerComponent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModifiedtime", "Ljava/lang/Boolean;", "getContainer", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "getMedia", "getAjax", "getExternal", "getSynchronizationBlocked", "getExternalComponents", "getUrlLink", "getMediaLoadingStrategy", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfNestedBannerComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfNestedBannerComponent> CREATOR = new Creator();

    @SerializedName("ajax")
    private final Boolean ajax;

    @SerializedName("container")
    private final Boolean container;

    @SerializedName("external")
    private final Boolean external;

    @SerializedName("externalComponents")
    private final String externalComponents;

    @SerializedName("media")
    private final GandalfImage media;

    @SerializedName("mediaLoadingStrategy")
    private final String mediaLoadingStrategy;

    @SerializedName("modifiedtime")
    private final String modifiedtime;

    @SerializedName("synchronizationBlocked")
    private final Boolean synchronizationBlocked;

    @SerializedName("urlLink")
    private final String urlLink;

    /* JADX INFO: compiled from: GandalfNestedBannerComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfNestedBannerComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfNestedBannerComponent createFromParcel(Parcel parcel) {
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
            GandalfImage gandalfImageCreateFromParcel = parcel.readInt() == 0 ? null : GandalfImage.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new GandalfNestedBannerComponent(string, boolValueOf, gandalfImageCreateFromParcel, boolValueOf2, boolValueOf3, boolValueOf4, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfNestedBannerComponent[] newArray(int i11) {
            return new GandalfNestedBannerComponent[i11];
        }
    }

    public GandalfNestedBannerComponent(String str, Boolean bool, GandalfImage gandalfImage, Boolean bool2, Boolean bool3, Boolean bool4, String str2, String str3, String str4) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.modifiedtime = str;
        this.container = bool;
        this.media = gandalfImage;
        this.ajax = bool2;
        this.external = bool3;
        this.synchronizationBlocked = bool4;
        this.externalComponents = str2;
        this.urlLink = str3;
        this.mediaLoadingStrategy = str4;
    }

    public static /* synthetic */ GandalfNestedBannerComponent copy$default(GandalfNestedBannerComponent gandalfNestedBannerComponent, String str, Boolean bool, GandalfImage gandalfImage, Boolean bool2, Boolean bool3, Boolean bool4, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfNestedBannerComponent.modifiedtime;
        }
        if ((i11 & 2) != 0) {
            bool = gandalfNestedBannerComponent.container;
        }
        if ((i11 & 4) != 0) {
            gandalfImage = gandalfNestedBannerComponent.media;
        }
        if ((i11 & 8) != 0) {
            bool2 = gandalfNestedBannerComponent.ajax;
        }
        if ((i11 & 16) != 0) {
            bool3 = gandalfNestedBannerComponent.external;
        }
        if ((i11 & 32) != 0) {
            bool4 = gandalfNestedBannerComponent.synchronizationBlocked;
        }
        if ((i11 & 64) != 0) {
            str2 = gandalfNestedBannerComponent.externalComponents;
        }
        if ((i11 & 128) != 0) {
            str3 = gandalfNestedBannerComponent.urlLink;
        }
        if ((i11 & 256) != 0) {
            str4 = gandalfNestedBannerComponent.mediaLoadingStrategy;
        }
        String str5 = str3;
        String str6 = str4;
        Boolean bool5 = bool4;
        String str7 = str2;
        Boolean bool6 = bool3;
        GandalfImage gandalfImage2 = gandalfImage;
        return gandalfNestedBannerComponent.copy(str, bool, gandalfImage2, bool2, bool6, bool5, str7, str5, str6);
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
    public final GandalfImage getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAjax() {
        return this.ajax;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getExternal() {
        return this.external;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getSynchronizationBlocked() {
        return this.synchronizationBlocked;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExternalComponents() {
        return this.externalComponents;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMediaLoadingStrategy() {
        return this.mediaLoadingStrategy;
    }

    public final GandalfNestedBannerComponent copy(String modifiedtime, Boolean container, GandalfImage media, Boolean ajax, Boolean external, Boolean synchronizationBlocked, String externalComponents, String urlLink, String mediaLoadingStrategy) {
        return new GandalfNestedBannerComponent(modifiedtime, container, media, ajax, external, synchronizationBlocked, externalComponents, urlLink, mediaLoadingStrategy);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfNestedBannerComponent)) {
            return false;
        }
        GandalfNestedBannerComponent gandalfNestedBannerComponent = (GandalfNestedBannerComponent) other;
        return s.e(this.modifiedtime, gandalfNestedBannerComponent.modifiedtime) && s.e(this.container, gandalfNestedBannerComponent.container) && s.e(this.media, gandalfNestedBannerComponent.media) && s.e(this.ajax, gandalfNestedBannerComponent.ajax) && s.e(this.external, gandalfNestedBannerComponent.external) && s.e(this.synchronizationBlocked, gandalfNestedBannerComponent.synchronizationBlocked) && s.e(this.externalComponents, gandalfNestedBannerComponent.externalComponents) && s.e(this.urlLink, gandalfNestedBannerComponent.urlLink) && s.e(this.mediaLoadingStrategy, gandalfNestedBannerComponent.mediaLoadingStrategy);
    }

    public final Boolean getAjax() {
        return this.ajax;
    }

    public final Boolean getContainer() {
        return this.container;
    }

    public final Boolean getExternal() {
        return this.external;
    }

    public final String getExternalComponents() {
        return this.externalComponents;
    }

    public final GandalfImage getMedia() {
        return this.media;
    }

    public final String getMediaLoadingStrategy() {
        return this.mediaLoadingStrategy;
    }

    public final String getModifiedtime() {
        return this.modifiedtime;
    }

    public final Boolean getSynchronizationBlocked() {
        return this.synchronizationBlocked;
    }

    public final String getUrlLink() {
        return this.urlLink;
    }

    public int hashCode() {
        String str = this.modifiedtime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.container;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        GandalfImage gandalfImage = this.media;
        int iHashCode3 = (iHashCode2 + (gandalfImage == null ? 0 : gandalfImage.hashCode())) * 31;
        Boolean bool2 = this.ajax;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.external;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.synchronizationBlocked;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str2 = this.externalComponents;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlLink;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mediaLoadingStrategy;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GandalfNestedBannerComponent(modifiedtime=" + this.modifiedtime + ", container=" + this.container + ", media=" + this.media + ", ajax=" + this.ajax + ", external=" + this.external + ", synchronizationBlocked=" + this.synchronizationBlocked + ", externalComponents=" + this.externalComponents + ", urlLink=" + this.urlLink + ", mediaLoadingStrategy=" + this.mediaLoadingStrategy + ')';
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
        GandalfImage gandalfImage = this.media;
        if (gandalfImage == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfImage.writeToParcel(dest, flags);
        }
        Boolean bool2 = this.ajax;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.external;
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
        dest.writeString(this.externalComponents);
        dest.writeString(this.urlLink);
        dest.writeString(this.mediaLoadingStrategy);
    }
}
