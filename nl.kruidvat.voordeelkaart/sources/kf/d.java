package kf;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.u;

/* JADX INFO: compiled from: OrderStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Lkf/d;", "", "Lkf/e;", "orderStatusService", "<init>", "(Lkf/e;)V", "", "clientKey", "orderData", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/OrderStatusResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkf/e;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e orderStatusService;

    /* JADX INFO: compiled from: OrderStatusRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.OrderStatusRepository", f = "OrderStatusRepository.kt", l = {30}, m = "getOrderStatus-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f44491a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44493c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44491a = obj;
            this.f44493c |= Integer.MIN_VALUE;
            Object objA = d.this.a(null, null, this);
            return objA == q30.b.f() ? objA : u.a(objA);
        }
    }

    public d(e orderStatusService) {
        s.i(orderStatusService, "orderStatusService");
        this.orderStatusService = orderStatusService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.components.core.internal.data.model.OrderStatusResponse>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof kf.d.a
            if (r0 == 0) goto L13
            r0 = r12
            kf.d$a r0 = (kf.d.a) r0
            int r1 = r0.f44493c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44493c = r1
            goto L18
        L13:
            kf.d$a r0 = new kf.d$a
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f44491a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f44493c
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            l30.v.b(r12)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L97
        L29:
            r10 = move-exception
            goto L9e
        L2b:
            r10 = move-exception
            goto La9
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            l30.v.b(r12)
            l30.u$a r12 = l30.u.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            sf.a r12 = sf.a.DEBUG     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            sf.b$a r2 = sf.b.INSTANCE     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            sf.b r4 = r2.a()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            boolean r4 = r4.b(r12)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r4 == 0) goto L87
            java.lang.Class<kf.d> r4 = kf.d.class
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            kotlin.jvm.internal.s.f(r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r5 = 36
            r6 = 2
            r7 = 0
            java.lang.String r5 = x60.r.g1(r4, r5, r7, r6, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r8 = 46
            java.lang.String r5 = x60.r.c1(r5, r8, r7, r6, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r6 != 0) goto L67
            goto L6d
        L67:
            java.lang.String r4 = "Kt"
            java.lang.String r4 = x60.r.I0(r5, r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
        L6d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r5.<init>()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r6 = "CO."
            r5.append(r6)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r5.append(r4)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            sf.b r2 = r2.a()     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.String r5 = "Getting order status"
            r2.a(r12, r4, r5, r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
        L87:
            com.adyen.checkout.components.core.internal.data.model.OrderStatusRequest r12 = new com.adyen.checkout.components.core.internal.data.model.OrderStatusRequest     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            kf.e r11 = r9.orderStatusService     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f44493c = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r12 = r11.b(r12, r10, r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r12 != r1) goto L97
            return r1
        L97:
            com.adyen.checkout.components.core.internal.data.model.OrderStatusResponse r12 = (com.adyen.checkout.components.core.internal.data.model.OrderStatusResponse) r12     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r10 = l30.u.b(r12)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            return r10
        L9e:
            l30.u$a r11 = l30.u.INSTANCE
            java.lang.Object r10 = l30.v.a(r10)
            java.lang.Object r10 = l30.u.b(r10)
            return r10
        La9:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kf.d.a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
