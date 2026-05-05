package fh;

import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lfh/b;", "", "<init>", "()V", "a", "b", "c", "d", "e", "Lfh/b$a;", "Lfh/b$b;", "Lfh/b$c;", "Lfh/b$d;", "Lfh/b$e;", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lfh/b$a;", "Lfh/b;", "Lcom/adyen/checkout/components/core/Amount;", "amountPaid", "remainingBalance", "<init>", "(Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;)V", "a", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "b", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Amount amountPaid;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Amount remainingBalance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Amount amountPaid, Amount remainingBalance) {
            super(null);
            s.i(amountPaid, "amountPaid");
            s.i(remainingBalance, "remainingBalance");
            this.amountPaid = amountPaid;
            this.remainingBalance = remainingBalance;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Amount getAmountPaid() {
            return this.amountPaid;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Amount getRemainingBalance() {
            return this.remainingBalance;
        }
    }

    /* JADX INFO: renamed from: fh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lfh/b$b;", "Lfh/b;", "<init>", "()V", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0420b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0420b f30444a = new C0420b();

        private C0420b() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lfh/b$c;", "Lfh/b;", "Lcom/adyen/checkout/components/core/Amount;", "amountPaid", "remainingBalance", "<init>", "(Lcom/adyen/checkout/components/core/Amount;Lcom/adyen/checkout/components/core/Amount;)V", "a", "Lcom/adyen/checkout/components/core/Amount;", "()Lcom/adyen/checkout/components/core/Amount;", "b", "getRemainingBalance", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Amount amountPaid;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Amount remainingBalance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Amount amountPaid, Amount remainingBalance) {
            super(null);
            s.i(amountPaid, "amountPaid");
            s.i(remainingBalance, "remainingBalance");
            this.amountPaid = amountPaid;
            this.remainingBalance = remainingBalance;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Amount getAmountPaid() {
            return this.amountPaid;
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lfh/b$d;", "Lfh/b;", "<init>", "()V", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f30447a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GiftCardBalanceUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lfh/b$e;", "Lfh/b;", "<init>", "()V", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f30448a = new e();

        private e() {
            super(null);
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
