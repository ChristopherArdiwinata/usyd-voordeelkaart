package nl.kruidvat.customer.app.ui.account;

import ab0.BabyClubJoinState;
import ab0.BabyClubState;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.view.ComponentActivity;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate;
import com.ovolab.asw.consumer2.network.model.user.Child;
import com.ovolab.asw.consumer2.utils.Credentials;
import kotlin.C1424e;
import kotlin.C1434o;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import l30.j0;
import nl.kruidvat.customer.app.ui.account.AccountFragment;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import pc0.z0;
import ra0.AccountPreferencesState;
import ra0.AccountUiState;
import ra0.m1;

/* JADX INFO: compiled from: AccountFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010&¨\u00062²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020,8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0002008\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/account/AccountFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Ll30/j0;", "j0", "i0", "k0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onDestroy", "Lra0/m1;", "a", "Ll30/m;", "J", "()Lra0/m1;", "accountViewModel", "Lab0/n;", "b", "K", "()Lab0/n;", "babyClubViewModel", "Lpc0/z0;", "c", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Lpc0/z0;", "mainViewModel", "Lnl/kruidvat/customer/app/core/c;", "d", "M", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lra0/e1;", "uiState", "Lra0/b1;", "preferencesState", "Lab0/k;", "babyClubState", "Lab0/i;", "babyClubJoinState", "Lna0/h;", "cartState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AccountFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l30.m accountViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m babyClubViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m mainViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.a<Credentials> {
        a(Object obj) {
            super(0, obj, m1.class, "getCredentials", "getCredentials()Lcom/ovolab/asw/consumer2/utils/Credentials;", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Credentials invoke() {
            return ((m1) this.receiver).U();
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a0 implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f52985a;

        public a0(Fragment fragment) {
            this.f52985a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f52985a;
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<j0> {
        b(Object obj) {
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

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b0 implements z30.a<ab0.n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f52986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f52987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f52988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f52989d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f52990e;

        public b0(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f52986a = fragment;
            this.f52987b = aVar;
            this.f52988c = aVar2;
            this.f52989d = aVar3;
            this.f52990e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [ab0.n, androidx.lifecycle.d1] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ab0.n invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f52986a;
            uj0.a aVar = this.f52987b;
            z30.a aVar2 = this.f52988c;
            z30.a aVar3 = this.f52989d;
            z30.a aVar4 = this.f52990e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(ab0.n.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.a<j0> {
        c(Object obj) {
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

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.a<j0> {
        d(Object obj) {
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

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<Child, j0> {
        e(Object obj) {
            super(1, obj, ab0.n.class, "removeChild", "removeChild(Lcom/ovolab/asw/consumer2/network/model/user/Child;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Child child) {
            m(child);
            return j0.f45804a;
        }

        public final void m(Child p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ab0.n) this.receiver).Y(p02);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<j0> {
        f(Object obj) {
            super(0, obj, ab0.n.class, "removePregnancy", "removePregnancy()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).Z();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.a<j0> {
        g(Object obj) {
            super(0, obj, ab0.n.class, "reloadChildren", "reloadChildren()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).X();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.l<Child, j0> {
        h(Object obj) {
            super(1, obj, ab0.n.class, "onEditChild", "onEditChild(Lcom/ovolab/asw/consumer2/network/model/user/Child;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Child child) {
            m(child);
            return j0.f45804a;
        }

        public final void m(Child p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ab0.n) this.receiver).U(p02);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class i extends kotlin.jvm.internal.p implements z30.l<BabyClubState.Pregnancy, j0> {
        i(Object obj) {
            super(1, obj, ab0.n.class, "onEditExpectedChild", "onEditExpectedChild(Lnl/kruidvat/customer/app/ui/babyclub/BabyClubState$Pregnancy;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BabyClubState.Pregnancy pregnancy) {
            m(pregnancy);
            return j0.f45804a;
        }

        public final void m(BabyClubState.Pregnancy p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ab0.n) this.receiver).V(p02);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class j extends kotlin.jvm.internal.p implements z30.l<Child, j0> {
        j(Object obj) {
            super(1, obj, ab0.n.class, "updateChild", "updateChild(Lcom/ovolab/asw/consumer2/network/model/user/Child;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Child child) {
            m(child);
            return j0.f45804a;
        }

        public final void m(Child p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ab0.n) this.receiver).d0(p02);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class k extends kotlin.jvm.internal.p implements z30.a<j0> {
        k(Object obj) {
            super(0, obj, ab0.n.class, "updateExpectedChild", "updateExpectedChild()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).e0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class l extends kotlin.jvm.internal.p implements z30.a<j0> {
        l(Object obj) {
            super(0, obj, ab0.n.class, "updateBornChild", "updateBornChild()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).c0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class m extends kotlin.jvm.internal.p implements z30.a<j0> {
        m(Object obj) {
            super(0, obj, ab0.n.class, "optOutBabyClub", "optOutBabyClub()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((ab0.n) this.receiver).W();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class n extends kotlin.jvm.internal.p implements z30.a<j0> {
        n(Object obj) {
            super(0, obj, m1.class, "submitLoyaltyPoints", "submitLoyaltyPoints()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).k0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class o extends kotlin.jvm.internal.p implements z30.a<j0> {
        o(Object obj) {
            super(0, obj, m1.class, "updatePassword", "updatePassword()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).q0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class p extends kotlin.jvm.internal.p implements z30.a<j0> {
        p(Object obj) {
            super(0, obj, m1.class, "updatePersonalData", "updatePersonalData()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).s0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class q extends kotlin.jvm.internal.p implements z30.a<j0> {
        q(Object obj) {
            super(0, obj, m1.class, "reloadUserData", "reloadUserData()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).i0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class r extends kotlin.jvm.internal.p implements z30.a<j0> {
        r(Object obj) {
            super(0, obj, m1.class, "getSuggestedAddress", "getSuggestedAddress()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).b0();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class s extends kotlin.jvm.internal.p implements z30.a<j0> {
        s(Object obj) {
            super(0, obj, m1.class, "deleteAccount", "deleteAccount()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((m1) this.receiver).P();
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class t extends kotlin.jvm.internal.p implements z30.l<ConsentTemplate, j0> {
        t(Object obj) {
            super(1, obj, m1.class, "toggleConsent", "toggleConsent(Lcom/ovolab/asw/consumer2/network/model/consent/ConsentTemplate;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ConsentTemplate consentTemplate) {
            m(consentTemplate);
            return j0.f45804a;
        }

        public final void m(ConsentTemplate p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((m1) this.receiver).l0(p02);
        }
    }

    /* JADX INFO: compiled from: AccountFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class u extends kotlin.jvm.internal.p implements z30.l<String, j0> {
        u(Object obj) {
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

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class v implements z30.a<androidx.fragment.app.u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f52991a;

        public v(Fragment fragment) {
            this.f52991a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.u invoke() {
            return this.f52991a.requireActivity();
        }
    }

    /* JADX INFO: compiled from: FragmentActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class w implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f52992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f52993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f52994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f52995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f52996e;

        public w(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f52992a = fragment;
            this.f52993b = aVar;
            this.f52994c = aVar2;
            this.f52995d = aVar3;
            this.f52996e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f52992a;
            uj0.a aVar = this.f52993b;
            z30.a aVar2 = this.f52994c;
            z30.a aVar3 = this.f52995d;
            z30.a aVar4 = this.f52996e;
            g1 g1Var = (g1) aVar2.invoke();
            ViewModelStore viewModelStore = g1Var.getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                ComponentActivity componentActivity = g1Var instanceof ComponentActivity ? (ComponentActivity) g1Var : null;
                if (componentActivity != null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    kotlin.jvm.internal.s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
            }
            return dk0.b.c(o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class x implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f52997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f52998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f52999c;

        public x(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f52997a = componentCallbacks;
            this.f52998b = aVar;
            this.f52999c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f52997a;
            return ej0.a.a(componentCallbacks).b(o0.c(nl.kruidvat.customer.app.core.c.class), this.f52998b, this.f52999c);
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class y implements z30.a<Fragment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53000a;

        public y(Fragment fragment) {
            this.f53000a = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f53000a;
        }
    }

    /* JADX INFO: compiled from: FragmentVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class z implements z30.a<m1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f53001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f53002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f53003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f53005e;

        public z(Fragment fragment, uj0.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4) {
            this.f53001a = fragment;
            this.f53002b = aVar;
            this.f53003c = aVar2;
            this.f53004d = aVar3;
            this.f53005e = aVar4;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.d1, ra0.m1] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m1 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            Fragment fragment = this.f53001a;
            uj0.a aVar = this.f53002b;
            z30.a aVar2 = this.f53003c;
            z30.a aVar3 = this.f53004d;
            z30.a aVar4 = this.f53005e;
            ViewModelStore viewModelStore = ((g1) aVar2.invoke()).getViewModelStore();
            if (aVar3 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar3.invoke()) == null) {
                defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.s.h(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
            }
            return dk0.b.c(o0.c(m1.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(fragment), aVar4, 4, null);
        }
    }

    public AccountFragment() {
        y yVar = new y(this);
        l30.q qVar = l30.q.NONE;
        this.accountViewModel = l30.n.a(qVar, new z(this, null, yVar, null, null));
        this.babyClubViewModel = l30.n.a(qVar, new b0(this, null, new a0(this), null, null));
        this.mainViewModel = l30.n.a(qVar, new w(this, null, new v(this), null, null));
        this.urlManager = l30.n.a(l30.q.SYNCHRONIZED, new x(this, null, null));
    }

    private final m1 J() {
        return (m1) this.accountViewModel.getValue();
    }

    private final ab0.n K() {
        return (ab0.n) this.babyClubViewModel.getValue();
    }

    private final z0 L() {
        return (z0) this.mainViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.core.c M() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0660  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 N(final nl.kruidvat.customer.app.ui.account.AccountFragment r61, java.lang.String r62, java.lang.String r63, kotlin.InterfaceC3901q r64, int r65) {
        /*
            Method dump skipped, instruction units count: 1642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.account.AccountFragment.N(nl.kruidvat.customer.app.ui.account.AccountFragment, java.lang.String, java.lang.String, z3.q, int):l30.j0");
    }

    private static final AccountUiState O(InterfaceC3928t5<AccountUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final AccountPreferencesState P(InterfaceC3928t5<AccountPreferencesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final BabyClubState Q(InterfaceC3928t5<BabyClubState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(AccountFragment accountFragment) {
        z0.Y(accountFragment.L(), null, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(AccountFragment accountFragment) {
        accountFragment.J().e0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(AccountFragment accountFragment) {
        accountFragment.j0();
        return j0.f45804a;
    }

    private static final BabyClubJoinState U(InterfaceC3928t5<BabyClubJoinState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(AccountFragment accountFragment) {
        androidx.fragment.app.u activity = accountFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            pe0.b.l(pe0.b.f61408a, mainTabActivity, null, 2, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(AccountFragment accountFragment) {
        accountFragment.i0();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(AccountFragment accountFragment) {
        if (Build.VERSION.SDK_INT >= 26) {
            accountFragment.k0();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(AccountFragment accountFragment) {
        m1 m1VarJ = accountFragment.J();
        Context contextRequireContext = accountFragment.requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
        m1VarJ.o0(contextRequireContext);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(AccountFragment accountFragment) {
        C1434o.e(androidx.navigation.fragment.a.a(accountFragment), nl.kruidvat.voordeelkaart.R.id.myKruidvatFragment);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(AccountFragment accountFragment) {
        C1434o.c(androidx.navigation.fragment.a.a(accountFragment), nl.kruidvat.voordeelkaart.R.id.resetPasswordFragment, null, null, false, 14, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(AccountFragment accountFragment) {
        androidx.fragment.app.u activity = accountFragment.getActivity();
        MainTabActivity mainTabActivity = activity instanceof MainTabActivity ? (MainTabActivity) activity : null;
        if (mainTabActivity != null) {
            MainTabActivity.p1(mainTabActivity, null, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(AccountFragment accountFragment) {
        accountFragment.M().C(accountFragment.getActivity());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(AccountFragment accountFragment) {
        accountFragment.L().I();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(AccountFragment accountFragment, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        nl.kruidvat.customer.app.core.c.y(accountFragment.M(), accountFragment.requireActivity(), url, null, false, 12, null);
        return j0.f45804a;
    }

    private static final na0.h f0(InterfaceC3928t5<? extends na0.h> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(AccountFragment accountFragment) {
        androidx.navigation.fragment.a.a(accountFragment).V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(AccountFragment accountFragment, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        z0.e0(accountFragment.L(), false, 1, null);
        return j0.f45804a;
    }

    private final void i0() {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 33) {
            intent = new Intent("android.settings.APP_LOCALE_SETTINGS");
            androidx.fragment.app.u activity = getActivity();
            intent.setData(Uri.fromParts("package", activity != null ? activity.getPackageName() : null, null));
        } else {
            intent = new Intent("android.settings.LOCALE_SETTINGS");
        }
        startActivity(intent);
    }

    private final void j0() {
        startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    private final void k0() {
        Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").addFlags(268435456).putExtra("android.provider.extra.APP_PACKAGE", requireContext().getPackageName());
        kotlin.jvm.internal.s.h(intentPutExtra, "putExtra(...)");
        startActivity(intentPutExtra);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        Bundle arguments = getArguments();
        final String string = arguments != null ? arguments.getString("custom_action") : null;
        Bundle arguments2 = getArguments();
        final String string2 = arguments2 != null ? arguments2.getString("orderCode") : null;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
        return C1424e.e(new ComposeView(contextRequireContext, null, 0, 6, null), h4.m.c(520093315, true, new z30.p() { // from class: ra0.e
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return AccountFragment.N(this.f65007a, string2, string, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        L().c0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        L().U();
    }
}
