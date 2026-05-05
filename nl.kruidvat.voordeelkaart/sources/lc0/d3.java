package lc0;

import android.app.Application;
import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na0.GandalfUIState;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: GandalfPageViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020$0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Llc0/d3;", "Lpa0/c;", "Landroid/app/Application;", "app", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "", "startingPageUrl", "<init>", "(Landroid/app/Application;Lcom/ovolab/aswgandalf/repository/e;Ljava/lang/String;)V", "", "isLoading", "Ll30/j0;", "J", "(Z)V", "url", "E", "(Ljava/lang/String;)V", "lc0/d3$a", "g", "Llc0/d3$a;", "gandalfPageRepository", "Li70/p0;", "Lna0/q;", "h", "Li70/p0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Li70/p0;", "gandalfState", "Llc0/b3;", "i", "Ll30/m;", "G", "()Llc0/b3;", "gandalfPageUseCase", "Li70/b0;", "Llc0/k3;", "j", "Li70/b0;", "_uiState", "Li70/g;", "k", "Li70/g;", "I", "()Li70/g;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d3 extends pa0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final a gandalfPageRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<GandalfUIState> gandalfState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l30.m gandalfPageUseCase;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<LoadingState> _uiState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.g<LoadingState> uiState;

    /* JADX INFO: compiled from: GandalfPageViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"lc0/d3$a", "Lna0/a;", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends na0.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f47562g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Application application, com.ovolab.aswgandalf.repository.e eVar, String str) {
            super(application, eVar);
            this.f47562g = str;
        }

        @Override // na0.a
        public String e(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            return this.f47562g;
        }
    }

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageViewModel$special$$inlined$flatMapLatest$1", f = "GandalfPageViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class b extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super LoadingState>, LoadingState, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f47564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f47565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d3 f47566d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, d3 d3Var) {
            super(3, continuation);
            this.f47566d = d3Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super LoadingState> hVar, LoadingState loadingState, Continuation<? super l30.j0> continuation) {
            b bVar = new b(continuation, this.f47566d);
            bVar.f47564b = hVar;
            bVar.f47565c = loadingState;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f47563a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f47564b;
                Object obj2 = this.f47565c;
                i70.g gVarL = i70.i.L(this.f47566d.H(), new c((LoadingState) obj2, null));
                this.f47564b = kotlin.coroutines.jvm.internal.l.a(hVar);
                this.f47565c = kotlin.coroutines.jvm.internal.l.a(obj2);
                this.f47563a = 1;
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

    /* JADX INFO: compiled from: GandalfPageViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.GandalfPageViewModel$uiState$1$1", f = "GandalfPageViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lna0/q;", "gandalf", "Llc0/k3;", "<anonymous>", "(Lna0/q;)Llc0/k3;"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<GandalfUIState, Continuation<? super LoadingState>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f47568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LoadingState f47569c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(LoadingState loadingState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f47569c = loadingState;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GandalfUIState gandalfUIState, Continuation<? super LoadingState> continuation) {
            return ((c) create(gandalfUIState, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f47569c, continuation);
            cVar.f47568b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            GandalfUIState gandalfUIState = (GandalfUIState) this.f47568b;
            q30.b.f();
            if (this.f47567a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            LoadingState loadingState = this.f47569c;
            return loadingState.a(loadingState.getIsLoading() || gandalfUIState.getIsLoading());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(Application app2, com.ovolab.aswgandalf.repository.e gandalfRepository, String startingPageUrl) {
        super(app2);
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        kotlin.jvm.internal.s.i(startingPageUrl, "startingPageUrl");
        a aVar = new a(app2, gandalfRepository, startingPageUrl);
        this.gandalfPageRepository = aVar;
        this.gandalfState = aVar.f();
        this.gandalfPageUseCase = bk0.b.e(b3.class, null, new z30.a() { // from class: lc0.c3
            @Override // z30.a
            public final Object invoke() {
                return d3.F(this.f47534a);
            }
        }, 2, null);
        i70.b0<LoadingState> b0VarA = i70.r0.a(new LoadingState(false, 1, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.Y(b0VarA, new b(null, this));
        na0.a.k(aVar, false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters F(d3 d3Var) {
        return new DefinitionParameters(null, null, 3, null).a(a3.PAGE).a(d3Var.gandalfPageRepository);
    }

    public final void E(String url) {
        kotlin.jvm.internal.s.i(url, "url");
        this.gandalfPageRepository.j(true, url);
    }

    public final b3 G() {
        return (b3) this.gandalfPageUseCase.getValue();
    }

    public final i70.p0<GandalfUIState> H() {
        return this.gandalfState;
    }

    public final i70.g<LoadingState> I() {
        return this.uiState;
    }

    public final void J(boolean isLoading) {
        LoadingState value;
        i70.b0<LoadingState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, value.a(isLoading)));
    }
}
