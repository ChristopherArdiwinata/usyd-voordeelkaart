package rb0;

import android.app.Application;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import ie0.CatalogState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: CatalogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lrb0/r;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lie0/h;", "catalogUseCase", "<init>", "(Landroid/app/Application;Lie0/h;)V", "", "level", "", "categoryId", "F", "(ILjava/lang/String;)Ljava/lang/String;", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()V", "Li70/b0;", "Lrb0/q;", "g", "Li70/b0;", "_uiState", "Li70/p0;", "h", "Li70/p0;", "G", "()Li70/p0;", "uiState", "Lie0/e;", "i", "E", "catalogState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CatalogUiState> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CatalogUiState> uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CatalogState> catalogState;

    /* JADX INFO: compiled from: CatalogViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.catalog.CatalogViewModel$1", f = "CatalogViewModel.kt", l = {35}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f65510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f65511c;

        /* JADX INFO: renamed from: rb0.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CatalogViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1023a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f65512a;

            C1023a(r rVar) {
                this.f65512a = rVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(User user, Continuation<? super l30.j0> continuation) {
                Object value;
                i70.b0 b0Var = this.f65512a._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, CatalogUiState.b((CatalogUiState) value, false, user != null, 1, null)));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Application application, r rVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65510b = application;
            this.f65511c = rVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65510b, this.f65511c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            androidx.view.k0<User> user;
            i70.g gVarA;
            Object objF = q30.b.f();
            int i11 = this.f65509a;
            if (i11 == 0) {
                l30.v.b(obj);
                Application application = this.f65510b;
                KVApp kVApp = application instanceof KVApp ? (KVApp) application : null;
                if (kVApp != null && (user = kVApp.getUser()) != null && (gVarA = C1408o.a(user)) != null) {
                    C1023a c1023a = new C1023a(this.f65511c);
                    this.f65509a = 1;
                    if (gVarA.collect(c1023a, this) == objF) {
                        return objF;
                    }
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

    /* JADX INFO: compiled from: CatalogViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.catalog.CatalogViewModel$resetCategoriesRoot$1", f = "CatalogViewModel.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65513a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f65513a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.b0 b0Var = r.this._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, CatalogUiState.b((CatalogUiState) value, true, false, 2, null)));
                this.f65513a = 1;
                if (f70.y0.b(100L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            i70.b0 b0Var2 = r.this._uiState;
            do {
                value2 = b0Var2.getValue();
            } while (!b0Var2.d(value2, CatalogUiState.b((CatalogUiState) value2, false, false, 2, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Application app2, ie0.h catalogUseCase) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(catalogUseCase, "catalogUseCase");
        i70.b0<CatalogUiState> b0VarA = i70.r0.a(new CatalogUiState(false, false, 3, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        this.catalogState = catalogUseCase.l();
        f70.k.d(androidx.view.e1.a(this), null, null, new a(app2, this, null), 3, null);
    }

    public final i70.p0<CatalogState> E() {
        return this.catalogState;
    }

    public final String F(int level, String categoryId) {
        kotlin.jvm.internal.s.i(categoryId, "categoryId");
        return level + "-" + categoryId;
    }

    public final i70.p0<CatalogUiState> G() {
        return this.uiState;
    }

    public final void H() {
        f70.k.d(androidx.view.e1.a(this), null, null, new b(null), 3, null);
    }
}
