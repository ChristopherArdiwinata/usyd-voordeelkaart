package nl.kruidvat.customer.app.ui.home;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.C1408o;
import androidx.view.C1418y;
import androidx.view.ComponentActivity;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import bz.GandalfUICMessage;
import com.adyen.threeds2.R;
import com.google.firebase.perf.metrics.Trace;
import com.ovolab.asw.consumer2.network.model.cart.CartModification;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import f70.b2;
import f70.e1;
import f70.o0;
import f70.y0;
import gk0.y;
import i70.f0;
import kk0.CMessagesState;
import kotlin.C1424e;
import kotlin.C1426g;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import l30.v;
import l30.z;
import lc0.h3;
import nc0.HomeUIState;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment;
import nl.kruidvat.customer.app.ui.home.HomeFragment;
import nl.kruidvat.customer.app.ui.home.b;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.utils.n0;
import pc0.z0;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: HomeFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R \u00100\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006H²\u0006\f\u0010C\u001a\u00020B8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020D8\nX\u008a\u0084\u0002²\u0006\u000e\u0010G\u001a\u0004\u0018\u00010F8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/home/HomeFragment;", "Lpa0/d;", "<init>", "()V", "Lnl/kruidvat/customer/app/ui/home/b;", "navigation", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lnl/kruidvat/customer/app/ui/home/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "Lnl/kruidvat/customer/app/ui/home/d;", "b", "Ll30/m;", "G", "()Lnl/kruidvat/customer/app/ui/home/d;", "homeViewModel", "Lpc0/z0;", "c", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "d", "K", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lkk0/b;", "e", "I", "()Lkk0/b;", "messagesViewModel", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "f", "Lz30/l;", "onProductAddedToCart", "", "g", "onPromoBannerLinkClicked", "Lf70/b2;", "h", "Lf70/b2;", "getPermissionJob", "()Lf70/b2;", "setPermissionJob", "(Lf70/b2;)V", "permissionJob", "Landroid/widget/ProgressBar;", "J", "()Landroid/widget/ProgressBar;", "progress", "i", "a", "Lnc0/t0;", "uiState", "Lkk0/a;", "messagesState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class HomeFragment extends pa0.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f54014j = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m homeViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m messagesViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l<Product, j0> onProductAddedToCart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l<String, j0> onPromoBannerLinkClicked;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private b2 permissionJob;

    /* JADX INFO: compiled from: HomeFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeFragment$onProductAddedToCart$1$1$1", f = "HomeFragment.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeightLarge, R.styleable.AppCompatTheme_listPreferredItemHeightSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderEntry f54024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ HomeFragment f54025d;

        /* JADX INFO: compiled from: HomeFragment.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeFragment$onProductAddedToCart$1$1$1$1", f = "HomeFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54026a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ HomeFragment f54027b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ResponseApi<CartModification, y<CartModification>> f54028c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(HomeFragment homeFragment, ResponseApi<CartModification, y<CartModification>> responseApi, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54027b = homeFragment;
                this.f54028c = responseApi;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54027b, this.f54028c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54026a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                n0.a(this.f54027b.J(), false);
                if (!this.f54028c.isSuccessful()) {
                    u activity = this.f54027b.getActivity();
                    String string = this.f54027b.getString(nl.kruidvat.voordeelkaart.R.string.app_name);
                    s.h(string, "getString(...)");
                    String formattedErrorBody = this.f54028c.getFormattedErrorBody();
                    if (formattedErrorBody == null) {
                        formattedErrorBody = "GENERIC ERROR";
                    }
                    nl.kruidvat.customer.utils.b.b(activity, string, formattedErrorBody, nl.kruidvat.voordeelkaart.R.style.AlertDialogStyle);
                } else if (this.f54027b.getActivity() instanceof MainTabActivity) {
                    this.f54027b.H().g0();
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OrderEntry orderEntry, HomeFragment homeFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f54024c = orderEntry;
            this.f54025d = homeFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f54024c, this.f54025d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
        
            if (f70.i.g(r1, r3, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f54023b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r11.f54022a
                com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
                l30.v.b(r12)
                r8 = r11
                goto L5e
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                l30.v.b(r12)
                r8 = r11
                goto L41
            L24:
                l30.v.b(r12)
                nl.kruidvat.customer.app.core.KVApp$a r12 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
                com.ovolab.asw.consumer2.network.network.ApiManager r12 = r12.getApis()
                com.ovolab.asw.consumer2.network.network.controller.CartController r4 = r12.getCartController()
                com.ovolab.asw.consumer2.network.model.order.OrderEntry r5 = r11.f54024c
                r11.f54023b = r3
                r6 = 0
                r7 = 0
                r9 = 6
                r10 = 0
                r8 = r11
                java.lang.Object r12 = com.ovolab.asw.consumer2.network.network.controller.CartController.addToCart$default(r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L41
                goto L5d
            L41:
                com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
                f70.k2 r1 = f70.e1.c()
                nl.kruidvat.customer.app.ui.home.HomeFragment$b$a r3 = new nl.kruidvat.customer.app.ui.home.HomeFragment$b$a
                nl.kruidvat.customer.app.ui.home.HomeFragment r4 = r8.f54025d
                r5 = 0
                r3.<init>(r4, r12, r5)
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r12)
                r8.f54022a = r12
                r8.f54023b = r2
                java.lang.Object r12 = f70.i.g(r1, r3, r11)
                if (r12 != r0) goto L5e
            L5d:
                return r0
            L5e:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.home.HomeFragment.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: HomeFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeFragment$onResume$1", f = "HomeFragment.kt", l = {307}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54029a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return HomeFragment.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54029a;
            if (i11 == 0) {
                v.b(obj);
                this.f54029a = 1;
                if (y0.b(5000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            u activity = HomeFragment.this.getActivity();
            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
            if (mainTabActivity != null) {
                mainTabActivity.m0();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: HomeFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.HomeFragment$onViewCreated$1", f = "HomeFragment.kt", l = {196}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54031a;

        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HomeFragment f54033a;

            a(HomeFragment homeFragment) {
                this.f54033a = homeFragment;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(nl.kruidvat.customer.app.ui.home.b bVar, Continuation<? super j0> continuation) {
                this.f54033a.L(bVar);
                return j0.f45804a;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return HomeFragment.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54031a;
            if (i11 == 0) {
                v.b(obj);
                f0<nl.kruidvat.customer.app.ui.home.b> f0VarO0 = HomeFragment.this.G().O0();
                a aVar = new a(HomeFragment.this);
                this.f54031a = 1;
                if (f0VarO0.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54034a;

        public e(Fragment fragment) {
            this.f54034a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54034a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54039e;

        public f(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54035a = fragment;
            this.f54036b = aVar;
            this.f54037c = aVar2;
            this.f54038d = aVar3;
            this.f54039e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54035a;
            uj0.a aVar = this.f54036b;
            z30.a aVar2 = this.f54037c;
            z30.a aVar3 = this.f54038d;
            z30.a aVar4 = this.f54039e;
            g1 g1Var = (g1) aVar2.invoke();
            ViewModelStore viewModelStore = g1Var.getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                ComponentActivity componentActivity = g1Var instanceof ComponentActivity ? (ComponentActivity) g1Var : null;
                if (componentActivity != null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54042c;

        public g(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54040a = componentCallbacks;
            this.f54041b = aVar;
            this.f54042c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54040a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54041b, this.f54042c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54043a;

        public h(Fragment fragment) {
            this.f54043a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54043a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<nl.kruidvat.customer.app.ui.home.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54048e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54044a = fragment;
            this.f54045b = aVar;
            this.f54046c = aVar2;
            this.f54047d = aVar3;
            this.f54048e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, nl.kruidvat.customer.app.ui.home.d] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.home.d invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54044a;
            uj0.a aVar = this.f54045b;
            z30.a aVar2 = this.f54046c;
            z30.a aVar3 = this.f54047d;
            z30.a aVar4 = this.f54048e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.home.d.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54049a;

        public j(Fragment fragment) {
            this.f54049a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54049a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.a<kk0.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54054e;

        public k(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54050a = fragment;
            this.f54051b = aVar;
            this.f54052c = aVar2;
            this.f54053d = aVar3;
            this.f54054e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, kk0.b] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kk0.b invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54050a;
            uj0.a aVar = this.f54051b;
            z30.a aVar2 = this.f54052c;
            z30.a aVar3 = this.f54053d;
            z30.a aVar4 = this.f54054e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(kk0.b.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public HomeFragment() {
        super(0, 1, null);
        h hVar = new h(this);
        q qVar = q.NONE;
        this.homeViewModel = n.a(qVar, new i(this, null, hVar, null, null));
        this.mainViewModel = n.a(qVar, new f(this, null, new e(this), null, null));
        this.urlManager = n.a(q.SYNCHRONIZED, new g(this, null, null));
        this.messagesViewModel = n.a(qVar, new k(this, null, new j(this), null, null));
        this.onProductAddedToCart = new l() { // from class: nc0.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return HomeFragment.U(this.f52225a, (Product) obj);
            }
        };
        this.onPromoBannerLinkClicked = new l() { // from class: nc0.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return HomeFragment.V(this.f52228a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl.kruidvat.customer.app.ui.home.d G() {
        return (nl.kruidvat.customer.app.ui.home.d) this.homeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 H() {
        return (z0) this.mainViewModel.getValue();
    }

    private final kk0.b I() {
        return (kk0.b) this.messagesViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProgressBar J() {
        s.y("view");
        throw null;
    }

    private final nl.kruidvat.customer.app.core.c K() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void L(nl.kruidvat.customer.app.ui.home.b navigation) {
        if (navigation instanceof b.d) {
            b.d dVar = (b.d) navigation;
            nl.kruidvat.customer.app.core.c.y(K(), requireActivity(), dVar.getUrl(), dVar.getName(), false, 8, null);
            return;
        }
        if (navigation instanceof b.a) {
            G().m1(((b.a) navigation).getProduct());
            return;
        }
        String pageUrlOrAccountId = null;
        if (s.e(navigation, b.g.f54092a)) {
            z0.e0(H(), false, 1, null);
            return;
        }
        if (s.e(navigation, b.p.f54101a)) {
            C1434o.c(androidx.navigation.fragment.a.a(this), nl.kruidvat.voordeelkaart.R.id.registrationFragment, null, null, false, 14, null);
            return;
        }
        if (s.e(navigation, b.c.f54087a)) {
            H().a0(pc0.p.CLUB);
            C1434o.e(androidx.navigation.fragment.a.a(this), nl.kruidvat.voordeelkaart.R.id.myKruidvatFragment);
            return;
        }
        if (navigation instanceof b.h) {
            b.h hVar = (b.h) navigation;
            if (hVar.getUrl().length() > 0) {
                nl.kruidvat.customer.app.core.c.y(K(), requireActivity(), hVar.getUrl(), "Social", false, 8, null);
                return;
            }
            return;
        }
        if (s.e(navigation, b.i.f54094a)) {
            C1426g.d(requireActivity());
            return;
        }
        if (navigation instanceof b.e) {
            C1426g.f(requireActivity(), ((b.e) navigation).getNumber());
            return;
        }
        if (navigation instanceof b.k) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + ((b.k) navigation).getAddress())));
            return;
        }
        if (s.e(navigation, b.j.f54095a)) {
            H().a0(pc0.p.FOLDER);
            C1434o.e(androidx.navigation.fragment.a.a(this), nl.kruidvat.voordeelkaart.R.id.folderFragment);
            return;
        }
        if (s.e(navigation, b.m.f54098a)) {
            String str = (String) KVApp.INSTANCE.a(requireActivity(), aa0.a.OrdersUrl);
            if (str != null) {
                nl.kruidvat.customer.app.core.c.y(K(), requireActivity(), str, null, false, 8, null);
                return;
            }
            return;
        }
        if (navigation instanceof b.f) {
            b.f fVar = (b.f) navigation;
            if (r.V(fVar.getPageUrlOrAccountId(), "/", false, 2, null) || r.V(fVar.getPageUrlOrAccountId(), "http", false, 2, null)) {
                pageUrlOrAccountId = fVar.getPageUrlOrAccountId();
            } else {
                String strJ = KVApp.INSTANCE.get().J(aa0.a.GenericGandalfPageUrl);
                if (strJ != null) {
                    pageUrlOrAccountId = r.P(strJ, "{pageId}", fVar.getPageUrlOrAccountId(), false, 4, null);
                }
            }
            if (pageUrlOrAccountId == null || r.q0(pageUrlOrAccountId)) {
                return;
            }
            C1434o.c(androidx.navigation.fragment.a.a(this), nl.kruidvat.voordeelkaart.R.id.digitalSavingsFragment, DigitalSavingsFragment.INSTANCE.a(pageUrlOrAccountId), null, false, 12, null);
            return;
        }
        if (navigation instanceof b.n) {
            nl.kruidvat.customer.app.core.c.y(K(), requireActivity(), ((b.n) navigation).getOfferNumber(), "PersonalOffer", false, 8, null);
            return;
        }
        if (navigation instanceof b.C0834b) {
            b.C0834b c0834b = (b.C0834b) navigation;
            androidx.navigation.fragment.a.a(this).O(b80.a.INSTANCE.a(c0834b.getCmsId(), c0834b.getIsClub()));
        } else if (!(navigation instanceof b.o)) {
            if (!(navigation instanceof b.l)) {
                throw new NoWhenBranchMatchedException();
            }
            C1434o.c(androidx.navigation.fragment.a.a(this), nl.kruidvat.voordeelkaart.R.id.accountFragment, j7.c.b(z.a("custom_action", "order_details"), z.a("orderCode", ((b.l) navigation).getOrderCode())), null, false, 12, null);
        } else {
            u activity = getActivity();
            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
            if (mainTabActivity != null) {
                mainTabActivity.w1(((b.o) navigation).getParams());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(final HomeFragment homeFragment, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-435571773, i11, -1, "nl.kruidvat.customer.app.ui.home.HomeFragment.onCreateView.<anonymous> (HomeFragment.kt:117)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GandalfHomePageUrl);
                interfaceC3901q.w(objE);
            }
            String str = (String) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = Boolean.valueOf(!(str == null || str.length() == 0));
                interfaceC3901q.w(objE2);
            }
            ((Boolean) objE2).getClass();
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(homeFragment.G().P0(), null, null, null, interfaceC3901q, 0, 7);
            InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(homeFragment.I().y(), null, null, null, interfaceC3901q, 0, 7);
            v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901q, 48, 14);
            a70.c<GandalfUICMessage> cVarB = O(interfaceC3928t5C2).b();
            l<String, j0> lVar = homeFragment.onPromoBannerLinkClicked;
            z0 z0VarH = homeFragment.H();
            u activity = homeFragment.getActivity();
            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
            C1851m0 c1851m0A = androidx.navigation.fragment.a.a(homeFragment);
            nl.kruidvat.customer.app.ui.home.d dVarG = homeFragment.G();
            MainTabActivity mainTabActivity2 = mainTabActivity;
            nl.kruidvat.customer.app.core.c cVarK = homeFragment.K();
            l<Product, j0> lVar2 = homeFragment.onProductAddedToCart;
            boolean zG = interfaceC3901q.G(homeFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new l() { // from class: nc0.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return HomeFragment.P(this.f52233a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            l lVar3 = (l) objE3;
            boolean zG2 = interfaceC3901q.G(homeFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG2 || objE4 == companion.a()) {
                objE4 = new l() { // from class: nc0.g
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return HomeFragment.Q(this.f52236a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            l lVar4 = (l) objE4;
            boolean zG3 = interfaceC3901q.G(homeFragment);
            Object objE5 = interfaceC3901q.E();
            if (zG3 || objE5 == companion.a()) {
                objE5 = new z30.a() { // from class: nc0.h
                    @Override // z30.a
                    public final Object invoke() {
                        return HomeFragment.R(this.f52241a);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            z30.a aVar = (z30.a) objE5;
            boolean zG4 = interfaceC3901q.G(homeFragment);
            Object objE6 = interfaceC3901q.E();
            if (zG4 || objE6 == companion.a()) {
                objE6 = new l() { // from class: nc0.i
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return HomeFragment.S(this.f52249a, (String) obj);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            l lVar5 = (l) objE6;
            boolean zX = interfaceC3901q.X(interfaceC3928t5C);
            Object objE7 = interfaceC3901q.E();
            if (zX || objE7 == companion.a()) {
                objE7 = new z30.a() { // from class: nc0.j
                    @Override // z30.a
                    public final Object invoke() {
                        return HomeFragment.T(interfaceC3928t5C);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            h3.c(mainTabActivity2, c1851m0A, cVarK, dVarG, z0VarH, lVar3, lVar2, lVar4, aVar, lVar5, (z30.a) objE7, cVarB, lVar, interfaceC3901q, 0, GandalfUICMessage.f11447i << 3, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final HomeUIState N(InterfaceC3928t5<HomeUIState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final CMessagesState O(InterfaceC3928t5<CMessagesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(HomeFragment homeFragment, String it) {
        s.i(it, "it");
        z0.e0(homeFragment.H(), false, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Q(HomeFragment homeFragment, String it) {
        s.i(it, "it");
        homeFragment.H().getLoginUseCase().i();
        nl.kruidvat.customer.app.core.c.x(homeFragment.K(), homeFragment.requireActivity(), Uri.parse(it), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(HomeFragment homeFragment) {
        homeFragment.G().D0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(HomeFragment homeFragment, String it) {
        s.i(it, "it");
        C1434o.c(androidx.navigation.fragment.a.a(homeFragment), nl.kruidvat.voordeelkaart.R.id.accountFragment, j7.c.b(z.a("custom_action", "order_details"), z.a("orderCode", it)), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeUIState T(InterfaceC3928t5 interfaceC3928t5) {
        return N(interfaceC3928t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U(HomeFragment homeFragment, Product product) {
        s.i(product, "product");
        String code = product.getCode();
        if (code != null) {
            OrderEntry orderEntry = new OrderEntry(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new Product(null, null, null, null, null, null, null, null, null, null, null, null, code, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4097, -1, -1, -1, -1, 15, null), null, 1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5242881, 4095, null);
            n0.a(homeFragment.J(), true);
            f70.k.d(C1418y.a(homeFragment), e1.b(), null, new b(orderEntry, homeFragment, null), 2, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(HomeFragment homeFragment, String url) {
        s.i(url, "url");
        if (homeFragment.isAdded()) {
            nl.kruidvat.customer.app.core.c.y(homeFragment.K(), homeFragment.requireActivity(), url, null, false, 8, null);
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Trace traceG = hw.e.g("HomeFragment.onCreateView");
        s.i(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        H().c0();
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        ComposeView composeViewE = C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(-435571773, true, new p() { // from class: nc0.e
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return HomeFragment.M(this.f52231a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        traceG.stop();
        return composeViewE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        b2 b2Var = this.permissionJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Trace traceG = hw.e.g("HomeFragment.onResume");
        super.onResume();
        G().E0();
        G().h1();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.permissionJob = f70.k.d(C1418y.a(viewLifecycleOwner), null, null, new c(null), 3, null);
        traceG.stop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        f70.k.d(C1418y.a(viewLifecycleOwner), null, null, new d(null), 3, null);
    }
}
