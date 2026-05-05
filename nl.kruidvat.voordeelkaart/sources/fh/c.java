package fh;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import fh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lfh/c;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/Amount;", "balance", "transactionLimit", "amountToBePaid", "Lfh/b;", "a", "(Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;)Lfh/b;", "b", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30449a = new c();

    private c() {
    }

    private final b a(Amount balance, Amount transactionLimit, Amount amountToBePaid) {
        long value = (transactionLimit == null || pf.a.a(transactionLimit)) ? balance.getValue() : Math.min(balance.getValue(), transactionLimit.getValue());
        String currency = amountToBePaid.getCurrency();
        long jMin = Math.min(value, amountToBePaid.getValue());
        Amount amount = new Amount(null, 0L, 3, null);
        amount.setCurrency(currency);
        amount.setValue(jMin);
        Amount amount2 = new Amount(null, 0L, 3, null);
        amount2.setCurrency(currency);
        amount2.setValue(balance.getValue() - jMin);
        return value >= amountToBePaid.getValue() ? new b.a(amount, amount2) : new b.c(amount, amount2);
    }

    public final b b(Amount balance, Amount transactionLimit, Amount amountToBePaid) {
        return (amountToBePaid == null || amountToBePaid.getValue() <= 0) ? b.d.f30447a : (balance == null || balance.getValue() <= 0) ? b.e.f30448a : !s.e(amountToBePaid.getCurrency(), balance.getCurrency()) ? b.C0420b.f30444a : (transactionLimit == null || s.e(amountToBePaid.getCurrency(), transactionLimit.getCurrency())) ? a(balance, transactionLimit, amountToBePaid) : b.C0420b.f30444a;
    }
}
