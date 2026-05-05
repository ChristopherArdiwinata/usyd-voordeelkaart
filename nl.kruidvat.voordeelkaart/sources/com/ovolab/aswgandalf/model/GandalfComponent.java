package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002BÁ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b.\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b2\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b3\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b4\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b5\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b6\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b7\u0010-R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "Landroid/os/Parcelable;", "", "gandalfHybrisSync", "gandalfHybrisSyncable", "gandalfHybrisHidden", "gandalfMobileComponent", "gandalfSchedule", "", "gandalfBehaviour", "gandalfState", "", "gandalfRatio", "gandalfPageLink", "header", "headerColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "buttonText", "layout", "", "segments", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/ovolab/aswgandalf/model/GandalfLayout;", "layoutType", "()Lcom/ovolab/aswgandalf/model/GandalfLayout;", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Boolean;", "getGandalfHybrisSync", "()Ljava/lang/Boolean;", "getGandalfHybrisSyncable", "getGandalfHybrisHidden", "getGandalfMobileComponent", "getGandalfSchedule", "Ljava/lang/String;", "getGandalfBehaviour", "()Ljava/lang/String;", "getGandalfState", "Ljava/lang/Float;", "getGandalfRatio", "()Ljava/lang/Float;", "getGandalfPageLink", "getHeader", "getHeaderColor", "getBackgroundColor", "getButtonText", "getLayout", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class GandalfComponent extends Component implements Parcelable {
    public static final Parcelable.Creator<GandalfComponent> CREATOR = new Creator();

    @SerializedName(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)
    private final String backgroundColor;

    @SerializedName("buttonText")
    private final String buttonText;

    @SerializedName("gandalfBehaviour")
    private final String gandalfBehaviour;

    @SerializedName("gandalfHybrisHidden")
    private final Boolean gandalfHybrisHidden;

    @SerializedName("gandalfHybrisSync")
    private final Boolean gandalfHybrisSync;

    @SerializedName("gandalfHybrisSyncable")
    private final Boolean gandalfHybrisSyncable;

    @SerializedName("gandalfMobileComponent")
    private final Boolean gandalfMobileComponent;

    @SerializedName("gandalfPageLink")
    private final String gandalfPageLink;

    @SerializedName("gandalfRatio")
    private final Float gandalfRatio;

    @SerializedName("gandalfSchedule")
    private final Boolean gandalfSchedule;

    @SerializedName("gandalfState")
    private final String gandalfState;

    @SerializedName("header")
    private final String header;

    @SerializedName("headerColor")
    private final String headerColor;

    @SerializedName("gandalfLayout")
    private final String layout;

    @SerializedName("segments")
    private final List<String> segments;

    /* JADX INFO: compiled from: GandalfComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfComponent createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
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
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new GandalfComponent(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfComponent[] newArray(int i11) {
            return new GandalfComponent[i11];
        }
    }

    public GandalfComponent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getGandalfBehaviour() {
        return this.gandalfBehaviour;
    }

    public final Boolean getGandalfHybrisHidden() {
        return this.gandalfHybrisHidden;
    }

    public final Boolean getGandalfHybrisSync() {
        return this.gandalfHybrisSync;
    }

    public final Boolean getGandalfHybrisSyncable() {
        return this.gandalfHybrisSyncable;
    }

    public final Boolean getGandalfMobileComponent() {
        return this.gandalfMobileComponent;
    }

    public final String getGandalfPageLink() {
        return this.gandalfPageLink;
    }

    public final Float getGandalfRatio() {
        return this.gandalfRatio;
    }

    public final Boolean getGandalfSchedule() {
        return this.gandalfSchedule;
    }

    public final String getGandalfState() {
        return this.gandalfState;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getHeaderColor() {
        return this.headerColor;
    }

    public final String getLayout() {
        return this.layout;
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    public final GandalfLayout layoutType() {
        GandalfLayout next;
        String str = this.layout;
        if (str != null) {
            Iterator<GandalfLayout> it = GandalfLayout.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(str, next.getValue())) {
                    break;
                }
            }
            GandalfLayout gandalfLayout = next;
            if (gandalfLayout != null) {
                return gandalfLayout;
            }
        }
        return GandalfLayout.DEFAULT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.gandalfHybrisSync;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.gandalfHybrisSyncable;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.gandalfHybrisHidden;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.gandalfMobileComponent;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.gandalfSchedule;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.gandalfBehaviour);
        dest.writeString(this.gandalfState);
        Float f11 = this.gandalfRatio;
        if (f11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f11.floatValue());
        }
        dest.writeString(this.gandalfPageLink);
        dest.writeString(this.header);
        dest.writeString(this.headerColor);
        dest.writeString(this.backgroundColor);
        dest.writeString(this.buttonText);
        dest.writeString(this.layout);
        dest.writeStringList(this.segments);
    }

    public GandalfComponent(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, Float f11, String str3, String str4, String str5, String str6, String str7, String str8, List<String> list) {
        this.gandalfHybrisSync = bool;
        this.gandalfHybrisSyncable = bool2;
        this.gandalfHybrisHidden = bool3;
        this.gandalfMobileComponent = bool4;
        this.gandalfSchedule = bool5;
        this.gandalfBehaviour = str;
        this.gandalfState = str2;
        this.gandalfRatio = f11;
        this.gandalfPageLink = str3;
        this.header = str4;
        this.headerColor = str5;
        this.backgroundColor = str6;
        this.buttonText = str7;
        this.layout = str8;
        this.segments = list;
    }

    public /* synthetic */ GandalfComponent(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, Float f11, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : bool2, (i11 & 4) != 0 ? null : bool3, (i11 & 8) != 0 ? null : bool4, (i11 & 16) != 0 ? null : bool5, (i11 & 32) != 0 ? null : str, (i11 & 64) != 0 ? null : str2, (i11 & 128) != 0 ? null : f11, (i11 & 256) != 0 ? null : str3, (i11 & 512) != 0 ? null : str4, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? null : str7, (i11 & 8192) != 0 ? null : str8, (i11 & 16384) != 0 ? null : list);
    }
}
