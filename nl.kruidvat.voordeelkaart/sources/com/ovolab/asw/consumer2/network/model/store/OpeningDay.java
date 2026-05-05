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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J(\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/OpeningDay;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "closingTime", "openingTime", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/Time;Lcom/ovolab/asw/consumer2/network/model/store/Time;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/store/Time;", "component2", "copy", "(Lcom/ovolab/asw/consumer2/network/model/store/Time;Lcom/ovolab/asw/consumer2/network/model/store/Time;)Lcom/ovolab/asw/consumer2/network/model/store/OpeningDay;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/store/Time;", "getClosingTime", "getOpeningTime", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OpeningDay implements Parcelable {
    public static final Parcelable.Creator<OpeningDay> CREATOR = new Creator();

    @SerializedName("closingTime")
    private final Time closingTime;

    @SerializedName("openingTime")
    private final Time openingTime;

    /* JADX INFO: compiled from: OpeningSchedule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OpeningDay> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OpeningDay createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new OpeningDay(parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Time.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OpeningDay[] newArray(int i11) {
            return new OpeningDay[i11];
        }
    }

    public OpeningDay(Time time, Time time2) {
        this.closingTime = time;
        this.openingTime = time2;
    }

    public static /* synthetic */ OpeningDay copy$default(OpeningDay openingDay, Time time, Time time2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            time = openingDay.closingTime;
        }
        if ((i11 & 2) != 0) {
            time2 = openingDay.openingTime;
        }
        return openingDay.copy(time, time2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Time getClosingTime() {
        return this.closingTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public final OpeningDay copy(Time closingTime, Time openingTime) {
        return new OpeningDay(closingTime, openingTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpeningDay)) {
            return false;
        }
        OpeningDay openingDay = (OpeningDay) other;
        return s.e(this.closingTime, openingDay.closingTime) && s.e(this.openingTime, openingDay.openingTime);
    }

    public final Time getClosingTime() {
        return this.closingTime;
    }

    public final Time getOpeningTime() {
        return this.openingTime;
    }

    public int hashCode() {
        Time time = this.closingTime;
        int iHashCode = (time == null ? 0 : time.hashCode()) * 31;
        Time time2 = this.openingTime;
        return iHashCode + (time2 != null ? time2.hashCode() : 0);
    }

    public String toString() {
        return "OpeningDay(closingTime=" + this.closingTime + ", openingTime=" + this.openingTime + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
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
    }
}
