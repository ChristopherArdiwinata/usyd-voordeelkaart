package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJL\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u001c¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "Landroid/os/Parcelable;", "", "formattedRewardValue", "customizedRewardValue", "Lcom/ovolab/asw/consumer2/network/model/product/RewardType;", "rewardType", "rewardUrl", "", "promoAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/RewardType;Ljava/lang/String;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/RewardType;", "component4", "component5", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/RewardType;Ljava/lang/String;Ljava/lang/Double;)Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFormattedRewardValue", "getCustomizedRewardValue", "Lcom/ovolab/asw/consumer2/network/model/product/RewardType;", "getRewardType", "getRewardUrl", "Ljava/lang/Double;", "getPromoAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PromotionReward implements Parcelable {
    public static final Parcelable.Creator<PromotionReward> CREATOR = new Creator();

    @SerializedName("customizedRewardValue")
    private final String customizedRewardValue;

    @SerializedName("formattedRewardValue")
    private final String formattedRewardValue;

    @SerializedName("promoAmount")
    private final Double promoAmount;

    @SerializedName("rewardType")
    private final RewardType rewardType;

    @SerializedName("rewardUrl")
    private final String rewardUrl;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PromotionReward> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionReward createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PromotionReward(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : RewardType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PromotionReward[] newArray(int i11) {
            return new PromotionReward[i11];
        }
    }

    public PromotionReward() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PromotionReward copy$default(PromotionReward promotionReward, String str, String str2, RewardType rewardType, String str3, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = promotionReward.formattedRewardValue;
        }
        if ((i11 & 2) != 0) {
            str2 = promotionReward.customizedRewardValue;
        }
        if ((i11 & 4) != 0) {
            rewardType = promotionReward.rewardType;
        }
        if ((i11 & 8) != 0) {
            str3 = promotionReward.rewardUrl;
        }
        if ((i11 & 16) != 0) {
            d11 = promotionReward.promoAmount;
        }
        Double d12 = d11;
        RewardType rewardType2 = rewardType;
        return promotionReward.copy(str, str2, rewardType2, str3, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFormattedRewardValue() {
        return this.formattedRewardValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomizedRewardValue() {
        return this.customizedRewardValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RewardType getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRewardUrl() {
        return this.rewardUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getPromoAmount() {
        return this.promoAmount;
    }

    public final PromotionReward copy(String formattedRewardValue, String customizedRewardValue, RewardType rewardType, String rewardUrl, Double promoAmount) {
        return new PromotionReward(formattedRewardValue, customizedRewardValue, rewardType, rewardUrl, promoAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionReward)) {
            return false;
        }
        PromotionReward promotionReward = (PromotionReward) other;
        return s.e(this.formattedRewardValue, promotionReward.formattedRewardValue) && s.e(this.customizedRewardValue, promotionReward.customizedRewardValue) && this.rewardType == promotionReward.rewardType && s.e(this.rewardUrl, promotionReward.rewardUrl) && s.e(this.promoAmount, promotionReward.promoAmount);
    }

    public final String getCustomizedRewardValue() {
        return this.customizedRewardValue;
    }

    public final String getFormattedRewardValue() {
        return this.formattedRewardValue;
    }

    public final Double getPromoAmount() {
        return this.promoAmount;
    }

    public final RewardType getRewardType() {
        return this.rewardType;
    }

    public final String getRewardUrl() {
        return this.rewardUrl;
    }

    public int hashCode() {
        String str = this.formattedRewardValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.customizedRewardValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RewardType rewardType = this.rewardType;
        int iHashCode3 = (iHashCode2 + (rewardType == null ? 0 : rewardType.hashCode())) * 31;
        String str3 = this.rewardUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d11 = this.promoAmount;
        return iHashCode4 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "PromotionReward(formattedRewardValue=" + this.formattedRewardValue + ", customizedRewardValue=" + this.customizedRewardValue + ", rewardType=" + this.rewardType + ", rewardUrl=" + this.rewardUrl + ", promoAmount=" + this.promoAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.formattedRewardValue);
        dest.writeString(this.customizedRewardValue);
        RewardType rewardType = this.rewardType;
        if (rewardType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            rewardType.writeToParcel(dest, flags);
        }
        dest.writeString(this.rewardUrl);
        Double d11 = this.promoAmount;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
    }

    public PromotionReward(String str, String str2, RewardType rewardType, String str3, Double d11) {
        this.formattedRewardValue = str;
        this.customizedRewardValue = str2;
        this.rewardType = rewardType;
        this.rewardUrl = str3;
        this.promoAmount = d11;
    }

    public /* synthetic */ PromotionReward(String str, String str2, RewardType rewardType, String str3, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : rewardType, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : d11);
    }
}
