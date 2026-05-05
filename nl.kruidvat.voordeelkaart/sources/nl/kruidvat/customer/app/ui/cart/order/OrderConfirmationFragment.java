package nl.kruidvat.customer.app.ui.cart.order;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import da0.j;
import java.io.FileNotFoundException;
import kb0.OrderConfirmationUiState;
import kb0.p0;
import kb0.u0;
import kotlin.C1424e;
import kotlin.C1873r2;
import kotlin.C1886v1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationFragment;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import pc0.z0;
import t2.x3;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: OrderConfirmationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u001d¨\u0006!²\u0006\f\u0010 \u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/cart/order/OrderConfirmationFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ll30/j0;", "onResume", "Lpc0/z0;", "a", "Ll30/m;", "y", "()Lpc0/z0;", "mainViewModel", "Lkb0/u0;", "b", "z", "()Lkb0/u0;", "orderConfirmationViewModel", "Lnl/kruidvat/customer/app/core/c;", "c", "A", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lkb0/t0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OrderConfirmationFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m mainViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m orderConfirmationViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m urlManager;

    /* JADX INFO: compiled from: OrderConfirmationFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53064a;

        static {
            int[] iArr = new int[kb0.a.values().length];
            try {
                iArr[kb0.a.BECOME_MEMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kb0.a.BENEFITS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kb0.a.NEWSLETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[kb0.a.MEMBER_NEWSLETTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f53064a = iArr;
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53065a;

        public b(Fragment fragment) {
            this.f53065a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f53065a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53069d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53070e;

        public c(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53066a = fragment;
            this.f53067b = aVar;
            this.f53068c = aVar2;
            this.f53069d = aVar3;
            this.f53070e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53066a;
            uj0.a aVar = this.f53067b;
            z30.a aVar2 = this.f53068c;
            z30.a aVar3 = this.f53069d;
            z30.a aVar4 = this.f53070e;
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
            return dk0.b.c(o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53073c;

        public d(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53071a = componentCallbacks;
            this.f53072b = aVar;
            this.f53073c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53071a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53072b, this.f53073c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53074a;

        public e(Fragment fragment) {
            this.f53074a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53074a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<u0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53077c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53078d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53079e;

        public f(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53075a = fragment;
            this.f53076b = aVar;
            this.f53077c = aVar2;
            this.f53078d = aVar3;
            this.f53079e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, kb0.u0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53075a;
            uj0.a aVar = this.f53076b;
            z30.a aVar2 = this.f53077c;
            z30.a aVar3 = this.f53078d;
            z30.a aVar4 = this.f53079e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(u0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public OrderConfirmationFragment() {
        b bVar = new b(this);
        q qVar = q.NONE;
        this.mainViewModel = n.a(qVar, new c(this, null, bVar, null, null));
        this.orderConfirmationViewModel = n.a(qVar, new f(this, null, new e(this), null, null));
        this.urlManager = n.a(q.SYNCHRONIZED, new d(this, null, null));
    }

    private final nl.kruidvat.customer.app.core.c A() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(final OrderConfirmationFragment orderConfirmationFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) throws FileNotFoundException {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1439120186, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderConfirmationFragment.onCreateView.<anonymous>.<anonymous> (OrderConfirmationFragment.kt:41)");
            }
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(orderConfirmationFragment.z().M(), null, null, null, interfaceC3901q, 0, 7);
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            OrderConfirmationUiState orderConfirmationUiStateC = C(interfaceC3928t5C);
            boolean zG = interfaceC3901q.G(orderConfirmationFragment) | interfaceC3901q.G(composeView);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: kb0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return OrderConfirmationFragment.D(this.f43839a, composeView);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            boolean zG2 = interfaceC3901q.G(composeView) | interfaceC3901q.G(orderConfirmationFragment);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: kb0.x
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return OrderConfirmationFragment.E(composeView, orderConfirmationFragment, (a) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            l lVar = (l) objE2;
            boolean zG3 = interfaceC3901q.G(orderConfirmationFragment);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: kb0.y
                    @Override // z30.a
                    public final Object invoke() {
                        return OrderConfirmationFragment.F(this.f43861a);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar2 = (z30.a) objE3;
            boolean zG4 = interfaceC3901q.G(orderConfirmationFragment);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: kb0.z
                    @Override // z30.a
                    public final Object invoke() {
                        return OrderConfirmationFragment.G(this.f43867a);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            p0.n(mVarF, orderConfirmationUiStateC, aVar, lVar, aVar2, (z30.a) objE4, null, interfaceC3901q, 6, 64);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final OrderConfirmationUiState C(InterfaceC3928t5<OrderConfirmationUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(OrderConfirmationFragment orderConfirmationFragment, ComposeView composeView) {
        orderConfirmationFragment.y().c0();
        C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.homeFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.orderConfirmationFragment, true, false, 4, null).a());
        u activity = orderConfirmationFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.l1(true);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(ComposeView composeView, OrderConfirmationFragment orderConfirmationFragment, kb0.a it) {
        s.i(it, "it");
        int i11 = a.f53064a[it.ordinal()];
        if (i11 == 1) {
            C1873r2.a(composeView).L(nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.h.f23727a, null, 2, null), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.orderConfirmationFragment, true, false, 4, null).a());
        } else if (i11 == 2) {
            orderConfirmationFragment.y().d0(false);
        } else if (i11 == 3) {
            u0.Q(orderConfirmationFragment.z(), kb0.l.NEWSLETTER_SUBSCRIPTION, false, 2, null);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            u0.Q(orderConfirmationFragment.z(), kb0.l.OFFERS_SUBSCRIPTION, false, 2, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(OrderConfirmationFragment orderConfirmationFragment) {
        u0.O(orderConfirmationFragment.z(), false, false, 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(OrderConfirmationFragment orderConfirmationFragment) {
        orderConfirmationFragment.A().C(orderConfirmationFragment.getActivity());
        return j0.f45804a;
    }

    private final z0 y() {
        return (z0) this.mainViewModel.getValue();
    }

    private final u0 z() {
        return (u0) this.orderConfirmationViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(1439120186, true, new p() { // from class: kb0.v
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return OrderConfirmationFragment.B(this.f43833a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        y().U();
    }
}
