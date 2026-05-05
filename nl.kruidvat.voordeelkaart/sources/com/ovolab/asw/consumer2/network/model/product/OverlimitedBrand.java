package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MasterBrand.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/OverlimitedBrand;", "Landroid/os/Parcelable;", "", "brandName", "", "maxAllowedQuantity", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/OverlimitedBrand;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBrandName", "Ljava/lang/Integer;", "getMaxAllowedQuantity", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OverlimitedBrand implements Parcelable {
    public static final Parcelable.Creator<OverlimitedBrand> CREATOR = new Creator();

    @SerializedName("brandName")
    private final String brandName;

    @SerializedName("maxAllowedQuantity")
    private final Integer maxAllowedQuantity;

    /* JADX INFO: compiled from: MasterBrand.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OverlimitedBrand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlimitedBrand createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new OverlimitedBrand(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverlimitedBrand[] newArray(int i11) {
            return new OverlimitedBrand[i11];
        }
    }

    public OverlimitedBrand(String str, Integer num) {
        this.brandName = str;
        this.maxAllowedQuantity = num;
    }

    public static /* synthetic */ OverlimitedBrand copy$default(OverlimitedBrand overlimitedBrand, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = overlimitedBrand.brandName;
        }
        if ((i11 & 2) != 0) {
            num = overlimitedBrand.maxAllowedQuantity;
        }
        return overlimitedBrand.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public final OverlimitedBrand copy(String brandName, Integer maxAllowedQuantity) {
        return new OverlimitedBrand(brandName, maxAllowedQuantity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlimitedBrand)) {
            return false;
        }
        OverlimitedBrand overlimitedBrand = (OverlimitedBrand) other;
        return s.e(this.brandName, overlimitedBrand.brandName) && s.e(this.maxAllowedQuantity, overlimitedBrand.maxAllowedQuantity);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public int hashCode() {
        String str = this.brandName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.maxAllowedQuantity;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "OverlimitedBrand(brandName=" + this.brandName + ", maxAllowedQuantity=" + this.maxAllowedQuantity + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.brandName);
        Integer num = this.maxAllowedQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
