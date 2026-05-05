package za0;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import d90.b;
import fc0.BecomeMemberState;
import kotlin.C3812d1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.ui.account.mycard.a;

/* JADX INFO: compiled from: MyCardScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aÏ\u0001\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u000e\u0010\u0019\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lnl/kruidvat/customer/app/ui/account/mycard/a$a;", "myCardUiState", "Lfc0/e0;", "becomeMemberUiState", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "navigateToMyKv", "navigateToBecomeMember", "addCardToWallet", "", "isModal", "enableCardScanner", "onUpdateUser", "Lkotlin/Function1;", "", "onScanDone", "Lfc0/y0;", "onChangeEnrollment", "onCardAdded", "onClearScanErrors", "k", "(Lo4/m;Lnl/kruidvat/customer/app/ui/account/mycard/a$a;Lfc0/e0;Lz30/a;Lz30/a;Lz30/a;Lz30/a;ZZLz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz3/q;III)V", "showClubUSPDialog", "showScanCardDialog", "updateUser", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s0 {

    /* JADX INFO: compiled from: MyCardScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardScreenKt$MyCardScreen$3$1", f = "MyCardScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92437a;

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
            if (this.f92437a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.KVCardPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyCardScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.account.mycard.composable.MyCardScreenKt$MyCardScreen$4$1", f = "MyCardScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f92439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f92440c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z30.a<l30.j0> aVar, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f92439b = aVar;
            this.f92440c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f92439b, this.f92440c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f92438a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (s0.o(this.f92440c)) {
                this.f92439b.invoke();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"za0/s0$c", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Float f92441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f92442b;

        public c(Float f11, Activity activity) {
            this.f92441a = f11;
            this.f92442b = activity;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            Float f11 = this.f92441a;
            if (f11 != null) {
                f11.floatValue();
                WindowManager.LayoutParams attributes = this.f92442b.getWindow().getAttributes();
                attributes.screenBrightness = this.f92441a.floatValue();
                this.f92442b.getWindow().setAttributes(attributes);
            }
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"za0/s0$d", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f92443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f92444b;

        public d(LifecycleOwner lifecycleOwner, InterfaceC1415v interfaceC1415v) {
            this.f92443a = lifecycleOwner;
            this.f92444b = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f92443a.getLifecycle().d(this.f92444b);
        }
    }

    private static final void A(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r38, final nl.kruidvat.customer.app.ui.account.mycard.a.MyCardUiState r39, final fc0.BecomeMemberState r40, final z30.a<l30.j0> r41, final z30.a<l30.j0> r42, final z30.a<l30.j0> r43, final z30.a<l30.j0> r44, boolean r45, boolean r46, final z30.a<l30.j0> r47, final z30.l<? super java.lang.String, l30.j0> r48, final z30.l<? super fc0.y0, l30.j0> r49, final z30.l<? super java.lang.String, l30.j0> r50, final z30.a<l30.j0> r51, kotlin.InterfaceC3901q r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instruction units count: 1283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za0.s0.k(o4.m, nl.kruidvat.customer.app.ui.account.mycard.a$a, fc0.e0, z30.a, z30.a, z30.a, z30.a, boolean, boolean, z30.a, z30.l, z30.l, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 l(Activity activity, C3812d1 DisposableEffect) {
        Window window;
        WindowManager.LayoutParams attributes;
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        Float fValueOf = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Float.valueOf(attributes.screenBrightness);
        if (activity != null) {
            WindowManager.LayoutParams attributes2 = activity.getWindow().getAttributes();
            attributes2.screenBrightness = 1.0f;
            activity.getWindow().setAttributes(attributes2);
        }
        return new c(fValueOf, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 m(LifecycleOwner lifecycleOwner, final z30.a aVar, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        InterfaceC1415v interfaceC1415v = new InterfaceC1415v() { // from class: za0.r0
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner2, Lifecycle.a aVar2) {
                s0.n(aVar, lifecycleOwner2, aVar2);
            }
        };
        lifecycleOwner.getLifecycle().a(interfaceC1415v);
        return new d(lifecycleOwner, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(z30.a aVar, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(lifecycleOwner, "<unused var>");
        kotlin.jvm.internal.s.i(event, "event");
        if (event == Lifecycle.a.ON_RESUME) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void p(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3848i2 interfaceC3848i2) {
        A(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(InterfaceC3848i2 interfaceC3848i2) {
        y(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        A(interfaceC3848i2, false);
        aVar.invoke();
        p(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(z30.a aVar, boolean z11, z30.a aVar2, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        A(interfaceC3848i2, false);
        aVar.invoke();
        p(interfaceC3848i22, true);
        if (z11) {
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        A(interfaceC3848i2, false);
        aVar.invoke();
        p(interfaceC3848i22, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(o4.m mVar, a.MyCardUiState myCardUiState, BecomeMemberState becomeMemberState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, boolean z11, boolean z12, z30.a aVar5, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        k(mVar, myCardUiState, becomeMemberState, aVar, aVar2, aVar3, aVar4, z11, z12, aVar5, lVar, lVar2, lVar3, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    private static final boolean x(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void y(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean z(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }
}
