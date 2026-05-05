package ae0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.controller.PromotionsController;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: CategoryDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lae0/g;", "Landroidx/lifecycle/d1;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "", "categoryTab", "uid", "Ll30/j0;", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "c", "Lcom/ovolab/asw/consumer2/network/network/controller/PromotionsController;", "promotionsController", "Li70/b0;", "Lae0/f;", "d", "Li70/b0;", "_uiState", "Li70/p0;", "e", "Li70/p0;", "w", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends androidx.view.d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PromotionsController promotionsController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CategoryDetailState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CategoryDetailState> uiState;

    /* JADX INFO: compiled from: CategoryDetailViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.taxonomy.CategoryDetailViewModel$getCategoryDetails$1", f = "CategoryDetailViewModel.kt", l = {29}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1750a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f1753d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1752c = str;
            this.f1753d = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new a(this.f1752c, this.f1753d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 401
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ae0.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g(Application app2) {
        kotlin.jvm.internal.s.i(app2, "app");
        this.app = app2;
        this.promotionsController = KVApp.INSTANCE.getApis().getPromotionsController();
        i70.b0<CategoryDetailState> b0VarA = i70.r0.a(new CategoryDetailState(false, null, null, 0L, 15, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
    }

    public final void v(String categoryTab, String uid) {
        kotlin.jvm.internal.s.i(categoryTab, "categoryTab");
        kotlin.jvm.internal.s.i(uid, "uid");
        f70.k.d(androidx.view.e1.a(this), f70.e1.b(), null, new a(categoryTab, uid, null), 2, null);
    }

    public final i70.p0<CategoryDetailState> w() {
        return this.uiState;
    }
}
