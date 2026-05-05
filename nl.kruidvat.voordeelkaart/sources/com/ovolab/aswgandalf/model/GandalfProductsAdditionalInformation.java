package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\nJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "additionalInformation", "", "code", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "getAdditionalInformation", "Ljava/lang/String;", "getCode", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfProductsAdditionalInformation extends GandalfComponent {
    public static final Parcelable.Creator<GandalfProductsAdditionalInformation> CREATOR = new Creator();

    @SerializedName("additionalInformation")
    private final GandalfAdditionalInformation additionalInformation;

    @SerializedName("code")
    private final String code;

    /* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfProductsAdditionalInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfProductsAdditionalInformation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfProductsAdditionalInformation(parcel.readInt() == 0 ? null : GandalfAdditionalInformation.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfProductsAdditionalInformation[] newArray(int i11) {
            return new GandalfProductsAdditionalInformation[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfProductsAdditionalInformation() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GandalfProductsAdditionalInformation copy$default(GandalfProductsAdditionalInformation gandalfProductsAdditionalInformation, GandalfAdditionalInformation gandalfAdditionalInformation, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfAdditionalInformation = gandalfProductsAdditionalInformation.additionalInformation;
        }
        if ((i11 & 2) != 0) {
            str = gandalfProductsAdditionalInformation.code;
        }
        return gandalfProductsAdditionalInformation.copy(gandalfAdditionalInformation, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfAdditionalInformation getAdditionalInformation() {
        return this.additionalInformation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final GandalfProductsAdditionalInformation copy(GandalfAdditionalInformation additionalInformation, String code) {
        return new GandalfProductsAdditionalInformation(additionalInformation, code);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfProductsAdditionalInformation)) {
            return false;
        }
        GandalfProductsAdditionalInformation gandalfProductsAdditionalInformation = (GandalfProductsAdditionalInformation) other;
        return s.e(this.additionalInformation, gandalfProductsAdditionalInformation.additionalInformation) && s.e(this.code, gandalfProductsAdditionalInformation.code);
    }

    public final GandalfAdditionalInformation getAdditionalInformation() {
        return this.additionalInformation;
    }

    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        GandalfAdditionalInformation gandalfAdditionalInformation = this.additionalInformation;
        int iHashCode = (gandalfAdditionalInformation == null ? 0 : gandalfAdditionalInformation.hashCode()) * 31;
        String str = this.code;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GandalfProductsAdditionalInformation(additionalInformation=" + this.additionalInformation + ", code=" + this.code + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        GandalfAdditionalInformation gandalfAdditionalInformation = this.additionalInformation;
        if (gandalfAdditionalInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfAdditionalInformation.writeToParcel(dest, flags);
        }
        dest.writeString(this.code);
    }

    public GandalfProductsAdditionalInformation(GandalfAdditionalInformation gandalfAdditionalInformation, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.additionalInformation = gandalfAdditionalInformation;
        this.code = str;
    }

    public /* synthetic */ GandalfProductsAdditionalInformation(GandalfAdditionalInformation gandalfAdditionalInformation, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfAdditionalInformation, (i11 & 2) != 0 ? null : str);
    }
}
