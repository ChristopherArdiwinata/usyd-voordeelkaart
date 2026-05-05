package ch;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ch.c, reason: from toString */
/* JADX INFO: compiled from: GiftCardInputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lch/c;", "", "", "cardNumber", "pin", "expiryDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "b", "c", "f", "e", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardInputData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String cardNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String pin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String expiryDate;

    public GiftCardInputData() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    public final void d(String str) {
        s.i(str, "<set-?>");
        this.cardNumber = str;
    }

    public final void e(String str) {
        s.i(str, "<set-?>");
        this.expiryDate = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardInputData)) {
            return false;
        }
        GiftCardInputData giftCardInputData = (GiftCardInputData) other;
        return s.e(this.cardNumber, giftCardInputData.cardNumber) && s.e(this.pin, giftCardInputData.pin) && s.e(this.expiryDate, giftCardInputData.expiryDate);
    }

    public final void f(String str) {
        s.i(str, "<set-?>");
        this.pin = str;
    }

    public int hashCode() {
        return (((this.cardNumber.hashCode() * 31) + this.pin.hashCode()) * 31) + this.expiryDate.hashCode();
    }

    public String toString() {
        return "GiftCardInputData(cardNumber=" + this.cardNumber + ", pin=" + this.pin + ", expiryDate=" + this.expiryDate + ")";
    }

    public GiftCardInputData(String cardNumber, String pin, String expiryDate) {
        s.i(cardNumber, "cardNumber");
        s.i(pin, "pin");
        s.i(expiryDate, "expiryDate");
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.expiryDate = expiryDate;
    }

    public /* synthetic */ GiftCardInputData(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3);
    }
}
