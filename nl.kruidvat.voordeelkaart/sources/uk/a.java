package uk;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.checkout.sessions.core.SessionSetupResponse;
import com.adyen.threeds2.R;
import f70.i;
import f70.k0;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import sf.e;
import tf.d;
import tk.CheckoutSession;
import tk.c;
import z30.p;

/* JADX INFO: compiled from: CheckoutSessionInitializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Luk/a;", "", "Lcom/adyen/checkout/sessions/core/SessionModel;", "sessionModel", "Lcom/adyen/checkout/core/Environment;", "environment", "", "clientKey", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Lcom/adyen/checkout/sessions/core/SessionModel;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lcom/adyen/checkout/components/core/OrderRequest;Lf70/k0;)V", "Lcom/adyen/checkout/components/core/Amount;", "overrideAmount", "Ltk/c;", "f", "(Lcom/adyen/checkout/components/core/Amount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/adyen/checkout/sessions/core/SessionModel;", "b", "Lcom/adyen/checkout/core/Environment;", "c", "Ljava/lang/String;", "d", "Lcom/adyen/checkout/components/core/OrderRequest;", "e", "Lf70/k0;", "Ltf/b;", "Ltf/b;", "httpClient", "Lvk/b;", "g", "Lvk/b;", "sessionService", "Lvk/a;", "h", "Lvk/a;", "sessionRepository", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SessionModel sessionModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Environment environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final vk.b sessionService;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final vk.a sessionRepository;

    /* JADX INFO: renamed from: uk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CheckoutSessionInitializer.kt */
    @f(c = "com.adyen.checkout.sessions.core.internal.CheckoutSessionInitializer$setupSession$2", f = "CheckoutSessionInitializer.kt", l = {39}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ltk/c;", "<anonymous>", "(Lf70/o0;)Ltk/c;"}, k = 3, mv = {1, 9, 0})
    static final class C1137a extends m implements p<o0, Continuation<? super tk.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f76225a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Amount f76227c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1137a(Amount amount, Continuation<? super C1137a> continuation) {
            super(2, continuation);
            this.f76227c = amount;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C1137a(this.f76227c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super tk.c> continuation) {
            return ((C1137a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE;
            Object objF = q30.b.f();
            int i11 = this.f76225a;
            if (i11 == 0) {
                v.b(obj);
                vk.a aVar = a.this.sessionRepository;
                SessionModel sessionModel = a.this.sessionModel;
                OrderRequest orderRequest = a.this.order;
                this.f76225a = 1;
                objE = aVar.e(sessionModel, orderRequest, this);
                if (objE == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objE = ((u) obj).getValue();
            }
            Amount amount = this.f76227c;
            a aVar2 = a.this;
            Throwable thE = u.e(objE);
            if (thE != null) {
                return new c.a(new CheckoutException("Failed to fetch session", thE));
            }
            SessionSetupResponse sessionSetupResponse = (SessionSetupResponse) objE;
            if (amount == null) {
                amount = sessionSetupResponse.getAmount();
            }
            return new c.b(new CheckoutSession(SessionSetupResponse.copy$default(sessionSetupResponse, null, null, amount, null, null, null, null, null, 251, null), aVar2.order, aVar2.environment, aVar2.clientKey));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(SessionModel sessionModel, Environment environment, String clientKey, OrderRequest orderRequest, k0 coroutineDispatcher) {
        s.i(sessionModel, "sessionModel");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.sessionModel = sessionModel;
        this.environment = environment;
        this.clientKey = clientKey;
        this.order = orderRequest;
        this.coroutineDispatcher = coroutineDispatcher;
        tf.b bVarB = d.f73714a.b(environment);
        this.httpClient = bVarB;
        vk.b bVar = new vk.b(bVarB, null, 2, 0 == true ? 1 : 0);
        this.sessionService = bVar;
        this.sessionRepository = new vk.a(bVar, clientKey);
    }

    public final Object f(Amount amount, Continuation<? super tk.c> continuation) {
        return i.g(this.coroutineDispatcher, new C1137a(amount, null), continuation);
    }

    public /* synthetic */ a(SessionModel sessionModel, Environment environment, String str, OrderRequest orderRequest, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(sessionModel, environment, str, orderRequest, (i11 & 16) != 0 ? e.f69090a.b() : k0Var);
    }
}
