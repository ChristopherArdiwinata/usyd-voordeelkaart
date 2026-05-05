package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GooglePlace.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;", "Landroid/os/Parcelable;", "", "placeId", "", "rating", "", "reviewsTotal", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPlaceId", "Ljava/lang/Double;", "getRating", "Ljava/lang/Integer;", "getReviewsTotal", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GooglePlace implements Parcelable {
    public static final Parcelable.Creator<GooglePlace> CREATOR = new Creator();

    @SerializedName("placeId")
    private final String placeId;

    @SerializedName("rating")
    private final Double rating;

    @SerializedName("reviewsTotal")
    private final Integer reviewsTotal;

    /* JADX INFO: compiled from: GooglePlace.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GooglePlace> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GooglePlace createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GooglePlace(parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GooglePlace[] newArray(int i11) {
            return new GooglePlace[i11];
        }
    }

    public GooglePlace() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GooglePlace copy$default(GooglePlace googlePlace, String str, Double d11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = googlePlace.placeId;
        }
        if ((i11 & 2) != 0) {
            d11 = googlePlace.rating;
        }
        if ((i11 & 4) != 0) {
            num = googlePlace.reviewsTotal;
        }
        return googlePlace.copy(str, d11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReviewsTotal() {
        return this.reviewsTotal;
    }

    public final GooglePlace copy(String placeId, Double rating, Integer reviewsTotal) {
        return new GooglePlace(placeId, rating, reviewsTotal);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePlace)) {
            return false;
        }
        GooglePlace googlePlace = (GooglePlace) other;
        return s.e(this.placeId, googlePlace.placeId) && s.e(this.rating, googlePlace.rating) && s.e(this.reviewsTotal, googlePlace.reviewsTotal);
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final Integer getReviewsTotal() {
        return this.reviewsTotal;
    }

    public int hashCode() {
        String str = this.placeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d11 = this.rating;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.reviewsTotal;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GooglePlace(placeId=" + this.placeId + ", rating=" + this.rating + ", reviewsTotal=" + this.reviewsTotal + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.placeId);
        Double d11 = this.rating;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Integer num = this.reviewsTotal;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public GooglePlace(String str, Double d11, Integer num) {
        this.placeId = str;
        this.rating = d11;
        this.reviewsTotal = num;
    }

    public /* synthetic */ GooglePlace(String str, Double d11, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : d11, (i11 & 4) != 0 ? null : num);
    }
}
