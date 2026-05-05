package me;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import ge.g;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.t;
import pf.p;
import x60.r;

/* JADX INFO: compiled from: BoletoValidationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lme/a;", "", "<init>", "()V", "", EContextPaymentMethod.FIRST_NAME, "Lof/l;", "a", "(Ljava/lang/String;)Lof/l;", EContextPaymentMethod.LAST_NAME, "b", "", "isEmailEnabled", EContextPaymentMethod.SHOPPER_EMAIL, "c", "(ZLjava/lang/String;)Lof/l;", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49729a = new a();

    private a() {
    }

    public final FieldState<String> a(String firstName) {
        s.i(firstName, "firstName");
        return !r.q0(firstName) ? new FieldState<>(firstName, t.b.f58004a) : new FieldState<>(firstName, new t.Invalid(g.f32181b, false, 2, null));
    }

    public final FieldState<String> b(String lastName) {
        s.i(lastName, "lastName");
        return !r.q0(lastName) ? new FieldState<>(lastName, t.b.f58004a) : new FieldState<>(lastName, new t.Invalid(g.f32183d, false, 2, null));
    }

    public final FieldState<String> c(boolean isEmailEnabled, String shopperEmail) {
        s.i(shopperEmail, "shopperEmail");
        return (!isEmailEnabled || p.f61449a.b(shopperEmail)) ? new FieldState<>(shopperEmail, t.b.f58004a) : new FieldState<>(shopperEmail, new t.Invalid(g.f32180a, false, 2, null));
    }
}
