package kf;

import com.adyen.checkout.components.core.internal.data.model.OrderStatusRequest;
import com.adyen.checkout.components.core.internal.data.model.OrderStatusResponse;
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

/* JADX INFO: compiled from: OrderStatusService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkf/e;", "", "Ltf/b;", "httpClient", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ltf/b;Lf70/k0;)V", "Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusRequest;", "request", "", "clientKey", "Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusResponse;", "b", "(Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ltf/b;", "Lf70/k0;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final tf.b httpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: compiled from: OrderStatusService.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.OrderStatusService$getOrderStatus$2", f = "OrderStatusService.kt", l = {30}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusResponse;", "<anonymous>", "(Lf70/o0;)Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusResponse;"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super OrderStatusResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44496a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ OrderStatusRequest f44499d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, OrderStatusRequest orderStatusRequest, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44498c = str;
            this.f44499d = orderStatusRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new a(this.f44498c, this.f44499d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super OrderStatusResponse> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44496a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            tf.b bVar = e.this.httpClient;
            Map mapF = r0.f(z.a("clientKey", this.f44498c));
            b.a<OrderStatusRequest> aVar = OrderStatusRequest.SERIALIZER;
            b.a<OrderStatusResponse> aVar2 = OrderStatusResponse.SERIALIZER;
            OrderStatusRequest orderStatusRequest = this.f44499d;
            this.f44496a = 1;
            Object objG = tf.c.g(bVar, "v1/order/status", orderStatusRequest, aVar, aVar2, mapF, this);
            return objG == objF ? objF : objG;
        }
    }

    public e(tf.b httpClient, k0 coroutineDispatcher) {
        s.i(httpClient, "httpClient");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.httpClient = httpClient;
        this.coroutineDispatcher = coroutineDispatcher;
    }

    public final Object b(OrderStatusRequest orderStatusRequest, String str, Continuation<? super OrderStatusResponse> continuation) {
        return f70.i.g(this.coroutineDispatcher, new a(str, orderStatusRequest, null), continuation);
    }

    public /* synthetic */ e(tf.b bVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i11 & 2) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
