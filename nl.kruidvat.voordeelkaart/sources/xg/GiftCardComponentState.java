package xg;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.threeds2.R;
import df.o;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: xg.d, reason: from toString */
/* JADX INFO: compiled from: GiftCardComponentState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003BA\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b \u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b,\u0010\u0011R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, d2 = {"Lxg/d;", "Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "Landroid/os/Parcelable;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "", "lastFourDigits", "paymentMethodName", "Lxg/a;", "giftCardAction", "<init>", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZLjava/lang/String;Ljava/lang/String;Lxg/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "getData", "()Lcom/adyen/checkout/components/core/PaymentComponentData;", "b", "Z", "e", "()Z", "c", "d", "Ljava/lang/String;", "g", "i", "f", "Lxg/a;", "()Lxg/a;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GiftCardComponentState implements o<GiftCardPaymentMethod>, Parcelable {
    public static final Parcelable.Creator<GiftCardComponentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final PaymentComponentData<GiftCardPaymentMethod> data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInputValid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isReady;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String lastFourDigits;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String paymentMethodName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final xg.a giftCardAction;

    /* JADX INFO: renamed from: xg.d$a */
    /* JADX INFO: compiled from: GiftCardComponentState.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<GiftCardComponentState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GiftCardComponentState createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GiftCardComponentState((PaymentComponentData) parcel.readParcelable(GiftCardComponentState.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), (xg.a) parcel.readParcelable(GiftCardComponentState.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GiftCardComponentState[] newArray(int i11) {
            return new GiftCardComponentState[i11];
        }
    }

    public GiftCardComponentState(PaymentComponentData<GiftCardPaymentMethod> data, boolean z11, boolean z12, String str, String str2, xg.a giftCardAction) {
        s.i(data, "data");
        s.i(giftCardAction, "giftCardAction");
        this.data = data;
        this.isInputValid = z11;
        this.isReady = z12;
        this.lastFourDigits = str;
        this.paymentMethodName = str2;
        this.giftCardAction = giftCardAction;
    }

    @Override // df.o
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getIsReady() {
        return this.isReady;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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
        if (!(other instanceof GiftCardComponentState)) {
            return false;
        }
        GiftCardComponentState giftCardComponentState = (GiftCardComponentState) other;
        return s.e(this.data, giftCardComponentState.data) && this.isInputValid == giftCardComponentState.isInputValid && this.isReady == giftCardComponentState.isReady && s.e(this.lastFourDigits, giftCardComponentState.lastFourDigits) && s.e(this.paymentMethodName, giftCardComponentState.paymentMethodName) && s.e(this.giftCardAction, giftCardComponentState.giftCardAction);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final xg.a getGiftCardAction() {
        return this.giftCardAction;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLastFourDigits() {
        return this.lastFourDigits;
    }

    @Override // df.o
    public PaymentComponentData<GiftCardPaymentMethod> getData() {
        return this.data;
    }

    public int hashCode() {
        int iHashCode = ((((this.data.hashCode() * 31) + Boolean.hashCode(this.isInputValid)) * 31) + Boolean.hashCode(this.isReady)) * 31;
        String str = this.lastFourDigits;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paymentMethodName;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.giftCardAction.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPaymentMethodName() {
        return this.paymentMethodName;
    }

    @Override // df.o
    public boolean isValid() {
        return o.a.a(this);
    }

    public String toString() {
        return "GiftCardComponentState(data=" + this.data + ", isInputValid=" + this.isInputValid + ", isReady=" + this.isReady + ", lastFourDigits=" + this.lastFourDigits + ", paymentMethodName=" + this.paymentMethodName + ", giftCardAction=" + this.giftCardAction + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeParcelable(this.data, flags);
        parcel.writeInt(this.isInputValid ? 1 : 0);
        parcel.writeInt(this.isReady ? 1 : 0);
        parcel.writeString(this.lastFourDigits);
        parcel.writeString(this.paymentMethodName);
        parcel.writeParcelable(this.giftCardAction, flags);
    }
}
