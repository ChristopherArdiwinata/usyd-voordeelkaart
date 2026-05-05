package ud;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.t;
import pf.p;
import rd.h;
import x60.r;

/* JADX INFO: compiled from: BacsDirectDebitValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lud/c;", "", "<init>", "()V", "", "holderName", "Lof/l;", "b", "(Ljava/lang/String;)Lof/l;", "bankAccountNumber", "a", "sortCode", "d", EContextPaymentMethod.SHOPPER_EMAIL, "c", "bacs_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f75902a = new c();

    private c() {
    }

    public final FieldState<String> a(String bankAccountNumber) {
        s.i(bankAccountNumber, "bankAccountNumber");
        return bankAccountNumber.length() == 8 ? new FieldState<>(bankAccountNumber, t.b.f58004a) : new FieldState<>(bankAccountNumber, new t.Invalid(h.f65637a, false, 2, null));
    }

    public final FieldState<String> b(String holderName) {
        s.i(holderName, "holderName");
        return r.q0(holderName) ? new FieldState<>(holderName, new t.Invalid(h.f65641e, false, 2, null)) : new FieldState<>(holderName, t.b.f58004a);
    }

    public final FieldState<String> c(String shopperEmail) {
        s.i(shopperEmail, "shopperEmail");
        return p.f61449a.b(shopperEmail) ? new FieldState<>(shopperEmail, t.b.f58004a) : new FieldState<>(shopperEmail, new t.Invalid(h.f65642f, false, 2, null));
    }

    public final FieldState<String> d(String sortCode) {
        s.i(sortCode, "sortCode");
        return sortCode.length() == 6 ? new FieldState<>(sortCode, t.b.f58004a) : new FieldState<>(sortCode, new t.Invalid(h.f65643g, false, 2, null));
    }
}
