package na0;

import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.controller.OrderController;
import i70.p0;
import i70.r0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc0.HomeBannerOrders;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: OrdersHistoryRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR#\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020$0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R0\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0-j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u00103\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u00102¨\u00064"}, d2 = {"Lna0/x;", "", "Lnl/kruidvat/customer/app/core/KVApp;", "app", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "Lba0/b;", "localStorage", "<init>", "(Lnl/kruidvat/customer/app/core/KVApp;Lcom/ovolab/asw/consumer2/network/network/ApiManager;Lba0/b;)V", "Ll30/j0;", "i", "()V", "", "", "consignmentMap", "h", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "hideValues", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lnl/kruidvat/customer/app/core/KVApp;", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "Lba0/b;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "d", "Ll30/m;", "g", "()Landroid/content/SharedPreferences;", "sharedPreferences", "Li70/b0;", "Llc0/j3;", "e", "Li70/b0;", "_ordersRecap", "Li70/p0;", "f", "Li70/p0;", "()Li70/p0;", "ordersRecap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "homeHiddenConsignments", "Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/OrderController;", "orderController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f52090i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final KVApp app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ba0.b localStorage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m sharedPreferences;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<HomeBannerOrders> _ordersRecap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p0<HomeBannerOrders> ordersRecap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, String> homeHiddenConsignments;

    /* JADX INFO: compiled from: OrdersHistoryRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.OrdersHistoryRepository", f = "OrdersHistoryRepository.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart, 102}, m = "getLastOrder", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f52098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f52101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f52102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f52103f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f52104g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f52105h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f52106i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f52107j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f52108k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f52110m;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52108k = obj;
            this.f52110m |= Integer.MIN_VALUE;
            return x.this.c(false, this);
        }
    }

    public x(KVApp app2, ApiManager apiManager, ba0.b localStorage) {
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        kotlin.jvm.internal.s.i(localStorage, "localStorage");
        this.app = app2;
        this.apiManager = apiManager;
        this.localStorage = localStorage;
        this.sharedPreferences = l30.n.b(new z30.a() { // from class: na0.w
            @Override // z30.a
            public final Object invoke() {
                return x.j(this.f52088a);
            }
        });
        i70.b0<HomeBannerOrders> b0VarA = r0.a(new HomeBannerOrders(null, 0L, 3, null));
        this._ordersRecap = b0VarA;
        this.ordersRecap = i70.i.b(b0VarA);
        this.homeHiddenConsignments = new HashMap<>();
    }

    public static /* synthetic */ Object d(x xVar, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return xVar.c(z11, continuation);
    }

    private final OrderController e() {
        return this.apiManager.getOrderController();
    }

    private final SharedPreferences g() {
        return (SharedPreferences) this.sharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences j(x xVar) {
        return xVar.app.getSharedPreferences("ORDERS_SHARED_PREFERENCES", 0);
    }

    public final Object b(Continuation<? super Map<String, String>> continuation) {
        this.homeHiddenConsignments.clear();
        String string = g().getString("key_hidden_consignments", null);
        if (string != null) {
            HashMap<String, String> map = this.homeHiddenConsignments;
            Object objFromJson = v00.b.a().fromJson(string, (Class<Object>) Map.class);
            kotlin.jvm.internal.s.g(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            map.putAll((Map) objFromJson);
        }
        return this.homeHiddenConsignments;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[LOOP:1: B:72:0x01c2->B:81:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0198 -> B:64:0x019a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r25, kotlin.coroutines.Continuation<? super l30.j0> r26) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.x.c(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0<HomeBannerOrders> f() {
        return this.ordersRecap;
    }

    public final Object h(Map<String, String> map, Continuation<? super l30.j0> continuation) {
        this.homeHiddenConsignments.putAll(map);
        g().edit().putString("key_hidden_consignments", v00.b.a().toJson(this.homeHiddenConsignments)).apply();
        return l30.j0.f45804a;
    }

    public final void i() {
        i70.b0<HomeBannerOrders> b0Var = this._ordersRecap;
        while (!b0Var.d(b0Var.getValue(), new HomeBannerOrders(null, 0L, 3, null))) {
        }
    }
}
