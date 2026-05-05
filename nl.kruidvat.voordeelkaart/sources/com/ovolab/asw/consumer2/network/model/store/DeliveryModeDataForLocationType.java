package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/DeliveryModeDataForLocationType;", "Landroid/os/Parcelable;", "", "key", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "value", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;)Lcom/ovolab/asw/consumer2/network/model/store/DeliveryModeDataForLocationType;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "getValue", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryModeDataForLocationType implements Parcelable {
    public static final String COLLECTION_POINT = "COLLECTIONPOINT";
    public static final String EXPRESS = "EXPRESS";
    public static final String STANDARD = "STANDARD";

    @SerializedName("key")
    private final String key;

    @SerializedName("value")
    private final DeliveryMode value;
    public static final Parcelable.Creator<DeliveryModeDataForLocationType> CREATOR = new Creator();

    /* JADX INFO: compiled from: StoreStock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryModeDataForLocationType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryModeDataForLocationType createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new DeliveryModeDataForLocationType(parcel.readString(), DeliveryMode.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryModeDataForLocationType[] newArray(int i11) {
            return new DeliveryModeDataForLocationType[i11];
        }
    }

    public DeliveryModeDataForLocationType(String key, DeliveryMode value) {
        s.i(key, "key");
        s.i(value, "value");
        this.key = key;
        this.value = value;
    }

    public static /* synthetic */ DeliveryModeDataForLocationType copy$default(DeliveryModeDataForLocationType deliveryModeDataForLocationType, String str, DeliveryMode deliveryMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deliveryModeDataForLocationType.key;
        }
        if ((i11 & 2) != 0) {
            deliveryMode = deliveryModeDataForLocationType.value;
        }
        return deliveryModeDataForLocationType.copy(str, deliveryMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryMode getValue() {
        return this.value;
    }

    public final DeliveryModeDataForLocationType copy(String key, DeliveryMode value) {
        s.i(key, "key");
        s.i(value, "value");
        return new DeliveryModeDataForLocationType(key, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryModeDataForLocationType)) {
            return false;
        }
        DeliveryModeDataForLocationType deliveryModeDataForLocationType = (DeliveryModeDataForLocationType) other;
        return s.e(this.key, deliveryModeDataForLocationType.key) && s.e(this.value, deliveryModeDataForLocationType.value);
    }

    public final String getKey() {
        return this.key;
    }

    public final DeliveryMode getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "DeliveryModeDataForLocationType(key=" + this.key + ", value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.key);
        this.value.writeToParcel(dest, flags);
    }
}
