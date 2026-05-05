package nl.kruidvat.customer.app.ui.mykruidvat;

import aa0.p2;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.fragment.app.u0;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC1410q;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import b80.a;
import com.adyen.threeds2.R;
import com.google.firebase.perf.metrics.Trace;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import fc0.BecomeMemberState;
import fc0.h0;
import fc0.y0;
import ha0.AccountBannerCarouselComponent;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1851m0;
import kotlin.C1873r2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.q;
import nl.kruidvat.customer.app.model.Shop4NopType;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatFragment;
import nl.kruidvat.customer.app.ui.mykruidvat.a;
import nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopFragment;
import pc0.z0;
import uc0.AccountOffersState;
import uc0.g1;
import x60.r;

/* JADX INFO: compiled from: MyKruidvatFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010$¨\u0006,²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/MyKruidvatFragment;", "Lpa0/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Ll30/j0;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Luc0/g1;", "b", "Ll30/m;", m20.a.f49005b, "()Luc0/g1;", "myKvViewModel", "Lpc0/z0;", "c", "R", "()Lpc0/z0;", "mainViewModel", "Lfc0/h0;", "d", "Q", "()Lfc0/h0;", "becomeMemberViewModel", "Lnl/kruidvat/customer/app/core/c;", "e", "T", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "", "showScanCardDialog", "Lfc0/e0;", "becomeMemberUiState", "Luc0/a;", "accountOffersState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MyKruidvatFragment extends pa0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m myKvViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m mainViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m becomeMemberViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f54489a;

        static {
            int[] iArr = new int[p2.values().length];
            try {
                iArr[p2.EXTRA_KORTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p2.BABYVORDEEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f54489a = iArr;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<j0> {
        b(Object obj) {
            super(0, obj, g1.class, "checkLoyaltyPoints", "checkLoyaltyPoints()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((g1) this.receiver).E();
        }
    }

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<String, j0> {
        c(Object obj) {
            super(1, obj, h0.class, "attachPhysicalCard", "attachPhysicalCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String p02) {
            s.i(p02, "p0");
            ((h0) this.receiver).H(p02);
        }
    }

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<y0, j0> {
        d(Object obj) {
            super(1, obj, h0.class, "updateEnrollment", "updateEnrollment(Lnl/kruidvat/customer/app/ui/enrollment/RequestState;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(y0 y0Var) {
            m(y0Var);
            return j0.f45804a;
        }

        public final void m(y0 p02) {
            s.i(p02, "p0");
            ((h0) this.receiver).M(p02);
        }
    }

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<String, j0> {
        e(Object obj) {
            super(1, obj, h0.class, "attachPhysicalCard", "attachPhysicalCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String p02) {
            s.i(p02, "p0");
            ((h0) this.receiver).H(p02);
        }
    }

    /* JADX INFO: compiled from: MyKruidvatFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<j0> {
        f(Object obj) {
            super(0, obj, h0.class, "clearErrors", "clearErrors()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).J();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54490a;

        public g(Fragment fragment) {
            this.f54490a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u invoke() {
            return this.f54490a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54495e;

        public h(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54491a = fragment;
            this.f54492b = aVar;
            this.f54493c = aVar2;
            this.f54494d = aVar3;
            this.f54495e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54491a;
            uj0.a aVar = this.f54492b;
            z30.a aVar2 = this.f54493c;
            z30.a aVar3 = this.f54494d;
            z30.a aVar4 = this.f54495e;
            androidx.view.g1 g1Var = (androidx.view.g1) aVar2.invoke();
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
    public static final class i implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54498c;

        public i(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54496a = componentCallbacks;
            this.f54497b = aVar;
            this.f54498c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54496a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f54497b, this.f54498c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54499a;

        public j(Fragment fragment) {
            this.f54499a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54499a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.a<g1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f54504e;

        public k(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f54500a = fragment;
            this.f54501b = aVar;
            this.f54502c = aVar2;
            this.f54503d = aVar3;
            this.f54504e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, uc0.g1] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f54500a;
            uj0.a aVar = this.f54501b;
            z30.a aVar2 = this.f54502c;
            z30.a aVar3 = this.f54503d;
            z30.a aVar4 = this.f54504e;
            ViewModelStore viewModelStore = ((androidx.view.g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(g1.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {2, 2, 0})
    public static final class l extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f54505b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment) {
            super(0);
            this.f54505b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54505b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {2, 2, 0})
    public static final class m extends kotlin.jvm.internal.u implements z30.a<androidx.view.g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f54506b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(z30.a aVar) {
            super(0);
            this.f54506b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.view.g1 invoke() {
            return (androidx.view.g1) this.f54506b.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {2, 2, 0})
    public static final class n extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f54507b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(l30.m mVar) {
            super(0);
            this.f54507b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return u0.c(this.f54507b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {2, 2, 0})
    public static final class o extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f54508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f54509c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(z30.a aVar, l30.m mVar) {
            super(0);
            this.f54508b = aVar;
            this.f54509c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f54508b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            androidx.view.g1 g1VarC = u0.c(this.f54509c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {2, 2, 0})
    public static final class p extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f54510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f54511c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Fragment fragment, l30.m mVar) {
            super(0);
            this.f54510b = fragment;
            this.f54511c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            androidx.view.g1 g1VarC = u0.c(this.f54511c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return (interfaceC1410q == null || (defaultViewModelProviderFactory = interfaceC1410q.getDefaultViewModelProviderFactory()) == null) ? this.f54510b.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public MyKruidvatFragment() {
        super(0, 1, null);
        j jVar = new j(this);
        q qVar = q.NONE;
        this.myKvViewModel = l30.n.a(qVar, new k(this, null, jVar, null, null));
        this.mainViewModel = l30.n.a(qVar, new h(this, null, new g(this), null, null));
        l30.m mVarA = l30.n.a(qVar, new m(new l(this)));
        this.becomeMemberViewModel = u0.b(this, o0.c(h0.class), new n(mVarA), new o(null, mVarA), new p(this, mVarA));
        this.urlManager = l30.n.a(q.SYNCHRONIZED, new i(this, null, null));
    }

    private final h0 Q() {
        return (h0) this.becomeMemberViewModel.getValue();
    }

    private final z0 R() {
        return (z0) this.mainViewModel.getValue();
    }

    private final g1 S() {
        return (g1) this.myKvViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c T() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 U(final nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatFragment r34, final androidx.compose.ui.platform.ComposeView r35, kotlin.InterfaceC3901q r36, int r37) {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatFragment.U(nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatFragment, androidx.compose.ui.platform.ComposeView, z3.q, int):l30.j0");
    }

    private static final boolean V(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(ComposeView composeView, MyKruidvatFragment myKruidvatFragment, String url) {
        s.i(url, "url");
        if (r.V(url, "cmsitem://", false, 2, null)) {
            C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.c(url));
        } else {
            nl.kruidvat.customer.app.core.c.y(myKruidvatFragment.T(), myKruidvatFragment.requireActivity(), url, null, false, 12, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(ComposeView composeView) {
        C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.d());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(ComposeView composeView) {
        C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(ComposeView composeView) {
        C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.e());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(InterfaceC3848i2 interfaceC3848i2) {
        h0(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(MyKruidvatFragment myKruidvatFragment, String uid) {
        s.i(uid, "uid");
        myKruidvatFragment.S().S(uid);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(MyKruidvatFragment myKruidvatFragment, final ComposeView composeView, String url) {
        s.i(url, "url");
        nl.kruidvat.customer.app.core.c.u(myKruidvatFragment.T(), myKruidvatFragment.getActivity(), url, null, new z30.l() { // from class: uc0.u
            @Override // z30.l
            public final Object invoke(Object obj) {
                return MyKruidvatFragment.d0(composeView, (p2) obj);
            }
        }, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(ComposeView composeView, p2 page) {
        s.i(page, "page");
        int i11 = a.f54489a[page.ordinal()];
        if (i11 == 1) {
            C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.d());
        } else if (i11 == 2) {
            C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE.a());
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.registrationFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(MyKruidvatFragment myKruidvatFragment, Product it) {
        s.i(it, "it");
        u activity = myKruidvatFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.t1(it);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(ComposeView composeView, Shop4NopType shop4NopType) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.shop4nopFragment, Shop4NopFragment.INSTANCE.a(shop4NopType), null, false, 12, null);
        return j0.f45804a;
    }

    private static final void h0(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(MyKruidvatFragment myKruidvatFragment, String str) {
        u activity = myKruidvatFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            mainTabActivity.e1(str);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(MyKruidvatFragment myKruidvatFragment) {
        myKruidvatFragment.S().R();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(MyKruidvatFragment myKruidvatFragment, String str, String str2, int i11, String creativeSlotPrefix, String str3, d80.b trackingType) {
        s.i(creativeSlotPrefix, "creativeSlotPrefix");
        s.i(trackingType, "trackingType");
        myKruidvatFragment.S().T(str, str2, i11, creativeSlotPrefix, str3, trackingType);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(MyKruidvatFragment myKruidvatFragment) {
        z0.e0(myKruidvatFragment.R(), false, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(MyKruidvatFragment myKruidvatFragment, InterfaceC3848i2 interfaceC3848i2) {
        h0(interfaceC3848i2, false);
        myKruidvatFragment.Q().I();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(MyKruidvatFragment myKruidvatFragment, InterfaceC3848i2 interfaceC3848i2) {
        h0(interfaceC3848i2, false);
        myKruidvatFragment.Q().I();
        return j0.f45804a;
    }

    private static final BecomeMemberState o0(InterfaceC3928t5<BecomeMemberState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final AccountOffersState p0(InterfaceC3928t5<AccountOffersState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.accountFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(MyKruidvatFragment myKruidvatFragment, String offerId) {
        s.i(offerId, "offerId");
        myKruidvatFragment.S().D(offerId);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(MyKruidvatFragment myKruidvatFragment, String offerId) {
        s.i(offerId, "offerId");
        myKruidvatFragment.S().G(offerId);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(MyKruidvatFragment myKruidvatFragment, ComposeView composeView, String uuid, boolean z11) {
        s.i(uuid, "uuid");
        GandalfComponent gandalfComponentM = myKruidvatFragment.S().M(uuid);
        if (gandalfComponentM != null) {
            if (gandalfComponentM instanceof GandalfAccountPersonalOffersComponent) {
                myKruidvatFragment.S().F();
                C1851m0 c1851m0A = C1873r2.a(composeView);
                a.Companion companion = b80.a.INSTANCE;
                String gandalfCategoryOffersComponentId = ((GandalfAccountPersonalOffersComponent) gandalfComponentM).getGandalfCategoryOffersComponentId();
                c1851m0A.O(companion.a(gandalfCategoryOffersComponentId != null ? gandalfCategoryOffersComponentId : "", z11));
            } else if (gandalfComponentM instanceof AccountBannerCarouselComponent) {
                C1851m0 c1851m0A2 = C1873r2.a(composeView);
                a.Companion companion2 = nl.kruidvat.customer.app.ui.mykruidvat.a.INSTANCE;
                String uid = gandalfComponentM.getUid();
                c1851m0A2.O(companion2.b(uid != null ? uid : ""));
            }
        }
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Trace traceG = hw.e.g("AccountFragment.onCreateView");
        s.i(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        R().c0();
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(827630266, true, new z30.p() { // from class: uc0.h
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return MyKruidvatFragment.U(this.f75790a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        traceG.stop();
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }
}
