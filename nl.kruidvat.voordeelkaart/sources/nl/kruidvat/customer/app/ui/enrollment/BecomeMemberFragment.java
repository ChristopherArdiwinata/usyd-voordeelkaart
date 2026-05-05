package nl.kruidvat.customer.app.ui.enrollment;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import da0.j;
import fc0.BecomeMemberState;
import fc0.d0;
import fc0.h0;
import fc0.y0;
import kotlin.C1424e;
import kotlin.C1851m0;
import kotlin.C1873r2;
import kotlin.C1886v1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.q;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import sd0.e0;

/* JADX INFO: compiled from: BecomeMemberFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/enrollment/BecomeMemberFragment;", "Lpa0/d;", "<init>", "()V", "Lda0/j;", "origin", "destination", "Le9/m0;", "navController", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lda0/j;Lda0/j;Le9/m0;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lnl/kruidvat/customer/app/core/c;", "b", "Ll30/m;", "C", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "c", "a", "Lfc0/e0;", "state", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BecomeMemberFragment extends pa0.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f53219d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f53220e = "destination";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/app/ui/enrollment/BecomeMemberFragment$a;", "", "<init>", "()V", "Lda0/j;", "origin", "destination", "Landroid/os/Bundle;", "a", "(Lda0/j;Lda0/j;)Landroid/os/Bundle;", "", "ARGS_ORIGIN", "Ljava/lang/String;", "ARGS_DESTINATION", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, da0.j jVar, da0.j jVar2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                jVar = null;
            }
            if ((i11 & 2) != 0) {
                jVar2 = null;
            }
            return companion.a(jVar, jVar2);
        }

        public final Bundle a(da0.j origin, da0.j destination) {
            Bundle bundle = new Bundle();
            if (origin != null) {
                bundle.putParcelable("origin", origin);
            }
            if (destination != null) {
                bundle.putParcelable(BecomeMemberFragment.f53220e, destination);
            }
            return bundle;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends p implements z30.l<y0, j0> {
        b(Object obj) {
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

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends p implements z30.l<y0, j0> {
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

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends p implements z30.a<j0> {
        d(Object obj) {
            super(0, obj, h0.class, "updateOffers", "updateOffers()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).O();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends p implements z30.a<j0> {
        e(Object obj) {
            super(0, obj, h0.class, "updateTerms", "updateTerms()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).Q();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends p implements z30.a<j0> {
        f(Object obj) {
            super(0, obj, h0.class, "requestCard", "requestCard()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).L();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends p implements z30.l<String, j0> {
        g(Object obj) {
            super(1, obj, h0.class, "attachCard", "attachCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String p02) {
            s.i(p02, "p0");
            ((h0) this.receiver).G(p02);
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends p implements z30.a<j0> {
        h(Object obj) {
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

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class i extends p implements z30.a<j0> {
        i(Object obj) {
            super(0, obj, h0.class, "updateOffers", "updateOffers()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).O();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class j extends p implements z30.a<j0> {
        j(Object obj) {
            super(0, obj, h0.class, "updateTerms", "updateTerms()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).Q();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class k extends p implements z30.a<j0> {
        k(Object obj) {
            super(0, obj, h0.class, "requestCard", "requestCard()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((h0) this.receiver).L();
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class l extends p implements z30.l<String, j0> {
        l(Object obj) {
            super(1, obj, h0.class, "attachCard", "attachCard(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(String str) {
            m(str);
            return j0.f45804a;
        }

        public final void m(String p02) {
            s.i(p02, "p0");
            ((h0) this.receiver).G(p02);
        }
    }

    /* JADX INFO: compiled from: BecomeMemberFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class m extends p implements z30.a<j0> {
        m(Object obj) {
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
    public static final class n implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53222a;

        public n(Fragment fragment) {
            this.f53222a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53222a;
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f53223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53225c;

        public o(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f53223a = componentCallbacks;
            this.f53224b = aVar;
            this.f53225c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f53223a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f53224b, this.f53225c);
        }
    }

    public BecomeMemberFragment() {
        super(0, 1, null);
        this.urlManager = l30.n.a(q.SYNCHRONIZED, new o(this, null, null));
    }

    private final nl.kruidvat.customer.app.core.c C() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(final BecomeMemberFragment becomeMemberFragment, final ComposeView composeView, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(779738498, i11, -1, "nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment.onCreateView.<anonymous>.<anonymous> (BecomeMemberFragment.kt:37)");
            }
            ViewModelStore viewModelStore = new n(becomeMemberFragment).invoke().getViewModelStore();
            CreationExtras defaultViewModelCreationExtras = becomeMemberFragment.getDefaultViewModelCreationExtras();
            s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            h0 h0Var = (h0) dk0.b.c(o0.c(h0.class), viewModelStore, null, defaultViewModelCreationExtras, null, ej0.a.a(becomeMemberFragment), null, 4, null);
            InterfaceC3928t5 interfaceC3928t5C = v8.a.c(h0Var.K(), null, null, null, interfaceC3901q, 0, 7);
            Bundle arguments = becomeMemberFragment.getArguments();
            final da0.j jVar = arguments != null ? (da0.j) arguments.getParcelable("origin") : null;
            Bundle arguments2 = becomeMemberFragment.getArguments();
            final da0.j jVar2 = arguments2 != null ? (da0.j) arguments2.getParcelable(f53220e) : null;
            if (s.e(jVar, j.i.f23729a)) {
                interfaceC3901q.Y(2006871591);
                BecomeMemberState becomeMemberStateE = E(interfaceC3928t5C);
                boolean zG = interfaceC3901q.G(h0Var);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new b(h0Var);
                    interfaceC3901q.w(objE);
                }
                g40.g gVar = (g40.g) objE;
                boolean zG2 = interfaceC3901q.G(h0Var);
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new i(h0Var);
                    interfaceC3901q.w(objE2);
                }
                g40.g gVar2 = (g40.g) objE2;
                boolean zG3 = interfaceC3901q.G(h0Var);
                Object objE3 = interfaceC3901q.E();
                if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new j(h0Var);
                    interfaceC3901q.w(objE3);
                }
                g40.g gVar3 = (g40.g) objE3;
                boolean zG4 = interfaceC3901q.G(h0Var);
                Object objE4 = interfaceC3901q.E();
                if (zG4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new k(h0Var);
                    interfaceC3901q.w(objE4);
                }
                g40.g gVar4 = (g40.g) objE4;
                boolean zG5 = interfaceC3901q.G(h0Var);
                Object objE5 = interfaceC3901q.E();
                if (zG5 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new l(h0Var);
                    interfaceC3901q.w(objE5);
                }
                g40.g gVar5 = (g40.g) objE5;
                boolean zG6 = interfaceC3901q.G(h0Var);
                Object objE6 = interfaceC3901q.E();
                if (zG6 || objE6 == InterfaceC3901q.INSTANCE.a()) {
                    objE6 = new m(h0Var);
                    interfaceC3901q.w(objE6);
                }
                g40.g gVar6 = (g40.g) objE6;
                z30.l lVar = (z30.l) gVar;
                z30.l lVar2 = (z30.l) gVar5;
                z30.a aVar = (z30.a) gVar4;
                z30.a aVar2 = (z30.a) gVar2;
                z30.a aVar3 = (z30.a) gVar3;
                boolean zG7 = interfaceC3901q.G(composeView);
                Object objE7 = interfaceC3901q.E();
                if (zG7 || objE7 == InterfaceC3901q.INSTANCE.a()) {
                    objE7 = new z30.a() { // from class: fc0.b
                        @Override // z30.a
                        public final Object invoke() {
                            return BecomeMemberFragment.I(composeView);
                        }
                    };
                    interfaceC3901q.w(objE7);
                }
                z30.a aVar4 = (z30.a) objE7;
                boolean zG8 = interfaceC3901q.G(becomeMemberFragment) | interfaceC3901q.X(jVar) | interfaceC3901q.X(jVar2) | interfaceC3901q.G(composeView);
                Object objE8 = interfaceC3901q.E();
                if (zG8 || objE8 == InterfaceC3901q.INSTANCE.a()) {
                    objE8 = new z30.a() { // from class: fc0.c
                        @Override // z30.a
                        public final Object invoke() {
                            return BecomeMemberFragment.J(this.f29632a, jVar, jVar2, composeView);
                        }
                    };
                    interfaceC3901q.w(objE8);
                }
                z30.a aVar5 = (z30.a) objE8;
                boolean zG9 = interfaceC3901q.G(becomeMemberFragment);
                Object objE9 = interfaceC3901q.E();
                if (zG9 || objE9 == InterfaceC3901q.INSTANCE.a()) {
                    objE9 = new z30.l() { // from class: fc0.d
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return BecomeMemberFragment.K(this.f29640a, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE9);
                }
                e0.u(null, becomeMemberStateE, lVar, lVar2, aVar, aVar2, aVar3, aVar4, aVar5, (z30.l) objE9, (z30.a) gVar6, interfaceC3901q, 0, 0, 1);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(2008013569);
                BecomeMemberState becomeMemberStateE2 = E(interfaceC3928t5C);
                boolean z11 = jVar2 instanceof j.b;
                String strB = s5.f.b(z11 ? nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_withbabyclub_title : nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_title, interfaceC3901q, 0);
                String strB2 = s5.f.b(z11 ? nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_withbabyclub_description : nl.kruidvat.voordeelkaart.R.string.enrollment_become_member_description, interfaceC3901q, 0);
                boolean z12 = !(jVar instanceof j.h);
                boolean zG10 = interfaceC3901q.G(h0Var);
                Object objE10 = interfaceC3901q.E();
                if (zG10 || objE10 == InterfaceC3901q.INSTANCE.a()) {
                    objE10 = new c(h0Var);
                    interfaceC3901q.w(objE10);
                }
                g40.g gVar7 = (g40.g) objE10;
                boolean zG11 = interfaceC3901q.G(h0Var);
                Object objE11 = interfaceC3901q.E();
                if (zG11 || objE11 == InterfaceC3901q.INSTANCE.a()) {
                    objE11 = new d(h0Var);
                    interfaceC3901q.w(objE11);
                }
                g40.g gVar8 = (g40.g) objE11;
                boolean zG12 = interfaceC3901q.G(h0Var);
                Object objE12 = interfaceC3901q.E();
                if (zG12 || objE12 == InterfaceC3901q.INSTANCE.a()) {
                    objE12 = new e(h0Var);
                    interfaceC3901q.w(objE12);
                }
                g40.g gVar9 = (g40.g) objE12;
                boolean zG13 = interfaceC3901q.G(h0Var);
                Object objE13 = interfaceC3901q.E();
                if (zG13 || objE13 == InterfaceC3901q.INSTANCE.a()) {
                    objE13 = new f(h0Var);
                    interfaceC3901q.w(objE13);
                }
                g40.g gVar10 = (g40.g) objE13;
                boolean zG14 = interfaceC3901q.G(h0Var);
                Object objE14 = interfaceC3901q.E();
                if (zG14 || objE14 == InterfaceC3901q.INSTANCE.a()) {
                    objE14 = new g(h0Var);
                    interfaceC3901q.w(objE14);
                }
                g40.g gVar11 = (g40.g) objE14;
                boolean zG15 = interfaceC3901q.G(h0Var);
                Object objE15 = interfaceC3901q.E();
                if (zG15 || objE15 == InterfaceC3901q.INSTANCE.a()) {
                    objE15 = new h(h0Var);
                    interfaceC3901q.w(objE15);
                }
                g40.g gVar12 = (g40.g) objE15;
                z30.l lVar3 = (z30.l) gVar7;
                z30.l lVar4 = (z30.l) gVar11;
                z30.a aVar6 = (z30.a) gVar10;
                z30.a aVar7 = (z30.a) gVar8;
                z30.a aVar8 = (z30.a) gVar9;
                boolean zG16 = interfaceC3901q.G(composeView);
                Object objE16 = interfaceC3901q.E();
                if (zG16 || objE16 == InterfaceC3901q.INSTANCE.a()) {
                    objE16 = new z30.a() { // from class: fc0.e
                        @Override // z30.a
                        public final Object invoke() {
                            return BecomeMemberFragment.F(composeView);
                        }
                    };
                    interfaceC3901q.w(objE16);
                }
                z30.a aVar9 = (z30.a) objE16;
                boolean zG17 = interfaceC3901q.G(becomeMemberFragment) | interfaceC3901q.X(jVar) | interfaceC3901q.X(jVar2) | interfaceC3901q.G(composeView);
                Object objE17 = interfaceC3901q.E();
                if (zG17 || objE17 == InterfaceC3901q.INSTANCE.a()) {
                    objE17 = new z30.a() { // from class: fc0.f
                        @Override // z30.a
                        public final Object invoke() {
                            return BecomeMemberFragment.G(this.f29659a, jVar, jVar2, composeView);
                        }
                    };
                    interfaceC3901q.w(objE17);
                }
                z30.a aVar10 = (z30.a) objE17;
                boolean zG18 = interfaceC3901q.G(becomeMemberFragment);
                Object objE18 = interfaceC3901q.E();
                if (zG18 || objE18 == InterfaceC3901q.INSTANCE.a()) {
                    objE18 = new z30.l() { // from class: fc0.g
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return BecomeMemberFragment.H(this.f29667a, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE18);
                }
                d0.w(null, becomeMemberStateE2, strB, strB2, z12, false, lVar3, lVar4, aVar6, aVar7, aVar8, aVar9, aVar10, (z30.l) objE18, (z30.a) gVar12, interfaceC3901q, 0, 0, 33);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final BecomeMemberState E(InterfaceC3928t5<BecomeMemberState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(BecomeMemberFragment becomeMemberFragment, da0.j jVar, da0.j jVar2, ComposeView composeView) {
        becomeMemberFragment.L(jVar, jVar2, C1873r2.a(composeView));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(BecomeMemberFragment becomeMemberFragment, String it) {
        s.i(it, "it");
        nl.kruidvat.customer.app.core.c.y(becomeMemberFragment.C(), becomeMemberFragment.getActivity(), it, null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(ComposeView composeView) {
        C1873r2.a(composeView).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(BecomeMemberFragment becomeMemberFragment, da0.j jVar, da0.j jVar2, ComposeView composeView) {
        becomeMemberFragment.L(jVar, jVar2, C1873r2.a(composeView));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(BecomeMemberFragment becomeMemberFragment, String it) {
        s.i(it, "it");
        nl.kruidvat.customer.app.core.c.y(becomeMemberFragment.C(), becomeMemberFragment.getActivity(), it, null, false, 12, null);
        return j0.f45804a;
    }

    private final void L(da0.j origin, da0.j destination, C1851m0 navController) {
        if (origin instanceof j.c) {
            navController.W(nl.kruidvat.voordeelkaart.R.id.cartFragment, false);
            u activity = getActivity();
            MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
            if (mainTabActivity != null) {
                MainTabActivity.d1(mainTabActivity, null, 1, null);
                return;
            }
            return;
        }
        if (origin instanceof j.d) {
            navController.W(nl.kruidvat.voordeelkaart.R.id.homeFragment, false);
            return;
        }
        if (origin instanceof j.h) {
            u activity2 = getActivity();
            MainTabActivity mainTabActivity2 = activity2 instanceof MainTabActivity ? (MainTabActivity) activity2 : null;
            if (mainTabActivity2 != null) {
                mainTabActivity2.l1(true);
                return;
            }
            return;
        }
        if (origin instanceof j.g) {
            navController.O(a.INSTANCE.a());
            return;
        }
        if (origin instanceof j.i) {
            navController.W(nl.kruidvat.voordeelkaart.R.id.productDetailFragment, false);
            return;
        }
        if (origin instanceof j.a) {
            navController.L(nl.kruidvat.voordeelkaart.R.id.myKruidvatFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.accountFragment, true, false, 4, null).a());
            return;
        }
        if (origin instanceof j.e) {
            navController.V();
        } else if (destination instanceof j.b) {
            navController.L(nl.kruidvat.voordeelkaart.R.id.babyClubFragment, j7.c.a(), C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.accountFragment, false, false, 4, null).a());
        } else {
            navController.V();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        Context contextRequireContext = requireContext();
        s.h(contextRequireContext, "requireContext(...)");
        final ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        C1424e.e(composeView, h4.m.c(779738498, true, new z30.p() { // from class: fc0.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return BecomeMemberFragment.D(this.f29625a, composeView, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }
}
