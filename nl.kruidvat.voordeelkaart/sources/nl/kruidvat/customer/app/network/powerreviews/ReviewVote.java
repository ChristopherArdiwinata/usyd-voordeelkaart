package nl.kruidvat.customer.app.network.powerreviews;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PowerReviews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote;", "", "type", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;", "ugcId", "", "merchantId", "<init>", "(Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getType", "()Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;", "getUgcId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMerchantId", "component1", "component2", "component3", "copy", "(Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;Ljava/lang/Integer;Ljava/lang/Integer;)Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote;", "equals", "", "other", "hashCode", "toString", "", "VoteType", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewVote {
    public static final int $stable = 0;

    @SerializedName("merchant_id")
    private final Integer merchantId;

    @SerializedName("vote_type")
    private final VoteType type;

    @SerializedName("ugc_id")
    private final Integer ugcId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PowerReviews.kt */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote$VoteType;", "", "<init>", "(Ljava/lang/String;I)V", "helpful", "unhelpful", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class VoteType {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ VoteType[] $VALUES;
        public static final VoteType helpful = new VoteType("helpful", 0);
        public static final VoteType unhelpful = new VoteType("unhelpful", 1);

        private static final /* synthetic */ VoteType[] $values() {
            return new VoteType[]{helpful, unhelpful};
        }

        static {
            VoteType[] voteTypeArr$values = $values();
            $VALUES = voteTypeArr$values;
            $ENTRIES = r30.b.a(voteTypeArr$values);
        }

        private VoteType(String str, int i11) {
        }

        public static r30.a<VoteType> getEntries() {
            return $ENTRIES;
        }

        public static VoteType valueOf(String str) {
            return (VoteType) Enum.valueOf(VoteType.class, str);
        }

        public static VoteType[] values() {
            return (VoteType[]) $VALUES.clone();
        }
    }

    public ReviewVote(VoteType voteType, Integer num, Integer num2) {
        this.type = voteType;
        this.ugcId = num;
        this.merchantId = num2;
    }

    public static /* synthetic */ ReviewVote copy$default(ReviewVote reviewVote, VoteType voteType, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            voteType = reviewVote.type;
        }
        if ((i11 & 2) != 0) {
            num = reviewVote.ugcId;
        }
        if ((i11 & 4) != 0) {
            num2 = reviewVote.merchantId;
        }
        return reviewVote.copy(voteType, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoteType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUgcId() {
        return this.ugcId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMerchantId() {
        return this.merchantId;
    }

    public final ReviewVote copy(VoteType type, Integer ugcId, Integer merchantId) {
        return new ReviewVote(type, ugcId, merchantId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewVote)) {
            return false;
        }
        ReviewVote reviewVote = (ReviewVote) other;
        return this.type == reviewVote.type && s.e(this.ugcId, reviewVote.ugcId) && s.e(this.merchantId, reviewVote.merchantId);
    }

    public final Integer getMerchantId() {
        return this.merchantId;
    }

    public final VoteType getType() {
        return this.type;
    }

    public final Integer getUgcId() {
        return this.ugcId;
    }

    public int hashCode() {
        VoteType voteType = this.type;
        int iHashCode = (voteType == null ? 0 : voteType.hashCode()) * 31;
        Integer num = this.ugcId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.merchantId;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ReviewVote(type=" + this.type + ", ugcId=" + this.ugcId + ", merchantId=" + this.merchantId + ")";
    }
}
