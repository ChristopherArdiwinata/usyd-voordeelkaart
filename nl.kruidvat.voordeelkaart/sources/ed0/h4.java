package ed0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.network.controller.OrderController;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.LoadStates;
import l9.PagingState;
import l9.n0;
import l9.w;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: OrderHistoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR'\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000b\u001a\u0004\b\"\u0010#R'\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010#¨\u0006("}, d2 = {"Led0/h4;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "orders", "B", "(Ljava/util/List;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "b", "Ll30/m;", "E", "()Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "orderController", "Li70/b0;", "Led0/b4;", "c", "Li70/b0;", "_uiState", "Li70/p0;", "d", "Li70/p0;", "getUiState", "()Li70/p0;", "uiState", "Ll9/m0;", "e", "Ll9/m0;", "pagerConfig", "Li70/g;", "Ll9/n0;", "Led0/b5;", "f", m20.a.f49006c, "()Li70/g;", "onlineOrderHistoryPager", "g", "C", "offlineOrderHistoryPager", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h4 extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m orderController = l30.n.b(new z30.a() { // from class: ed0.c4
        @Override // z30.a
        public final Object invoke() {
            return h4.J();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<OrderHistoryUiState> _uiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<OrderHistoryUiState> uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l9.m0 pagerConfig;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m onlineOrderHistoryPager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m offlineOrderHistoryPager;

    /* JADX INFO: compiled from: OrderHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J%\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ed0/h4$a", "Ll9/x0;", "", "Led0/b5;", "Ll9/y0;", "state", "k", "(Ll9/y0;)Ljava/lang/Integer;", "Ll9/x0$a;", "params", "Ll9/x0$b;", "h", "(Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends l9.x0<Integer, OrderUiModel> {

        /* JADX INFO: renamed from: ed0.h4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0372a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(((Order) t12).getPlaced(), ((Order) t11).getPlaced());
            }
        }

        /* JADX INFO: compiled from: OrderHistoryViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderHistoryViewModel$offlineOrderHistoryPager$2$1$1", f = "OrderHistoryViewModel.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "load", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25690a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f25691b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25693d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f25691b = obj;
                this.f25693d |= Integer.MIN_VALUE;
                return a.this.h(null, this);
            }
        }

        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // l9.x0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(l9.x0.a<java.lang.Integer> r12, kotlin.coroutines.Continuation<? super l9.x0.b<java.lang.Integer, ed0.OrderUiModel>> r13) {
            /*
                Method dump skipped, instruction units count: 243
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ed0.h4.a.h(l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l9.x0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer e(PagingState<Integer, OrderUiModel> state) {
            kotlin.jvm.internal.s.i(state, "state");
            return 0;
        }
    }

    /* JADX INFO: compiled from: OrderHistoryViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderHistoryViewModel$offlineOrderHistoryPager$2$2", f = "OrderHistoryViewModel.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li70/h;", "Ll9/n0;", "Led0/b5;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super l9.n0<OrderUiModel>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f25695b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f25695b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super l9.n0<OrderUiModel>> hVar, Continuation<? super l30.j0> continuation) {
            return ((b) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            i70.h hVar = (i70.h) this.f25695b;
            Object objF = q30.b.f();
            int i11 = this.f25694a;
            if (i11 == 0) {
                l30.v.b(obj);
                n0.Companion companion = l9.n0.INSTANCE;
                w.Loading loading = w.Loading.f46993b;
                l9.n0 n0VarD = n0.Companion.d(companion, new LoadStates(loading, loading, loading), null, 2, null);
                this.f25695b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f25694a = 1;
                if (hVar.emit(n0VarD, this) == objF) {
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

    /* JADX INFO: compiled from: OrderHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J%\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ed0/h4$c", "Ll9/x0;", "", "Led0/b5;", "Ll9/y0;", "state", "k", "(Ll9/y0;)Ljava/lang/Integer;", "Ll9/x0$a;", "params", "Ll9/x0$b;", "h", "(Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends l9.x0<Integer, OrderUiModel> {

        /* JADX INFO: compiled from: OrderHistoryViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderHistoryViewModel$onlineOrderHistoryPager$2$1$1", f = "OrderHistoryViewModel.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "load", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f25698b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25700d;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f25698b = obj;
                this.f25700d |= Integer.MIN_VALUE;
                return c.this.h(null, this);
            }
        }

        c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // l9.x0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(l9.x0.a<java.lang.Integer> r14, kotlin.coroutines.Continuation<? super l9.x0.b<java.lang.Integer, ed0.OrderUiModel>> r15) {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ed0.h4.c.h(l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l9.x0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer e(PagingState<Integer, OrderUiModel> state) {
            kotlin.jvm.internal.s.i(state, "state");
            return 0;
        }
    }

    public h4() {
        i70.b0<OrderHistoryUiState> b0VarA = i70.r0.a(new OrderHistoryUiState(false, null, null, 0L, 15, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.pagerConfig = new l9.m0(12, 5, true, 12, 0, 0, 48, null);
        this.onlineOrderHistoryPager = l30.n.b(new z30.a() { // from class: ed0.d4
            @Override // z30.a
            public final Object invoke() {
                return h4.H(this.f25606a);
            }
        });
        this.offlineOrderHistoryPager = l30.n.b(new z30.a() { // from class: ed0.e4
            @Override // z30.a
            public final Object invoke() {
                return h4.F(this.f25630a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Order> B(List<Order> orders) {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault());
        ArrayList arrayList = new ArrayList();
        for (Object obj : orders) {
            String placed = ((Order) obj).getPlaced();
            if (placed != null && (date = simpleDateFormat.parse(placed)) != null) {
                if (TimeUnit.MILLISECONDS.toDays(Calendar.getInstance().getTimeInMillis() - date.getTime()) <= 90) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrderController E() {
        return (OrderController) this.orderController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i70.g F(final h4 h4Var) {
        return i70.i.Q(l9.d.a(new l9.l0(h4Var.pagerConfig, 0, new z30.a() { // from class: ed0.f4
            @Override // z30.a
            public final Object invoke() {
                return h4.G(this.f25657a);
            }
        }).a(), androidx.view.e1.a(h4Var)), new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.x0 G(h4 h4Var) {
        return h4Var.new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i70.g H(final h4 h4Var) {
        return l9.d.a(new l9.l0(h4Var.pagerConfig, 0, new z30.a() { // from class: ed0.g4
            @Override // z30.a
            public final Object invoke() {
                return h4.I(this.f25668a);
            }
        }).a(), androidx.view.e1.a(h4Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.x0 I(h4 h4Var) {
        return h4Var.new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrderController J() {
        return KVApp.INSTANCE.getApis().getOrderController();
    }

    public final i70.g<l9.n0<OrderUiModel>> C() {
        return (i70.g) this.offlineOrderHistoryPager.getValue();
    }

    public final i70.g<l9.n0<OrderUiModel>> D() {
        return (i70.g) this.onlineOrderHistoryPager.getValue();
    }
}
