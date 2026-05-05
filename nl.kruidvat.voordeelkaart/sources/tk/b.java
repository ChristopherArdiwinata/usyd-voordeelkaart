package tk;

import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import ef.m;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CheckoutSessionProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ltk/b;", "", "<init>", "()V", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "Lef/m;", "configuration", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Ltk/c;", "b", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lef/m;Lcom/adyen/checkout/components/core/OrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "a", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lcom/adyen/checkout/components/core/OrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f73862a = new b();

    private b() {
    }

    public static /* synthetic */ Object c(b bVar, SessionModel sessionModel, m mVar, OrderRequest orderRequest, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            orderRequest = null;
        }
        return bVar.b(sessionModel, mVar, orderRequest, continuation);
    }

    public final Object a(SessionModel sessionModel, Environment environment, String str, OrderRequest orderRequest, Continuation<? super c> continuation) {
        return new uk.a(sessionModel, environment, str, orderRequest, null, 16, null).f(null, continuation);
    }

    public final Object b(SessionModel sessionModel, m mVar, OrderRequest orderRequest, Continuation<? super c> continuation) {
        return a(sessionModel, mVar.getEnvironment(), mVar.getClientKey(), orderRequest, continuation);
    }
}
