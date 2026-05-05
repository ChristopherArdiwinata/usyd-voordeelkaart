package kg;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.internal.data.model.OrderPaymentMethod;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: kg.k, reason: from toString */
/* JADX INFO: compiled from: OrderModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lkg/k;", "Landroid/os/Parcelable;", "", "orderData", "pspReference", "Lcom/adyen/checkout/components/core/Amount;", "remainingAmount", "", "Lcom/adyen/checkout/components/core/internal/data/model/OrderPaymentMethod;", "paymentMethods", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/components/core/Amount;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "b", "f", "c", "Lcom/adyen/checkout/components/core/Amount;", "g", "()Lcom/adyen/checkout/components/core/Amount;", "d", "Ljava/util/List;", "e", "()Ljava/util/List;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderModel implements Parcelable {
    public static final Parcelable.Creator<OrderModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String pspReference;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount remainingAmount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<OrderPaymentMethod> paymentMethods;

    /* JADX INFO: renamed from: kg.k$a */
    /* JADX INFO: compiled from: OrderModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<OrderModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrderModel createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Amount amount = (Amount) parcel.readParcelable(OrderModel.class.getClassLoader());
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(parcel.readParcelable(OrderModel.class.getClassLoader()));
            }
            return new OrderModel(string, string2, amount, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final OrderModel[] newArray(int i11) {
            return new OrderModel[i11];
        }
    }

    public OrderModel(String orderData, String pspReference, Amount amount, List<OrderPaymentMethod> paymentMethods) {
        kotlin.jvm.internal.s.i(orderData, "orderData");
        kotlin.jvm.internal.s.i(pspReference, "pspReference");
        kotlin.jvm.internal.s.i(paymentMethods, "paymentMethods");
        this.orderData = orderData;
        this.pspReference = pspReference;
        this.remainingAmount = amount;
        this.paymentMethods = paymentMethods;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrderData() {
        return this.orderData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<OrderPaymentMethod> e() {
        return this.paymentMethods;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderModel)) {
            return false;
        }
        OrderModel orderModel = (OrderModel) other;
        return kotlin.jvm.internal.s.e(this.orderData, orderModel.orderData) && kotlin.jvm.internal.s.e(this.pspReference, orderModel.pspReference) && kotlin.jvm.internal.s.e(this.remainingAmount, orderModel.remainingAmount) && kotlin.jvm.internal.s.e(this.paymentMethods, orderModel.paymentMethods);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPspReference() {
        return this.pspReference;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Amount getRemainingAmount() {
        return this.remainingAmount;
    }

    public int hashCode() {
        int iHashCode = ((this.orderData.hashCode() * 31) + this.pspReference.hashCode()) * 31;
        Amount amount = this.remainingAmount;
        return ((iHashCode + (amount == null ? 0 : amount.hashCode())) * 31) + this.paymentMethods.hashCode();
    }

    public String toString() {
        return "OrderModel(orderData=" + this.orderData + ", pspReference=" + this.pspReference + ", remainingAmount=" + this.remainingAmount + ", paymentMethods=" + this.paymentMethods + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        kotlin.jvm.internal.s.i(parcel, "out");
        parcel.writeString(this.orderData);
        parcel.writeString(this.pspReference);
        parcel.writeParcelable(this.remainingAmount, flags);
        List<OrderPaymentMethod> list = this.paymentMethods;
        parcel.writeInt(list.size());
        Iterator<OrderPaymentMethod> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), flags);
        }
    }
}
