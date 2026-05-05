package nl.kruidvat.customer.app.ui.account.mycard;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import da0.j;
import fc0.BecomeMemberState;
import fc0.h0;
import fc0.y0;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.C1873r2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.q;
import nl.kruidvat.customer.app.ui.account.mycard.MyCardFragment;
import nl.kruidvat.customer.app.ui.account.mycard.a;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import o4.m;
import z30.l;
import za0.s0;

/* JADX INFO: compiled from: MyCardFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/account/mycard/MyCardFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ll30/j0;", "onResume", "Lnl/kruidvat/customer/app/ui/account/mycard/a;", "a", "Ll30/m;", "z", "()Lnl/kruidvat/customer/app/ui/account/mycard/a;", "myCardViewModel", "Lfc0/h0;", "b", "y", "()Lfc0/h0;", "becomeMemberViewModel", "Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "myCardUiState", "Lfc0/e0;", "becomeMemberUiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MyCardFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m myCardViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m becomeMemberViewModel;

    /* JADX INFO: compiled from: MyCardFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.a<j0> {
        a(Object obj) {
            super(0, obj, nl.kruidvat.customer.app.ui.account.mycard.a.class, "updateUser", "updateUser()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((nl.kruidvat.customer.app.ui.account.mycard.a) this.receiver).N();
        }
    }

    /* JADX INFO: compiled from: MyCardFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends p implements l<String, j0> {
        b(Object obj) {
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

    /* JADX INFO: compiled from: MyCardFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends p implements l<y0, j0> {
        c(Object obj) {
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

    /* JADX INFO: compiled from: MyCardFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends p implements l<String, j0> {
        d(Object obj) {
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

    /* JADX INFO: compiled from: MyCardFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends p implements z30.a<j0> {
        e(Object obj) {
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

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53008a;

        public f(Fragment fragment) {
            this.f53008a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53008a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.a<nl.kruidvat.customer.app.ui.account.mycard.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53013e;

        public g(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53009a = fragment;
            this.f53010b = aVar;
            this.f53011c = aVar2;
            this.f53012d = aVar3;
            this.f53013e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, nl.kruidvat.customer.app.ui.account.mycard.a] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.account.mycard.a invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53009a;
            uj0.a aVar = this.f53010b;
            z30.a aVar2 = this.f53011c;
            z30.a aVar3 = this.f53012d;
            z30.a aVar4 = this.f53013e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(nl.kruidvat.customer.app.ui.account.mycard.a.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53014a;

        public h(Fragment fragment) {
            this.f53014a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53014a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.a<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53019e;

        public i(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53015a = fragment;
            this.f53016b = aVar;
            this.f53017c = aVar2;
            this.f53018d = aVar3;
            this.f53019e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, fc0.h0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53015a;
            uj0.a aVar = this.f53016b;
            z30.a aVar2 = this.f53017c;
            z30.a aVar3 = this.f53018d;
            z30.a aVar4 = this.f53019e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(h0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public MyCardFragment() {
        f fVar = new f(this);
        q qVar = q.NONE;
        this.myCardViewModel = n.a(qVar, new g(this, null, fVar, null, null));
        this.becomeMemberViewModel = n.a(qVar, new i(this, null, new h(this), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(final MyCardFragment myCardFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(946104745, i11, -1, "nl.kruidvat.customer.app.ui.account.mycard.MyCardFragment.onCreateView.<anonymous>.<anonymous> (MyCardFragment.kt:33)");
            }
            InterfaceC3928t5 interfaceC3928t5B = C3837g5.b(myCardFragment.z().L(), null, interfaceC3901q, 0, 1);
            InterfaceC3928t5 interfaceC3928t5B2 = C3837g5.b(myCardFragment.y().K(), null, interfaceC3901q, 0, 1);
            m.Companion companion = o4.m.INSTANCE;
            a.MyCardUiState myCardUiStateB = B(interfaceC3928t5B);
            BecomeMemberState becomeMemberStateC = C(interfaceC3928t5B2);
            nl.kruidvat.customer.app.ui.account.mycard.a aVarZ = myCardFragment.z();
            boolean zG = interfaceC3901q.G(aVarZ);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(aVarZ);
                interfaceC3901q.w(objE);
            }
            g40.g gVar = (g40.g) objE;
            h0 h0VarY = myCardFragment.y();
            boolean zG2 = interfaceC3901q.G(h0VarY);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new b(h0VarY);
                interfaceC3901q.w(objE2);
            }
            g40.g gVar2 = (g40.g) objE2;
            h0 h0VarY2 = myCardFragment.y();
            boolean zG3 = interfaceC3901q.G(h0VarY2);
            Object objE3 = interfaceC3901q.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new c(h0VarY2);
                interfaceC3901q.w(objE3);
            }
            g40.g gVar3 = (g40.g) objE3;
            h0 h0VarY3 = myCardFragment.y();
            boolean zG4 = interfaceC3901q.G(h0VarY3);
            Object objE4 = interfaceC3901q.E();
            if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new d(h0VarY3);
                interfaceC3901q.w(objE4);
            }
            g40.g gVar4 = (g40.g) objE4;
            h0 h0VarY4 = myCardFragment.y();
            boolean zG5 = interfaceC3901q.G(h0VarY4);
            Object objE5 = interfaceC3901q.E();
            if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new e(h0VarY4);
                interfaceC3901q.w(objE5);
            }
            g40.g gVar5 = (g40.g) objE5;
            boolean zG6 = interfaceC3901q.G(composeView);
            Object objE6 = interfaceC3901q.E();
            if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                objE6 = new z30.a() { // from class: ya0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return MyCardFragment.E(composeView);
                    }
                };
                interfaceC3901q.w(objE6);
            }
            z30.a aVar = (z30.a) objE6;
            boolean zG7 = interfaceC3901q.G(composeView);
            Object objE7 = interfaceC3901q.E();
            if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                objE7 = new z30.a() { // from class: ya0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return MyCardFragment.F(composeView);
                    }
                };
                interfaceC3901q.w(objE7);
            }
            z30.a aVar2 = (z30.a) objE7;
            boolean zG8 = interfaceC3901q.G(composeView);
            Object objE8 = interfaceC3901q.E();
            if (zG8 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                objE8 = new z30.a() { // from class: ya0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return MyCardFragment.G(composeView);
                    }
                };
                interfaceC3901q.w(objE8);
            }
            z30.a aVar3 = (z30.a) objE8;
            boolean zG9 = interfaceC3901q.G(myCardFragment);
            Object objE9 = interfaceC3901q.E();
            if (zG9 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                objE9 = new z30.a() { // from class: ya0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return MyCardFragment.D(this.f90216a);
                    }
                };
                interfaceC3901q.w(objE9);
            }
            s0.k(companion, myCardUiStateB, becomeMemberStateC, aVar, aVar2, aVar3, (z30.a) objE9, false, true, (z30.a) gVar, (l) gVar2, (l) gVar3, (l) gVar4, (z30.a) gVar5, interfaceC3901q, 113246214, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final a.MyCardUiState B(InterfaceC3928t5<a.MyCardUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final BecomeMemberState C(InterfaceC3928t5<BecomeMemberState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(MyCardFragment myCardFragment) {
        nl.kruidvat.customer.app.ui.account.mycard.a aVarZ = myCardFragment.z();
        u uVarRequireActivity = myCardFragment.requireActivity();
        s.h(uVarRequireActivity, "requireActivity(...)");
        aVarZ.H(uVarRequireActivity);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.action_MyCardFragment_to_MyKruidvatFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(ComposeView composeView) {
        C1434o.c(C1873r2.a(composeView), nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.g.f23725a, null, 2, null), null, false, 12, null);
        return j0.f45804a;
    }

    private final h0 y() {
        return (h0) this.becomeMemberViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.ui.account.mycard.a z() {
        return (nl.kruidvat.customer.app.ui.account.mycard.a) this.myCardViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(946104745, true, new z30.p() { // from class: ya0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return MyCardFragment.A(this.f90211a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        z().N();
    }
}
