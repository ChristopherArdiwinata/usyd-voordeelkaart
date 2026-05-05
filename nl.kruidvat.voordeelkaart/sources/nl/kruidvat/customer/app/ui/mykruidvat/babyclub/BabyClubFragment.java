package nl.kruidvat.customer.app.ui.mykruidvat.babyclub;

import ab0.BabyClubJoinState;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.C1408o;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import kc0.a1;
import kotlin.C1424e;
import kotlin.C1873r2;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jg;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.ui.mykruidvat.babyclub.BabyClubFragment;
import o4.k;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import t2.y;
import uc0.MyKvAccountState;
import uc0.e1;
import uc0.g1;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: BabyClubFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u00158\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/babyclub/BabyClubFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lab0/n;", "a", "Ll30/m;", m20.a.f49006c, "()Lab0/n;", "babyClubViewModel", "Lab0/i;", "babyClubJoinState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BabyClubFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m babyClubViewModel = n.b(new z30.a() { // from class: vc0.f
        @Override // z30.a
        public final Object invoke() {
            return BabyClubFragment.C(this.f80511a);
        }
    });

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54518a;

        public a(Fragment fragment) {
            this.f54518a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54518a;
        }
    }

    /* JADX INFO: compiled from: BabyClubFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends p implements l<String, j0> {
        b(Object obj) {
            super(1, obj, ab0.n.class, "checkBirthDate", "checkBirthDate(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String str) {
            ((ab0.n) this.receiver).J(str);
        }
    }

    /* JADX INFO: compiled from: BabyClubFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends p implements z30.a<j0> {
        c(Object obj) {
            super(0, obj, ab0.n.class, "selectBirthDate", "selectBirthDate()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).b0();
        }
    }

    /* JADX INFO: compiled from: BabyClubFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends p implements z30.a<j0> {
        d(Object obj) {
            super(0, obj, ab0.n.class, "reset", "reset()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).a0();
        }
    }

    /* JADX INFO: compiled from: BabyClubFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends p implements z30.a<j0> {
        e(Object obj) {
            super(0, obj, ab0.n.class, "onBabyClubActivated", "onBabyClubActivated()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).T();
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f54519a;

        public f(Fragment fragment) {
            this.f54519a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f54519a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ab0.n C(BabyClubFragment babyClubFragment) {
        ViewModelStore viewModelStore = new a(babyClubFragment).invoke().getViewModelStore();
        CreationExtras defaultViewModelCreationExtras = babyClubFragment.getDefaultViewModelCreationExtras();
        s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
        return (ab0.n) dk0.b.c(o0.c(ab0.n.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(babyClubFragment), null, 4, null);
    }

    private final ab0.n D() {
        return (ab0.n) this.babyClubViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(final BabyClubFragment babyClubFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-322400866, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.babyclub.BabyClubFragment.onCreateView.<anonymous>.<anonymous> (BabyClubFragment.kt:42)");
            }
            ViewModelStore viewModelStore = new f(babyClubFragment).invoke().getViewModelStore();
            CreationExtras defaultViewModelCreationExtras = babyClubFragment.getDefaultViewModelCreationExtras();
            s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(((g1) dk0.b.c(o0.c(g1.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(babyClubFragment), null, 4, null)).O(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(babyClubFragment.D().K(), null, null, null, interfaceC3901q, 0, 7);
            final InterfaceC3928t5 interfaceC3928t5B = v8.a.b(C1408o.a(KVApp.INSTANCE.get().getUser()), null, null, null, null, interfaceC3901q, 48, 14);
            C3238b7.f(x3.f(o4.m.INSTANCE, 0.0f, 1, null), h4.m.e(605982042, true, new z30.p() { // from class: vc0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return BabyClubFragment.H(composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(-1273258769, true, new q() { // from class: vc0.h
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BabyClubFragment.J(interfaceC3928t5C, babyClubFragment, composeView, interfaceC3928t5B, interfaceC3928t5C2, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306422, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final BabyClubJoinState F(InterfaceC3928t5<BabyClubJoinState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final User G(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(605982042, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.babyclub.BabyClubFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BabyClubFragment.kt:50)");
            }
            boolean zG = interfaceC3901q.G(composeView);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: vc0.i
                    @Override // z30.a
                    public final Object invoke() {
                        return BabyClubFragment.I(composeView);
                    }
                };
                interfaceC3901q.w(objE);
            }
            jg.b(false, false, true, null, null, (z30.a) objE, interfaceC3901q, 390, 26);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(InterfaceC3928t5 interfaceC3928t5, BabyClubFragment babyClubFragment, final ComposeView composeView, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(innerPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1273258769, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.babyclub.BabyClubFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (BabyClubFragment.kt:58)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarL = e3.l(companion, innerPadding);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarL);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            y yVar = y.f70889a;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            if (((Boolean) interfaceC3848i2.getValue()).booleanValue()) {
                interfaceC3901q.Y(695965210);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == companion3.a()) {
                    objE2 = new z30.a() { // from class: vc0.j
                        @Override // z30.a
                        public final Object invoke() {
                            return BabyClubFragment.K(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.a aVar = (z30.a) objE2;
                Object objE3 = interfaceC3901q.E();
                if (objE3 == companion3.a()) {
                    objE3 = new z30.a() { // from class: vc0.k
                        @Override // z30.a
                        public final Object invoke() {
                            return BabyClubFragment.L();
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                interfaceC3901q2 = interfaceC3901q;
                vb0.k.i(null, aVar, (z30.a) objE3, interfaceC3901q2, 432, 1);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(693263405);
            }
            interfaceC3901q2.R();
            o4.m mVarI = v2.i(companion, v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null);
            User userG = G(interfaceC3928t52);
            MyKvAccountState myKvAccountState = (MyKvAccountState) interfaceC3928t5.getValue();
            BabyClubJoinState babyClubJoinStateF = F(interfaceC3928t53);
            a1 joinBabyClubFormStepUseCase = babyClubFragment.D().getJoinBabyClubFormStepUseCase();
            ab0.n nVarD = babyClubFragment.D();
            boolean zG = interfaceC3901q2.G(nVarD);
            Object objE4 = interfaceC3901q2.E();
            if (zG || objE4 == companion3.a()) {
                objE4 = new b(nVarD);
                interfaceC3901q2.w(objE4);
            }
            g40.g gVar = (g40.g) objE4;
            ab0.n nVarD2 = babyClubFragment.D();
            boolean zG2 = interfaceC3901q2.G(nVarD2);
            Object objE5 = interfaceC3901q2.E();
            if (zG2 || objE5 == companion3.a()) {
                objE5 = new c(nVarD2);
                interfaceC3901q2.w(objE5);
            }
            g40.g gVar2 = (g40.g) objE5;
            ab0.n nVarD3 = babyClubFragment.D();
            boolean zG3 = interfaceC3901q2.G(nVarD3);
            Object objE6 = interfaceC3901q2.E();
            if (zG3 || objE6 == companion3.a()) {
                objE6 = new d(nVarD3);
                interfaceC3901q2.w(objE6);
            }
            g40.g gVar3 = (g40.g) objE6;
            ab0.n nVarD4 = babyClubFragment.D();
            boolean zG4 = interfaceC3901q2.G(nVarD4);
            Object objE7 = interfaceC3901q2.E();
            if (zG4 || objE7 == companion3.a()) {
                objE7 = new e(nVarD4);
                interfaceC3901q2.w(objE7);
            }
            z30.a aVar2 = (z30.a) gVar2;
            z30.a aVar3 = (z30.a) gVar3;
            z30.a aVar4 = (z30.a) ((g40.g) objE7);
            l lVar = (l) gVar;
            boolean zG5 = interfaceC3901q2.G(composeView);
            Object objE8 = interfaceC3901q2.E();
            if (zG5 || objE8 == companion3.a()) {
                objE8 = new z30.a() { // from class: vc0.l
                    @Override // z30.a
                    public final Object invoke() {
                        return BabyClubFragment.M(composeView);
                    }
                };
                interfaceC3901q2.w(objE8);
            }
            z30.a aVar5 = (z30.a) objE8;
            Object objE9 = interfaceC3901q2.E();
            if (objE9 == companion3.a()) {
                objE9 = new z30.a() { // from class: vc0.m
                    @Override // z30.a
                    public final Object invoke() {
                        return BabyClubFragment.N();
                    }
                };
                interfaceC3901q2.w(objE9);
            }
            e1.N(mVarI, userG, babyClubJoinStateF, true, myKvAccountState, joinBabyClubFormStepUseCase, aVar2, aVar3, aVar4, lVar, aVar5, null, (z30.a) objE9, null, interfaceC3901q, 3072, 384, 10240);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(InterfaceC3848i2 interfaceC3848i2) {
        interfaceC3848i2.setValue(Boolean.FALSE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(ComposeView composeView) {
        C1873r2.a(composeView).O(nl.kruidvat.customer.app.ui.mykruidvat.babyclub.a.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N() {
        return j0.f45804a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(-322400866, true, new z30.p() { // from class: vc0.e
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return BabyClubFragment.E(this.f80509a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
