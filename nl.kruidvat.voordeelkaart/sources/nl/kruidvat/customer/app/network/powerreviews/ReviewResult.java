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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewResult;", "", "pageId", "", "rollup", "Lnl/kruidvat/customer/app/network/powerreviews/Rollup;", "reviews", "", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "<init>", "(Ljava/lang/String;Lnl/kruidvat/customer/app/network/powerreviews/Rollup;Ljava/util/List;)V", "getPageId", "()Ljava/lang/String;", "getRollup", "()Lnl/kruidvat/customer/app/network/powerreviews/Rollup;", "getReviews", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewResult {
    public static final int $stable = 8;

    @SerializedName("page_id")
    private final String pageId;

    @SerializedName("reviews")
    private final List<Review> reviews;

    @SerializedName("rollup")
    private final Rollup rollup;

    public ReviewResult(String str, Rollup rollup, List<Review> list) {
        this.pageId = str;
        this.rollup = rollup;
        this.reviews = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewResult copy$default(ReviewResult reviewResult, String str, Rollup rollup, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = reviewResult.pageId;
        }
        if ((i11 & 2) != 0) {
            rollup = reviewResult.rollup;
        }
        if ((i11 & 4) != 0) {
            list = reviewResult.reviews;
        }
        return reviewResult.copy(str, rollup, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rollup getRollup() {
        return this.rollup;
    }

    public final List<Review> component3() {
        return this.reviews;
    }

    public final ReviewResult copy(String pageId, Rollup rollup, List<Review> reviews) {
        return new ReviewResult(pageId, rollup, reviews);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewResult)) {
            return false;
        }
        ReviewResult reviewResult = (ReviewResult) other;
        return s.e(this.pageId, reviewResult.pageId) && s.e(this.rollup, reviewResult.rollup) && s.e(this.reviews, reviewResult.reviews);
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final List<Review> getReviews() {
        return this.reviews;
    }

    public final Rollup getRollup() {
        return this.rollup;
    }

    public int hashCode() {
        String str = this.pageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Rollup rollup = this.rollup;
        int iHashCode2 = (iHashCode + (rollup == null ? 0 : rollup.hashCode())) * 31;
        List<Review> list = this.reviews;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ReviewResult(pageId=" + this.pageId + ", rollup=" + this.rollup + ", reviews=" + this.reviews + ")";
    }
}
