package od0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: od0.i6, reason: from toString */
/* JADX INFO: compiled from: ProductDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b$\u0010 R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b!\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b\u001b\u0010)¨\u0006*"}, d2 = {"Lod0/i6;", "", "", "productCode", "", "hasReview", "", "averageReviewRating", "", "totalReviewCount", "recommendation", "", "ratingHistogram", "priceRatio", "easeOfUse", "<init>", "(Ljava/lang/String;ZFIFLjava/util/List;Ljava/lang/Float;Ljava/lang/Float;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "Z", "c", "()Z", "F", "()F", "d", "I", "h", "g", "f", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/Float;", "()Ljava/lang/Float;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewsUIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String productCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasReview;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final float averageReviewRating;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int totalReviewCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final float recommendation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Integer> ratingHistogram;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Float priceRatio;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Float easeOfUse;

    public ReviewsUIState() {
        this(null, false, 0.0f, 0, 0.0f, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getAverageReviewRating() {
        return this.averageReviewRating;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Float getEaseOfUse() {
        return this.easeOfUse;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHasReview() {
        return this.hasReview;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Float getPriceRatio() {
        return this.priceRatio;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsUIState)) {
            return false;
        }
        ReviewsUIState reviewsUIState = (ReviewsUIState) other;
        return kotlin.jvm.internal.s.e(this.productCode, reviewsUIState.productCode) && this.hasReview == reviewsUIState.hasReview && Float.compare(this.averageReviewRating, reviewsUIState.averageReviewRating) == 0 && this.totalReviewCount == reviewsUIState.totalReviewCount && Float.compare(this.recommendation, reviewsUIState.recommendation) == 0 && kotlin.jvm.internal.s.e(this.ratingHistogram, reviewsUIState.ratingHistogram) && kotlin.jvm.internal.s.e(this.priceRatio, reviewsUIState.priceRatio) && kotlin.jvm.internal.s.e(this.easeOfUse, reviewsUIState.easeOfUse);
    }

    public final List<Integer> f() {
        return this.ratingHistogram;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getRecommendation() {
        return this.recommendation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getTotalReviewCount() {
        return this.totalReviewCount;
    }

    public int hashCode() {
        String str = this.productCode;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.hasReview)) * 31) + Float.hashCode(this.averageReviewRating)) * 31) + Integer.hashCode(this.totalReviewCount)) * 31) + Float.hashCode(this.recommendation)) * 31) + this.ratingHistogram.hashCode()) * 31;
        Float f11 = this.priceRatio;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.easeOfUse;
        return iHashCode2 + (f12 != null ? f12.hashCode() : 0);
    }

    public String toString() {
        return "ReviewsUIState(productCode=" + this.productCode + ", hasReview=" + this.hasReview + ", averageReviewRating=" + this.averageReviewRating + ", totalReviewCount=" + this.totalReviewCount + ", recommendation=" + this.recommendation + ", ratingHistogram=" + this.ratingHistogram + ", priceRatio=" + this.priceRatio + ", easeOfUse=" + this.easeOfUse + ")";
    }

    public ReviewsUIState(String str, boolean z11, float f11, int i11, float f12, List<Integer> ratingHistogram, Float f13, Float f14) {
        kotlin.jvm.internal.s.i(ratingHistogram, "ratingHistogram");
        this.productCode = str;
        this.hasReview = z11;
        this.averageReviewRating = f11;
        this.totalReviewCount = i11;
        this.recommendation = f12;
        this.ratingHistogram = ratingHistogram;
        this.priceRatio = f13;
        this.easeOfUse = f14;
    }

    public /* synthetic */ ReviewsUIState(String str, boolean z11, float f11, int i11, float f12, List list, Float f13, Float f14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? 0.0f : f11, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? 0.0f : f12, (i12 & 32) != 0 ? kotlin.collections.u.n() : list, (i12 & 64) != 0 ? null : f13, (i12 & 128) != 0 ? null : f14);
    }
}
