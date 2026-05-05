package ne;

import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.threeds2.R;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.CardBrand;

/* JADX INFO: renamed from: ne.d, reason: from toString */
/* JADX INFO: compiled from: CardComponentState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0019\u0010 R\u001f\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b(\u0010\u0011¨\u0006)"}, d2 = {"Lne/d;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/CardPaymentMethod;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "cardBrand", "", "binValue", "lastFourDigits", "<init>", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZLsf/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "getData", "()Lcom/adyen/checkout/components/core/PaymentComponentData;", "b", "Z", "e", "()Z", "c", "d", "Lsf/c;", "getCardBrand", "()Lsf/c;", "Ljava/lang/String;", "f", "getLastFourDigits", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CardComponentState implements df.o<CardPaymentMethod> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaymentComponentData<CardPaymentMethod> data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInputValid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isReady;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final CardBrand cardBrand;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String binValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastFourDigits;

    public CardComponentState(PaymentComponentData<CardPaymentMethod> data, boolean z11, boolean z12, CardBrand cardBrand, String binValue, String str) {
        s.i(data, "data");
        s.i(binValue, "binValue");
        this.data = data;
        this.isInputValid = z11;
        this.isReady = z12;
        this.cardBrand = cardBrand;
        this.binValue = binValue;
        this.lastFourDigits = str;
    }

    @Override // df.o
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsReady() {
        return this.isReady;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBinValue() {
        return this.binValue;
    }

    @Override // df.o
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getIsInputValid() {
        return this.isInputValid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardComponentState)) {
            return false;
        }
        CardComponentState cardComponentState = (CardComponentState) other;
        return s.e(this.data, cardComponentState.data) && this.isInputValid == cardComponentState.isInputValid && this.isReady == cardComponentState.isReady && s.e(this.cardBrand, cardComponentState.cardBrand) && s.e(this.binValue, cardComponentState.binValue) && s.e(this.lastFourDigits, cardComponentState.lastFourDigits);
    }

    @Override // df.o
    public PaymentComponentData<CardPaymentMethod> getData() {
        return this.data;
    }

    public int hashCode() {
        int iHashCode = ((((this.data.hashCode() * 31) + Boolean.hashCode(this.isInputValid)) * 31) + Boolean.hashCode(this.isReady)) * 31;
        CardBrand cardBrand = this.cardBrand;
        int iHashCode2 = (((iHashCode + (cardBrand == null ? 0 : cardBrand.hashCode())) * 31) + this.binValue.hashCode()) * 31;
        String str = this.lastFourDigits;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // df.o
    public boolean isValid() {
        return o.a.a(this);
    }

    public String toString() {
        return "CardComponentState(data=" + this.data + ", isInputValid=" + this.isInputValid + ", isReady=" + this.isReady + ", cardBrand=" + this.cardBrand + ", binValue=" + this.binValue + ", lastFourDigits=" + this.lastFourDigits + ")";
    }
}
