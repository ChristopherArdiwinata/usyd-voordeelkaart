package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J4\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\nJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfMapping;", "Landroid/os/Parcelable;", "", "pageName", "hybrisUrlMapping", "template", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfMapping;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageName", "getHybrisUrlMapping", "getTemplate", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfMapping implements Parcelable {
    public static final Parcelable.Creator<GandalfMapping> CREATOR = new Creator();

    @SerializedName("hybrisUrlMapping")
    private final String hybrisUrlMapping;

    @SerializedName("pageName")
    private final String pageName;

    @SerializedName("template")
    private final String template;

    /* JADX INFO: compiled from: GandalfMapping.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfMapping> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfMapping createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfMapping(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfMapping[] newArray(int i11) {
            return new GandalfMapping[i11];
        }
    }

    public GandalfMapping(String str, String str2, String str3) {
        this.pageName = str;
        this.hybrisUrlMapping = str2;
        this.template = str3;
    }

    public static /* synthetic */ GandalfMapping copy$default(GandalfMapping gandalfMapping, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfMapping.pageName;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfMapping.hybrisUrlMapping;
        }
        if ((i11 & 4) != 0) {
            str3 = gandalfMapping.template;
        }
        return gandalfMapping.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHybrisUrlMapping() {
        return this.hybrisUrlMapping;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    public final GandalfMapping copy(String pageName, String hybrisUrlMapping, String template) {
        return new GandalfMapping(pageName, hybrisUrlMapping, template);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfMapping)) {
            return false;
        }
        GandalfMapping gandalfMapping = (GandalfMapping) other;
        return s.e(this.pageName, gandalfMapping.pageName) && s.e(this.hybrisUrlMapping, gandalfMapping.hybrisUrlMapping) && s.e(this.template, gandalfMapping.template);
    }

    public final String getHybrisUrlMapping() {
        return this.hybrisUrlMapping;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getTemplate() {
        return this.template;
    }

    public int hashCode() {
        String str = this.pageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hybrisUrlMapping;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.template;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GandalfMapping(pageName=" + this.pageName + ", hybrisUrlMapping=" + this.hybrisUrlMapping + ", template=" + this.template + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.pageName);
        dest.writeString(this.hybrisUrlMapping);
        dest.writeString(this.template);
    }
}
