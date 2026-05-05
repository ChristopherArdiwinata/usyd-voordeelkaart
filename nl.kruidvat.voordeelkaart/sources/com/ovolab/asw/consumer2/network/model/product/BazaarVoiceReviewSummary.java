package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/BazaarVoiceReviewSummary;", "Landroid/os/Parcelable;", "", "averageRating", "", "numberOfReviews", "<init>", "(Ljava/lang/Double;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/product/BazaarVoiceReviewSummary;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getAverageRating", "Ljava/lang/Integer;", "getNumberOfReviews", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BazaarVoiceReviewSummary implements Parcelable {
    public static final Parcelable.Creator<BazaarVoiceReviewSummary> CREATOR = new Creator();

    @SerializedName("averageRating")
    private final Double averageRating;

    @SerializedName("numberOfReviews")
    private final Integer numberOfReviews;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<BazaarVoiceReviewSummary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BazaarVoiceReviewSummary createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new BazaarVoiceReviewSummary(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BazaarVoiceReviewSummary[] newArray(int i11) {
            return new BazaarVoiceReviewSummary[i11];
        }
    }

    public BazaarVoiceReviewSummary(Double d11, Integer num) {
        this.averageRating = d11;
        this.numberOfReviews = num;
    }

    public static /* synthetic */ BazaarVoiceReviewSummary copy$default(BazaarVoiceReviewSummary bazaarVoiceReviewSummary, Double d11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = bazaarVoiceReviewSummary.averageRating;
        }
        if ((i11 & 2) != 0) {
            num = bazaarVoiceReviewSummary.numberOfReviews;
        }
        return bazaarVoiceReviewSummary.copy(d11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAverageRating() {
        return this.averageRating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getNumberOfReviews() {
        return this.numberOfReviews;
    }

    public final BazaarVoiceReviewSummary copy(Double averageRating, Integer numberOfReviews) {
        return new BazaarVoiceReviewSummary(averageRating, numberOfReviews);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BazaarVoiceReviewSummary)) {
            return false;
        }
        BazaarVoiceReviewSummary bazaarVoiceReviewSummary = (BazaarVoiceReviewSummary) other;
        return s.e(this.averageRating, bazaarVoiceReviewSummary.averageRating) && s.e(this.numberOfReviews, bazaarVoiceReviewSummary.numberOfReviews);
    }

    public final Double getAverageRating() {
        return this.averageRating;
    }

    public final Integer getNumberOfReviews() {
        return this.numberOfReviews;
    }

    public int hashCode() {
        Double d11 = this.averageRating;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        Integer num = this.numberOfReviews;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "BazaarVoiceReviewSummary(averageRating=" + this.averageRating + ", numberOfReviews=" + this.numberOfReviews + ')';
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
    }
}
