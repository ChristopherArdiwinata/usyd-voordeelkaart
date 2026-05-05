package uz;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: uz.b, reason: from toString */
/* JADX INFO: compiled from: GandalfUIReward.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Luz/b;", "", "", "formattedRewardValue", "customizedRewardValue", "Luz/d;", "rewardType", "rewardUrl", "", "promoAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Luz/d;Ljava/lang/String;Ljava/lang/Double;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFormattedRewardValue", "b", "getCustomizedRewardValue", "c", "Luz/d;", "getRewardType", "()Luz/d;", "d", "getRewardUrl", "e", "Ljava/lang/Double;", "getPromoAmount", "()Ljava/lang/Double;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfUIReward {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String formattedRewardValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String customizedRewardValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final d rewardType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String rewardUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Double promoAmount;

    public GandalfUIReward(String str, String str2, d dVar, String str3, Double d11) {
        this.formattedRewardValue = str;
        this.customizedRewardValue = str2;
        this.rewardType = dVar;
        this.rewardUrl = str3;
        this.promoAmount = d11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfUIReward)) {
            return false;
        }
        GandalfUIReward gandalfUIReward = (GandalfUIReward) other;
        return s.e(this.formattedRewardValue, gandalfUIReward.formattedRewardValue) && s.e(this.customizedRewardValue, gandalfUIReward.customizedRewardValue) && this.rewardType == gandalfUIReward.rewardType && s.e(this.rewardUrl, gandalfUIReward.rewardUrl) && s.e(this.promoAmount, gandalfUIReward.promoAmount);
    }

    public int hashCode() {
        String str = this.formattedRewardValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.customizedRewardValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        d dVar = this.rewardType;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str3 = this.rewardUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d11 = this.promoAmount;
        return iHashCode4 + (d11 != null ? d11.hashCode() : 0);
    }

    public String toString() {
        return "GandalfUIReward(formattedRewardValue=" + this.formattedRewardValue + ", customizedRewardValue=" + this.customizedRewardValue + ", rewardType=" + this.rewardType + ", rewardUrl=" + this.rewardUrl + ", promoAmount=" + this.promoAmount + ')';
    }
}
