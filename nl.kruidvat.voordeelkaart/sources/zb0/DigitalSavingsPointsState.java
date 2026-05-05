package zb0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: zb0.t1, reason: from toString */
/* JADX INFO: compiled from: DigitalSavingsUiState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001e"}, d2 = {"Lzb0/t1;", "", "", "pointsBalance", "completedCards", "incompleteStamps", "stampsForEachCard", "usedCards", "<init>", "(IIIII)V", "a", "(IIIII)Lzb0/t1;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "b", "getCompletedCards", "c", "d", "f", "getUsedCards", "availableCards", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DigitalSavingsPointsState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int pointsBalance;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int completedCards;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int incompleteStamps;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int stampsForEachCard;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int usedCards;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int availableCards;

    public DigitalSavingsPointsState(int i11, int i12, int i13, int i14, int i15) {
        this.pointsBalance = i11;
        this.completedCards = i12;
        this.incompleteStamps = i13;
        this.stampsForEachCard = i14;
        this.usedCards = i15;
        this.availableCards = f40.k.f(i12 - i15, 0);
    }

    public static /* synthetic */ DigitalSavingsPointsState b(DigitalSavingsPointsState digitalSavingsPointsState, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i11 = digitalSavingsPointsState.pointsBalance;
        }
        if ((i16 & 2) != 0) {
            i12 = digitalSavingsPointsState.completedCards;
        }
        if ((i16 & 4) != 0) {
            i13 = digitalSavingsPointsState.incompleteStamps;
        }
        if ((i16 & 8) != 0) {
            i14 = digitalSavingsPointsState.stampsForEachCard;
        }
        if ((i16 & 16) != 0) {
            i15 = digitalSavingsPointsState.usedCards;
        }
        int i17 = i15;
        int i18 = i13;
        return digitalSavingsPointsState.a(i11, i12, i18, i14, i17);
    }

    public final DigitalSavingsPointsState a(int pointsBalance, int completedCards, int incompleteStamps, int stampsForEachCard, int usedCards) {
        return new DigitalSavingsPointsState(pointsBalance, completedCards, incompleteStamps, stampsForEachCard, usedCards);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getAvailableCards() {
        return this.availableCards;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getIncompleteStamps() {
        return this.incompleteStamps;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getPointsBalance() {
        return this.pointsBalance;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalSavingsPointsState)) {
            return false;
        }
        DigitalSavingsPointsState digitalSavingsPointsState = (DigitalSavingsPointsState) other;
        return this.pointsBalance == digitalSavingsPointsState.pointsBalance && this.completedCards == digitalSavingsPointsState.completedCards && this.incompleteStamps == digitalSavingsPointsState.incompleteStamps && this.stampsForEachCard == digitalSavingsPointsState.stampsForEachCard && this.usedCards == digitalSavingsPointsState.usedCards;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getStampsForEachCard() {
        return this.stampsForEachCard;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.pointsBalance) * 31) + Integer.hashCode(this.completedCards)) * 31) + Integer.hashCode(this.incompleteStamps)) * 31) + Integer.hashCode(this.stampsForEachCard)) * 31) + Integer.hashCode(this.usedCards);
    }

    public String toString() {
        return "DigitalSavingsPointsState(pointsBalance=" + this.pointsBalance + ", completedCards=" + this.completedCards + ", incompleteStamps=" + this.incompleteStamps + ", stampsForEachCard=" + this.stampsForEachCard + ", usedCards=" + this.usedCards + ")";
    }

    public /* synthetic */ DigitalSavingsPointsState(int i11, int i12, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i11, (i16 & 2) != 0 ? 0 : i12, (i16 & 4) != 0 ? 0 : i13, (i16 & 8) != 0 ? 0 : i14, (i16 & 16) != 0 ? 0 : i15);
    }
}
