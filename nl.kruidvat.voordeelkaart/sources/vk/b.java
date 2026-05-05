package vk;

import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.checkout.sessions.core.SessionSetupResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionDetailsResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionDisableTokenResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionOrderRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionOrderResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionPaymentsResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionSetupRequest;
import com.adyen.threeds2.R;
import f70.i;
import f70.k0;
import f70.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import z30.p;

/* JADX INFO: compiled from: SessionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ(\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010\"\u001a\u00020!2\u0006\u0010\t\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\"\u0010#J(\u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010*¨\u0006+"}, d2 = {"Lvk/b;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionSetupRequest;", "request", "", "sessionId", "clientKey", "Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "f", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionSetupRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;", "h", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;", "g", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceResponse;", "c", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderResponse;", "d", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderResponse;", "b", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenRequest;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenResponse;", "e", "(Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$cancelOrder$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionCancelOrderResponse;"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super SessionCancelOrderResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81211a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionCancelOrderRequest f81215e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, SessionCancelOrderRequest sessionCancelOrderRequest, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f81213c = str;
            this.f81214d = str2;
            this.f81215e = sessionCancelOrderRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.f81213c, this.f81214d, this.f81215e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionCancelOrderResponse> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81211a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81213c + "/orders/cancel";
            Map mapF = r0.f(z.a("clientKey", this.f81214d));
            b.a<SessionCancelOrderRequest> aVar = SessionCancelOrderRequest.SERIALIZER;
            b.a<SessionCancelOrderResponse> aVar2 = SessionCancelOrderResponse.SERIALIZER;
            SessionCancelOrderRequest sessionCancelOrderRequest = this.f81215e;
            this.f81211a = 1;
            Object objG = tf.c.g(bVar, str, sessionCancelOrderRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: renamed from: vk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$checkBalance$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionBalanceResponse;"}, k = 3, mv = {1, 9, 0})
    static final class C1202b extends m implements p<o0, Continuation<? super SessionBalanceResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81216a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionBalanceRequest f81220e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1202b(String str, String str2, SessionBalanceRequest sessionBalanceRequest, Continuation<? super C1202b> continuation) {
            super(2, continuation);
            this.f81218c = str;
            this.f81219d = str2;
            this.f81220e = sessionBalanceRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new C1202b(this.f81218c, this.f81219d, this.f81220e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionBalanceResponse> continuation) {
            return ((C1202b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81216a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81218c + "/paymentMethodBalance";
            Map mapF = r0.f(z.a("clientKey", this.f81219d));
            b.a<SessionBalanceRequest> aVar = SessionBalanceRequest.SERIALIZER;
            b.a<SessionBalanceResponse> aVar2 = SessionBalanceResponse.SERIALIZER;
            SessionBalanceRequest sessionBalanceRequest = this.f81220e;
            this.f81216a = 1;
            Object objG = tf.c.g(bVar, str, sessionBalanceRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$createOrder$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionOrderResponse;"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super SessionOrderResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81221a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionOrderRequest f81225e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, SessionOrderRequest sessionOrderRequest, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f81223c = str;
            this.f81224d = str2;
            this.f81225e = sessionOrderRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(this.f81223c, this.f81224d, this.f81225e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionOrderResponse> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81221a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81223c + "/orders";
            Map mapF = r0.f(z.a("clientKey", this.f81224d));
            b.a<SessionOrderRequest> aVar = SessionOrderRequest.SERIALIZER;
            b.a<SessionOrderResponse> aVar2 = SessionOrderResponse.SERIALIZER;
            SessionOrderRequest sessionOrderRequest = this.f81225e;
            this.f81221a = 1;
            Object objG = tf.c.g(bVar, str, sessionOrderRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$disableToken$2", f = "SessionService.kt", l = {127}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDisableTokenResponse;"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<o0, Continuation<? super SessionDisableTokenResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81226a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionDisableTokenRequest f81230e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, SessionDisableTokenRequest sessionDisableTokenRequest, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f81228c = str;
            this.f81229d = str2;
            this.f81230e = sessionDisableTokenRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new d(this.f81228c, this.f81229d, this.f81230e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionDisableTokenResponse> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81226a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81228c + "/disableToken";
            Map mapF = r0.f(z.a("clientKey", this.f81229d));
            b.a<SessionDisableTokenRequest> aVar = SessionDisableTokenRequest.SERIALIZER;
            b.a<SessionDisableTokenResponse> aVar2 = SessionDisableTokenResponse.SERIALIZER;
            SessionDisableTokenRequest sessionDisableTokenRequest = this.f81230e;
            this.f81226a = 1;
            Object objG = tf.c.g(bVar, str, sessionDisableTokenRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$setupSession$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/SessionSetupResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/SessionSetupResponse;"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<o0, Continuation<? super SessionSetupResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81231a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionSetupRequest f81235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, SessionSetupRequest sessionSetupRequest, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f81233c = str;
            this.f81234d = str2;
            this.f81235e = sessionSetupRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new e(this.f81233c, this.f81234d, this.f81235e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionSetupResponse> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81231a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81233c + "/setup";
            Map mapF = r0.f(z.a("clientKey", this.f81234d));
            b.a<SessionSetupRequest> aVar = SessionSetupRequest.SERIALIZER;
            b.a<SessionSetupResponse> aVar2 = SessionSetupResponse.SERIALIZER;
            SessionSetupRequest sessionSetupRequest = this.f81235e;
            this.f81231a = 1;
            Object objG = tf.c.g(bVar, str, sessionSetupRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$submitDetails$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionDetailsResponse;"}, k = 3, mv = {1, 9, 0})
    static final class f extends m implements p<o0, Continuation<? super SessionDetailsResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81236a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionDetailsRequest f81240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, String str2, SessionDetailsRequest sessionDetailsRequest, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f81238c = str;
            this.f81239d = str2;
            this.f81240e = sessionDetailsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new f(this.f81238c, this.f81239d, this.f81240e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionDetailsResponse> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81236a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81238c + "/paymentDetails";
            Map mapF = r0.f(z.a("clientKey", this.f81239d));
            b.a<SessionDetailsRequest> aVar = SessionDetailsRequest.SERIALIZER;
            b.a<SessionDetailsResponse> aVar2 = SessionDetailsResponse.SERIALIZER;
            SessionDetailsRequest sessionDetailsRequest = this.f81240e;
            this.f81236a = 1;
            Object objG = tf.c.g(bVar, str, sessionDetailsRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.sessions.core.internal.data.api.SessionService$submitPayment$2", f = "SessionService.kt", l = {R.styleable.AppCompatTheme_colorPrimary}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/sessions/core/internal/data/model/SessionPaymentsResponse;"}, k = 3, mv = {1, 9, 0})
    static final class g extends m implements p<o0, Continuation<? super SessionPaymentsResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81241a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SessionPaymentsRequest f81245e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, String str2, SessionPaymentsRequest sessionPaymentsRequest, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f81243c = str;
            this.f81244d = str2;
            this.f81245e = sessionPaymentsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new g(this.f81243c, this.f81244d, this.f81245e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SessionPaymentsResponse> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f81241a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = b.this.httpClient;
            String str = "v1/sessions/" + this.f81243c + "/payments";
            Map mapF = r0.f(z.a("clientKey", this.f81244d));
            b.a<SessionPaymentsRequest> aVar = SessionPaymentsRequest.SERIALIZER;
            b.a<SessionPaymentsResponse> aVar2 = SessionPaymentsResponse.SERIALIZER;
            SessionPaymentsRequest sessionPaymentsRequest = this.f81245e;
            this.f81241a = 1;
            Object objG = tf.c.g(bVar, str, sessionPaymentsRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    public b(tf.b httpClient, k0 coroutineDispatcher) {
        s.i(httpClient, "httpClient");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.httpClient = httpClient;
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final Object b(SessionCancelOrderRequest sessionCancelOrderRequest, String str, String str2, Continuation<? super SessionCancelOrderResponse> continuation) {
        return i.g(this.coroutineDispatcher, new a(str, str2, sessionCancelOrderRequest, null), continuation);
    }

    public final Object c(SessionBalanceRequest sessionBalanceRequest, String str, String str2, Continuation<? super SessionBalanceResponse> continuation) {
        return i.g(this.coroutineDispatcher, new C1202b(str, str2, sessionBalanceRequest, null), continuation);
    }

    public final Object d(SessionOrderRequest sessionOrderRequest, String str, String str2, Continuation<? super SessionOrderResponse> continuation) {
        return i.g(this.coroutineDispatcher, new c(str, str2, sessionOrderRequest, null), continuation);
    }

    public final Object e(SessionDisableTokenRequest sessionDisableTokenRequest, String str, String str2, Continuation<? super SessionDisableTokenResponse> continuation) {
        return i.g(this.coroutineDispatcher, new d(str, str2, sessionDisableTokenRequest, null), continuation);
    }

    public final Object f(SessionSetupRequest sessionSetupRequest, String str, String str2, Continuation<? super SessionSetupResponse> continuation) {
        return i.g(this.coroutineDispatcher, new e(str, str2, sessionSetupRequest, null), continuation);
    }

    public final Object g(SessionDetailsRequest sessionDetailsRequest, String str, String str2, Continuation<? super SessionDetailsResponse> continuation) {
        return i.g(this.coroutineDispatcher, new f(str, str2, sessionDetailsRequest, null), continuation);
    }

    public final Object h(SessionPaymentsRequest sessionPaymentsRequest, String str, String str2, Continuation<? super SessionPaymentsResponse> continuation) {
        return i.g(this.coroutineDispatcher, new g(str, str2, sessionPaymentsRequest, null), continuation);
    }

    public /* synthetic */ b(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
