package nl.kruidvat.customer.app.network.powerreviews;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PowerReviews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;", "", "paging", "Lnl/kruidvat/customer/app/network/powerreviews/Paging;", "results", "", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewResult;", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/Paging;Ljava/util/List;)V", "getPaging", "()Lnl/kruidvat/customer/app/network/powerreviews/Paging;", "getResults", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewsResponse {
    public static final int $stable = 8;

    @SerializedName("paging")
    private final Paging paging;

    @SerializedName("results")
    private final List<ReviewResult> results;

    public ReviewsResponse(Paging paging, List<ReviewResult> list) {
        this.paging = paging;
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewsResponse copy$default(ReviewsResponse reviewsResponse, Paging paging, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            paging = reviewsResponse.paging;
        }
        if ((i11 & 2) != 0) {
            list = reviewsResponse.results;
        }
        return reviewsResponse.copy(paging, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Paging getPaging() {
        return this.paging;
    }

    public final List<ReviewResult> component2() {
        return this.results;
    }

    public final ReviewsResponse copy(Paging paging, List<ReviewResult> results) {
        return new ReviewsResponse(paging, results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsResponse)) {
            return false;
        }
        ReviewsResponse reviewsResponse = (ReviewsResponse) other;
        return s.e(this.paging, reviewsResponse.paging) && s.e(this.results, reviewsResponse.results);
    }

    public final Paging getPaging() {
        return this.paging;
    }

    public final List<ReviewResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        Paging paging = this.paging;
        int iHashCode = (paging == null ? 0 : paging.hashCode()) * 31;
        List<ReviewResult> list = this.results;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ReviewsResponse(paging=" + this.paging + ", results=" + this.results + ")";
    }
}
