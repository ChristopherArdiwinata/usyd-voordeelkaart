package ue;

import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: renamed from: ue.g, reason: from toString */
/* JADX INFO: compiled from: CardListItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, d2 = {"Lue/g;", "", "Lsf/c;", "cardBrand", "", "isDetected", "Lcom/adyen/checkout/core/Environment;", "environment", "<init>", "(Lsf/c;ZLcom/adyen/checkout/core/Environment;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lsf/c;", "()Lsf/c;", "b", "Z", "c", "()Z", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardListItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CardBrand cardBrand;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isDetected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    public CardListItem(CardBrand cardBrand, boolean z11, Environment environment) {
        s.i(cardBrand, "cardBrand");
        s.i(environment, "environment");
        this.cardBrand = cardBrand;
        this.isDetected = z11;
        this.environment = environment;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CardBrand getCardBrand() {
        return this.cardBrand;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDetected() {
        return this.isDetected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardListItem)) {
            return false;
        }
        CardListItem cardListItem = (CardListItem) other;
        return s.e(this.cardBrand, cardListItem.cardBrand) && this.isDetected == cardListItem.isDetected && s.e(this.environment, cardListItem.environment);
    }

    public int hashCode() {
        return (((this.cardBrand.hashCode() * 31) + Boolean.hashCode(this.isDetected)) * 31) + this.environment.hashCode();
    }

    public String toString() {
        return "CardListItem(cardBrand=" + this.cardBrand + ", isDetected=" + this.isDetected + ", environment=" + this.environment + ")";
    }
}
