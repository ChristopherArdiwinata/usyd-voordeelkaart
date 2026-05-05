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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jd\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b$\u0010\u0017J\u001a\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0019R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u001dR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b/\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010 ¨\u00062"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;", "Landroid/os/Parcelable;", "", "code", "name", "servicePhoneNumber", "", "Lcom/ovolab/asw/consumer2/network/model/store/SpecialOpening;", "specialDayOpeningList", "Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "weekDayOpeningList", "", "openingHoursDefined", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getName", "getServicePhoneNumber", "Ljava/util/List;", "getSpecialDayOpeningList", "getWeekDayOpeningList", "Ljava/lang/Boolean;", "getOpeningHoursDefined", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OpeningSchedule implements Parcelable {
    public static final Parcelable.Creator<OpeningSchedule> CREATOR = new Creator();

    @SerializedName("code")
    private final String code;

    @SerializedName("name")
    private final String name;

    @SerializedName("openingHoursDefined")
    private final Boolean openingHoursDefined;

    @SerializedName("servicePhoneNumber")
    private final String servicePhoneNumber;

    @SerializedName("specialDayOpeningList")
    private final List<SpecialOpening> specialDayOpeningList;

    @SerializedName("weekDayOpeningList")
    private final List<WeekdayOpening> weekDayOpeningList;

    /* JADX INFO: compiled from: OpeningSchedule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OpeningSchedule> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OpeningSchedule createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(SpecialOpening.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(WeekdayOpening.CREATOR.createFromParcel(parcel));
                }
            }
            return new OpeningSchedule(string, string2, string3, arrayList, arrayList2, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OpeningSchedule[] newArray(int i11) {
            return new OpeningSchedule[i11];
        }
    }

    public OpeningSchedule(String str, String str2, String str3, List<SpecialOpening> list, List<WeekdayOpening> list2, Boolean bool) {
        this.code = str;
        this.name = str2;
        this.servicePhoneNumber = str3;
        this.specialDayOpeningList = list;
        this.weekDayOpeningList = list2;
        this.openingHoursDefined = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpeningSchedule copy$default(OpeningSchedule openingSchedule, String str, String str2, String str3, List list, List list2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = openingSchedule.code;
        }
        if ((i11 & 2) != 0) {
            str2 = openingSchedule.name;
        }
        if ((i11 & 4) != 0) {
            str3 = openingSchedule.servicePhoneNumber;
        }
        if ((i11 & 8) != 0) {
            list = openingSchedule.specialDayOpeningList;
        }
        if ((i11 & 16) != 0) {
            list2 = openingSchedule.weekDayOpeningList;
        }
        if ((i11 & 32) != 0) {
            bool = openingSchedule.openingHoursDefined;
        }
        List list3 = list2;
        Boolean bool2 = bool;
        return openingSchedule.copy(str, str2, str3, list, list3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServicePhoneNumber() {
        return this.servicePhoneNumber;
    }

    public final List<SpecialOpening> component4() {
        return this.specialDayOpeningList;
    }

    public final List<WeekdayOpening> component5() {
        return this.weekDayOpeningList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getOpeningHoursDefined() {
        return this.openingHoursDefined;
    }

    public final OpeningSchedule copy(String code, String name, String servicePhoneNumber, List<SpecialOpening> specialDayOpeningList, List<WeekdayOpening> weekDayOpeningList, Boolean openingHoursDefined) {
        return new OpeningSchedule(code, name, servicePhoneNumber, specialDayOpeningList, weekDayOpeningList, openingHoursDefined);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpeningSchedule)) {
            return false;
        }
        OpeningSchedule openingSchedule = (OpeningSchedule) other;
        return s.e(this.code, openingSchedule.code) && s.e(this.name, openingSchedule.name) && s.e(this.servicePhoneNumber, openingSchedule.servicePhoneNumber) && s.e(this.specialDayOpeningList, openingSchedule.specialDayOpeningList) && s.e(this.weekDayOpeningList, openingSchedule.weekDayOpeningList) && s.e(this.openingHoursDefined, openingSchedule.openingHoursDefined);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOpeningHoursDefined() {
        return this.openingHoursDefined;
    }

    public final String getServicePhoneNumber() {
        return this.servicePhoneNumber;
    }

    public final List<SpecialOpening> getSpecialDayOpeningList() {
        return this.specialDayOpeningList;
    }

    public final List<WeekdayOpening> getWeekDayOpeningList() {
        return this.weekDayOpeningList;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.servicePhoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<SpecialOpening> list = this.specialDayOpeningList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<WeekdayOpening> list2 = this.weekDayOpeningList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.openingHoursDefined;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "OpeningSchedule(code=" + this.code + ", name=" + this.name + ", servicePhoneNumber=" + this.servicePhoneNumber + ", specialDayOpeningList=" + this.specialDayOpeningList + ", weekDayOpeningList=" + this.weekDayOpeningList + ", openingHoursDefined=" + this.openingHoursDefined + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.name);
        dest.writeString(this.servicePhoneNumber);
        List<SpecialOpening> list = this.specialDayOpeningList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<SpecialOpening> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<WeekdayOpening> list2 = this.weekDayOpeningList;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<WeekdayOpening> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.openingHoursDefined;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
