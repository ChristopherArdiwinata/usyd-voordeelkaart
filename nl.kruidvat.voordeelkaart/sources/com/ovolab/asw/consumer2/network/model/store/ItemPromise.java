package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ItemPromise.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/ItemPromise;", "Landroid/os/Parcelable;", "", "promisableQuantity", "requestedQuantity", "", "restrictingActor", "sku", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/store/ItemPromise;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getPromisableQuantity", "getRequestedQuantity", "Ljava/lang/String;", "getRestrictingActor", "getSku", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ItemPromise implements Parcelable {
    public static final Parcelable.Creator<ItemPromise> CREATOR = new Creator();

    @SerializedName("promisableQuantity")
    private final Integer promisableQuantity;

    @SerializedName("requestedQuantity")
    private final Integer requestedQuantity;

    @SerializedName("restrictingActor")
    private final String restrictingActor;

    @SerializedName("sku")
    private final String sku;

    /* JADX INFO: compiled from: ItemPromise.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ItemPromise> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemPromise createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ItemPromise(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemPromise[] newArray(int i11) {
            return new ItemPromise[i11];
        }
    }

    public ItemPromise() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ItemPromise copy$default(ItemPromise itemPromise, Integer num, Integer num2, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = itemPromise.promisableQuantity;
        }
        if ((i11 & 2) != 0) {
            num2 = itemPromise.requestedQuantity;
        }
        if ((i11 & 4) != 0) {
            str = itemPromise.restrictingActor;
        }
        if ((i11 & 8) != 0) {
            str2 = itemPromise.sku;
        }
        return itemPromise.copy(num, num2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPromisableQuantity() {
        return this.promisableQuantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRequestedQuantity() {
        return this.requestedQuantity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRestrictingActor() {
        return this.restrictingActor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    public final ItemPromise copy(Integer promisableQuantity, Integer requestedQuantity, String restrictingActor, String sku) {
        return new ItemPromise(promisableQuantity, requestedQuantity, restrictingActor, sku);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemPromise)) {
            return false;
        }
        ItemPromise itemPromise = (ItemPromise) other;
        return s.e(this.promisableQuantity, itemPromise.promisableQuantity) && s.e(this.requestedQuantity, itemPromise.requestedQuantity) && s.e(this.restrictingActor, itemPromise.restrictingActor) && s.e(this.sku, itemPromise.sku);
    }

    public final Integer getPromisableQuantity() {
        return this.promisableQuantity;
    }

    public final Integer getRequestedQuantity() {
        return this.requestedQuantity;
    }

    public final String getRestrictingActor() {
        return this.restrictingActor;
    }

    public final String getSku() {
        return this.sku;
    }

    public int hashCode() {
        Integer num = this.promisableQuantity;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.requestedQuantity;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.restrictingActor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sku;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ItemPromise(promisableQuantity=" + this.promisableQuantity + ", requestedQuantity=" + this.requestedQuantity + ", restrictingActor=" + this.restrictingActor + ", sku=" + this.sku + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.promisableQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.requestedQuantity;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.restrictingActor);
        dest.writeString(this.sku);
    }

    public ItemPromise(Integer num, Integer num2, String str, String str2) {
        this.promisableQuantity = num;
        this.requestedQuantity = num2;
        this.restrictingActor = str;
        this.sku = str2;
    }

    public /* synthetic */ ItemPromise(Integer num, Integer num2, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2);
    }
}
