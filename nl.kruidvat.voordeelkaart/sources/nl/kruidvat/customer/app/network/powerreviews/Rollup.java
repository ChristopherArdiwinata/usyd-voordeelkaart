package nl.kruidvat.customer.app.network.powerreviews;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PowerReviews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0002ABB«\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001dJÎ\u0001\u0010:\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0006HÖ\u0001J\t\u0010@\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b'\u0010\u001dR\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b(\u0010\u001dR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001dR\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b*\u0010\u001dR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b+\u0010\u001d¨\u0006C"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Rollup;", "", "properties", "", "Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Property;", "ratingHistogram", "", "reviewHistogram", "ratingCount", "reviewCount", "averageRating", "", "recommendedRatio", "media", "Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Media;", "name", "", "nativeReviewCount", "nativeSamplingReviewCount", "nativeSweepstakesReviewCount", "nativeCommunityContentReviewCount", "syndicatedReviewCount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getProperties", "()Ljava/util/List;", "getRatingHistogram", "getReviewHistogram", "getRatingCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReviewCount", "getAverageRating", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRecommendedRatio", "getMedia", "getName", "()Ljava/lang/String;", "getNativeReviewCount", "getNativeSamplingReviewCount", "getNativeSweepstakesReviewCount", "getNativeCommunityContentReviewCount", "getSyndicatedReviewCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lnl/kruidvat/customer/app/network/powerreviews/Rollup;", "equals", "", "other", "hashCode", "toString", "Property", "Media", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Rollup {
    public static final int $stable = 8;

    @SerializedName("average_rating")
    private final Float averageRating;

    @SerializedName("media")
    private final List<Media> media;

    @SerializedName("name")
    private final String name;

    @SerializedName("native_community_content_review_count")
    private final Integer nativeCommunityContentReviewCount;

    @SerializedName("native_review_count")
    private final Integer nativeReviewCount;

    @SerializedName("native_sampling_review_count")
    private final Integer nativeSamplingReviewCount;

    @SerializedName("native_sweepstakes_review_count")
    private final Integer nativeSweepstakesReviewCount;

    @SerializedName("properties")
    private final List<Property> properties;

    @SerializedName("rating_count")
    private final Integer ratingCount;

    @SerializedName("rating_histogram")
    private final List<Integer> ratingHistogram;

    @SerializedName("recommended_ratio")
    private final Float recommendedRatio;

    @SerializedName("review_count")
    private final Integer reviewCount;

    @SerializedName("review_histogram")
    private final List<Integer> reviewHistogram;

    @SerializedName("syndicated_review_count")
    private final Integer syndicatedReviewCount;

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010#J\u0092\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0005HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Media;", "", "id", "", "reviewId", "", "uri", "headline", "rating", "", "helpfulVotes", "notHelpfulVotes", "type", "caption", "nickname", "creationTimestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getReviewId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUri", "getHeadline", "getRating", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHelpfulVotes", "getNotHelpfulVotes", "getType", "getCaption", "getNickname", "getCreationTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Media;", "equals", "", "other", "hashCode", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Media {
        public static final int $stable = 0;

        @SerializedName("caption")
        private final String caption;

        @SerializedName("created_date")
        private final Long creationTimestamp;

        @SerializedName("headline")
        private final String headline;

        @SerializedName("helpful_votes")
        private final Integer helpfulVotes;

        @SerializedName("id")
        private final String id;

        @SerializedName("nickname")
        private final String nickname;

        @SerializedName("not_helpful_votes")
        private final Integer notHelpfulVotes;

        @SerializedName("rating")
        private final Float rating;

        @SerializedName("review_id")
        private final Integer reviewId;

        @SerializedName("type")
        private final String type;

        @SerializedName("uri")
        private final String uri;

        public Media(String str, Integer num, String str2, String str3, Float f11, Integer num2, Integer num3, String str4, String str5, String str6, Long l11) {
            this.id = str;
            this.reviewId = num;
            this.uri = str2;
            this.headline = str3;
            this.rating = f11;
            this.helpfulVotes = num2;
            this.notHelpfulVotes = num3;
            this.type = str4;
            this.caption = str5;
            this.nickname = str6;
            this.creationTimestamp = l11;
        }

        public static /* synthetic */ Media copy$default(Media media, String str, Integer num, String str2, String str3, Float f11, Integer num2, Integer num3, String str4, String str5, String str6, Long l11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = media.id;
            }
            if ((i11 & 2) != 0) {
                num = media.reviewId;
            }
            if ((i11 & 4) != 0) {
                str2 = media.uri;
            }
            if ((i11 & 8) != 0) {
                str3 = media.headline;
            }
            if ((i11 & 16) != 0) {
                f11 = media.rating;
            }
            if ((i11 & 32) != 0) {
                num2 = media.helpfulVotes;
            }
            if ((i11 & 64) != 0) {
                num3 = media.notHelpfulVotes;
            }
            if ((i11 & 128) != 0) {
                str4 = media.type;
            }
            if ((i11 & 256) != 0) {
                str5 = media.caption;
            }
            if ((i11 & 512) != 0) {
                str6 = media.nickname;
            }
            if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
                l11 = media.creationTimestamp;
            }
            String str7 = str6;
            Long l12 = l11;
            String str8 = str4;
            String str9 = str5;
            Integer num4 = num2;
            Integer num5 = num3;
            Float f12 = f11;
            String str10 = str2;
            return media.copy(str, num, str10, str3, f12, num4, num5, str8, str9, str7, l12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNickname() {
            return this.nickname;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Long getCreationTimestamp() {
            return this.creationTimestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getReviewId() {
            return this.reviewId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHeadline() {
            return this.headline;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Float getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        public final Media copy(String id2, Integer reviewId, String uri, String headline, Float rating, Integer helpfulVotes, Integer notHelpfulVotes, String type, String caption, String nickname, Long creationTimestamp) {
            return new Media(id2, reviewId, uri, headline, rating, helpfulVotes, notHelpfulVotes, type, caption, nickname, creationTimestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return s.e(this.id, media.id) && s.e(this.reviewId, media.reviewId) && s.e(this.uri, media.uri) && s.e(this.headline, media.headline) && s.e(this.rating, media.rating) && s.e(this.helpfulVotes, media.helpfulVotes) && s.e(this.notHelpfulVotes, media.notHelpfulVotes) && s.e(this.type, media.type) && s.e(this.caption, media.caption) && s.e(this.nickname, media.nickname) && s.e(this.creationTimestamp, media.creationTimestamp);
        }

        public final String getCaption() {
            return this.caption;
        }

        public final Long getCreationTimestamp() {
            return this.creationTimestamp;
        }

        public final String getHeadline() {
            return this.headline;
        }

        public final Integer getHelpfulVotes() {
            return this.helpfulVotes;
        }

        public final String getId() {
            return this.id;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final Integer getNotHelpfulVotes() {
            return this.notHelpfulVotes;
        }

        public final Float getRating() {
            return this.rating;
        }

        public final Integer getReviewId() {
            return this.reviewId;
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
            Integer num = this.reviewId;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.uri;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.headline;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Float f11 = this.rating;
            int iHashCode5 = (iHashCode4 + (f11 == null ? 0 : f11.hashCode())) * 31;
            Integer num2 = this.helpfulVotes;
            int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.notHelpfulVotes;
            int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str4 = this.type;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.caption;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.nickname;
            int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Long l11 = this.creationTimestamp;
            return iHashCode10 + (l11 != null ? l11.hashCode() : 0);
        }

        public String toString() {
            return "Media(id=" + this.id + ", reviewId=" + this.reviewId + ", uri=" + this.uri + ", headline=" + this.headline + ", rating=" + this.rating + ", helpfulVotes=" + this.helpfulVotes + ", notHelpfulVotes=" + this.notHelpfulVotes + ", type=" + this.type + ", caption=" + this.caption + ", nickname=" + this.nickname + ", creationTimestamp=" + this.creationTimestamp + ")";
        }
    }

    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Property;", "", "displayType", "", "key", "name", "type", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getDisplayType", "()Ljava/lang/String;", "getKey", "getName", "getType", "getValue", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lnl/kruidvat/customer/app/network/powerreviews/Rollup$Property;", "equals", "", "other", "hashCode", "", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Property {
        public static final int $stable = 0;

        @SerializedName("display_type")
        private final String displayType;

        @SerializedName("key")
        private final String key;

        @SerializedName("name")
        private final String name;

        @SerializedName("type")
        private final String type;

        @SerializedName("value")
        private final Float value;

        public Property(String str, String str2, String str3, String str4, Float f11) {
            this.displayType = str;
            this.key = str2;
            this.name = str3;
            this.type = str4;
            this.value = f11;
        }

        public static /* synthetic */ Property copy$default(Property property, String str, String str2, String str3, String str4, Float f11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = property.displayType;
            }
            if ((i11 & 2) != 0) {
                str2 = property.key;
            }
            if ((i11 & 4) != 0) {
                str3 = property.name;
            }
            if ((i11 & 8) != 0) {
                str4 = property.type;
            }
            if ((i11 & 16) != 0) {
                f11 = property.value;
            }
            Float f12 = f11;
            String str5 = str3;
            return property.copy(str, str2, str5, str4, f12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayType() {
            return this.displayType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Float getValue() {
            return this.value;
        }

        public final Property copy(String displayType, String key, String name, String type, Float value) {
            return new Property(displayType, key, name, type, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return s.e(this.displayType, property.displayType) && s.e(this.key, property.key) && s.e(this.name, property.name) && s.e(this.type, property.type) && s.e(this.value, property.value);
        }

        public final String getDisplayType() {
            return this.displayType;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public final Float getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.displayType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.key;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.name;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.type;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Float f11 = this.value;
            return iHashCode4 + (f11 != null ? f11.hashCode() : 0);
        }

        public String toString() {
            return "Property(displayType=" + this.displayType + ", key=" + this.key + ", name=" + this.name + ", type=" + this.type + ", value=" + this.value + ")";
        }
    }

    public Rollup(List<Property> list, List<Integer> list2, List<Integer> list3, Integer num, Integer num2, Float f11, Float f12, List<Media> list4, String str, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.properties = list;
        this.ratingHistogram = list2;
        this.reviewHistogram = list3;
        this.ratingCount = num;
        this.reviewCount = num2;
        this.averageRating = f11;
        this.recommendedRatio = f12;
        this.media = list4;
        this.name = str;
        this.nativeReviewCount = num3;
        this.nativeSamplingReviewCount = num4;
        this.nativeSweepstakesReviewCount = num5;
        this.nativeCommunityContentReviewCount = num6;
        this.syndicatedReviewCount = num7;
    }

    public final List<Property> component1() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getNativeReviewCount() {
        return this.nativeReviewCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getNativeSamplingReviewCount() {
        return this.nativeSamplingReviewCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getNativeSweepstakesReviewCount() {
        return this.nativeSweepstakesReviewCount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getNativeCommunityContentReviewCount() {
        return this.nativeCommunityContentReviewCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getSyndicatedReviewCount() {
        return this.syndicatedReviewCount;
    }

    public final List<Integer> component2() {
        return this.ratingHistogram;
    }

    public final List<Integer> component3() {
        return this.reviewHistogram;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRatingCount() {
        return this.ratingCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getAverageRating() {
        return this.averageRating;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getRecommendedRatio() {
        return this.recommendedRatio;
    }

    public final List<Media> component8() {
        return this.media;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Rollup copy(List<Property> properties, List<Integer> ratingHistogram, List<Integer> reviewHistogram, Integer ratingCount, Integer reviewCount, Float averageRating, Float recommendedRatio, List<Media> media, String name, Integer nativeReviewCount, Integer nativeSamplingReviewCount, Integer nativeSweepstakesReviewCount, Integer nativeCommunityContentReviewCount, Integer syndicatedReviewCount) {
        return new Rollup(properties, ratingHistogram, reviewHistogram, ratingCount, reviewCount, averageRating, recommendedRatio, media, name, nativeReviewCount, nativeSamplingReviewCount, nativeSweepstakesReviewCount, nativeCommunityContentReviewCount, syndicatedReviewCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rollup)) {
            return false;
        }
        Rollup rollup = (Rollup) other;
        return s.e(this.properties, rollup.properties) && s.e(this.ratingHistogram, rollup.ratingHistogram) && s.e(this.reviewHistogram, rollup.reviewHistogram) && s.e(this.ratingCount, rollup.ratingCount) && s.e(this.reviewCount, rollup.reviewCount) && s.e(this.averageRating, rollup.averageRating) && s.e(this.recommendedRatio, rollup.recommendedRatio) && s.e(this.media, rollup.media) && s.e(this.name, rollup.name) && s.e(this.nativeReviewCount, rollup.nativeReviewCount) && s.e(this.nativeSamplingReviewCount, rollup.nativeSamplingReviewCount) && s.e(this.nativeSweepstakesReviewCount, rollup.nativeSweepstakesReviewCount) && s.e(this.nativeCommunityContentReviewCount, rollup.nativeCommunityContentReviewCount) && s.e(this.syndicatedReviewCount, rollup.syndicatedReviewCount);
    }

    public final Float getAverageRating() {
        return this.averageRating;
    }

    public final List<Media> getMedia() {
        return this.media;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNativeCommunityContentReviewCount() {
        return this.nativeCommunityContentReviewCount;
    }

    public final Integer getNativeReviewCount() {
        return this.nativeReviewCount;
    }

    public final Integer getNativeSamplingReviewCount() {
        return this.nativeSamplingReviewCount;
    }

    public final Integer getNativeSweepstakesReviewCount() {
        return this.nativeSweepstakesReviewCount;
    }

    public final List<Property> getProperties() {
        return this.properties;
    }

    public final Integer getRatingCount() {
        return this.ratingCount;
    }

    public final List<Integer> getRatingHistogram() {
        return this.ratingHistogram;
    }

    public final Float getRecommendedRatio() {
        return this.recommendedRatio;
    }

    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    public final List<Integer> getReviewHistogram() {
        return this.reviewHistogram;
    }

    public final Integer getSyndicatedReviewCount() {
        return this.syndicatedReviewCount;
    }

    public int hashCode() {
        List<Property> list = this.properties;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.ratingHistogram;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.reviewHistogram;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.ratingCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.reviewCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f11 = this.averageRating;
        int iHashCode6 = (iHashCode5 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.recommendedRatio;
        int iHashCode7 = (iHashCode6 + (f12 == null ? 0 : f12.hashCode())) * 31;
        List<Media> list4 = this.media;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.name;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.nativeReviewCount;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.nativeSamplingReviewCount;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.nativeSweepstakesReviewCount;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.nativeCommunityContentReviewCount;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.syndicatedReviewCount;
        return iHashCode13 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        return "Rollup(properties=" + this.properties + ", ratingHistogram=" + this.ratingHistogram + ", reviewHistogram=" + this.reviewHistogram + ", ratingCount=" + this.ratingCount + ", reviewCount=" + this.reviewCount + ", averageRating=" + this.averageRating + ", recommendedRatio=" + this.recommendedRatio + ", media=" + this.media + ", name=" + this.name + ", nativeReviewCount=" + this.nativeReviewCount + ", nativeSamplingReviewCount=" + this.nativeSamplingReviewCount + ", nativeSweepstakesReviewCount=" + this.nativeSweepstakesReviewCount + ", nativeCommunityContentReviewCount=" + this.nativeCommunityContentReviewCount + ", syndicatedReviewCount=" + this.syndicatedReviewCount + ")";
    }
}
