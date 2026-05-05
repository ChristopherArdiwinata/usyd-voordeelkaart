package yb0;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import d90.b;
import kc0.FormUIState;
import kotlin.C1424e;
import kotlin.C3042h7;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n2.v2;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import v4.r1;
import yb0.n;

/* JADX INFO: compiled from: ChangePasswordDialogFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006.²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Lyb0/e;", "Landroidx/fragment/app/o;", "", "token", "Lkotlin/Function0;", "Ll30/j0;", "onRepeatChangePasswordFlow", "Lkotlin/Function1;", "", "onGoToLogin", "<init>", "(Ljava/lang/String;Lz30/a;Lz30/l;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "a", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "b", "Lz30/a;", "getOnRepeatChangePasswordFlow", "()Lz30/a;", "c", "Lz30/l;", "y", "()Lz30/l;", "Lyb0/n;", "d", "Ll30/m;", "z", "()Lyb0/n;", "viewModel", "Lyb0/n$a;", "uiState", "Lkc0/b1;", "formUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String token;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onRepeatChangePasswordFlow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Boolean, l30.j0> onGoToLogin;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m viewModel;

    /* JADX INFO: compiled from: ChangePasswordDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordDialogFragment$onCreateView$1$1$1$1", f = "ChangePasswordDialogFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90274a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90274a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.ChangePasswordPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ChangePasswordDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordDialogFragment$onCreateView$1$1$2$1$1", f = "ChangePasswordDialogFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90275a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<n.ChangePasswordUiState> f90277c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3928t5<n.ChangePasswordUiState> interfaceC3928t5, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f90277c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new b(this.f90277c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90275a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (kotlin.jvm.internal.s.e(e.B(this.f90277c).getPasswordChanged(), kotlin.coroutines.jvm.internal.b.a(true))) {
                e.this.y().invoke(kotlin.coroutines.jvm.internal.b.a(true));
                e.this.dismiss();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {2, 2, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f90278b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f90278b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f90278b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {2, 2, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.a<g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f90279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z30.a aVar) {
            super(0);
            this.f90279b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            return (g1) this.f90279b.invoke();
        }
    }

    /* JADX INFO: renamed from: yb0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {2, 2, 0})
    public static final class C1322e extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f90280b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1322e(l30.m mVar) {
            super(0);
            this.f90280b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return androidx.fragment.app.u0.c(this.f90280b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {2, 2, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f90281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f90282c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(z30.a aVar, l30.m mVar) {
            super(0);
            this.f90281b = aVar;
            this.f90282c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f90281b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            g1 g1VarC = androidx.fragment.app.u0.c(this.f90282c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 2, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f90283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f90284c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, l30.m mVar) {
            super(0);
            this.f90283b = fragment;
            this.f90284c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            g1 g1VarC = androidx.fragment.app.u0.c(this.f90284c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return (interfaceC1410q == null || (defaultViewModelProviderFactory = interfaceC1410q.getDefaultViewModelProviderFactory()) == null) ? this.f90283b.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(String token, z30.a<l30.j0> onRepeatChangePasswordFlow, z30.l<? super Boolean, l30.j0> onGoToLogin) {
        kotlin.jvm.internal.s.i(token, "token");
        kotlin.jvm.internal.s.i(onRepeatChangePasswordFlow, "onRepeatChangePasswordFlow");
        kotlin.jvm.internal.s.i(onGoToLogin, "onGoToLogin");
        this.token = token;
        this.onRepeatChangePasswordFlow = onRepeatChangePasswordFlow;
        this.onGoToLogin = onGoToLogin;
        l30.m mVarA = l30.n.a(l30.q.NONE, new d(new c(this)));
        this.viewModel = androidx.fragment.app.u0.b(this, kotlin.jvm.internal.o0.c(n.class), new C1322e(mVarA), new f(null, mVarA), new g(this, mVarA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(final e eVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(15771617, i11, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordDialogFragment.onCreateView.<anonymous>.<anonymous> (ChangePasswordDialogFragment.kt:50)");
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(eVar.z().z(), null, null, null, interfaceC3901q, 0, 7);
            C3238b7.f(x3.f(o4.m.INSTANCE, 0.0f, 1, null), q.f90356a.b(), null, null, null, 0, 0L, 0L, null, h4.m.e(-1716521870, true, new z30.q() { // from class: yb0.b
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.C(interfaceC3928t5C, eVar, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306422, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n.ChangePasswordUiState B(InterfaceC3928t5<n.ChangePasswordUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(InterfaceC3928t5 interfaceC3928t5, final e eVar, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1716521870, i12, -1, "nl.kruidvat.customer.app.ui.credentials.reset.ChangePasswordDialogFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (ChangePasswordDialogFragment.kt:63)");
            }
            Boolean boolD = B(interfaceC3928t5).getPasswordChanged();
            boolean zX = interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.G(eVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = eVar.new b(interfaceC3928t5, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(boolD, (z30.p) objE, interfaceC3901q, 0);
            Boolean boolG = B(interfaceC3928t5).getIsTokenExpired();
            if (boolG == null || kotlin.jvm.internal.s.e(boolG, Boolean.FALSE)) {
                interfaceC3901q.Y(-1021983097);
                InterfaceC3928t5 interfaceC3928t5C = v8.a.c(eVar.z().getFormUseCase().l(), null, null, null, interfaceC3901q, 0, 7);
                m.Companion companion = o4.m.INSTANCE;
                o4.m mVarF = x3.f(companion, 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                t2.y yVar = t2.y.f70889a;
                float f11 = 16;
                m.l(v2.i(e3.q(x3.f(n2.j.d(companion, ce0.a.c(), null, 2, null), 0.0f, 1, null), l6.i.j(f11), l6.i.j(innerPadding.getTop() + l6.i.j(f11)), l6.i.j(f11), l6.i.j(f11)), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), B(interfaceC3928t5).getTitle(), eVar.z().getFormUseCase(), B(interfaceC3928t5).c(), interfaceC3901q, 0, 0);
                interfaceC3901q.y();
                if (B(interfaceC3928t5).getIsLoading() || D(interfaceC3928t5C).getIsLoading()) {
                    interfaceC3901q.Y(-1020823015);
                    C3042h7.b(n2.j.d(x3.f(companion, 0.0f, 1, null), r1.n(r1.INSTANCE.i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0L, 0.0f, 0.0f, interfaceC3901q, 6, 14);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(-1024649872);
                    interfaceC3901q.R();
                }
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1020439452);
                float f12 = 16;
                o4.m mVarD = n2.j.d(e3.q(o4.m.INSTANCE, l6.i.j(f12), l6.i.j(innerPadding.getTop() + l6.i.j(32)), l6.i.j(f12), l6.i.j(f12)), ce0.a.c(), null, 2, null);
                boolean zG = interfaceC3901q.G(eVar);
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: yb0.c
                        @Override // z30.a
                        public final Object invoke() {
                            return e.E(this.f90265a);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.a aVar = (z30.a) objE2;
                boolean zG2 = interfaceC3901q.G(eVar);
                Object objE3 = interfaceC3901q.E();
                if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: yb0.d
                        @Override // z30.a
                        public final Object invoke() {
                            return e.F(this.f90268a);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                u.b(mVarD, aVar, (z30.a) objE3, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final FormUIState D(InterfaceC3928t5<FormUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(e eVar) {
        eVar.onRepeatChangePasswordFlow.invoke();
        eVar.dismiss();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(e eVar) {
        eVar.onGoToLogin.invoke(Boolean.FALSE);
        eVar.dismiss();
        return l30.j0.f45804a;
    }

    private final n z() {
        return (n) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.o
    public int getTheme() {
        return nl.kruidvat.voordeelkaart.R.style.DialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        setCancelable(false);
        z().B(this.token);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(15771617, true, new z30.p() { // from class: yb0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return e.A(this.f90260a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    public final z30.l<Boolean, l30.j0> y() {
        return this.onGoToLogin;
    }
}
