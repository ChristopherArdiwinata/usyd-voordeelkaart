package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PowerReviewsSummary.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J<\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0016R$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0018¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PowerReviewsSummary;", "Landroid/os/Parcelable;", "", "averageRating", "", "numberOfReviews", "", "Lcom/ovolab/asw/consumer2/network/model/product/RatingDistribution;", "ratingDistribution", "<init>", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/PowerReviewsSummary;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getAverageRating", "Ljava/lang/Integer;", "getNumberOfReviews", "Ljava/util/List;", "getRatingDistribution", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PowerReviewsSummary implements Parcelable {
    public static final Parcelable.Creator<PowerReviewsSummary> CREATOR = new Creator();

    @SerializedName("averageRating")
    private final Double averageRating;

    @SerializedName("numberOfReviews")
    private final Integer numberOfReviews;

    @SerializedName("ratingDistribution")
    private final List<RatingDistribution> ratingDistribution;

    /* JADX INFO: compiled from: PowerReviewsSummary.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PowerReviewsSummary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PowerReviewsSummary createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(parcel.readInt() == 0 ? null : RatingDistribution.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PowerReviewsSummary(dValueOf, numValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PowerReviewsSummary[] newArray(int i11) {
            return new PowerReviewsSummary[i11];
        }
    }

    public PowerReviewsSummary() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PowerReviewsSummary copy$default(PowerReviewsSummary powerReviewsSummary, Double d11, Integer num, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = powerReviewsSummary.averageRating;
        }
        if ((i11 & 2) != 0) {
            num = powerReviewsSummary.numberOfReviews;
        }
        if ((i11 & 4) != 0) {
            list = powerReviewsSummary.ratingDistribution;
        }
        return powerReviewsSummary.copy(d11, num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAverageRating() {
        return this.averageRating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getNumberOfReviews() {
        return this.numberOfReviews;
    }

    public final List<RatingDistribution> component3() {
        return this.ratingDistribution;
    }

    public final PowerReviewsSummary copy(Double averageRating, Integer numberOfReviews, List<RatingDistribution> ratingDistribution) {
        return new PowerReviewsSummary(averageRating, numberOfReviews, ratingDistribution);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PowerReviewsSummary)) {
            return false;
        }
        PowerReviewsSummary powerReviewsSummary = (PowerReviewsSummary) other;
        return s.e(this.averageRating, powerReviewsSummary.averageRating) && s.e(this.numberOfReviews, powerReviewsSummary.numberOfReviews) && s.e(this.ratingDistribution, powerReviewsSummary.ratingDistribution);
    }

    public final Double getAverageRating() {
        return this.averageRating;
    }

    public final Integer getNumberOfReviews() {
        return this.numberOfReviews;
    }

    public final List<RatingDistribution> getRatingDistribution() {
        return this.ratingDistribution;
    }

    public int hashCode() {
        Double d11 = this.averageRating;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        Integer num = this.numberOfReviews;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<RatingDistribution> list = this.ratingDistribution;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PowerReviewsSummary(averageRating=" + this.averageRating + ", numberOfReviews=" + this.numberOfReviews + ", ratingDistribution=" + this.ratingDistribution + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.averageRating;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Integer num = this.numberOfReviews;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<RatingDistribution> list = this.ratingDistribution;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        for (RatingDistribution ratingDistribution : list) {
            if (ratingDistribution == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                ratingDistribution.writeToParcel(dest, flags);
            }
        }
    }

    public PowerReviewsSummary(Double d11, Integer num, List<RatingDistribution> list) {
        this.averageRating = d11;
        this.numberOfReviews = num;
        this.ratingDistribution = list;
    }

    public /* synthetic */ PowerReviewsSummary(Double d11, Integer num, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : d11, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : list);
    }
}
