package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliverySlot.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010 J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0012\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b/\u00100J¸\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010 J\u0010\u00104\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u001a\u00107\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b;\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b>\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b?\u0010 R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\b@\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\bA\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\bB\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\bC\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bD\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bE\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\bG\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bH\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u00100¨\u0006K"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "Landroid/os/Parcelable;", "", "date", "encodedValue", "", "fallback", "from", "to", "fastlane", "deliveryPromise", "deliveryPromiseCode", "formattedDate", "formattedDateEnd", "formattedTimeSlot", "", "startTime", "endTime", "Lcom/ovolab/asw/consumer2/network/model/Price;", "price", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Long;", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDate", "getEncodedValue", "Ljava/lang/Boolean;", "getFallback", "getFrom", "getTo", "getFastlane", "getDeliveryPromise", "getDeliveryPromiseCode", "getFormattedDate", "getFormattedDateEnd", "getFormattedTimeSlot", "Ljava/lang/Long;", "getStartTime", "getEndTime", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getPrice", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliverySlot implements Parcelable {
    public static final Parcelable.Creator<DeliverySlot> CREATOR = new Creator();

    @SerializedName("date")
    private final String date;

    @SerializedName("deliveryPromise")
    private final String deliveryPromise;

    @SerializedName("deliveryPromiseCode")
    private final String deliveryPromiseCode;

    @SerializedName("encodedValue")
    private final String encodedValue;

    @SerializedName("endTime")
    private final Long endTime;

    @SerializedName("fallback")
    private final Boolean fallback;

    @SerializedName("fastlane")
    private final Boolean fastlane;

    @SerializedName("formattedDate")
    private final String formattedDate;

    @SerializedName("formattedDateEnd")
    private final String formattedDateEnd;

    @SerializedName("formattedTimeSlot")
    private final String formattedTimeSlot;

    @SerializedName("from")
    private final String from;

    @SerializedName("price")
    private final Price price;

    @SerializedName("startTime")
    private final Long startTime;

    @SerializedName("to")
    private final String to;

    /* JADX INFO: compiled from: DeliverySlot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliverySlot> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliverySlot createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Long l11;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
                l11 = null;
            }
            return new DeliverySlot(string, string2, boolValueOf, string3, string4, boolValueOf2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? l11 : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? l11 : Long.valueOf(parcel.readLong()), (Price) (parcel.readInt() == 0 ? l11 : Price.CREATOR.createFromParcel(parcel)));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliverySlot[] newArray(int i11) {
            return new DeliverySlot[i11];
        }
    }

    public DeliverySlot(String str, String str2, Boolean bool, String str3, String str4, Boolean bool2, String str5, String str6, String str7, String str8, String str9, Long l11, Long l12, Price price) {
        this.date = str;
        this.encodedValue = str2;
        this.fallback = bool;
        this.from = str3;
        this.to = str4;
        this.fastlane = bool2;
        this.deliveryPromise = str5;
        this.deliveryPromiseCode = str6;
        this.formattedDate = str7;
        this.formattedDateEnd = str8;
        this.formattedTimeSlot = str9;
        this.startTime = l11;
        this.endTime = l12;
        this.price = price;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFormattedDateEnd() {
        return this.formattedDateEnd;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFormattedTimeSlot() {
        return this.formattedTimeSlot;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncodedValue() {
        return this.encodedValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getFallback() {
        return this.fallback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getFastlane() {
        return this.fastlane;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeliveryPromiseCode() {
        return this.deliveryPromiseCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final DeliverySlot copy(String date, String encodedValue, Boolean fallback, String from, String to2, Boolean fastlane, String deliveryPromise, String deliveryPromiseCode, String formattedDate, String formattedDateEnd, String formattedTimeSlot, Long startTime, Long endTime, Price price) {
        return new DeliverySlot(date, encodedValue, fallback, from, to2, fastlane, deliveryPromise, deliveryPromiseCode, formattedDate, formattedDateEnd, formattedTimeSlot, startTime, endTime, price);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliverySlot)) {
            return false;
        }
        DeliverySlot deliverySlot = (DeliverySlot) other;
        return s.e(this.date, deliverySlot.date) && s.e(this.encodedValue, deliverySlot.encodedValue) && s.e(this.fallback, deliverySlot.fallback) && s.e(this.from, deliverySlot.from) && s.e(this.to, deliverySlot.to) && s.e(this.fastlane, deliverySlot.fastlane) && s.e(this.deliveryPromise, deliverySlot.deliveryPromise) && s.e(this.deliveryPromiseCode, deliverySlot.deliveryPromiseCode) && s.e(this.formattedDate, deliverySlot.formattedDate) && s.e(this.formattedDateEnd, deliverySlot.formattedDateEnd) && s.e(this.formattedTimeSlot, deliverySlot.formattedTimeSlot) && s.e(this.startTime, deliverySlot.startTime) && s.e(this.endTime, deliverySlot.endTime) && s.e(this.price, deliverySlot.price);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    public final String getDeliveryPromiseCode() {
        return this.deliveryPromiseCode;
    }

    public final String getEncodedValue() {
        return this.encodedValue;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Boolean getFallback() {
        return this.fallback;
    }

    public final Boolean getFastlane() {
        return this.fastlane;
    }

    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final String getFormattedDateEnd() {
        return this.formattedDateEnd;
    }

    public final String getFormattedTimeSlot() {
        return this.formattedTimeSlot;
    }

    public final String getFrom() {
        return this.from;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTo() {
        return this.to;
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.encodedValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.fallback;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.from;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.to;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.fastlane;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.deliveryPromise;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deliveryPromiseCode;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.formattedDate;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.formattedDateEnd;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.formattedTimeSlot;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l11 = this.startTime;
        int iHashCode12 = (iHashCode11 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.endTime;
        int iHashCode13 = (iHashCode12 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Price price = this.price;
        return iHashCode13 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "DeliverySlot(date=" + this.date + ", encodedValue=" + this.encodedValue + ", fallback=" + this.fallback + ", from=" + this.from + ", to=" + this.to + ", fastlane=" + this.fastlane + ", deliveryPromise=" + this.deliveryPromise + ", deliveryPromiseCode=" + this.deliveryPromiseCode + ", formattedDate=" + this.formattedDate + ", formattedDateEnd=" + this.formattedDateEnd + ", formattedTimeSlot=" + this.formattedTimeSlot + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", price=" + this.price + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.date);
        dest.writeString(this.encodedValue);
        Boolean bool = this.fallback;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.from);
        dest.writeString(this.to);
        Boolean bool2 = this.fastlane;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.deliveryPromise);
        dest.writeString(this.deliveryPromiseCode);
        dest.writeString(this.formattedDate);
        dest.writeString(this.formattedDateEnd);
        dest.writeString(this.formattedTimeSlot);
        Long l11 = this.startTime;
        if (l11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l11.longValue());
        }
        Long l12 = this.endTime;
        if (l12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l12.longValue());
        }
        Price price = this.price;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ DeliverySlot(String str, String str2, Boolean bool, String str3, String str4, Boolean bool2, String str5, String str6, String str7, String str8, String str9, Long l11, Long l12, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : bool, str3, str4, bool2, str5, str6, str7, str8, str9, l11, l12, price);
    }
}
