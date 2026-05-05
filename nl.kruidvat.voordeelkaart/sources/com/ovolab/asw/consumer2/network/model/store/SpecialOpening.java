package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OpeningSchedule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u001a\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b/\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b0\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b2\u0010\u001a¨\u00063"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/SpecialOpening;", "Landroid/os/Parcelable;", "", "closed", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "closingTime", "", "comment", "date", "formattedDate", "name", "openingTime", "<init>", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/store/Time;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/Time;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/store/Time;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/store/Time;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/Time;)Lcom/ovolab/asw/consumer2/network/model/store/SpecialOpening;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getClosed", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "getClosingTime", "Ljava/lang/String;", "getComment", "getDate", "getFormattedDate", "getName", "getOpeningTime", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SpecialOpening implements Parcelable {
    public static final Parcelable.Creator<SpecialOpening> CREATOR = new Creator();

    @SerializedName("closed")
    private final Boolean closed;

    @SerializedName("closingTime")
    private final Time closingTime;

    @SerializedName("comment")
    private final String comment;

    @SerializedName("date")
    private final String date;

    @SerializedName("formattedDate")
    private final String formattedDate;

    @SerializedName("name")
    private final String name;

    @SerializedName("openingTime")
    private final Time openingTime;

    /* JADX INFO: compiled from: OpeningSchedule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<SpecialOpening> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SpecialOpening createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new SpecialOpening(boolValueOf, parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Time.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SpecialOpening[] newArray(int i11) {
            return new SpecialOpening[i11];
        }
    }

    public SpecialOpening(Boolean bool, Time time, String str, String str2, String str3, String str4, Time time2) {
        this.closed = bool;
        this.closingTime = time;
        this.comment = str;
        this.date = str2;
        this.formattedDate = str3;
        this.name = str4;
        this.openingTime = time2;
    }

    public static /* synthetic */ SpecialOpening copy$default(SpecialOpening specialOpening, Boolean bool, Time time, String str, String str2, String str3, String str4, Time time2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = specialOpening.closed;
        }
        if ((i11 & 2) != 0) {
            time = specialOpening.closingTime;
        }
        if ((i11 & 4) != 0) {
            str = specialOpening.comment;
        }
        if ((i11 & 8) != 0) {
            str2 = specialOpening.date;
        }
        if ((i11 & 16) != 0) {
            str3 = specialOpening.formattedDate;
        }
        if ((i11 & 32) != 0) {
            str4 = specialOpening.name;
        }
        if ((i11 & 64) != 0) {
            time2 = specialOpening.openingTime;
        }
        String str5 = str4;
        Time time3 = time2;
        String str6 = str3;
        String str7 = str;
        return specialOpening.copy(bool, time, str7, str2, str6, str5, time3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Time getClosingTime() {
        return this.closingTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFormattedDate() {
        return this.formattedDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public final SpecialOpening copy(Boolean closed, Time closingTime, String comment, String date, String formattedDate, String name, Time openingTime) {
        return new SpecialOpening(closed, closingTime, comment, date, formattedDate, name, openingTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialOpening)) {
            return false;
        }
        SpecialOpening specialOpening = (SpecialOpening) other;
        return s.e(this.closed, specialOpening.closed) && s.e(this.closingTime, specialOpening.closingTime) && s.e(this.comment, specialOpening.comment) && s.e(this.date, specialOpening.date) && s.e(this.formattedDate, specialOpening.formattedDate) && s.e(this.name, specialOpening.name) && s.e(this.openingTime, specialOpening.openingTime);
    }

    public final Boolean getClosed() {
        return this.closed;
    }

    public final Time getClosingTime() {
        return this.closingTime;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final String getName() {
        return this.name;
    }

    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public int hashCode() {
        Boolean bool = this.closed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Time time = this.closingTime;
        int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
        String str = this.comment;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.date;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Time time2 = this.openingTime;
        return iHashCode6 + (time2 != null ? time2.hashCode() : 0);
    }

    public String toString() {
        return "SpecialOpening(closed=" + this.closed + ", closingTime=" + this.closingTime + ", comment=" + this.comment + ", date=" + this.date + ", formattedDate=" + this.formattedDate + ", name=" + this.name + ", openingTime=" + this.openingTime + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.closed;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Time time = this.closingTime;
        if (time == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            time.writeToParcel(dest, flags);
        }
        dest.writeString(this.comment);
        dest.writeString(this.date);
        dest.writeString(this.formattedDate);
        dest.writeString(this.name);
        Time time2 = this.openingTime;
        if (time2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            time2.writeToParcel(dest, flags);
        }
    }
}
