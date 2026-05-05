package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyPoints;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.y, reason: from toString */
/* JADX INFO: compiled from: LoyaltyUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lie0/y;", "", "", "lastUpdate", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "loyaltyPoints", "<init>", "(JLcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;)V", "a", "(JLcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;)Lie0/y;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "b", "()J", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "c", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyPoints;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyBalanceState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long lastUpdate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final LoyaltyPoints loyaltyPoints;

    public LoyaltyBalanceState() {
        this(0L, null, 3, null);
    }

    public final LoyaltyBalanceState a(long lastUpdate, LoyaltyPoints loyaltyPoints) {
        return new LoyaltyBalanceState(lastUpdate, loyaltyPoints);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getLastUpdate() {
        return this.lastUpdate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LoyaltyPoints getLoyaltyPoints() {
        return this.loyaltyPoints;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyBalanceState)) {
            return false;
        }
        LoyaltyBalanceState loyaltyBalanceState = (LoyaltyBalanceState) other;
        return this.lastUpdate == loyaltyBalanceState.lastUpdate && kotlin.jvm.internal.s.e(this.loyaltyPoints, loyaltyBalanceState.loyaltyPoints);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.lastUpdate) * 31;
        LoyaltyPoints loyaltyPoints = this.loyaltyPoints;
        return iHashCode + (loyaltyPoints == null ? 0 : loyaltyPoints.hashCode());
    }

    public String toString() {
        return "LoyaltyBalanceState(lastUpdate=" + this.lastUpdate + ", loyaltyPoints=" + this.loyaltyPoints + ")";
    }

    public LoyaltyBalanceState(long j11, LoyaltyPoints loyaltyPoints) {
        this.lastUpdate = j11;
        this.loyaltyPoints = loyaltyPoints;
    }

    public /* synthetic */ LoyaltyBalanceState(long j11, LoyaltyPoints loyaltyPoints, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j11, (i11 & 2) != 0 ? null : loyaltyPoints);
    }
}
