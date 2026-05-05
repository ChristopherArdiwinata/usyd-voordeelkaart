package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Autocomplete.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/AutosuggestionBrand;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "masterBrand", "", "productCount", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "component2", "()Ljava/lang/Integer;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/AutosuggestionBrand;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "getMasterBrand", "Ljava/lang/Integer;", "getProductCount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AutosuggestionBrand implements Parcelable {
    public static final Parcelable.Creator<AutosuggestionBrand> CREATOR = new Creator();

    @SerializedName("masterBrand")
    private final MasterBrand masterBrand;

    @SerializedName("productCount")
    private final Integer productCount;

    /* JADX INFO: compiled from: Autocomplete.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AutosuggestionBrand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AutosuggestionBrand createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AutosuggestionBrand(parcel.readInt() == 0 ? null : MasterBrand.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AutosuggestionBrand[] newArray(int i11) {
            return new AutosuggestionBrand[i11];
        }
    }

    public AutosuggestionBrand(MasterBrand masterBrand, Integer num) {
        this.masterBrand = masterBrand;
        this.productCount = num;
    }

    public static /* synthetic */ AutosuggestionBrand copy$default(AutosuggestionBrand autosuggestionBrand, MasterBrand masterBrand, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            masterBrand = autosuggestionBrand.masterBrand;
        }
        if ((i11 & 2) != 0) {
            num = autosuggestionBrand.productCount;
        }
        return autosuggestionBrand.copy(masterBrand, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MasterBrand getMasterBrand() {
        return this.masterBrand;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProductCount() {
        return this.productCount;
    }

    public final AutosuggestionBrand copy(MasterBrand masterBrand, Integer productCount) {
        return new AutosuggestionBrand(masterBrand, productCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutosuggestionBrand)) {
            return false;
        }
        AutosuggestionBrand autosuggestionBrand = (AutosuggestionBrand) other;
        return s.e(this.masterBrand, autosuggestionBrand.masterBrand) && s.e(this.productCount, autosuggestionBrand.productCount);
    }

    public final MasterBrand getMasterBrand() {
        return this.masterBrand;
    }

    public final Integer getProductCount() {
        return this.productCount;
    }

    public int hashCode() {
        MasterBrand masterBrand = this.masterBrand;
        int iHashCode = (masterBrand == null ? 0 : masterBrand.hashCode()) * 31;
        Integer num = this.productCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "AutosuggestionBrand(masterBrand=" + this.masterBrand + ", productCount=" + this.productCount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        MasterBrand masterBrand = this.masterBrand;
        if (masterBrand == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            masterBrand.writeToParcel(dest, flags);
        }
        Integer num = this.productCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
