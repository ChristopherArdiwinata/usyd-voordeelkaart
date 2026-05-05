package ie0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: ie0.o, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lie0/o;", "", "", "campaignId", "", "availableCards", "incompleteStamps", "stampsForCard", "<init>", "(Ljava/lang/String;III)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "c", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DigitalSavingsBalanceState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String campaignId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int availableCards;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int incompleteStamps;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int stampsForCard;

    public DigitalSavingsBalanceState(String campaignId, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(campaignId, "campaignId");
        this.campaignId = campaignId;
        this.availableCards = i11;
        this.incompleteStamps = i12;
        this.stampsForCard = i13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAvailableCards() {
        return this.availableCards;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIncompleteStamps() {
        return this.incompleteStamps;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getStampsForCard() {
        return this.stampsForCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalSavingsBalanceState)) {
            return false;
        }
        DigitalSavingsBalanceState digitalSavingsBalanceState = (DigitalSavingsBalanceState) other;
        return kotlin.jvm.internal.s.e(this.campaignId, digitalSavingsBalanceState.campaignId) && this.availableCards == digitalSavingsBalanceState.availableCards && this.incompleteStamps == digitalSavingsBalanceState.incompleteStamps && this.stampsForCard == digitalSavingsBalanceState.stampsForCard;
    }

    public int hashCode() {
        return (((((this.campaignId.hashCode() * 31) + Integer.hashCode(this.availableCards)) * 31) + Integer.hashCode(this.incompleteStamps)) * 31) + Integer.hashCode(this.stampsForCard);
    }

    public String toString() {
        return "DigitalSavingsBalanceState(campaignId=" + this.campaignId + ", availableCards=" + this.availableCards + ", incompleteStamps=" + this.incompleteStamps + ", stampsForCard=" + this.stampsForCard + ")";
    }
}
