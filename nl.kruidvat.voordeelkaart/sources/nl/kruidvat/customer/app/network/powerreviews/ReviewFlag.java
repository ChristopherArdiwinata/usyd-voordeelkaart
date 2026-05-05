package nl.kruidvat.customer.app.network.powerreviews;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PowerReviews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewFlag;", "", "ugcId", "", "merchantId", "flagType", "contactEmail", "flagComment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUgcId", "()Ljava/lang/String;", "getMerchantId", "getFlagType", "getContactEmail", "getFlagComment", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ReviewFlag {
    public static final int $stable = 0;

    @SerializedName("contact_email")
    private final String contactEmail;

    @SerializedName("flagComment")
    private final String flagComment;

    @SerializedName("flag_type")
    private final String flagType;

    @SerializedName("merchant_id")
    private final String merchantId;

    @SerializedName("ugc_id")
    private final String ugcId;

    public ReviewFlag(String ugcId, String merchantId, String flagType, String contactEmail, String str) {
        s.i(ugcId, "ugcId");
        s.i(merchantId, "merchantId");
        s.i(flagType, "flagType");
        s.i(contactEmail, "contactEmail");
        this.ugcId = ugcId;
        this.merchantId = merchantId;
        this.flagType = flagType;
        this.contactEmail = contactEmail;
        this.flagComment = str;
    }

    public static /* synthetic */ ReviewFlag copy$default(ReviewFlag reviewFlag, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = reviewFlag.ugcId;
        }
        if ((i11 & 2) != 0) {
            str2 = reviewFlag.merchantId;
        }
        if ((i11 & 4) != 0) {
            str3 = reviewFlag.flagType;
        }
        if ((i11 & 8) != 0) {
            str4 = reviewFlag.contactEmail;
        }
        if ((i11 & 16) != 0) {
            str5 = reviewFlag.flagComment;
        }
        String str6 = str5;
        String str7 = str3;
        return reviewFlag.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUgcId() {
        return this.ugcId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFlagType() {
        return this.flagType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContactEmail() {
        return this.contactEmail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlagComment() {
        return this.flagComment;
    }

    public final ReviewFlag copy(String ugcId, String merchantId, String flagType, String contactEmail, String flagComment) {
        s.i(ugcId, "ugcId");
        s.i(merchantId, "merchantId");
        s.i(flagType, "flagType");
        s.i(contactEmail, "contactEmail");
        return new ReviewFlag(ugcId, merchantId, flagType, contactEmail, flagComment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewFlag)) {
            return false;
        }
        ReviewFlag reviewFlag = (ReviewFlag) other;
        return s.e(this.ugcId, reviewFlag.ugcId) && s.e(this.merchantId, reviewFlag.merchantId) && s.e(this.flagType, reviewFlag.flagType) && s.e(this.contactEmail, reviewFlag.contactEmail) && s.e(this.flagComment, reviewFlag.flagComment);
    }

    public final String getContactEmail() {
        return this.contactEmail;
    }

    public final String getFlagComment() {
        return this.flagComment;
    }

    public final String getFlagType() {
        return this.flagType;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getUgcId() {
        return this.ugcId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.ugcId.hashCode() * 31) + this.merchantId.hashCode()) * 31) + this.flagType.hashCode()) * 31) + this.contactEmail.hashCode()) * 31;
        String str = this.flagComment;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReviewFlag(ugcId=" + this.ugcId + ", merchantId=" + this.merchantId + ", flagType=" + this.flagType + ", contactEmail=" + this.contactEmail + ", flagComment=" + this.flagComment + ")";
    }
}
