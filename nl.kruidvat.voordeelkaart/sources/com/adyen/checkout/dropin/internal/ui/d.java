package com.adyen.checkout.dropin.internal.ui;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/d;", "", "<init>", "()V", "a", "b", "c", "Lcom/adyen/checkout/dropin/internal/ui/d$a;", "Lcom/adyen/checkout/dropin/internal/ui/d$b;", "Lcom/adyen/checkout/dropin/internal/ui/d$c;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d {

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.d$a, reason: from toString */
    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/d$a;", "Lcom/adyen/checkout/dropin/internal/ui/d;", "", "labelResId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ContinueButton extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int labelResId;

        public ContinueButton(int i11) {
            super(null);
            this.labelResId = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLabelResId() {
            return this.labelResId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContinueButton) && this.labelResId == ((ContinueButton) other).labelResId;
        }

        public int hashCode() {
            return Integer.hashCode(this.labelResId);
        }

        public String toString() {
            return "ContinueButton(labelResId=" + this.labelResId + ")";
        }

        public /* synthetic */ ContinueButton(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? eg.l.f26464u : i11);
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/d$b;", "Lcom/adyen/checkout/dropin/internal/ui/d;", "<init>", "()V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13609a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.d$c, reason: from toString */
    /* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/d$c;", "Lcom/adyen/checkout/dropin/internal/ui/d;", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/Locale;", "shopperLocale", "<init>", "(Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "b", "Ljava/util/Locale;", "()Ljava/util/Locale;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PayButton extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Amount amount;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Locale shopperLocale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PayButton(Amount amount, Locale shopperLocale) {
            super(null);
            kotlin.jvm.internal.s.i(shopperLocale, "shopperLocale");
            this.amount = amount;
            this.shopperLocale = shopperLocale;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Amount getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Locale getShopperLocale() {
            return this.shopperLocale;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayButton)) {
                return false;
            }
            PayButton payButton = (PayButton) other;
            return kotlin.jvm.internal.s.e(this.amount, payButton.amount) && kotlin.jvm.internal.s.e(this.shopperLocale, payButton.shopperLocale);
        }

        public int hashCode() {
            Amount amount = this.amount;
            return ((amount == null ? 0 : amount.hashCode()) * 31) + this.shopperLocale.hashCode();
        }

        public String toString() {
            return "PayButton(amount=" + this.amount + ", shopperLocale=" + this.shopperLocale + ")";
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
    }
}
