package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Review.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J4\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/FeefoProductReviews;", "Landroid/os/Parcelable;", "", "pagination", "results", "sorts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/FeefoProductReviews;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPagination", "getResults", "getSorts", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FeefoProductReviews implements Parcelable {
    public static final Parcelable.Creator<FeefoProductReviews> CREATOR = new Creator();

    @SerializedName("pagination")
    private final String pagination;

    @SerializedName("results")
    private final String results;

    @SerializedName("sorts")
    private final String sorts;

    /* JADX INFO: compiled from: Review.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<FeefoProductReviews> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeefoProductReviews createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new FeefoProductReviews(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeefoProductReviews[] newArray(int i11) {
            return new FeefoProductReviews[i11];
        }
    }

    public FeefoProductReviews(String str, String str2, String str3) {
        this.pagination = str;
        this.results = str2;
        this.sorts = str3;
    }

    public static /* synthetic */ FeefoProductReviews copy$default(FeefoProductReviews feefoProductReviews, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = feefoProductReviews.pagination;
        }
        if ((i11 & 2) != 0) {
            str2 = feefoProductReviews.results;
        }
        if ((i11 & 4) != 0) {
            str3 = feefoProductReviews.sorts;
        }
        return feefoProductReviews.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPagination() {
        return this.pagination;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResults() {
        return this.results;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSorts() {
        return this.sorts;
    }

    public final FeefoProductReviews copy(String pagination, String results, String sorts) {
        return new FeefoProductReviews(pagination, results, sorts);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeefoProductReviews)) {
            return false;
        }
        FeefoProductReviews feefoProductReviews = (FeefoProductReviews) other;
        return s.e(this.pagination, feefoProductReviews.pagination) && s.e(this.results, feefoProductReviews.results) && s.e(this.sorts, feefoProductReviews.sorts);
    }

    public final String getPagination() {
        return this.pagination;
    }

    public final String getResults() {
        return this.results;
    }

    public final String getSorts() {
        return this.sorts;
    }

    public int hashCode() {
        String str = this.pagination;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.results;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sorts;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "FeefoProductReviews(pagination=" + this.pagination + ", results=" + this.results + ", sorts=" + this.sorts + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.pagination);
        dest.writeString(this.results);
        dest.writeString(this.sorts);
    }
}
