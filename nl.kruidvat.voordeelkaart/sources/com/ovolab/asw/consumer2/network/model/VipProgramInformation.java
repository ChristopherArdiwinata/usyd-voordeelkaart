package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: VipProgramInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!Jp\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b0\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b1\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b2\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b3\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010!¨\u00066"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;", "Landroid/os/Parcelable;", "", "rollingVisitAmount", "", "tierName", "tierThreshold", "qualifyingEndDate", "startDate", "programName", "totalSpentPoints", "", "qualifyingBalanceAmount", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Double;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;)Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getRollingVisitAmount", "Ljava/lang/String;", "getTierName", "getTierThreshold", "getQualifyingEndDate", "getStartDate", "getProgramName", "getTotalSpentPoints", "Ljava/lang/Double;", "getQualifyingBalanceAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class VipProgramInformation implements Parcelable {
    public static final Parcelable.Creator<VipProgramInformation> CREATOR = new Creator();

    @SerializedName("programName")
    private final String programName;

    @SerializedName("qualifyingBalanceAmount")
    private final Double qualifyingBalanceAmount;

    @SerializedName("qualifyingEndDate")
    private final String qualifyingEndDate;

    @SerializedName("rollingVisitAmount")
    private final Integer rollingVisitAmount;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("tierName")
    private final String tierName;

    @SerializedName("tierThreshold")
    private final Integer tierThreshold;

    @SerializedName("totalSpentPoints")
    private final Integer totalSpentPoints;

    /* JADX INFO: compiled from: VipProgramInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<VipProgramInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipProgramInformation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new VipProgramInformation(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VipProgramInformation[] newArray(int i11) {
            return new VipProgramInformation[i11];
        }
    }

    public VipProgramInformation() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ VipProgramInformation copy$default(VipProgramInformation vipProgramInformation, Integer num, String str, Integer num2, String str2, String str3, String str4, Integer num3, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = vipProgramInformation.rollingVisitAmount;
        }
        if ((i11 & 2) != 0) {
            str = vipProgramInformation.tierName;
        }
        if ((i11 & 4) != 0) {
            num2 = vipProgramInformation.tierThreshold;
        }
        if ((i11 & 8) != 0) {
            str2 = vipProgramInformation.qualifyingEndDate;
        }
        if ((i11 & 16) != 0) {
            str3 = vipProgramInformation.startDate;
        }
        if ((i11 & 32) != 0) {
            str4 = vipProgramInformation.programName;
        }
        if ((i11 & 64) != 0) {
            num3 = vipProgramInformation.totalSpentPoints;
        }
        if ((i11 & 128) != 0) {
            d11 = vipProgramInformation.qualifyingBalanceAmount;
        }
        Integer num4 = num3;
        Double d12 = d11;
        String str5 = str3;
        String str6 = str4;
        return vipProgramInformation.copy(num, str, num2, str2, str5, str6, num4, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRollingVisitAmount() {
        return this.rollingVisitAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTierName() {
        return this.tierName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTierThreshold() {
        return this.tierThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQualifyingEndDate() {
        return this.qualifyingEndDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProgramName() {
        return this.programName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getTotalSpentPoints() {
        return this.totalSpentPoints;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getQualifyingBalanceAmount() {
        return this.qualifyingBalanceAmount;
    }

    public final VipProgramInformation copy(Integer rollingVisitAmount, String tierName, Integer tierThreshold, String qualifyingEndDate, String startDate, String programName, Integer totalSpentPoints, Double qualifyingBalanceAmount) {
        return new VipProgramInformation(rollingVisitAmount, tierName, tierThreshold, qualifyingEndDate, startDate, programName, totalSpentPoints, qualifyingBalanceAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipProgramInformation)) {
            return false;
        }
        VipProgramInformation vipProgramInformation = (VipProgramInformation) other;
        return s.e(this.rollingVisitAmount, vipProgramInformation.rollingVisitAmount) && s.e(this.tierName, vipProgramInformation.tierName) && s.e(this.tierThreshold, vipProgramInformation.tierThreshold) && s.e(this.qualifyingEndDate, vipProgramInformation.qualifyingEndDate) && s.e(this.startDate, vipProgramInformation.startDate) && s.e(this.programName, vipProgramInformation.programName) && s.e(this.totalSpentPoints, vipProgramInformation.totalSpentPoints) && s.e(this.qualifyingBalanceAmount, vipProgramInformation.qualifyingBalanceAmount);
    }

    public final String getProgramName() {
        return this.programName;
    }

    public final Double getQualifyingBalanceAmount() {
        return this.qualifyingBalanceAmount;
    }

    public final String getQualifyingEndDate() {
        return this.qualifyingEndDate;
    }

    public final Integer getRollingVisitAmount() {
        return this.rollingVisitAmount;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getTierName() {
        return this.tierName;
    }

    public final Integer getTierThreshold() {
        return this.tierThreshold;
    }

    public final Integer getTotalSpentPoints() {
        return this.totalSpentPoints;
    }

    public int hashCode() {
        Integer num = this.rollingVisitAmount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tierName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.tierThreshold;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.qualifyingEndDate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.programName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.totalSpentPoints;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d11 = this.qualifyingBalanceAmount;
        return iHashCode7 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "VipProgramInformation(rollingVisitAmount=" + this.rollingVisitAmount + ", tierName=" + this.tierName + ", tierThreshold=" + this.tierThreshold + ", qualifyingEndDate=" + this.qualifyingEndDate + ", startDate=" + this.startDate + ", programName=" + this.programName + ", totalSpentPoints=" + this.totalSpentPoints + ", qualifyingBalanceAmount=" + this.qualifyingBalanceAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.rollingVisitAmount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.tierName);
        Integer num2 = this.tierThreshold;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.qualifyingEndDate);
        dest.writeString(this.startDate);
        dest.writeString(this.programName);
        Integer num3 = this.totalSpentPoints;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Double d11 = this.qualifyingBalanceAmount;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
    }

    public VipProgramInformation(Integer num, String str, Integer num2, String str2, String str3, String str4, Integer num3, Double d11) {
        this.rollingVisitAmount = num;
        this.tierName = str;
        this.tierThreshold = num2;
        this.qualifyingEndDate = str2;
        this.startDate = str3;
        this.programName = str4;
        this.totalSpentPoints = num3;
        this.qualifyingBalanceAmount = d11;
    }

    public /* synthetic */ VipProgramInformation(Integer num, String str, Integer num2, String str2, String str3, String str4, Integer num3, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : num3, (i11 & 128) != 0 ? null : d11);
    }
}
