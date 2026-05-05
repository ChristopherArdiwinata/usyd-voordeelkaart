package jc0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.C1408o;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfComponent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc0.LoadingState;
import lc0.a3;
import lc0.b3;
import na0.GandalfUIState;
import nl.kruidvat.customer.app.core.KVApp;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: FoldersViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00188\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Ljc0/b1;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "app", "Lna0/n;", "foldersRepository", "<init>", "(Landroid/app/Application;Lna0/n;)V", "", "isLoading", "Ll30/j0;", m20.a.f49006c, "(Z)V", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "component", "C", "(Lcom/ovolab/aswgandalf/model/GandalfComponent;)V", "v", "()V", "Li70/b0;", "Ljc0/m;", "c", "Li70/b0;", "_detailsUiState", "Li70/p0;", "d", "Li70/p0;", "y", "()Li70/p0;", "detailsUiState", "Lna0/q;", "e", "A", "gandalfState", "Llc0/k3;", "f", "_uiState", "Li70/g;", "g", "Li70/g;", "B", "()Li70/g;", "uiState", "Llc0/b3;", "h", "Ll30/m;", "z", "()Llc0/b3;", "gandalfPageUseCase", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b1 extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<FolderDetailUiState> _detailsUiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<FolderDetailUiState> detailsUiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<GandalfUIState> gandalfState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<LoadingState> _uiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.g<LoadingState> uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m gandalfPageUseCase;

    /* JADX INFO: compiled from: FoldersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersViewModel$1", f = "FoldersViewModel.kt", l = {R.styleable.AppCompatTheme_dividerVertical}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ na0.n f41707b;

        /* JADX INFO: renamed from: jc0.b1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FoldersViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersViewModel$1$1", f = "FoldersViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "it", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0588a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f41708a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ na0.n f41709b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0588a(na0.n nVar, Continuation<? super C0588a> continuation) {
                super(2, continuation);
                this.f41709b = nVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C0588a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0588a(this.f41709b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f41708a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                na0.a.k(this.f41709b, false, null, 2, null);
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(na0.n nVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41707b = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41707b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41706a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarQ = i70.i.q(C1408o.a(KVApp.INSTANCE.get().getUser()));
                C0588a c0588a = new C0588a(this.f41707b, null);
                this.f41706a = 1;
                if (i70.i.j(gVarQ, c0588a, this) == objF) {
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

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersViewModel$special$$inlined$flatMapLatest$1", f = "FoldersViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class b extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super LoadingState>, LoadingState, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f41711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f41712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b1 f41713d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, b1 b1Var) {
            super(3, continuation);
            this.f41713d = b1Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super LoadingState> hVar, LoadingState loadingState, Continuation<? super l30.j0> continuation) {
            b bVar = new b(continuation, this.f41713d);
            bVar.f41711b = hVar;
            bVar.f41712c = loadingState;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41710a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f41711b;
                Object obj2 = this.f41712c;
                i70.g gVarL = i70.i.L(this.f41713d.A(), new c((LoadingState) obj2, null));
                this.f41711b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f41712c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f41710a = 1;
                if (i70.i.w(hVar, gVarL, this) == objF) {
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

    /* JADX INFO: compiled from: FoldersViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.folders.FoldersViewModel$uiState$1$1", f = "FoldersViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "gandalf", "Llc0/k3;", "<anonymous>", "(Lna0/q;)Llc0/k3;"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super LoadingState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoadingState f41716c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(LoadingState loadingState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f41716c = loadingState;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super LoadingState> continuation) {
            return ((c) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f41716c, continuation);
            cVar.f41715b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            GandalfUIState gandalfUIState = (GandalfUIState) this.f41715b;
            q30.b.f();
            if (this.f41714a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            LoadingState loadingState = this.f41716c;
            return loadingState.a(loadingState.getIsLoading() || gandalfUIState.getIsLoading());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Application app2, final na0.n foldersRepository) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(foldersRepository, "foldersRepository");
        i70.b0<FolderDetailUiState> b0VarA = i70.r0.a(new FolderDetailUiState(null, 0L, 3, null));
        this._detailsUiState = b0VarA;
        this.detailsUiState = i70.i.b(b0VarA);
        this.gandalfState = foldersRepository.f();
        i70.b0<LoadingState> b0VarA2 = i70.r0.a(new LoadingState(false, 1, null));
        this._uiState = b0VarA2;
        this.uiState = i70.i.Y(b0VarA2, new b(null, this));
        this.gandalfPageUseCase = bk0.b.e(b3.class, null, new z30.a() { // from class: jc0.a1
            @Override // z30.a
            public final Object invoke() {
                return b1.w(foldersRepository);
            }
        }, 2, null);
        f70.k.d(e1.a(this), null, null, new a(foldersRepository, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters w(na0.n nVar) {
        return new DefinitionParameters(null, null, 3, null).a(a3.FOLDER).a(nVar);
    }

    public final i70.p0<GandalfUIState> A() {
        return this.gandalfState;
    }

    public final i70.g<LoadingState> B() {
        return this.uiState;
    }

    public final void C(GandalfComponent component) {
        FolderDetailUiState value;
        kotlin.jvm.internal.s.i(component, "component");
        i70.b0<FolderDetailUiState> b0Var = this._detailsUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(component, System.currentTimeMillis())));
    }

    public final void D(boolean isLoading) {
        LoadingState value;
        i70.b0<LoadingState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(isLoading)));
    }

    public final void v() {
        FolderDetailUiState value;
        i70.b0<FolderDetailUiState> b0Var = this._detailsUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(null, System.currentTimeMillis())));
    }

    public final i70.p0<FolderDetailUiState> y() {
        return this.detailsUiState;
    }

    public final b3 z() {
        return (b3) this.gandalfPageUseCase.getValue();
    }
}
