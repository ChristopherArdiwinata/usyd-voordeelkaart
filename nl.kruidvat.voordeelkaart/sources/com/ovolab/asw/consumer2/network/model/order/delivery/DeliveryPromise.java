package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryPromise.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJX\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b,\u0010\u001b¨\u0006-"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryPromise;", "Landroid/os/Parcelable;", "", "code", "uid", "deliveryPromiseStart", "deliveryPromiseEnd", "", "fallback", "bypassMovAllowed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryPromise;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getUid", "getDeliveryPromiseStart", "getDeliveryPromiseEnd", "Ljava/lang/Boolean;", "getFallback", "getBypassMovAllowed", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryPromise implements Parcelable {
    public static final Parcelable.Creator<DeliveryPromise> CREATOR = new Creator();

    @SerializedName("bypassMovAllowed")
    private final Boolean bypassMovAllowed;

    @SerializedName("code")
    private final String code;

    @SerializedName("deliveryPromiseEnd")
    private final String deliveryPromiseEnd;

    @SerializedName("deliveryPromiseStart")
    private final String deliveryPromiseStart;

    @SerializedName("fallback")
    private final Boolean fallback;

    @SerializedName("uid")
    private final String uid;

    /* JADX INFO: compiled from: DeliveryPromise.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryPromise> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryPromise createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DeliveryPromise(string, string2, string3, string4, boolValueOf, boolValueOf2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryPromise[] newArray(int i11) {
            return new DeliveryPromise[i11];
        }
    }

    public DeliveryPromise() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ DeliveryPromise copy$default(DeliveryPromise deliveryPromise, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deliveryPromise.code;
        }
        if ((i11 & 2) != 0) {
            str2 = deliveryPromise.uid;
        }
        if ((i11 & 4) != 0) {
            str3 = deliveryPromise.deliveryPromiseStart;
        }
        if ((i11 & 8) != 0) {
            str4 = deliveryPromise.deliveryPromiseEnd;
        }
        if ((i11 & 16) != 0) {
            bool = deliveryPromise.fallback;
        }
        if ((i11 & 32) != 0) {
            bool2 = deliveryPromise.bypassMovAllowed;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return deliveryPromise.copy(str, str2, str3, str4, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getFallback() {
        return this.fallback;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getBypassMovAllowed() {
        return this.bypassMovAllowed;
    }

    public final DeliveryPromise copy(String code, String uid, String deliveryPromiseStart, String deliveryPromiseEnd, Boolean fallback, Boolean bypassMovAllowed) {
        return new DeliveryPromise(code, uid, deliveryPromiseStart, deliveryPromiseEnd, fallback, bypassMovAllowed);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryPromise)) {
            return false;
        }
        DeliveryPromise deliveryPromise = (DeliveryPromise) other;
        return s.e(this.code, deliveryPromise.code) && s.e(this.uid, deliveryPromise.uid) && s.e(this.deliveryPromiseStart, deliveryPromise.deliveryPromiseStart) && s.e(this.deliveryPromiseEnd, deliveryPromise.deliveryPromiseEnd) && s.e(this.fallback, deliveryPromise.fallback) && s.e(this.bypassMovAllowed, deliveryPromise.bypassMovAllowed);
    }

    public final Boolean getBypassMovAllowed() {
        return this.bypassMovAllowed;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    public final Boolean getFallback() {
        return this.fallback;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryPromiseStart;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deliveryPromiseEnd;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.fallback;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.bypassMovAllowed;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryPromise(code=" + this.code + ", uid=" + this.uid + ", deliveryPromiseStart=" + this.deliveryPromiseStart + ", deliveryPromiseEnd=" + this.deliveryPromiseEnd + ", fallback=" + this.fallback + ", bypassMovAllowed=" + this.bypassMovAllowed + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.uid);
        dest.writeString(this.deliveryPromiseStart);
        dest.writeString(this.deliveryPromiseEnd);
        Boolean bool = this.fallback;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.bypassMovAllowed;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public DeliveryPromise(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        this.code = str;
        this.uid = str2;
        this.deliveryPromiseStart = str3;
        this.deliveryPromiseEnd = str4;
        this.fallback = bool;
        this.bypassMovAllowed = bool2;
    }

    public /* synthetic */ DeliveryPromise(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : bool, (i11 & 32) != 0 ? null : bool2);
    }
}
