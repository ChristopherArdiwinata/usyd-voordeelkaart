package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OpeningSchedule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b!\u0010 J^\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u001bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b3\u0010 ¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "Landroid/os/Parcelable;", "", "closed", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "closingTime", "openingTime", "", "Lcom/ovolab/asw/consumer2/network/model/store/OpeningDay;", "openingTimeIntervals", "", "weekDay", "shortenedWeekDay", "<init>", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/store/Time;Lcom/ovolab/asw/consumer2/network/model/store/Time;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/store/Time;", "component3", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/String;", "component6", "copy", "(Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/store/Time;Lcom/ovolab/asw/consumer2/network/model/store/Time;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getClosed", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "getClosingTime", "getOpeningTime", "Ljava/util/List;", "getOpeningTimeIntervals", "Ljava/lang/String;", "getWeekDay", "getShortenedWeekDay", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WeekdayOpening implements Parcelable {
    public static final Parcelable.Creator<WeekdayOpening> CREATOR = new Creator();

    @SerializedName("closed")
    private final Boolean closed;

    @SerializedName("closingTime")
    private final Time closingTime;

    @SerializedName("openingTime")
    private final Time openingTime;

    @SerializedName("openingTimeIntervals")
    private final List<OpeningDay> openingTimeIntervals;

    @SerializedName("shortenedWeekDay")
    private final String shortenedWeekDay;

    @SerializedName("weekDay")
    private final String weekDay;

    /* JADX INFO: compiled from: OpeningSchedule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<WeekdayOpening> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WeekdayOpening createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Time timeCreateFromParcel = parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel);
            Time timeCreateFromParcel2 = parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(OpeningDay.CREATOR.createFromParcel(parcel));
                }
            }
            return new WeekdayOpening(boolValueOf, timeCreateFromParcel, timeCreateFromParcel2, arrayList, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WeekdayOpening[] newArray(int i11) {
            return new WeekdayOpening[i11];
        }
    }

    public WeekdayOpening(Boolean bool, Time time, Time time2, List<OpeningDay> list, String str, String str2) {
        this.closed = bool;
        this.closingTime = time;
        this.openingTime = time2;
        this.openingTimeIntervals = list;
        this.weekDay = str;
        this.shortenedWeekDay = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WeekdayOpening copy$default(WeekdayOpening weekdayOpening, Boolean bool, Time time, Time time2, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = weekdayOpening.closed;
        }
        if ((i11 & 2) != 0) {
            time = weekdayOpening.closingTime;
        }
        if ((i11 & 4) != 0) {
            time2 = weekdayOpening.openingTime;
        }
        if ((i11 & 8) != 0) {
            list = weekdayOpening.openingTimeIntervals;
        }
        if ((i11 & 16) != 0) {
            str = weekdayOpening.weekDay;
        }
        if ((i11 & 32) != 0) {
            str2 = weekdayOpening.shortenedWeekDay;
        }
        String str3 = str;
        String str4 = str2;
        return weekdayOpening.copy(bool, time, time2, list, str3, str4);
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
    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public final List<OpeningDay> component4() {
        return this.openingTimeIntervals;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWeekDay() {
        return this.weekDay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShortenedWeekDay() {
        return this.shortenedWeekDay;
    }

    public final WeekdayOpening copy(Boolean closed, Time closingTime, Time openingTime, List<OpeningDay> openingTimeIntervals, String weekDay, String shortenedWeekDay) {
        return new WeekdayOpening(closed, closingTime, openingTime, openingTimeIntervals, weekDay, shortenedWeekDay);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeekdayOpening)) {
            return false;
        }
        WeekdayOpening weekdayOpening = (WeekdayOpening) other;
        return s.e(this.closed, weekdayOpening.closed) && s.e(this.closingTime, weekdayOpening.closingTime) && s.e(this.openingTime, weekdayOpening.openingTime) && s.e(this.openingTimeIntervals, weekdayOpening.openingTimeIntervals) && s.e(this.weekDay, weekdayOpening.weekDay) && s.e(this.shortenedWeekDay, weekdayOpening.shortenedWeekDay);
    }

    public final Boolean getClosed() {
        return this.closed;
    }

    public final Time getClosingTime() {
        return this.closingTime;
    }

    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public final List<OpeningDay> getOpeningTimeIntervals() {
        return this.openingTimeIntervals;
    }

    public final String getShortenedWeekDay() {
        return this.shortenedWeekDay;
    }

    public final String getWeekDay() {
        return this.weekDay;
    }

    public int hashCode() {
        Boolean bool = this.closed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Time time = this.closingTime;
        int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
        Time time2 = this.openingTime;
        int iHashCode3 = (iHashCode2 + (time2 == null ? 0 : time2.hashCode())) * 31;
        List<OpeningDay> list = this.openingTimeIntervals;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.weekDay;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shortenedWeekDay;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WeekdayOpening(closed=" + this.closed + ", closingTime=" + this.closingTime + ", openingTime=" + this.openingTime + ", openingTimeIntervals=" + this.openingTimeIntervals + ", weekDay=" + this.weekDay + ", shortenedWeekDay=" + this.shortenedWeekDay + ')';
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
        Time time2 = this.openingTime;
        if (time2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            time2.writeToParcel(dest, flags);
        }
        List<OpeningDay> list = this.openingTimeIntervals;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OpeningDay> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.weekDay);
        dest.writeString(this.shortenedWeekDay);
    }
}
