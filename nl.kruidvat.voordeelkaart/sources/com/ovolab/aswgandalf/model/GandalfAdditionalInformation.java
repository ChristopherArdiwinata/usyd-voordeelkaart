package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m20.a;

/* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0016¨\u0006&"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "digitalSavingsCardCost", "", "digitalSavingsNewPrice", "", "digitalSavingsPromoCode", "<init>", "(IDLjava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "()D", "component3", "()Ljava/lang/String;", "copy", "(IDLjava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfAdditionalInformation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getDigitalSavingsCardCost", a.f49006c, "getDigitalSavingsNewPrice", "Ljava/lang/String;", "getDigitalSavingsPromoCode", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfAdditionalInformation extends GandalfComponent {
    public static final Parcelable.Creator<GandalfAdditionalInformation> CREATOR = new Creator();

    @SerializedName("digitalSavingsCardCost")
    private final int digitalSavingsCardCost;

    @SerializedName("digitalSavingsNewPrice")
    private final double digitalSavingsNewPrice;

    @SerializedName("digitalSavingsPromoCode")
    private final String digitalSavingsPromoCode;

    /* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfAdditionalInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfAdditionalInformation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfAdditionalInformation(parcel.readInt(), parcel.readDouble(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfAdditionalInformation[] newArray(int i11) {
            return new GandalfAdditionalInformation[i11];
        }
    }

    public GandalfAdditionalInformation(int i11, double d11, String str) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.digitalSavingsCardCost = i11;
        this.digitalSavingsNewPrice = d11;
        this.digitalSavingsPromoCode = str;
    }

    public static /* synthetic */ GandalfAdditionalInformation copy$default(GandalfAdditionalInformation gandalfAdditionalInformation, int i11, double d11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = gandalfAdditionalInformation.digitalSavingsCardCost;
        }
        if ((i12 & 2) != 0) {
            d11 = gandalfAdditionalInformation.digitalSavingsNewPrice;
        }
        if ((i12 & 4) != 0) {
            str = gandalfAdditionalInformation.digitalSavingsPromoCode;
        }
        return gandalfAdditionalInformation.copy(i11, d11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDigitalSavingsCardCost() {
        return this.digitalSavingsCardCost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDigitalSavingsNewPrice() {
        return this.digitalSavingsNewPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDigitalSavingsPromoCode() {
        return this.digitalSavingsPromoCode;
    }

    public final GandalfAdditionalInformation copy(int digitalSavingsCardCost, double digitalSavingsNewPrice, String digitalSavingsPromoCode) {
        return new GandalfAdditionalInformation(digitalSavingsCardCost, digitalSavingsNewPrice, digitalSavingsPromoCode);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfAdditionalInformation)) {
            return false;
        }
        GandalfAdditionalInformation gandalfAdditionalInformation = (GandalfAdditionalInformation) other;
        return this.digitalSavingsCardCost == gandalfAdditionalInformation.digitalSavingsCardCost && Double.compare(this.digitalSavingsNewPrice, gandalfAdditionalInformation.digitalSavingsNewPrice) == 0 && s.e(this.digitalSavingsPromoCode, gandalfAdditionalInformation.digitalSavingsPromoCode);
    }

    public final int getDigitalSavingsCardCost() {
        return this.digitalSavingsCardCost;
    }

    public final double getDigitalSavingsNewPrice() {
        return this.digitalSavingsNewPrice;
    }

    public final String getDigitalSavingsPromoCode() {
        return this.digitalSavingsPromoCode;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.digitalSavingsCardCost) * 31) + Double.hashCode(this.digitalSavingsNewPrice)) * 31;
        String str = this.digitalSavingsPromoCode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GandalfAdditionalInformation(digitalSavingsCardCost=" + this.digitalSavingsCardCost + ", digitalSavingsNewPrice=" + this.digitalSavingsNewPrice + ", digitalSavingsPromoCode=" + this.digitalSavingsPromoCode + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeInt(this.digitalSavingsCardCost);
        dest.writeDouble(this.digitalSavingsNewPrice);
        dest.writeString(this.digitalSavingsPromoCode);
    }

    public /* synthetic */ GandalfAdditionalInformation(int i11, double d11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, d11, (i12 & 4) != 0 ? null : str);
    }
}
