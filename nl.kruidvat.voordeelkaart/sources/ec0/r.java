package ec0;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import f70.o0;
import i70.b0;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: EngagementViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lec0/r;", "Landroidx/lifecycle/d1;", "Lub0/a;", "consentsUseCase", "<init>", "(Lub0/a;)V", "Ll30/j0;", "w", "()V", "b", "Lub0/a;", "Li70/b0;", "Lec0/q;", "c", "Li70/b0;", "_uiState", "Li70/p0;", "d", "Li70/p0;", "v", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ub0.a consentsUseCase;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b0<EngagementUiState> _uiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0<EngagementUiState> uiState;

    /* JADX INFO: compiled from: EngagementViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementViewModel$1", f = "EngagementViewModel.kt", l = {27}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25455a;

        /* JADX INFO: renamed from: ec0.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EngagementViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementViewModel$1$1", f = "EngagementViewModel.kt", l = {37}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState;", "userState", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0369a extends kotlin.coroutines.jvm.internal.m implements z30.p<UserState, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25457a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f25458b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f25459c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25460d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f25461e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f25462f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            /* synthetic */ Object f25463g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ r f25464h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0369a(r rVar, Continuation<? super C0369a> continuation) {
                super(2, continuation);
                this.f25464h = rVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(UserState userState, Continuation<? super j0> continuation) {
                return ((C0369a) create(userState, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0369a c0369a = new C0369a(this.f25464h, continuation);
                c0369a.f25463g = obj;
                return c0369a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
            
                if (r7.d(r6, r5.a(false, (java.lang.String) r9)) == false) goto L17;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0075 -> B:20:0x0078). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = r8.f25463g
                    com.ovolab.asw.consumer2.UserState r0 = (com.ovolab.asw.consumer2.UserState) r0
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r8.f25462f
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L28
                    if (r2 != r4) goto L20
                    int r2 = r8.f25460d
                    java.lang.Object r5 = r8.f25459c
                    ec0.q r5 = (ec0.EngagementUiState) r5
                    java.lang.Object r6 = r8.f25458b
                    java.lang.Object r7 = r8.f25457a
                    i70.b0 r7 = (i70.b0) r7
                    l30.v.b(r9)
                    goto L78
                L20:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L28:
                    l30.v.b(r9)
                    boolean r9 = r0 instanceof com.ovolab.asw.consumer2.UserState.Loading
                    if (r9 == 0) goto L49
                    ec0.r r9 = r8.f25464h
                    i70.b0 r9 = ec0.r.u(r9)
                L35:
                    java.lang.Object r0 = r9.getValue()
                    r1 = r0
                    ec0.q r1 = (ec0.EngagementUiState) r1
                    r2 = 2
                    r3 = 0
                    ec0.q r1 = ec0.EngagementUiState.b(r1, r4, r3, r2, r3)
                    boolean r0 = r9.d(r0, r1)
                    if (r0 == 0) goto L35
                    goto L84
                L49:
                    boolean r9 = r0 instanceof com.ovolab.asw.consumer2.UserState.Result
                    if (r9 == 0) goto L87
                    ec0.r r9 = r8.f25464h
                    i70.b0 r9 = ec0.r.u(r9)
                    r7 = r9
                    r2 = r3
                L55:
                    java.lang.Object r6 = r7.getValue()
                    r5 = r6
                    ec0.q r5 = (ec0.EngagementUiState) r5
                    r9 = r0
                    com.ovolab.asw.consumer2.UserState$Result r9 = (com.ovolab.asw.consumer2.UserState.Result) r9
                    com.ovolab.asw.consumer2.network.model.user.User r9 = r9.getUser()
                    r8.f25463g = r0
                    r8.f25457a = r7
                    r8.f25458b = r6
                    r8.f25459c = r5
                    r8.f25460d = r2
                    r8.f25461e = r3
                    r8.f25462f = r4
                    java.lang.Object r9 = ec0.m.b(r9, r8)
                    if (r9 != r1) goto L78
                    return r1
                L78:
                    java.lang.String r9 = (java.lang.String) r9
                    ec0.q r9 = r5.a(r3, r9)
                    boolean r9 = r7.d(r6, r9)
                    if (r9 == 0) goto L55
                L84:
                    l30.j0 r9 = l30.j0.f45804a
                    return r9
                L87:
                    kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
                    r9.<init>()
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: ec0.r.a.C0369a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f25455a;
            if (i11 == 0) {
                l30.v.b(obj);
                p0<UserState> userState = UserRepository.INSTANCE.getUserState();
                C0369a c0369a = new C0369a(r.this, null);
                this.f25455a = 1;
                if (i70.i.j(userState, c0369a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: EngagementViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementViewModel$updateRecommendations$1", f = "EngagementViewModel.kt", l = {50, R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25467c;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
        
            if (com.ovolab.asw.consumer2.network.network.controller.ConsentController.updateCustomerConsents$default(r8, null, r10, r14, 1, null) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ec0.r.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public r(ub0.a consentsUseCase) {
        kotlin.jvm.internal.s.i(consentsUseCase, "consentsUseCase");
        this.consentsUseCase = consentsUseCase;
        b0<EngagementUiState> b0VarA = r0.a(new EngagementUiState(false, null, 3, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        f70.k.d(e1.a(this), f70.e1.b(), null, new a(null), 2, null);
    }

    public final p0<EngagementUiState> v() {
        return this.uiState;
    }

    public final void w() {
        f70.k.d(e1.a(this), null, null, new b(null), 3, null);
    }
}
