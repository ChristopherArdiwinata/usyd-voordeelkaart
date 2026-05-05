package wk;

import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import tk.CheckoutSession;

/* JADX INFO: compiled from: SessionDetails.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ltk/a;", "Lwk/a;", "a", "(Ltk/a;)Lwk/a;", "Lcom/adyen/checkout/sessions/core/SessionModel;", "b", "(Lwk/a;)Lcom/adyen/checkout/sessions/core/SessionModel;", "sessions-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final SessionDetails a(CheckoutSession checkoutSession) {
        s.i(checkoutSession, "<this>");
        return new SessionDetails(checkoutSession.getSessionSetupResponse().getId(), checkoutSession.getSessionSetupResponse().getSessionData(), checkoutSession.getSessionSetupResponse().getAmount(), checkoutSession.getSessionSetupResponse().getExpiresAt(), checkoutSession.getSessionSetupResponse().getReturnUrl(), checkoutSession.getSessionSetupResponse().getConfiguration(), checkoutSession.getSessionSetupResponse().getShopperLocale(), checkoutSession.getEnvironment(), checkoutSession.getClientKey());
    }

    public static final SessionModel b(SessionDetails sessionDetails) {
        s.i(sessionDetails, "<this>");
        return new SessionModel(sessionDetails.getId(), sessionDetails.getSessionData());
    }
}
