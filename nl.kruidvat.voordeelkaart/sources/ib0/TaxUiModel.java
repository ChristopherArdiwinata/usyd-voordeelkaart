package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.payment.Tax;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.p, reason: from toString */
/* JADX INFO: compiled from: TaxUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\b¨\u0006\u0016"}, d2 = {"Lib0/p;", "", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "tax", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "()Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "b", "Ljava/lang/String;", "taxFormattedValue", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TaxUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Tax tax;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String taxFormattedValue;

    /* JADX WARN: Multi-variable type inference failed */
    public TaxUiModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Tax getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTaxFormattedValue() {
        return this.taxFormattedValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TaxUiModel) && s.e(this.tax, ((TaxUiModel) other).tax);
    }

    public int hashCode() {
        Tax tax = this.tax;
        if (tax == null) {
            return 0;
        }
        return tax.hashCode();
    }

    public String toString() {
        return "TaxUiModel(tax=" + this.tax + ")";
    }

    public TaxUiModel(Tax tax) {
        Price appliedAmount;
        Double value;
        this.tax = tax;
        String string = new BigDecimal((tax == null || (appliedAmount = tax.getAppliedAmount()) == null || (value = appliedAmount.getValue()) == null) ? 0.0d : value.doubleValue()).setScale(2, RoundingMode.HALF_UP).toString();
        s.h(string, "toString(...)");
        this.taxFormattedValue = string;
    }

    public /* synthetic */ TaxUiModel(Tax tax, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : tax);
    }
}
