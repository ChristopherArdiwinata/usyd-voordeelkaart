package kg;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.i, reason: from toString */
/* JADX INFO: compiled from: GiftCardPaymentConfirmationData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u000e¨\u0006,"}, d2 = {"Lkg/i;", "Landroid/os/Parcelable;", "Lcom/adyen/checkout/components/core/Amount;", "amountPaid", "remainingBalance", "Ljava/util/Locale;", "shopperLocale", "", "brand", "lastFourDigits", "paymentMethodName", "<init>", "(Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "b", "i", "c", "Ljava/util/Locale;", "k", "()Ljava/util/Locale;", "d", "Ljava/lang/String;", "e", "f", "g", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardPaymentConfirmationData implements Parcelable {
    public static final Parcelable.Creator<GiftCardPaymentConfirmationData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amountPaid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount remainingBalance;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Locale shopperLocale;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String brand;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastFourDigits;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String paymentMethodName;

    /* JADX INFO: renamed from: kg.i$a */
    /* JADX INFO: compiled from: GiftCardPaymentConfirmationData.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<GiftCardPaymentConfirmationData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GiftCardPaymentConfirmationData createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.s.i(parcel, "parcel");
            return new GiftCardPaymentConfirmationData((Amount) parcel.readParcelable(GiftCardPaymentConfirmationData.class.getClassLoader()), (Amount) parcel.readParcelable(GiftCardPaymentConfirmationData.class.getClassLoader()), (Locale) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GiftCardPaymentConfirmationData[] newArray(int i11) {
            return new GiftCardPaymentConfirmationData[i11];
        }
    }

    public GiftCardPaymentConfirmationData(Amount amountPaid, Amount remainingBalance, Locale shopperLocale, String brand, String lastFourDigits, String paymentMethodName) {
        kotlin.jvm.internal.s.i(amountPaid, "amountPaid");
        kotlin.jvm.internal.s.i(remainingBalance, "remainingBalance");
        kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
        kotlin.jvm.internal.s.i(brand, "brand");
        kotlin.jvm.internal.s.i(lastFourDigits, "lastFourDigits");
        kotlin.jvm.internal.s.i(paymentMethodName, "paymentMethodName");
        this.amountPaid = amountPaid;
        this.remainingBalance = remainingBalance;
        this.shopperLocale = shopperLocale;
        this.brand = brand;
        this.lastFourDigits = lastFourDigits;
        this.paymentMethodName = paymentMethodName;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Amount getAmountPaid() {
        return this.amountPaid;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCardPaymentConfirmationData)) {
            return false;
        }
        GiftCardPaymentConfirmationData giftCardPaymentConfirmationData = (GiftCardPaymentConfirmationData) other;
        return kotlin.jvm.internal.s.e(this.amountPaid, giftCardPaymentConfirmationData.amountPaid) && kotlin.jvm.internal.s.e(this.remainingBalance, giftCardPaymentConfirmationData.remainingBalance) && kotlin.jvm.internal.s.e(this.shopperLocale, giftCardPaymentConfirmationData.shopperLocale) && kotlin.jvm.internal.s.e(this.brand, giftCardPaymentConfirmationData.brand) && kotlin.jvm.internal.s.e(this.lastFourDigits, giftCardPaymentConfirmationData.lastFourDigits) && kotlin.jvm.internal.s.e(this.paymentMethodName, giftCardPaymentConfirmationData.paymentMethodName);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLastFourDigits() {
        return this.lastFourDigits;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPaymentMethodName() {
        return this.paymentMethodName;
    }

    public int hashCode() {
        return (((((((((this.amountPaid.hashCode() * 31) + this.remainingBalance.hashCode()) * 31) + this.shopperLocale.hashCode()) * 31) + this.brand.hashCode()) * 31) + this.lastFourDigits.hashCode()) * 31) + this.paymentMethodName.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Amount getRemainingBalance() {
        return this.remainingBalance;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Locale getShopperLocale() {
        return this.shopperLocale;
    }

    public String toString() {
        return "GiftCardPaymentConfirmationData(amountPaid=" + this.amountPaid + ", remainingBalance=" + this.remainingBalance + ", shopperLocale=" + this.shopperLocale + ", brand=" + this.brand + ", lastFourDigits=" + this.lastFourDigits + ", paymentMethodName=" + this.paymentMethodName + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        kotlin.jvm.internal.s.i(parcel, "out");
        parcel.writeParcelable(this.amountPaid, flags);
        parcel.writeParcelable(this.remainingBalance, flags);
        parcel.writeSerializable(this.shopperLocale);
        parcel.writeString(this.brand);
        parcel.writeString(this.lastFourDigits);
        parcel.writeString(this.paymentMethodName);
    }
}
