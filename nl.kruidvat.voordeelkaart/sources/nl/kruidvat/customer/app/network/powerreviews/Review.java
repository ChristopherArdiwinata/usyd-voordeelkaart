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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u00040123B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jt\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00064"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review;", "", "ugcId", "", "legacyId", "reviewId", "internalReviewId", "details", "Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;", "badges", "Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;", "media", "", "Lnl/kruidvat/customer/app/network/powerreviews/Review$Media;", "metrics", "Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;Ljava/util/List;Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;)V", "getUgcId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLegacyId", "getReviewId", "getInternalReviewId", "getDetails", "()Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;", "getBadges", "()Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;", "getMedia", "()Ljava/util/List;", "getMetrics", "()Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;Ljava/util/List;Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;)Lnl/kruidvat/customer/app/network/powerreviews/Review;", "equals", "", "other", "hashCode", "toString", "", "Details", "Badges", "Media", "Metrics", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Review {
    public static final int $stable = 8;

    @SerializedName("badges")
    private final Badges badges;

    @SerializedName("details")
    private final Details details;

    @SerializedName("internal_review_id")
    private final Integer internalReviewId;

    @SerializedName("legacy_id")
    private final Integer legacyId;

    @SerializedName("media")
    private final List<Media> media;

    @SerializedName("metrics")
    private final Metrics metrics;

    @SerializedName("review_id")
    private final Integer reviewId;

    @SerializedName("ugc_id")
    private final Integer ugcId;

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0004\u0010\bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\b¨\u0006\u0015"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;", "", "isStaffReviewer", "", "isVerifiedBuyer", "isVerifiedReviewer", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnl/kruidvat/customer/app/network/powerreviews/Review$Badges;", "equals", "other", "hashCode", "", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Badges {
        public static final int $stable = 0;

        @SerializedName("is_staff_reviewer")
        private final Boolean isStaffReviewer;

        @SerializedName("is_verified_buyer")
        private final Boolean isVerifiedBuyer;

        @SerializedName("is_verified_reviewer")
        private final Boolean isVerifiedReviewer;

        public Badges(Boolean bool, Boolean bool2, Boolean bool3) {
            this.isStaffReviewer = bool;
            this.isVerifiedBuyer = bool2;
            this.isVerifiedReviewer = bool3;
        }

        public static /* synthetic */ Badges copy$default(Badges badges, Boolean bool, Boolean bool2, Boolean bool3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bool = badges.isStaffReviewer;
            }
            if ((i11 & 2) != 0) {
                bool2 = badges.isVerifiedBuyer;
            }
            if ((i11 & 4) != 0) {
                bool3 = badges.isVerifiedReviewer;
            }
            return badges.copy(bool, bool2, bool3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getIsStaffReviewer() {
            return this.isStaffReviewer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getIsVerifiedBuyer() {
            return this.isVerifiedBuyer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIsVerifiedReviewer() {
            return this.isVerifiedReviewer;
        }

        public final Badges copy(Boolean isStaffReviewer, Boolean isVerifiedBuyer, Boolean isVerifiedReviewer) {
            return new Badges(isStaffReviewer, isVerifiedBuyer, isVerifiedReviewer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badges)) {
                return false;
            }
            Badges badges = (Badges) other;
            return s.e(this.isStaffReviewer, badges.isStaffReviewer) && s.e(this.isVerifiedBuyer, badges.isVerifiedBuyer) && s.e(this.isVerifiedReviewer, badges.isVerifiedReviewer);
        }

        public int hashCode() {
            Boolean bool = this.isStaffReviewer;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.isVerifiedBuyer;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.isVerifiedReviewer;
            return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
        }

        public final Boolean isStaffReviewer() {
            return this.isStaffReviewer;
        }

        public final Boolean isVerifiedBuyer() {
            return this.isVerifiedBuyer;
        }

        public final Boolean isVerifiedReviewer() {
            return this.isVerifiedReviewer;
        }

        public String toString() {
            return "Badges(isStaffReviewer=" + this.isStaffReviewer + ", isVerifiedBuyer=" + this.isVerifiedBuyer + ", isVerifiedReviewer=" + this.isVerifiedReviewer + ")";
        }
    }

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001>B\u0099\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¼\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006?"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;", "", "comments", "", "headline", "nickname", "properties", "", "Lnl/kruidvat/customer/app/network/powerreviews/Review$Details$Property;", "locale", "location", "createdDate", "", "updatedDate", "bottomLine", "productPageId", "upc", "gtin", "disclosureCode", "writtenOn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComments", "()Ljava/lang/String;", "getHeadline", "getNickname", "getProperties", "()Ljava/util/List;", "getLocale", "getLocation", "getCreatedDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUpdatedDate", "getBottomLine", "getProductPageId", "getUpc", "getGtin", "getDisclosureCode", "getWrittenOn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnl/kruidvat/customer/app/network/powerreviews/Review$Details;", "equals", "", "other", "hashCode", "", "toString", "Property", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Details {
        public static final int $stable = 8;

        @SerializedName("bottom_line")
        private final String bottomLine;

        @SerializedName("comments")
        private final String comments;

        @SerializedName("created_date")
        private final Long createdDate;

        @SerializedName("disclosure_code")
        private final String disclosureCode;

        @SerializedName("gtin")
        private final String gtin;

        @SerializedName("headline")
        private final String headline;

        @SerializedName("locale")
        private final String locale;

        @SerializedName("location")
        private final String location;

        @SerializedName("nickname")
        private final String nickname;

        @SerializedName("product_page_id")
        private final String productPageId;

        @SerializedName("properties")
        private final List<Property> properties;

        @SerializedName("upc")
        private final String upc;

        @SerializedName("updated_date")
        private final Long updatedDate;

        @SerializedName("brand_base_url")
        private final String writtenOn;

        /* JADX INFO: compiled from: PowerReviews.kt */
        @Keep
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review$Details$Property;", "", "key", "", "label", "type", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getKey", "()Ljava/lang/String;", "getLabel", "getType", "getValue", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Property {
            public static final int $stable = 8;

            @SerializedName("key")
            private final String key;

            @SerializedName("label")
            private final String label;

            @SerializedName("type")
            private final String type;

            @SerializedName("value")
            private final List<String> value;

            public Property(String str, String str2, String str3, List<String> list) {
                this.key = str;
                this.label = str2;
                this.type = str3;
                this.value = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Property copy$default(Property property, String str, String str2, String str3, List list, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = property.key;
                }
                if ((i11 & 2) != 0) {
                    str2 = property.label;
                }
                if ((i11 & 4) != 0) {
                    str3 = property.type;
                }
                if ((i11 & 8) != 0) {
                    list = property.value;
                }
                return property.copy(str, str2, str3, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getType() {
                return this.type;
            }

            public final List<String> component4() {
                return this.value;
            }

            public final Property copy(String key, String label, String type, List<String> value) {
                return new Property(key, label, type, value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Property)) {
                    return false;
                }
                Property property = (Property) other;
                return s.e(this.key, property.key) && s.e(this.label, property.label) && s.e(this.type, property.type) && s.e(this.value, property.value);
            }

            public final String getKey() {
                return this.key;
            }

            public final String getLabel() {
                return this.label;
            }

            public final String getType() {
                return this.type;
            }

            public final List<String> getValue() {
                return this.value;
            }

            public int hashCode() {
                String str = this.key;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.label;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.type;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                List<String> list = this.value;
                return iHashCode3 + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                return "Property(key=" + this.key + ", label=" + this.label + ", type=" + this.type + ", value=" + this.value + ")";
            }
        }

        public Details(String str, String str2, String str3, List<Property> list, String str4, String str5, Long l11, Long l12, String str6, String str7, String str8, String str9, String str10, String str11) {
            this.comments = str;
            this.headline = str2;
            this.nickname = str3;
            this.properties = list;
            this.locale = str4;
            this.location = str5;
            this.createdDate = l11;
            this.updatedDate = l12;
            this.bottomLine = str6;
            this.productPageId = str7;
            this.upc = str8;
            this.gtin = str9;
            this.disclosureCode = str10;
            this.writtenOn = str11;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getComments() {
            return this.comments;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProductPageId() {
            return this.productPageId;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUpc() {
            return this.upc;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getGtin() {
            return this.gtin;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getDisclosureCode() {
            return this.disclosureCode;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getWrittenOn() {
            return this.writtenOn;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeadline() {
            return this.headline;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNickname() {
            return this.nickname;
        }

        public final List<Property> component4() {
            return this.properties;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Long getCreatedDate() {
            return this.createdDate;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Long getUpdatedDate() {
            return this.updatedDate;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBottomLine() {
            return this.bottomLine;
        }

        public final Details copy(String comments, String headline, String nickname, List<Property> properties, String locale, String location, Long createdDate, Long updatedDate, String bottomLine, String productPageId, String upc, String gtin, String disclosureCode, String writtenOn) {
            return new Details(comments, headline, nickname, properties, locale, location, createdDate, updatedDate, bottomLine, productPageId, upc, gtin, disclosureCode, writtenOn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return s.e(this.comments, details.comments) && s.e(this.headline, details.headline) && s.e(this.nickname, details.nickname) && s.e(this.properties, details.properties) && s.e(this.locale, details.locale) && s.e(this.location, details.location) && s.e(this.createdDate, details.createdDate) && s.e(this.updatedDate, details.updatedDate) && s.e(this.bottomLine, details.bottomLine) && s.e(this.productPageId, details.productPageId) && s.e(this.upc, details.upc) && s.e(this.gtin, details.gtin) && s.e(this.disclosureCode, details.disclosureCode) && s.e(this.writtenOn, details.writtenOn);
        }

        public final String getBottomLine() {
            return this.bottomLine;
        }

        public final String getComments() {
            return this.comments;
        }

        public final Long getCreatedDate() {
            return this.createdDate;
        }

        public final String getDisclosureCode() {
            return this.disclosureCode;
        }

        public final String getGtin() {
            return this.gtin;
        }

        public final String getHeadline() {
            return this.headline;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final String getLocation() {
            return this.location;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getProductPageId() {
            return this.productPageId;
        }

        public final List<Property> getProperties() {
            return this.properties;
        }

        public final String getUpc() {
            return this.upc;
        }

        public final Long getUpdatedDate() {
            return this.updatedDate;
        }

        public final String getWrittenOn() {
            return this.writtenOn;
        }

        public int hashCode() {
            String str = this.comments;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.headline;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.nickname;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<Property> list = this.properties;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str4 = this.locale;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.location;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Long l11 = this.createdDate;
            int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.updatedDate;
            int iHashCode8 = (iHashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
            String str6 = this.bottomLine;
            int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.productPageId;
            int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.upc;
            int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.gtin;
            int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.disclosureCode;
            int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.writtenOn;
            return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
        }

        public String toString() {
            return "Details(comments=" + this.comments + ", headline=" + this.headline + ", nickname=" + this.nickname + ", properties=" + this.properties + ", locale=" + this.locale + ", location=" + this.location + ", createdDate=" + this.createdDate + ", updatedDate=" + this.updatedDate + ", bottomLine=" + this.bottomLine + ", productPageId=" + this.productPageId + ", upc=" + this.upc + ", gtin=" + this.gtin + ", disclosureCode=" + this.disclosureCode + ", writtenOn=" + this.writtenOn + ")";
        }
    }

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review$Media;", "", "id", "", "uri", "helpfulVotes", "", "notHelpfulVotes", "type", "caption", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUri", "getHelpfulVotes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNotHelpfulVotes", "getType", "getCaption", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lnl/kruidvat/customer/app/network/powerreviews/Review$Media;", "equals", "", "other", "hashCode", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Media {
        public static final int $stable = 0;

        @SerializedName("caption")
        private final String caption;

        @SerializedName("helpful_votes")
        private final Integer helpfulVotes;

        @SerializedName("id")
        private final String id;

        @SerializedName("not_helpful_votes")
        private final Integer notHelpfulVotes;

        @SerializedName("type")
        private final String type;

        @SerializedName("uri")
        private final String uri;

        public Media(String str, String str2, Integer num, Integer num2, String str3, String str4) {
            this.id = str;
            this.uri = str2;
            this.helpfulVotes = num;
            this.notHelpfulVotes = num2;
            this.type = str3;
            this.caption = str4;
        }

        public static /* synthetic */ Media copy$default(Media media, String str, String str2, Integer num, Integer num2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = media.id;
            }
            if ((i11 & 2) != 0) {
                str2 = media.uri;
            }
            if ((i11 & 4) != 0) {
                num = media.helpfulVotes;
            }
            if ((i11 & 8) != 0) {
                num2 = media.notHelpfulVotes;
            }
            if ((i11 & 16) != 0) {
                str3 = media.type;
            }
            if ((i11 & 32) != 0) {
                str4 = media.caption;
            }
            String str5 = str3;
            String str6 = str4;
            return media.copy(str, str2, num, num2, str5, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        public final Media copy(String id2, String uri, Integer helpfulVotes, Integer notHelpfulVotes, String type, String caption) {
            return new Media(id2, uri, helpfulVotes, notHelpfulVotes, type, caption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return s.e(this.id, media.id) && s.e(this.uri, media.uri) && s.e(this.helpfulVotes, media.helpfulVotes) && s.e(this.notHelpfulVotes, media.notHelpfulVotes) && s.e(this.type, media.type) && s.e(this.caption, media.caption);
        }

        public final String getCaption() {
            return this.caption;
        }

        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        public final String getId() {
            return this.id;
        }

        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.uri;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.helpfulVotes;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.notHelpfulVotes;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.type;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.caption;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "Media(id=" + this.id + ", uri=" + this.uri + ", helpfulVotes=" + this.helpfulVotes + ", notHelpfulVotes=" + this.notHelpfulVotes + ", type=" + this.type + ", caption=" + this.caption + ")";
        }
    }

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;", "", "helpfulVotes", "", "notHelpfulVotes", "rating", "", "helpfulScore", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;)V", "getHelpfulVotes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNotHelpfulVotes", "getRating", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHelpfulScore", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;)Lnl/kruidvat/customer/app/network/powerreviews/Review$Metrics;", "equals", "", "other", "hashCode", "toString", "", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Metrics {
        public static final int $stable = 0;

        @SerializedName("helpful_score")
        private final Integer helpfulScore;

        @SerializedName("helpful_votes")
        private final Integer helpfulVotes;

        @SerializedName("not_helpful_votes")
        private final Integer notHelpfulVotes;

        @SerializedName("rating")
        private final Float rating;

        public Metrics(Integer num, Integer num2, Float f11, Integer num3) {
            this.helpfulVotes = num;
            this.notHelpfulVotes = num2;
            this.rating = f11;
            this.helpfulScore = num3;
        }

        public static /* synthetic */ Metrics copy$default(Metrics metrics, Integer num, Integer num2, Float f11, Integer num3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                num = metrics.helpfulVotes;
            }
            if ((i11 & 2) != 0) {
                num2 = metrics.notHelpfulVotes;
            }
            if ((i11 & 4) != 0) {
                f11 = metrics.rating;
            }
            if ((i11 & 8) != 0) {
                num3 = metrics.helpfulScore;
            }
            return metrics.copy(num, num2, f11, num3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getHelpfulScore() {
            return this.helpfulScore;
        }

        public final Metrics copy(Integer helpfulVotes, Integer notHelpfulVotes, Float rating, Integer helpfulScore) {
            return new Metrics(helpfulVotes, notHelpfulVotes, rating, helpfulScore);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metrics)) {
                return false;
            }
            Metrics metrics = (Metrics) other;
            return s.e(this.helpfulVotes, metrics.helpfulVotes) && s.e(this.notHelpfulVotes, metrics.notHelpfulVotes) && s.e(this.rating, metrics.rating) && s.e(this.helpfulScore, metrics.helpfulScore);
        }

        public final Integer getHelpfulScore() {
            return this.helpfulScore;
        }

        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        public final Float getRating() {
            return this.rating;
        }

        public int hashCode() {
            Integer num = this.helpfulVotes;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.notHelpfulVotes;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Float f11 = this.rating;
            int iHashCode3 = (iHashCode2 + (f11 == null ? 0 : f11.hashCode())) * 31;
            Integer num3 = this.helpfulScore;
            return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            return "Metrics(helpfulVotes=" + this.helpfulVotes + ", notHelpfulVotes=" + this.notHelpfulVotes + ", rating=" + this.rating + ", helpfulScore=" + this.helpfulScore + ")";
        }
    }

    public Review(Integer num, Integer num2, Integer num3, Integer num4, Details details, Badges badges, List<Media> list, Metrics metrics) {
        this.ugcId = num;
        this.legacyId = num2;
        this.reviewId = num3;
        this.internalReviewId = num4;
        this.details = details;
        this.badges = badges;
        this.media = list;
        this.metrics = metrics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Review copy$default(Review review, Integer num, Integer num2, Integer num3, Integer num4, Details details, Badges badges, List list, Metrics metrics, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = review.ugcId;
        }
        if ((i11 & 2) != 0) {
            num2 = review.legacyId;
        }
        if ((i11 & 4) != 0) {
            num3 = review.reviewId;
        }
        if ((i11 & 8) != 0) {
            num4 = review.internalReviewId;
        }
        if ((i11 & 16) != 0) {
            details = review.details;
        }
        if ((i11 & 32) != 0) {
            badges = review.badges;
        }
        if ((i11 & 64) != 0) {
            list = review.media;
        }
        if ((i11 & 128) != 0) {
            metrics = review.metrics;
        }
        List list2 = list;
        Metrics metrics2 = metrics;
        Details details2 = details;
        Badges badges2 = badges;
        return review.copy(num, num2, num3, num4, details2, badges2, list2, metrics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getUgcId() {
        return this.ugcId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLegacyId() {
        return this.legacyId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReviewId() {
        return this.reviewId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getInternalReviewId() {
        return this.internalReviewId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Badges getBadges() {
        return this.badges;
    }

    public final List<Media> component7() {
        return this.media;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Metrics getMetrics() {
        return this.metrics;
    }

    public final Review copy(Integer ugcId, Integer legacyId, Integer reviewId, Integer internalReviewId, Details details, Badges badges, List<Media> media, Metrics metrics) {
        return new Review(ugcId, legacyId, reviewId, internalReviewId, details, badges, media, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Review)) {
            return false;
        }
        Review review = (Review) other;
        return s.e(this.ugcId, review.ugcId) && s.e(this.legacyId, review.legacyId) && s.e(this.reviewId, review.reviewId) && s.e(this.internalReviewId, review.internalReviewId) && s.e(this.details, review.details) && s.e(this.badges, review.badges) && s.e(this.media, review.media) && s.e(this.metrics, review.metrics);
    }

    public final Badges getBadges() {
        return this.badges;
    }

    public final Details getDetails() {
        return this.details;
    }

    public final Integer getInternalReviewId() {
        return this.internalReviewId;
    }

    public final Integer getLegacyId() {
        return this.legacyId;
    }

    public final List<Media> getMedia() {
        return this.media;
    }

    public final Metrics getMetrics() {
        return this.metrics;
    }

    public final Integer getReviewId() {
        return this.reviewId;
    }

    public final Integer getUgcId() {
        return this.ugcId;
    }

    public int hashCode() {
        Integer num = this.ugcId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.legacyId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.reviewId;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.internalReviewId;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Details details = this.details;
        int iHashCode5 = (iHashCode4 + (details == null ? 0 : details.hashCode())) * 31;
        Badges badges = this.badges;
        int iHashCode6 = (iHashCode5 + (badges == null ? 0 : badges.hashCode())) * 31;
        List<Media> list = this.media;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Metrics metrics = this.metrics;
        return iHashCode7 + (metrics != null ? metrics.hashCode() : 0);
    }

    public String toString() {
        return "Review(ugcId=" + this.ugcId + ", legacyId=" + this.legacyId + ", reviewId=" + this.reviewId + ", internalReviewId=" + this.internalReviewId + ", details=" + this.details + ", badges=" + this.badges + ", media=" + this.media + ", metrics=" + this.metrics + ")";
    }
}
