package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MemorableDate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;", "Landroid/os/Parcelable;", "", "sequentialNumber", "", "occasionType", "relativeType", "date", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getSequentialNumber", "Ljava/lang/String;", "getOccasionType", "getRelativeType", "getDate", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class MemorableDate implements Parcelable {
    public static final Parcelable.Creator<MemorableDate> CREATOR = new Creator();

    @SerializedName("date")
    private final String date;

    @SerializedName("occasionType")
    private final String occasionType;

    @SerializedName("relativeType")
    private final String relativeType;

    @SerializedName("sequentialNumber")
    private final Integer sequentialNumber;

    /* JADX INFO: compiled from: MemorableDate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<MemorableDate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemorableDate createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new MemorableDate(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemorableDate[] newArray(int i11) {
            return new MemorableDate[i11];
        }
    }

    public MemorableDate() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MemorableDate copy$default(MemorableDate memorableDate, Integer num, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = memorableDate.sequentialNumber;
        }
        if ((i11 & 2) != 0) {
            str = memorableDate.occasionType;
        }
        if ((i11 & 4) != 0) {
            str2 = memorableDate.relativeType;
        }
        if ((i11 & 8) != 0) {
            str3 = memorableDate.date;
        }
        return memorableDate.copy(num, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSequentialNumber() {
        return this.sequentialNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOccasionType() {
        return this.occasionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRelativeType() {
        return this.relativeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final MemorableDate copy(Integer sequentialNumber, String occasionType, String relativeType, String date) {
        return new MemorableDate(sequentialNumber, occasionType, relativeType, date);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemorableDate)) {
            return false;
        }
        MemorableDate memorableDate = (MemorableDate) other;
        return s.e(this.sequentialNumber, memorableDate.sequentialNumber) && s.e(this.occasionType, memorableDate.occasionType) && s.e(this.relativeType, memorableDate.relativeType) && s.e(this.date, memorableDate.date);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getOccasionType() {
        return this.occasionType;
    }

    public final String getRelativeType() {
        return this.relativeType;
    }

    public final Integer getSequentialNumber() {
        return this.sequentialNumber;
    }

    public int hashCode() {
        Integer num = this.sequentialNumber;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.occasionType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.relativeType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.date;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MemorableDate(sequentialNumber=" + this.sequentialNumber + ", occasionType=" + this.occasionType + ", relativeType=" + this.relativeType + ", date=" + this.date + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        s.i(dest, "dest");
        Integer num = this.sequentialNumber;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.occasionType);
        dest.writeString(this.relativeType);
        dest.writeString(this.date);
    }

    public MemorableDate(Integer num, String str, String str2, String str3) {
        this.sequentialNumber = num;
        this.occasionType = str;
        this.relativeType = str2;
        this.date = str3;
    }

    public /* synthetic */ MemorableDate(Integer num, String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }
}
