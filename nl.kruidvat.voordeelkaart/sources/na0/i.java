package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.controller.GenericController;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CategoriesRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, d2 = {"Lna0/i;", "", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/ApiManager;)V", "", "isLazy", "Ll30/j0;", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "Li70/b0;", "Lna0/t;", "b", "Li70/b0;", "_state", "Li70/p0;", "Li70/p0;", "()Li70/p0;", "state", "Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/GenericController;", "genericController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<NavigationState> _state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<NavigationState> state;

    /* JADX INFO: compiled from: CategoriesRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.CategoriesRepository", f = "CategoriesRepository.kt", l = {37}, m = "loadNavigation", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f51879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f51881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f51882d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f51884f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51882d = obj;
            this.f51884f |= Integer.MIN_VALUE;
            return i.this.c(false, this);
        }
    }

    public i(ApiManager apiManager) {
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        this.apiManager = apiManager;
        i70.b0<NavigationState> b0VarA = r0.a(new NavigationState(null, false, 3, null));
        this._state = b0VarA;
        this.state = i70.i.b(b0VarA);
    }

    private final GenericController a() {
        return this.apiManager.getGenericController();
    }

    public final p0<NavigationState> b() {
        return this.state;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r11, kotlin.coroutines.Continuation<? super l30.j0> r12) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.i.c(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
