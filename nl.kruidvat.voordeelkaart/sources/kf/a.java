package kf;

import com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupRequest;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsSetupResponse;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackRequest;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.internal.data.model.EmptyResponse;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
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

/* JADX INFO: compiled from: AnalyticsService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lkf/a;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;", "request", "", "clientKey", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupResponse;", "c", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, "Lcom/adyen/checkout/core/internal/data/model/EmptyResponse;", "b", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: kf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.AnalyticsService$sendEvents$2", f = "AnalyticsService.kt", l = {46}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/core/internal/data/model/EmptyResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/core/internal/data/model/EmptyResponse;"}, k = 3, mv = {1, 9, 0})
    static final class C0630a extends m implements p<o0, Continuation<? super EmptyResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44417a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f44420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AnalyticsTrackRequest f44421e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0630a(String str, String str2, AnalyticsTrackRequest analyticsTrackRequest, Continuation<? super C0630a> continuation) {
            super(2, continuation);
            this.f44419c = str;
            this.f44420d = str2;
            this.f44421e = analyticsTrackRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0630a(this.f44419c, this.f44420d, this.f44421e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super EmptyResponse> continuation) {
            return ((C0630a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44417a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = a.this.httpClient;
            String str = "v3/analytics/" + this.f44419c;
            Map mapF = r0.f(z.a("clientKey", this.f44420d));
            b.a<AnalyticsTrackRequest> aVar = AnalyticsTrackRequest.SERIALIZER;
            b.a<EmptyResponse> aVar2 = EmptyResponse.SERIALIZER;
            AnalyticsTrackRequest analyticsTrackRequest = this.f44421e;
            this.f44417a = 1;
            Object objG = tf.c.g(bVar, str, analyticsTrackRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: AnalyticsService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.AnalyticsService$setupAnalytics$2", f = "AnalyticsService.kt", l = {32}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsSetupResponse;"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super AnalyticsSetupResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44422a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AnalyticsSetupRequest f44425d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, AnalyticsSetupRequest analyticsSetupRequest, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44424c = str;
            this.f44425d = analyticsSetupRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.f44424c, this.f44425d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super AnalyticsSetupResponse> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44422a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = a.this.httpClient;
            Map mapF = r0.f(z.a("clientKey", this.f44424c));
            b.a<AnalyticsSetupRequest> aVar = AnalyticsSetupRequest.SERIALIZER;
            b.a<AnalyticsSetupResponse> aVar2 = AnalyticsSetupResponse.SERIALIZER;
            AnalyticsSetupRequest analyticsSetupRequest = this.f44425d;
            this.f44422a = 1;
            Object objG = tf.c.g(bVar, "v3/analytics", analyticsSetupRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    public a(tf.b httpClient, k0 coroutineDispatcher) {
        s.i(httpClient, "httpClient");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.httpClient = httpClient;
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final Object b(AnalyticsTrackRequest analyticsTrackRequest, String str, String str2, Continuation<? super EmptyResponse> continuation) {
        return f70.i.g(this.coroutineDispatcher, new C0630a(str, str2, analyticsTrackRequest, null), continuation);
    }

    public final Object c(AnalyticsSetupRequest analyticsSetupRequest, String str, Continuation<? super AnalyticsSetupResponse> continuation) {
        return f70.i.g(this.coroutineDispatcher, new b(str, analyticsSetupRequest, null), continuation);
    }

    public /* synthetic */ a(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
