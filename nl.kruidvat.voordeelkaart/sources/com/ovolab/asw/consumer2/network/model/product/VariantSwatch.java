package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: VariantSwatch.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatch;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatchType;", "type", "", "value", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatchType;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatchType;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatchType;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatch;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/VariantSwatchType;", "getType", "Ljava/lang/String;", "getValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VariantSwatch implements Parcelable {
    public static final Parcelable.Creator<VariantSwatch> CREATOR = new Creator();

    @SerializedName("type")
    private final VariantSwatchType type;

    @SerializedName("value")
    private final String value;

    /* JADX INFO: compiled from: VariantSwatch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VariantSwatch> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantSwatch createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new VariantSwatch(parcel.readInt() == 0 ? null : VariantSwatchType.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VariantSwatch[] newArray(int i11) {
            return new VariantSwatch[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VariantSwatch() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VariantSwatch copy$default(VariantSwatch variantSwatch, VariantSwatchType variantSwatchType, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            variantSwatchType = variantSwatch.type;
        }
        if ((i11 & 2) != 0) {
            str = variantSwatch.value;
        }
        return variantSwatch.copy(variantSwatchType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VariantSwatchType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final VariantSwatch copy(VariantSwatchType type, String value) {
        return new VariantSwatch(type, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VariantSwatch)) {
            return false;
        }
        VariantSwatch variantSwatch = (VariantSwatch) other;
        return this.type == variantSwatch.type && s.e(this.value, variantSwatch.value);
    }

    public final VariantSwatchType getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        VariantSwatchType variantSwatchType = this.type;
        int iHashCode = (variantSwatchType == null ? 0 : variantSwatchType.hashCode()) * 31;
        String str = this.value;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "VariantSwatch(type=" + this.type + ", value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        VariantSwatchType variantSwatchType = this.type;
        if (variantSwatchType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            variantSwatchType.writeToParcel(dest, flags);
        }
        dest.writeString(this.value);
    }

    public VariantSwatch(VariantSwatchType variantSwatchType, String str) {
        this.type = variantSwatchType;
        this.value = str;
    }

    public /* synthetic */ VariantSwatch(VariantSwatchType variantSwatchType, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : variantSwatchType, (i11 & 2) != 0 ? null : str);
    }
}
