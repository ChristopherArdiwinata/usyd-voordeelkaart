package na0;

import android.location.Location;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.controller.StoreController;
import f70.o0;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc0.StoreState;

/* JADX INFO: compiled from: StoresRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001b¨\u0006\u001d"}, d2 = {"Lna0/g0;", "", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/ApiManager;Lnl/kruidvat/customer/utils/n;)V", "Lne0/a;", "locationProvider", "Ll30/j0;", "a", "(Lne0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "b", "Lnl/kruidvat/customer/utils/n;", "Li70/b0;", "Llc0/q3;", "c", "Li70/b0;", "_nearestStoreState", "Li70/p0;", "d", "Li70/p0;", "()Li70/p0;", "nearestStoreState", "Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/StoreController;", "storesController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<StoreState> _nearestStoreState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0<StoreState> nearestStoreState;

    /* JADX INFO: compiled from: StoresRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.StoresRepository", f = "StoresRepository.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle, 45, 46, R.styleable.AppCompatTheme_editTextColor}, m = "fetchNearestStore", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f51861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f51862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f51864f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f51866h;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51864f = obj;
            this.f51866h |= Integer.MIN_VALUE;
            return g0.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: StoresRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.StoresRepository$fetchNearestStore$3", f = "StoresRepository.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Landroid/location/Location;", "<anonymous>", "(Lf70/o0;)Landroid/location/Location;"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super Location>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ne0.a f51868b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ne0.a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f51868b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f51868b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super Location> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f51867a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            i70.g gVarW = i70.i.W(this.f51868b.e(), 1);
            this.f51867a = 1;
            Object objB = i70.i.B(gVarW, this);
            return objB == objF ? objF : objB;
        }
    }

    public g0(ApiManager apiManager, nl.kruidvat.customer.utils.n connectivityHandler) {
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        this.apiManager = apiManager;
        this.connectivityHandler = connectivityHandler;
        i70.b0<StoreState> b0VarA = r0.a(new StoreState(false, null, null, false, null, 31, null));
        this._nearestStoreState = b0VarA;
        this.nearestStoreState = i70.i.b(b0VarA);
    }

    private final StoreController c() {
        return this.apiManager.getStoreController();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ne0.a r28, kotlin.coroutines.Continuation<? super l30.j0> r29) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.g0.a(ne0.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0<StoreState> b() {
        return this.nearestStoreState;
    }
}
