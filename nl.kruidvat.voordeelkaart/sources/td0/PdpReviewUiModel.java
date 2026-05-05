package td0;

import com.adyen.threeds2.R;
import j$.time.temporal.ChronoUnit;
import kotlin.Metadata;
import l30.s;
import nl.kruidvat.customer.app.network.powerreviews.Review;

/* JADX INFO: renamed from: td0.a, reason: from toString */
/* JADX INFO: compiled from: PdpReviewUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Ltd0/a;", "", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "review", "Ll30/s;", "", "j$/time/temporal/ChronoUnit", "elapsedTime", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Ll30/s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "b", "()Lnl/kruidvat/customer/app/network/powerreviews/Review;", "Ll30/s;", "()Ll30/s;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PdpReviewUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Review review;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final s<Long, ChronoUnit> elapsedTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PdpReviewUiModel(Review review, s<Long, ? extends ChronoUnit> sVar) {
        kotlin.jvm.internal.s.i(review, "review");
        this.review = review;
        this.elapsedTime = sVar;
    }

    public final s<Long, ChronoUnit> a() {
        return this.elapsedTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Review getReview() {
        return this.review;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdpReviewUiModel)) {
            return false;
        }
        PdpReviewUiModel pdpReviewUiModel = (PdpReviewUiModel) other;
        return kotlin.jvm.internal.s.e(this.review, pdpReviewUiModel.review) && kotlin.jvm.internal.s.e(this.elapsedTime, pdpReviewUiModel.elapsedTime);
    }

    public int hashCode() {
        int iHashCode = this.review.hashCode() * 31;
        s<Long, ChronoUnit> sVar = this.elapsedTime;
        return iHashCode + (sVar == null ? 0 : sVar.hashCode());
    }

    public String toString() {
        return "PdpReviewUiModel(review=" + this.review + ", elapsedTime=" + this.elapsedTime + ")";
    }
}
