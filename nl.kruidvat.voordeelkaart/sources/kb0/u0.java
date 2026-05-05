package kb0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.C1408o;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.Consent;
import com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ConsentController;
import com.ovolab.criteo.ASWCriteo;
import fa0.UIError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import lb0.KVOrderEntriesUiModel;
import lb0.KVOrderStepUiModel;
import lb0.KVOrderUiModel;
import nl.kruidvat.customer.app.core.KVApp;
import sb0.n6;
import x5.SpanStyle;
import x5.e;

/* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J!\u00106\u001a\u00020\u00162\b\b\u0002\u00104\u001a\u00020#2\b\b\u0002\u00105\u001a\u00020#¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\u00162\u0006\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u00020#¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020P0T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lkb0/u0;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "Lub0/a;", "consentsUseCase", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lna0/f;", "cartRepository", "Lna0/m;", "gandalfAccountRepository", "Lna0/y;", "previousPurchaseRepository", "Lna0/x;", "ordersHistoryRepository", "Lna0/k;", "configurationsRepository", "<init>", "(Landroid/app/Application;Lub0/a;Lcom/ovolab/criteo/ASWCriteo;Lna0/f;Lna0/m;Lna0/y;Lna0/x;Lna0/k;)V", "Lkb0/n1;", "orderType", "Ll30/j0;", "E", "(Lkb0/n1;)V", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderEntryGroup", "Llb0/a;", "G", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;)Llb0/a;", "Llb0/i;", "order", "orderGroup", "Lkb0/k2;", "type", "", "isSingle", "", "totalStepsNumber", "stepNumber", "", "K", "(Llb0/i;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;Lkb0/k2;ZLjava/lang/Integer;I)Ljava/lang/String;", "J", "()V", "", "Llb0/f;", "I", "(Llb0/i;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)V", "shouldUpdateInternalEmail", "isInit", "N", "(ZZ)V", "Lkb0/l;", "preferenceId", "showLoading", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lkb0/l;Z)V", "c", "Landroid/app/Application;", "F", "()Landroid/app/Application;", "d", "Lub0/a;", "e", "Lcom/ovolab/criteo/ASWCriteo;", "f", "Lna0/f;", "g", "Lna0/m;", "h", "Lna0/y;", "i", "Lna0/x;", "j", "Lna0/k;", "Li70/b0;", "Lkb0/t0;", "k", "Li70/b0;", "_uiState", "Li70/p0;", "l", "Li70/p0;", "M", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ub0.a consentsUseCase;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final na0.m gandalfAccountRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final na0.y previousPurchaseRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final na0.x ordersHistoryRepository;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<OrderConfirmationUiState> _uiState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<OrderConfirmationUiState> uiState;

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$1", f = "OrderConfirmationViewModel.kt", l = {64}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43795a;

        /* JADX INFO: renamed from: kb0.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0625a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u0 f43797a;

            C0625a(u0 u0Var) {
                this.f43797a = u0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                i70.b0 b0Var = this.f43797a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, OrderConfirmationUiState.b((OrderConfirmationUiState) value, null, null, false, false, null, false, false, false, null, user != null ? kotlin.jvm.internal.s.e(user.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true)) : false, null, null, false, 0L, 15871, null)));
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f43795a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0625a c0625a = new C0625a(u0.this);
                this.f43795a = 1;
                if (gVarA.collect(c0625a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$2", f = "OrderConfirmationViewModel.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator, R.styleable.AppCompatTheme_imageButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43798a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u0.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
        
            if (r5.f(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f43798a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L3f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                l30.v.b(r5)
                goto L30
            L1e:
                l30.v.b(r5)
                kb0.u0 r5 = kb0.u0.this
                na0.f r5 = kb0.u0.w(r5)
                r4.f43798a = r3
                java.lang.Object r5 = r5.C(r4)
                if (r5 != r0) goto L30
                goto L3e
            L30:
                kb0.u0 r5 = kb0.u0.this
                na0.m r5 = kb0.u0.z(r5)
                r4.f43798a = r2
                java.lang.Object r5 = r5.f(r4)
                if (r5 != r0) goto L3f
            L3e:
                return r0
            L3f:
                kb0.u0 r5 = kb0.u0.this
                na0.y r5 = kb0.u0.C(r5)
                r5.c()
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kb0.u0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43801b;

        static {
            int[] iArr = new int[n1.values().length];
            try {
                iArr[n1.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n1.TP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n1.DIGITAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n1.FP_TP_DIGITAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n1.FP_DIGITAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n1.TP_DIGITAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n1.FP_TP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f43800a = iArr;
            int[] iArr2 = new int[k2.values().length];
            try {
                iArr2[k2.TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[k2.SUBTITLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[k2.PICKUP_ADDRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[k2.DELIVERY_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f43801b = iArr2;
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$getOrderDetails$1", f = "OrderConfirmationViewModel.kt", l = {144}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f43805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f43806e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f43807f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f43808g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f43809h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f43810i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f43811j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f43812k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f43813l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private /* synthetic */ Object f43814m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Order f43815n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ u0 f43816o;

        /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$getOrderDetails$1$1", f = "OrderConfirmationViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f43817a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u0 f43818b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Order f43819c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u0 u0Var, Order order, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43818b = u0Var;
                this.f43819c = order;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43818b, this.f43819c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                q30.b.f();
                if (this.f43817a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                i70.b0 b0Var = this.f43818b._uiState;
                u0 u0Var = this.f43818b;
                Order order = this.f43819c;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, OrderConfirmationUiState.b((OrderConfirmationUiState) value, null, null, false, false, u0Var.I(lb0.j.a(order)), false, false, false, null, false, null, null, false, 0L, 16367, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Order order, u0 u0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43815n = order;
            this.f43816o = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f43815n, this.f43816o, continuation);
            dVar.f43814m = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0231  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0261  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x0264 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:131:0x026b  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0272  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0279  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x0280  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0282  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0291 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:150:0x02a4  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x02c6  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0319  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01b7 A[EDGE_INSN: B:84:0x01b7->B:85:0x01b8 BREAK  A[LOOP:5: B:78:0x019a->B:187:?]] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01be  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 800
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kb0.u0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$getOrderProducts$1", f = "OrderConfirmationViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43820a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u0.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int i11;
            Object value;
            q30.b.f();
            if (this.f43820a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            KVOrderUiModel order = ((OrderConfirmationUiState) u0.this._uiState.getValue()).getOrder();
            if (order == null) {
                return l30.j0.f45804a;
            }
            List<OrderEntry> unconsignedEntries = order.getOrder().getUnconsignedEntries();
            if (unconsignedEntries == null) {
                unconsignedEntries = kotlin.collections.u.n();
            }
            if (!unconsignedEntries.isEmpty()) {
                i70.b0 b0Var = u0.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, OrderConfirmationUiState.b((OrderConfirmationUiState) value, null, null, false, false, null, false, false, false, null, false, null, kotlin.collections.u.e(new KVOrderEntriesUiModel(null, null, false, null, null, null, null, null, lb0.g.e(unconsignedEntries), 255, null)), false, System.currentTimeMillis(), 6143, null)));
                return l30.j0.f45804a;
            }
            List<DeliveryOrderEntryGroup> listA = order.a();
            List<Consignment> consignments = order.getOrder().getConsignments();
            if (consignments == null) {
                return l30.j0.f45804a;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listA) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj2;
                if (!kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (true) {
                i11 = 10;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) next;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(consignments, 10));
                Iterator<T> it2 = consignments.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((Consignment) it2.next()).getCode());
                }
                if (arrayList4.contains(deliveryOrderEntryGroup2.getConsignmentCode())) {
                    arrayList3.add(next);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList.add((DeliveryOrderEntryGroup) it3.next());
            }
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : listA) {
                if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) obj3).getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : arrayList6) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj4;
                ArrayList arrayList8 = new ArrayList(kotlin.collections.u.y(consignments, 10));
                Iterator<T> it4 = consignments.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(((Consignment) it4.next()).getCode());
                }
                if (arrayList8.contains(deliveryOrderEntryGroup3.getConsignmentCode())) {
                    arrayList7.add(obj4);
                }
            }
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                arrayList5.add((DeliveryOrderEntryGroup) it5.next());
            }
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj5 : listA) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = (DeliveryOrderEntryGroup) obj5;
                if (kotlin.jvm.internal.s.e(deliveryOrderEntryGroup4.getMarketplace(), kotlin.coroutines.jvm.internal.b.a(true)) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup4.getDigital(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    arrayList10.add(obj5);
                }
            }
            ArrayList arrayList11 = new ArrayList();
            for (Object obj6 : arrayList10) {
                DeliveryOrderEntryGroup deliveryOrderEntryGroup5 = (DeliveryOrderEntryGroup) obj6;
                ArrayList arrayList12 = new ArrayList(kotlin.collections.u.y(consignments, 10));
                Iterator<T> it6 = consignments.iterator();
                while (it6.hasNext()) {
                    arrayList12.add(((Consignment) it6.next()).getCode());
                }
                if (arrayList12.contains(deliveryOrderEntryGroup5.getConsignmentCode())) {
                    arrayList11.add(obj6);
                }
            }
            Iterator it7 = arrayList11.iterator();
            while (it7.hasNext()) {
                arrayList9.add((DeliveryOrderEntryGroup) it7.next());
            }
            i70.b0 b0Var2 = u0.this._uiState;
            u0 u0Var = u0.this;
            while (true) {
                Object value2 = b0Var2.getValue();
                OrderConfirmationUiState orderConfirmationUiState = (OrderConfirmationUiState) value2;
                int size = arrayList9.size() + arrayList.size() + arrayList5.size();
                List listC = kotlin.collections.u.c();
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList13 = new ArrayList(kotlin.collections.u.y(arrayList, i11));
                    int i12 = 0;
                    for (Object obj7 : arrayList) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            kotlin.collections.u.x();
                        }
                        String string = u0Var.getApp().getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i13), kotlin.coroutines.jvm.internal.b.d(size));
                        String string2 = u0Var.getApp().getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_seller);
                        List<OrderEntry> entries = ((DeliveryOrderEntryGroup) obj7).getEntries();
                        if (entries == null) {
                            entries = kotlin.collections.u.n();
                        }
                        arrayList13.add(new KVOrderEntriesUiModel(string, string2, false, null, null, null, null, null, lb0.g.e(entries), 248, null));
                        i12 = i13;
                    }
                    listC.addAll(arrayList13);
                }
                if (!arrayList5.isEmpty()) {
                    ArrayList arrayList14 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
                    int i14 = 0;
                    for (Object obj8 : arrayList5) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            kotlin.collections.u.x();
                        }
                        String string3 = u0Var.getApp().getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(i15 + arrayList.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        String string4 = u0Var.getApp().getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller);
                        List<OrderEntry> entries2 = ((DeliveryOrderEntryGroup) obj8).getEntries();
                        if (entries2 == null) {
                            entries2 = kotlin.collections.u.n();
                        }
                        arrayList14.add(new KVOrderEntriesUiModel(string3, string4, false, null, null, null, null, null, lb0.g.e(entries2), 248, null));
                        i14 = i15;
                    }
                    listC.addAll(arrayList14);
                }
                if (!arrayList9.isEmpty()) {
                    ArrayList arrayList15 = new ArrayList(kotlin.collections.u.y(arrayList9, 10));
                    int i16 = 0;
                    for (Object obj9 : arrayList9) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup6 = (DeliveryOrderEntryGroup) obj9;
                        String string5 = u0Var.getApp().getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, kotlin.coroutines.jvm.internal.b.d(arrayList.size() + i17 + arrayList5.size()), kotlin.coroutines.jvm.internal.b.d(size));
                        String shopId = deliveryOrderEntryGroup6.getShopId();
                        Application app2 = u0Var.getApp();
                        String shopName = deliveryOrderEntryGroup6.getShopName();
                        if (shopName == null) {
                            shopName = "";
                        }
                        String string6 = app2.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName);
                        List<OrderEntry> entries3 = deliveryOrderEntryGroup6.getEntries();
                        if (entries3 == null) {
                            entries3 = kotlin.collections.u.n();
                        }
                        arrayList15.add(new KVOrderEntriesUiModel(string5, string6, true, shopId, null, null, null, null, lb0.g.e(entries3), 240, null));
                        i16 = i17;
                    }
                    listC.addAll(arrayList15);
                }
                l30.j0 j0Var = l30.j0.f45804a;
                if (b0Var2.d(value2, OrderConfirmationUiState.b(orderConfirmationUiState, null, null, false, false, null, false, false, false, null, false, null, kotlin.collections.u.a(listC), false, System.currentTimeMillis(), 6143, null))) {
                    return l30.j0.f45804a;
                }
                i11 = 10;
            }
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$getUserPreferences$1", f = "OrderConfirmationViewModel.kt", l = {1144}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43822a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f43824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f43825d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z11, boolean z12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f43824c = z11;
            this.f43825d = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u0.this.new f(this.f43824c, this.f43825d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x01cb A[EDGE_INSN: B:103:0x01cb->B:83:0x01cb BREAK  A[LOOP:3: B:68:0x0147->B:90:0x01dd], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x00fa A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:108:? A[LOOP:4: B:48:0x00c7->B:108:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0095 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:113:? A[LOOP:5: B:23:0x0062->B:113:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01dd A[LOOP:3: B:68:0x0147->B:90:0x01dd, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 482
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kb0.u0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: OrderConfirmationViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationViewModel$savePreferences$1", f = "OrderConfirmationViewModel.kt", l = {1222}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f43828c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l f43830e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f43831f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(l lVar, boolean z11, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f43830e = lVar;
            this.f43831f = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u0.this.new g(this.f43830e, this.f43831f, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objUpdateCustomerConsents$default;
            Object value;
            OrderConfirmationUiState orderConfirmationUiState;
            UIError uIErrorG;
            Object objF = q30.b.f();
            int i11 = this.f43828c;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = u0.this._uiState;
                boolean z11 = this.f43831f;
                while (true) {
                    Object value2 = b0Var.getValue();
                    boolean z12 = z11;
                    if (b0Var.d(value2, OrderConfirmationUiState.b((OrderConfirmationUiState) value2, null, null, false, false, null, false, false, z12, null, false, null, null, false, 0L, 16255, null))) {
                        break;
                    }
                    z11 = z12;
                }
                List<ConsentGrouped> listC = ((OrderConfirmationUiState) u0.this._uiState.getValue()).c();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listC.iterator();
                while (it.hasNext()) {
                    List<ConsentTemplate> consentTemplate = ((ConsentGrouped) it.next()).getConsentTemplate();
                    if (consentTemplate != null) {
                        arrayList.add(consentTemplate);
                    }
                }
                List<ConsentTemplate> listA = kotlin.collections.u.A(arrayList);
                l lVar = this.f43830e;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(listA, 10));
                for (ConsentTemplate consentTemplate2 : listA) {
                    if (kotlin.jvm.internal.s.e(consentTemplate2.getId(), lVar.name())) {
                        if (consentTemplate2.getCurrentConsent() != null) {
                            Consent currentConsent = consentTemplate2.getCurrentConsent();
                            if (currentConsent != null) {
                                currentConsent.setActive(kotlin.coroutines.jvm.internal.b.a(true));
                            }
                        } else {
                            consentTemplate2.setCurrentConsent(new Consent(kotlin.coroutines.jvm.internal.b.a(true), null, null, null, null));
                        }
                    } else if (consentTemplate2.getCurrentConsent() == null) {
                        consentTemplate2.setCurrentConsent(new Consent(kotlin.coroutines.jvm.internal.b.a(false), null, null, null, null));
                    }
                    arrayList2.add(consentTemplate2);
                }
                ConsentTemplatesWrapper consentTemplatesWrapper = new ConsentTemplatesWrapper(listA);
                ConsentController consentController = KVApp.INSTANCE.getApis().getConsentController();
                this.f43826a = kotlin.coroutines.jvm.internal.l.a(listA);
                this.f43827b = kotlin.coroutines.jvm.internal.l.a(consentTemplatesWrapper);
                this.f43828c = 1;
                objUpdateCustomerConsents$default = ConsentController.updateCustomerConsents$default(consentController, null, consentTemplatesWrapper, this, 1, null);
                if (objUpdateCustomerConsents$default == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objUpdateCustomerConsents$default = obj;
            }
            ResponseApi responseApi = (ResponseApi) objUpdateCustomerConsents$default;
            i70.b0 b0Var2 = u0.this._uiState;
            l lVar2 = this.f43830e;
            do {
                value = b0Var2.getValue();
                orderConfirmationUiState = (OrderConfirmationUiState) value;
                Exception exception = responseApi.getException();
                uIErrorG = exception != null ? fa0.e.g(exception, null, null, 3, null) : null;
            } while (!b0Var2.d(value, OrderConfirmationUiState.b(orderConfirmationUiState, null, null, false, false, null, lVar2 == l.NEWSLETTER_SUBSCRIPTION && responseApi.isSuccessful(), lVar2 == l.OFFERS_SUBSCRIPTION && responseApi.isSuccessful(), false, uIErrorG, false, null, null, false, 0L, 15903, null)));
            u0.O(u0.this, this.f43830e != l.INTERNAL_EMAIL, false, 2, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Application app2, ub0.a consentsUseCase, ASWCriteo aswCriteo, na0.f cartRepository, na0.m gandalfAccountRepository, na0.y previousPurchaseRepository, na0.x ordersHistoryRepository, na0.k configurationsRepository) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(consentsUseCase, "consentsUseCase");
        kotlin.jvm.internal.s.i(aswCriteo, "aswCriteo");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(gandalfAccountRepository, "gandalfAccountRepository");
        kotlin.jvm.internal.s.i(previousPurchaseRepository, "previousPurchaseRepository");
        kotlin.jvm.internal.s.i(ordersHistoryRepository, "ordersHistoryRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        this.app = app2;
        this.consentsUseCase = consentsUseCase;
        this.aswCriteo = aswCriteo;
        this.cartRepository = cartRepository;
        this.gandalfAccountRepository = gandalfAccountRepository;
        this.previousPurchaseRepository = previousPurchaseRepository;
        this.ordersHistoryRepository = ordersHistoryRepository;
        this.configurationsRepository = configurationsRepository;
        i70.b0<OrderConfirmationUiState> b0VarA = i70.r0.a(new OrderConfirmationUiState(null, null, false, false, null, false, false, false, null, false, null, null, false, 0L, 16383, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new a(null), 2, null);
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new b(null), 2, null);
        O(this, false, true, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(n1 orderType) {
        e.b bVar;
        int iQ;
        x5.e eVarR;
        x5.e eVarR2;
        x5.e eVarR3;
        x5.e eVarR4;
        x5.e eVarR5;
        x5.e eVarR6;
        x5.e eVarR7;
        x5.e eVarR8;
        OrderConfirmationUiState value;
        x5.e eVarR9;
        x5.e eVarR10;
        u0 u0Var = this;
        KVOrderUiModel order = u0Var._uiState.getValue().getOrder();
        if (order == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<DeliveryOrderEntryGroup> listA = order.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listA) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj2;
            Boolean marketplace2 = deliveryOrderEntryGroup2.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), bool2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listA) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace3 = deliveryOrderEntryGroup3.getMarketplace();
            Boolean bool3 = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace3, bool3) && kotlin.jvm.internal.s.e(deliveryOrderEntryGroup3.getDigital(), bool3)) {
                arrayList4.add(obj3);
            }
        }
        int size = arrayList2.size() + arrayList3.size() + arrayList4.size();
        int i11 = 1;
        switch (c.f43800a[orderType.ordinal()]) {
            case 1:
                List listC = kotlin.collections.u.c();
                String string = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string2 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string2, "getString(...)");
                bVar.h(string2);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR11 = bVar.r();
                    lb0.a aVar = lb0.a.NONE;
                    listC.add(new KVOrderStepUiModel(true, string, eVarR11, null, "", aVar, false, 72, null));
                    String string3 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar2 = new e.b(0, 1, null);
                    String string4 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string4, "getString(...)");
                    bVar2.h(string4);
                    KVOrderStepUiModel kVOrderStepUiModel = new KVOrderStepUiModel(false, string3, bVar2.r(), null, null, aVar, false, 88, null);
                    lb0.a aVarG = aVar;
                    listC.add(kVOrderStepUiModel);
                    String strL = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.TITLE, true, null, 1, 16, null);
                    e.b bVar3 = new e.b(0, 1, null);
                    u0Var = this;
                    bVar3.append(L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.SUBTITLE, true, null, 1, 16, null));
                    x5.e eVarR12 = bVar3.r();
                    String strL2 = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.PICKUP_ADDRESS, true, null, 1, 16, null);
                    String strL3 = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.DELIVERY_DATE, true, null, 1, 16, null);
                    DeliveryOrderEntryGroup deliveryOrderEntryGroup4 = (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a());
                    if (deliveryOrderEntryGroup4 != null) {
                        aVarG = u0Var.G(deliveryOrderEntryGroup4);
                    }
                    listC.add(new KVOrderStepUiModel(false, strL, eVarR12, strL2, strL3, aVarG, kotlin.jvm.internal.s.e(order.getDeliveryType(), k.PICKUP.getCode())));
                    arrayList.addAll(kotlin.collections.u.a(listC));
                } finally {
                }
                break;
            case 2:
                List listC2 = kotlin.collections.u.c();
                String string5 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string6 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string6, "getString(...)");
                bVar.h(string6);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR13 = bVar.r();
                    lb0.a aVar2 = lb0.a.NONE;
                    listC2.add(new KVOrderStepUiModel(true, string5, eVarR13, null, "", aVar2, false, 72, null));
                    String string7 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar4 = new e.b(0, 1, null);
                    String string8 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string8, "getString(...)");
                    bVar4.h(string8);
                    listC2.add(new KVOrderStepUiModel(false, string7, bVar4.r(), null, null, aVar2, false, 88, null));
                    int i12 = 0;
                    for (Object obj4 : arrayList3) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup5 = (DeliveryOrderEntryGroup) obj4;
                        String strK = u0Var.K(order, deliveryOrderEntryGroup5, k2.TITLE, false, Integer.valueOf(size), i13);
                        String strL4 = L(this, order, deliveryOrderEntryGroup5, k2.SUBTITLE, false, null, i13, 16, null);
                        if (strL4 != null) {
                            e.b bVar5 = new e.b(0, 1, null);
                            bVar5.h(strL4);
                            eVarR = bVar5.r();
                        } else {
                            eVarR = null;
                        }
                        u0Var = this;
                        listC2.add(new KVOrderStepUiModel(false, strK, eVarR, null, L(u0Var, order, deliveryOrderEntryGroup5, k2.DELIVERY_DATE, false, null, i13, 16, null), u0Var.G(deliveryOrderEntryGroup5), false));
                        i12 = i13;
                    }
                    l30.j0 j0Var3 = l30.j0.f45804a;
                    arrayList.addAll(kotlin.collections.u.a(listC2));
                } finally {
                }
                break;
            case 3:
                List listC3 = kotlin.collections.u.c();
                String string9 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string10 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string10, "getString(...)");
                bVar.h(string10);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var4 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR14 = bVar.r();
                    lb0.a aVarG2 = lb0.a.NONE;
                    listC3.add(new KVOrderStepUiModel(true, string9, eVarR14, null, "", aVarG2, false, 72, null));
                    String strL5 = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.TITLE, true, null, 1, 16, null);
                    e.b bVar6 = new e.b(0, 1, null);
                    u0Var = this;
                    bVar6.append(L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.SUBTITLE, true, null, 1, 16, null));
                    x5.e eVarR15 = bVar6.r();
                    String strL6 = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.PICKUP_ADDRESS, true, null, 1, 16, null);
                    String strL7 = L(u0Var, order, (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a()), k2.DELIVERY_DATE, true, null, 1, 16, null);
                    DeliveryOrderEntryGroup deliveryOrderEntryGroup6 = (DeliveryOrderEntryGroup) kotlin.collections.u.u0(order.a());
                    if (deliveryOrderEntryGroup6 != null) {
                        aVarG2 = u0Var.G(deliveryOrderEntryGroup6);
                    }
                    listC3.add(new KVOrderStepUiModel(false, strL5, eVarR15, strL6, strL7, aVarG2, kotlin.jvm.internal.s.e(order.getDeliveryType(), k.PICKUP.getCode())));
                    arrayList.addAll(kotlin.collections.u.a(listC3));
                } finally {
                }
                break;
            case 4:
                List listC4 = kotlin.collections.u.c();
                String string11 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string12 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string12, "getString(...)");
                bVar.h(string12);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var5 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR16 = bVar.r();
                    lb0.a aVar3 = lb0.a.NONE;
                    listC4.add(new KVOrderStepUiModel(true, string11, eVarR16, null, "", aVar3, false, 72, null));
                    String string13 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar7 = new e.b(0, 1, null);
                    String string14 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string14, "getString(...)");
                    bVar7.h(string14);
                    listC4.add(new KVOrderStepUiModel(false, string13, bVar7.r(), null, null, aVar3, false, 88, null));
                    int i14 = 0;
                    for (Object obj5 : arrayList2) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup7 = (DeliveryOrderEntryGroup) obj5;
                        String strK2 = u0Var.K(order, deliveryOrderEntryGroup7, k2.TITLE, false, Integer.valueOf(size), i15);
                        List list = listC4;
                        String strL8 = L(this, order, deliveryOrderEntryGroup7, k2.SUBTITLE, false, null, 1, 16, null);
                        if (strL8 != null) {
                            e.b bVar8 = new e.b(0, 1, null);
                            bVar8.h(strL8);
                            eVarR4 = bVar8.r();
                        } else {
                            eVarR4 = null;
                        }
                        u0Var = this;
                        list.add(new KVOrderStepUiModel(false, strK2, eVarR4, L(u0Var, order, deliveryOrderEntryGroup7, k2.PICKUP_ADDRESS, false, null, 1, 16, null), L(u0Var, order, deliveryOrderEntryGroup7, k2.DELIVERY_DATE, false, null, 1, 16, null), u0Var.G(deliveryOrderEntryGroup7), kotlin.jvm.internal.s.e(order.getDeliveryType(), k.PICKUP.getCode())));
                        listC4 = list;
                        i14 = i15;
                    }
                    List list2 = listC4;
                    int i16 = 0;
                    for (Object obj6 : arrayList4) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup8 = (DeliveryOrderEntryGroup) obj6;
                        String strK3 = u0Var.K(order, deliveryOrderEntryGroup8, k2.TITLE, false, Integer.valueOf(size), arrayList2.size() + arrayList3.size() + 1);
                        List list3 = list2;
                        String strL9 = L(this, order, deliveryOrderEntryGroup8, k2.SUBTITLE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null);
                        if (strL9 != null) {
                            e.b bVar9 = new e.b(0, 1, null);
                            bVar9.h(strL9);
                            eVarR3 = bVar9.r();
                        } else {
                            eVarR3 = null;
                        }
                        u0Var = this;
                        list2 = list3;
                        list2.add(new KVOrderStepUiModel(false, strK3, eVarR3, null, L(u0Var, order, deliveryOrderEntryGroup8, k2.DELIVERY_DATE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup8), false));
                        i16 = i17;
                    }
                    int i18 = 0;
                    for (Object obj7 : arrayList3) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup9 = (DeliveryOrderEntryGroup) obj7;
                        String strK4 = u0Var.K(order, deliveryOrderEntryGroup9, k2.TITLE, false, Integer.valueOf(size), arrayList2.size() + 1);
                        List list4 = list2;
                        String strL10 = L(this, order, deliveryOrderEntryGroup9, k2.SUBTITLE, false, null, arrayList2.size() + 1, 16, null);
                        if (strL10 != null) {
                            e.b bVar10 = new e.b(0, 1, null);
                            bVar10.h(strL10);
                            eVarR2 = bVar10.r();
                        } else {
                            eVarR2 = null;
                        }
                        u0Var = this;
                        list2 = list4;
                        list2.add(new KVOrderStepUiModel(false, strK4, eVarR2, null, L(u0Var, order, deliveryOrderEntryGroup9, k2.DELIVERY_DATE, false, null, arrayList2.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup9), false));
                        i18 = i19;
                    }
                    l30.j0 j0Var6 = l30.j0.f45804a;
                    arrayList.addAll(kotlin.collections.u.a(list2));
                } finally {
                }
                break;
            case 5:
                List listC5 = kotlin.collections.u.c();
                String string15 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string16 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string16, "getString(...)");
                bVar.h(string16);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var7 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR17 = bVar.r();
                    lb0.a aVar4 = lb0.a.NONE;
                    listC5.add(new KVOrderStepUiModel(true, string15, eVarR17, null, "", aVar4, false, 72, null));
                    String string17 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar11 = new e.b(0, 1, null);
                    String string18 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string18, "getString(...)");
                    bVar11.h(string18);
                    listC5.add(new KVOrderStepUiModel(false, string17, bVar11.r(), null, null, aVar4, false, 88, null));
                    int i21 = 0;
                    for (Object obj8 : arrayList2) {
                        int i22 = i21 + 1;
                        if (i21 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup10 = (DeliveryOrderEntryGroup) obj8;
                        String strK5 = u0Var.K(order, deliveryOrderEntryGroup10, k2.TITLE, false, Integer.valueOf(size), i22);
                        List list5 = listC5;
                        String strL11 = L(this, order, deliveryOrderEntryGroup10, k2.SUBTITLE, false, null, 1, 16, null);
                        if (strL11 != null) {
                            e.b bVar12 = new e.b(0, 1, null);
                            bVar12.h(strL11);
                            eVarR6 = bVar12.r();
                        } else {
                            eVarR6 = null;
                        }
                        u0Var = this;
                        list5.add(new KVOrderStepUiModel(false, strK5, eVarR6, L(u0Var, order, deliveryOrderEntryGroup10, k2.PICKUP_ADDRESS, false, null, 1, 16, null), L(u0Var, order, deliveryOrderEntryGroup10, k2.DELIVERY_DATE, false, null, 1, 16, null), u0Var.G(deliveryOrderEntryGroup10), kotlin.jvm.internal.s.e(order.getDeliveryType(), k.PICKUP.getCode())));
                        listC5 = list5;
                        i21 = i22;
                    }
                    List list6 = listC5;
                    int i23 = 0;
                    for (Object obj9 : arrayList4) {
                        int i24 = i23 + 1;
                        if (i23 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup11 = (DeliveryOrderEntryGroup) obj9;
                        String strK6 = u0Var.K(order, deliveryOrderEntryGroup11, k2.TITLE, false, Integer.valueOf(size), arrayList2.size() + arrayList3.size() + 1);
                        List list7 = list6;
                        String strL12 = L(this, order, deliveryOrderEntryGroup11, k2.SUBTITLE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null);
                        if (strL12 != null) {
                            e.b bVar13 = new e.b(0, 1, null);
                            bVar13.h(strL12);
                            eVarR5 = bVar13.r();
                        } else {
                            eVarR5 = null;
                        }
                        u0Var = this;
                        list6 = list7;
                        list6.add(new KVOrderStepUiModel(false, strK6, eVarR5, null, L(u0Var, order, deliveryOrderEntryGroup11, k2.DELIVERY_DATE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup11), false));
                        i23 = i24;
                    }
                    l30.j0 j0Var8 = l30.j0.f45804a;
                    arrayList.addAll(kotlin.collections.u.a(list6));
                } finally {
                }
                break;
            case 6:
                List listC6 = kotlin.collections.u.c();
                String string19 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string20 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string20, "getString(...)");
                bVar.h(string20);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var9 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR18 = bVar.r();
                    lb0.a aVar5 = lb0.a.NONE;
                    listC6.add(new KVOrderStepUiModel(true, string19, eVarR18, null, "", aVar5, false, 72, null));
                    String string21 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar14 = new e.b(0, 1, null);
                    String string22 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string22, "getString(...)");
                    bVar14.h(string22);
                    listC6.add(new KVOrderStepUiModel(false, string21, bVar14.r(), null, null, aVar5, false, 88, null));
                    int i25 = 0;
                    for (Object obj10 : arrayList3) {
                        int i26 = i25 + 1;
                        if (i25 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup12 = (DeliveryOrderEntryGroup) obj10;
                        String strK7 = u0Var.K(order, deliveryOrderEntryGroup12, k2.TITLE, false, Integer.valueOf(size), arrayList2.size() + 1);
                        List list8 = listC6;
                        String strL13 = L(this, order, deliveryOrderEntryGroup12, k2.SUBTITLE, false, null, arrayList2.size() + 1, 16, null);
                        if (strL13 != null) {
                            e.b bVar15 = new e.b(0, 1, null);
                            bVar15.h(strL13);
                            eVarR8 = bVar15.r();
                        } else {
                            eVarR8 = null;
                        }
                        u0Var = this;
                        list8.add(new KVOrderStepUiModel(false, strK7, eVarR8, null, L(u0Var, order, deliveryOrderEntryGroup12, k2.DELIVERY_DATE, false, null, arrayList2.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup12), false));
                        listC6 = list8;
                        i25 = i26;
                    }
                    List list9 = listC6;
                    int i27 = 0;
                    for (Object obj11 : arrayList4) {
                        int i28 = i27 + 1;
                        if (i27 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup13 = (DeliveryOrderEntryGroup) obj11;
                        String strK8 = u0Var.K(order, deliveryOrderEntryGroup13, k2.TITLE, false, Integer.valueOf(size), arrayList2.size() + arrayList3.size() + 1);
                        List list10 = list9;
                        String strL14 = L(this, order, deliveryOrderEntryGroup13, k2.SUBTITLE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null);
                        if (strL14 != null) {
                            e.b bVar16 = new e.b(0, 1, null);
                            bVar16.h(strL14);
                            eVarR7 = bVar16.r();
                        } else {
                            eVarR7 = null;
                        }
                        u0Var = this;
                        list9 = list10;
                        list9.add(new KVOrderStepUiModel(false, strK8, eVarR7, null, L(u0Var, order, deliveryOrderEntryGroup13, k2.DELIVERY_DATE, false, null, arrayList2.size() + arrayList3.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup13), false));
                        i27 = i28;
                    }
                    l30.j0 j0Var10 = l30.j0.f45804a;
                    arrayList.addAll(kotlin.collections.u.a(list9));
                } finally {
                }
                break;
            case 7:
                List listC7 = kotlin.collections.u.c();
                String string23 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_title);
                bVar = new e.b(0, 1, null);
                String string24 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_mail_hint);
                kotlin.jvm.internal.s.h(string24, "getString(...)");
                bVar.h(string24);
                iQ = bVar.q(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    bVar.h(order.getUserEmail());
                    l30.j0 j0Var11 = l30.j0.f45804a;
                    bVar.n(iQ);
                    x5.e eVarR19 = bVar.r();
                    lb0.a aVar6 = lb0.a.NONE;
                    listC7.add(new KVOrderStepUiModel(true, string23, eVarR19, null, "", aVar6, false, 72, null));
                    String string25 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_title);
                    e.b bVar17 = new e.b(0, 1, null);
                    String string26 = u0Var.app.getString(nl.kruidvat.voordeelkaart.R.string.order_shipping_confirmation_subtitle);
                    kotlin.jvm.internal.s.h(string26, "getString(...)");
                    bVar17.h(string26);
                    listC7.add(new KVOrderStepUiModel(false, string25, bVar17.r(), null, null, aVar6, false, 88, null));
                    int i29 = 0;
                    for (Object obj12 : arrayList2) {
                        int i31 = i29 + 1;
                        if (i29 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup14 = (DeliveryOrderEntryGroup) obj12;
                        String strK9 = u0Var.K(order, deliveryOrderEntryGroup14, k2.TITLE, false, Integer.valueOf(size), i31);
                        int i32 = i11;
                        int i33 = size;
                        String strL15 = L(this, order, deliveryOrderEntryGroup14, k2.SUBTITLE, false, null, 1, 16, null);
                        if (strL15 != null) {
                            e.b bVar18 = new e.b(0, i32, null);
                            bVar18.h(strL15);
                            eVarR10 = bVar18.r();
                        } else {
                            eVarR10 = null;
                        }
                        u0Var = this;
                        listC7.add(new KVOrderStepUiModel(false, strK9, eVarR10, L(u0Var, order, deliveryOrderEntryGroup14, k2.PICKUP_ADDRESS, false, null, 1, 16, null), L(u0Var, order, deliveryOrderEntryGroup14, k2.DELIVERY_DATE, false, null, 1, 16, null), u0Var.G(deliveryOrderEntryGroup14), kotlin.jvm.internal.s.e(order.getDeliveryType(), k.PICKUP.getCode())));
                        i11 = i32;
                        i29 = i31;
                        size = i33;
                    }
                    int i34 = size;
                    int i35 = i11;
                    int i36 = 0;
                    for (Object obj13 : arrayList3) {
                        int i37 = i36 + 1;
                        if (i36 < 0) {
                            kotlin.collections.u.x();
                        }
                        DeliveryOrderEntryGroup deliveryOrderEntryGroup15 = (DeliveryOrderEntryGroup) obj13;
                        String strK10 = u0Var.K(order, deliveryOrderEntryGroup15, k2.TITLE, false, Integer.valueOf(i34), arrayList2.size() + 1);
                        String strL16 = L(this, order, deliveryOrderEntryGroup15, k2.SUBTITLE, false, null, arrayList2.size() + 1, 16, null);
                        if (strL16 != null) {
                            e.b bVar19 = new e.b(0, i35, null);
                            bVar19.h(strL16);
                            eVarR9 = bVar19.r();
                        } else {
                            eVarR9 = null;
                        }
                        u0Var = this;
                        listC7.add(new KVOrderStepUiModel(false, strK10, eVarR9, null, L(u0Var, order, deliveryOrderEntryGroup15, k2.DELIVERY_DATE, false, null, arrayList2.size() + 1, 16, null), u0Var.G(deliveryOrderEntryGroup15), false));
                        i36 = i37;
                    }
                    l30.j0 j0Var12 = l30.j0.f45804a;
                    arrayList.addAll(kotlin.collections.u.a(listC7));
                } finally {
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        i70.b0<OrderConfirmationUiState> b0Var = u0Var._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, OrderConfirmationUiState.b(value, null, null, false, false, null, false, false, false, null, false, arrayList, null, false, System.currentTimeMillis(), 7167, null)));
        u0Var.J();
    }

    private final lb0.a G(DeliveryOrderEntryGroup deliveryOrderEntryGroup) {
        Boolean digital = deliveryOrderEntryGroup.getDigital();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.s.e(digital, bool)) {
            return lb0.a.DIGITAL;
        }
        if (kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getMarketplace(), bool)) {
            return lb0.a.TP;
        }
        Boolean digital2 = deliveryOrderEntryGroup.getDigital();
        Boolean bool2 = Boolean.FALSE;
        return (kotlin.jvm.internal.s.e(digital2, bool2) && kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getMarketplace(), bool2)) ? lb0.a.FP : lb0.a.NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<KVOrderEntriesUiModel> I(KVOrderUiModel order) {
        List<DeliveryOrderEntryGroup> listA = order.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) obj;
            Boolean marketplace = deliveryOrderEntryGroup.getMarketplace();
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.s.e(marketplace, bool) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup.getDigital(), bool)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add((DeliveryOrderEntryGroup) it.next());
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listA) {
            if (kotlin.jvm.internal.s.e(((DeliveryOrderEntryGroup) obj2).getDigital(), Boolean.TRUE)) {
                arrayList4.add(obj2);
            }
        }
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList3.add((DeliveryOrderEntryGroup) it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : listA) {
            DeliveryOrderEntryGroup deliveryOrderEntryGroup2 = (DeliveryOrderEntryGroup) obj3;
            Boolean marketplace2 = deliveryOrderEntryGroup2.getMarketplace();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.s.e(marketplace2, bool2) && !kotlin.jvm.internal.s.e(deliveryOrderEntryGroup2.getDigital(), bool2)) {
                arrayList6.add(obj3);
            }
        }
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            arrayList5.add((DeliveryOrderEntryGroup) it3.next());
        }
        int size = arrayList5.size() + arrayList.size() + arrayList3.size();
        List listC = kotlin.collections.u.c();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList7 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
            int i11 = 0;
            for (Object obj4 : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                String string = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(i12), Integer.valueOf(size));
                String string2 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_1p_seller);
                n6 n6Var = n6.FP;
                List<OrderEntry> entries = ((DeliveryOrderEntryGroup) obj4).getEntries();
                if (entries == null) {
                    entries = kotlin.collections.u.n();
                }
                arrayList7.add(new KVOrderEntriesUiModel(string, string2, false, null, null, n6Var, null, null, lb0.g.e(entries), 220, null));
                i11 = i12;
            }
            listC.addAll(arrayList7);
        }
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList8 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
            int i13 = 0;
            for (Object obj5 : arrayList3) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    kotlin.collections.u.x();
                }
                String string3 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(arrayList.size() + i14), Integer.valueOf(size));
                String string4 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_digital_seller);
                n6 n6Var2 = n6.DIGITAL;
                List<OrderEntry> entries2 = ((DeliveryOrderEntryGroup) obj5).getEntries();
                if (entries2 == null) {
                    entries2 = kotlin.collections.u.n();
                }
                arrayList8.add(new KVOrderEntriesUiModel(string3, string4, false, null, null, n6Var2, null, null, lb0.g.e(entries2), 220, null));
                i13 = i14;
            }
            listC.addAll(arrayList8);
        }
        if (!arrayList5.isEmpty()) {
            ArrayList arrayList9 = new ArrayList(kotlin.collections.u.y(arrayList5, 10));
            int i15 = 0;
            for (Object obj6 : arrayList5) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    kotlin.collections.u.x();
                }
                DeliveryOrderEntryGroup deliveryOrderEntryGroup3 = (DeliveryOrderEntryGroup) obj6;
                String string5 = this.app.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_consignment_list_title, Integer.valueOf(arrayList.size() + i16 + arrayList3.size()), Integer.valueOf(size));
                Application application = this.app;
                String shopName = deliveryOrderEntryGroup3.getShopName();
                if (shopName == null) {
                    shopName = "";
                }
                String string6 = application.getString(nl.kruidvat.voordeelkaart.R.string.order_confirmation_3p_seller, shopName);
                String shopId = deliveryOrderEntryGroup3.getShopId();
                n6 n6Var3 = n6.TP;
                String shopId2 = deliveryOrderEntryGroup3.getShopId();
                List<OrderEntry> entries3 = deliveryOrderEntryGroup3.getEntries();
                if (entries3 == null) {
                    entries3 = kotlin.collections.u.n();
                }
                arrayList9.add(new KVOrderEntriesUiModel(string5, string6, true, shopId, shopId2, n6Var3, null, null, lb0.g.e(entries3), 192, null));
                i15 = i16;
            }
            listC.addAll(arrayList9);
        }
        return kotlin.collections.u.a(listC);
    }

    private final void J() {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new e(null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r15 = r15.getDeliveryPromiseStart();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        r0 = r15.getDate();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String K(lb0.KVOrderUiModel r15, com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup r16, kb0.k2 r17, boolean r18, java.lang.Integer r19, int r20) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.u0.K(lb0.i, com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup, kb0.k2, boolean, java.lang.Integer, int):java.lang.String");
    }

    static /* synthetic */ String L(u0 u0Var, KVOrderUiModel kVOrderUiModel, DeliveryOrderEntryGroup deliveryOrderEntryGroup, k2 k2Var, boolean z11, Integer num, int i11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            num = null;
        }
        return u0Var.K(kVOrderUiModel, deliveryOrderEntryGroup, k2Var, z11, num, i11);
    }

    public static /* synthetic */ void O(u0 u0Var, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        u0Var.N(z11, z12);
    }

    public static /* synthetic */ void Q(u0 u0Var, l lVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        u0Var.P(lVar, z11);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Application getApp() {
        return this.app;
    }

    public final void H(Order order) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.a(), null, new d(order, this, null), 2, null);
    }

    public final i70.p0<OrderConfirmationUiState> M() {
        return this.uiState;
    }

    public final void N(boolean shouldUpdateInternalEmail, boolean isInit) {
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new f(shouldUpdateInternalEmail, isInit, null), 2, null);
    }

    public final void P(l preferenceId, boolean showLoading) {
        kotlin.jvm.internal.s.i(preferenceId, "preferenceId");
        f70.k.d(androidx.view.e1.a(this), null, null, new g(preferenceId, showLoading, null), 3, null);
    }
}
