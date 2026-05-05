package com.adyen.checkout.dropin.internal.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u0;
import androidx.view.C1418y;
import androidx.view.InterfaceC1410q;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.dropin.internal.ui.d;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.dropin.internal.ui.n;
import com.adyen.checkout.dropin.internal.ui.y;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import java.util.Arrays;
import java.util.Locale;
import jg.PreselectedStoredState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.t0;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 A2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0003J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0003J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010\u0013R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/z;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Ll30/j0;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "B", "()Z", "onDestroyView", "b0", "X", "V", "d0", "Lkg/u;", "storedPaymentMethodModel", "n0", "(Lkg/u;)V", "Lcom/adyen/checkout/dropin/internal/ui/d;", "buttonState", "m0", "(Lcom/adyen/checkout/dropin/internal/ui/d;)V", "pending", "f0", "(Z)V", "c0", "Ldf/m;", "componentError", "U", "(Ldf/m;)V", "j0", "", "paymentMethodName", "g0", "(Ljava/lang/String;Lkg/u;)V", "e0", "Lcom/adyen/checkout/dropin/internal/ui/a0;", "d", "Ll30/m;", "T", "()Lcom/adyen/checkout/dropin/internal/ui/a0;", "storedPaymentViewModel", "Lfg/k;", "e", "Lfg/k;", "_binding", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "f", m20.a.f49005b, "()Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "R", "()Lfg/k;", "binding", "g", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z extends com.adyen.checkout.dropin.internal.ui.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m storedPaymentViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private fg.k _binding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m storedPaymentMethod;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f13777h = {o0.h(new f0(z.class, "storedPaymentMethod", "getStoredPaymentMethod()Lcom/adyen/checkout/components/core/StoredPaymentMethod;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.z$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/z$a;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "Lcom/adyen/checkout/dropin/internal/ui/z;", "a", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Lcom/adyen/checkout/dropin/internal/ui/z;", "", "STORED_PAYMENT_KEY", "Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z a(StoredPaymentMethod storedPaymentMethod) {
            kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
            z zVar = new z();
            Bundle bundle = new Bundle();
            bundle.putParcelable("STORED_PAYMENT", storedPaymentMethod);
            zVar.setArguments(bundle);
            return zVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<j0> {
        b(Object obj) {
            super(0, obj, f.a.class, "onRedirect", "onRedirect()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((f.a) this.receiver).p();
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.PreselectedStoredPaymentMethodFragment$observeEvents$1", f = "PreselectedStoredPaymentMethodFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/y;", "event", "Ll30/j0;", "<anonymous>", "(Lcom/adyen/checkout/dropin/internal/ui/y;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<y, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13782b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(y yVar, Continuation<? super j0> continuation) {
            return ((c) create(yVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = z.this.new c(continuation);
            cVar.f13782b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13781a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            y yVar = (y) this.f13782b;
            if (yVar instanceof y.d) {
                z.this.A().k(z.this.S(), true);
            } else if (yVar instanceof y.ShowConfirmationPopup) {
                y.ShowConfirmationPopup showConfirmationPopup = (y.ShowConfirmationPopup) yVar;
                z.this.g0(showConfirmationPopup.getPaymentMethodName(), showConfirmationPopup.getStoredPaymentMethodModel());
            } else if (yVar instanceof y.RequestPaymentsCall) {
                z.this.A().i(((y.RequestPaymentsCall) yVar).a());
            } else if (yVar instanceof y.ShowError) {
                z.this.U(((y.ShowError) yVar).getComponentError());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.PreselectedStoredPaymentMethodFragment$observeState$1", f = "PreselectedStoredPaymentMethodFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljg/p0;", "state", "Ll30/j0;", "<anonymous>", "(Ljg/p0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<PreselectedStoredState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13785b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PreselectedStoredState preselectedStoredState, Continuation<? super j0> continuation) {
            return ((d) create(preselectedStoredState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = z.this.new d(continuation);
            dVar.f13785b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13784a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            PreselectedStoredState preselectedStoredState = (PreselectedStoredState) this.f13785b;
            z zVar = z.this;
            sf.a aVar = sf.a.VERBOSE;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = zVar.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "state: " + preselectedStoredState, null);
            }
            z.this.n0(preselectedStoredState.getStoredPaymentMethodModel());
            z.this.m0(preselectedStoredState.getButtonState());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyArguments.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0002\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/adyen/checkout/dropin/internal/util/LazyArgumentsKt$argumentDelegate$1", "Llg/b;", "argumentsFactory", "Lg40/l;", "prop", "Ll30/m;", "a", "(Ljava/lang/Object;Lg40/l;)Ll30/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements lg.b<Fragment, StoredPaymentMethod> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13788b;

        /* JADX INFO: compiled from: LazyArguments.kt */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"A", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class a extends kotlin.jvm.internal.u implements z30.a<StoredPaymentMethod> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f13789b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f13790c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Fragment f13791d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, String str, Fragment fragment) {
                super(0);
                this.f13789b = obj;
                this.f13790c = str;
                this.f13791d = fragment;
            }

            @Override // z30.a
            public final StoredPaymentMethod invoke() {
                Bundle arguments = this.f13791d.getArguments();
                Object obj = arguments != null ? arguments.get(this.f13790c) : null;
                if (obj != null) {
                    return (StoredPaymentMethod) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.adyen.checkout.components.core.StoredPaymentMethod");
            }
        }

        public e(String str, Fragment fragment) {
            this.f13787a = str;
            this.f13788b = fragment;
        }

        @Override // lg.b
        public l30.m<StoredPaymentMethod> a(Fragment argumentsFactory, g40.l<?> prop) {
            kotlin.jvm.internal.s.i(prop, "prop");
            return l30.n.b(new a(argumentsFactory, this.f13787a, this.f13788b));
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 9, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13792b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f13792b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f13792b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {1, 9, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.a<g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13793b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(z30.a aVar) {
            super(0);
            this.f13793b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            return (g1) this.f13793b.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f13794b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(l30.m mVar) {
            super(0);
            this.f13794b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return u0.c(this.f13794b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13796c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(z30.a aVar, l30.m mVar) {
            super(0);
            this.f13795b = aVar;
            this.f13796c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13795b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            g1 g1VarC = u0.c(this.f13796c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    /* JADX INFO: compiled from: PreselectedStoredPaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: compiled from: ViewModelExt.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/adyen/checkout/dropin/internal/ui/z$j$a", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements ViewModelProvider.Factory {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z f13798b;

            public a(z zVar) {
                this.f13798b = zVar;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends d1> T c(Class<T> modelClass) {
                kotlin.jvm.internal.s.i(modelClass, "modelClass");
                return new a0(this.f13798b.S(), this.f13798b.z().M());
            }
        }

        j() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            return new a(z.this);
        }
    }

    public z() {
        j jVar = new j();
        l30.m mVarA = l30.n.a(l30.q.NONE, new g(new f(this)));
        this.storedPaymentViewModel = u0.b(this, o0.c(a0.class), new h(mVarA), new i(null, mVarA), jVar);
        this.storedPaymentMethod = new e("STORED_PAYMENT", this).a(this, f13777h[0]);
    }

    private final fg.k R() {
        fg.k kVar = this._binding;
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoredPaymentMethod S() {
        return (StoredPaymentMethod) this.storedPaymentMethod.getValue();
    }

    private final a0 T() {
        return (a0) this.storedPaymentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(df.m componentError) {
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = z.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, componentError.a(), null);
        }
        f.a aVarA = A();
        String string = getString(kl.h.f44852f);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        aVarA.s(null, string, componentError.a(), true);
    }

    private final void V() {
        DropInBottomSheetToolbar dropInBottomSheetToolbar = R().f30394b;
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.z.W(this.f42123a, view);
            }
        });
        dropInBottomSheetToolbar.setMode(jg.o.CLOSE_BUTTON);
        dropInBottomSheetToolbar.setTitle(getString(eg.l.f26458o));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(z this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.e0();
    }

    private final void X() {
        boolean isRemovingStoredPaymentMethodsEnabled = z().M().getIsRemovingStoredPaymentMethodsEnabled();
        R().f30398f.f30413d.setDragLocked(!isRemovingStoredPaymentMethodsEnabled);
        if (isRemovingStoredPaymentMethodsEnabled) {
            R().f30398f.f30412c.setOnClickListener(new View.OnClickListener() { // from class: jg.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.adyen.checkout.dropin.internal.ui.z.Y(this.f42125a, view);
                }
            });
        }
        R().f30396d.setOnClickListener(new View.OnClickListener() { // from class: jg.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.z.Z(this.f42127a, view);
            }
        });
        R().f30395c.setOnClickListener(new View.OnClickListener() { // from class: jg.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.z.a0(this.f42129a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(z this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(z this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.T().y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(z this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.A().w();
    }

    private final void b0() {
        try {
        } catch (CheckoutException e11) {
            e = e11;
        }
        try {
            hg.a.b(this, S(), z().getCheckoutConfiguration(), z().L(), T(), z().getAnalyticsManager(), new b(A()));
        } catch (CheckoutException e12) {
            e = e12;
            U(new df.m(e));
        }
    }

    private final void c0() {
        i70.g gVarP = i70.i.P(T().u(), new c(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner));
    }

    private final void d0() {
        i70.g gVarP = i70.i.P(T().w(), new d(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner));
    }

    private final boolean e0() {
        A().u();
        return true;
    }

    private final void f0(boolean pending) {
        MaterialButton payButton = R().f30396d;
        kotlin.jvm.internal.s.h(payButton, "payButton");
        payButton.setVisibility(!pending ? 0 : 8);
        if (pending) {
            R().f30397e.h();
        } else {
            R().f30397e.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(String paymentMethodName, kg.u storedPaymentMethodModel) {
        b.a aVar = new b.a(requireContext());
        t0 t0Var = t0.f45130a;
        String string = getResources().getString(eg.l.f26463t);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{paymentMethodName}, 1));
        kotlin.jvm.internal.s.h(str, "format(...)");
        b.a aVarJ = aVar.q(str).j(eg.l.f26462s, new DialogInterface.OnClickListener() { // from class: jg.l0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.z.h0(dialogInterface, i11);
            }
        });
        rl.h hVar = rl.h.f65999a;
        Amount amount = z().M().getAmount();
        Locale shopperLocale = z().M().getShopperLocale();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
        b.a aVarN = aVarJ.n(rl.h.b(hVar, amount, shopperLocale, contextRequireContext, 0, 0, 0, 56, null), new DialogInterface.OnClickListener() { // from class: jg.m0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.z.i0(this.f42131a, dialogInterface, i11);
            }
        });
        Context context = R().getRoot().getContext();
        kotlin.jvm.internal.s.h(context, "getContext(...)");
        aVarN.i(kg.v.a(storedPaymentMethodModel, context).getPopUpMessage());
        aVarN.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(z this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.T().z();
    }

    private final void j0() {
        new b.a(requireContext()).p(eg.l.f26455l).h(eg.l.f26461r).m(eg.l.f26454k, new DialogInterface.OnClickListener() { // from class: jg.n0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.z.k0(this.f42134a, dialogInterface, i11);
            }
        }).j(eg.l.f26453j, new DialogInterface.OnClickListener() { // from class: jg.o0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.z.l0(this.f42135a, dialogInterface, i11);
            }
        }).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(z this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.A().t(new StoredPaymentMethod(null, null, null, null, null, null, this$0.S().getId(), null, null, null, null, null, null, 8127, null));
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(z this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.R().f30398f.getRoot().j();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(com.adyen.checkout.dropin.internal.ui.d buttonState) {
        f0(buttonState instanceof d.b);
        if (buttonState instanceof d.ContinueButton) {
            R().f30396d.setText(((d.ContinueButton) buttonState).getLabelResId());
            return;
        }
        if (buttonState instanceof d.PayButton) {
            MaterialButton materialButton = R().f30396d;
            rl.h hVar = rl.h.f65999a;
            d.PayButton payButton = (d.PayButton) buttonState;
            Amount amount = payButton.getAmount();
            Locale shopperLocale = payButton.getShopperLocale();
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
            materialButton.setText(rl.h.b(hVar, amount, shopperLocale, contextRequireContext, 0, 0, 0, 56, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(kg.u storedPaymentMethodModel) {
        Context context = R().getRoot().getContext();
        kotlin.jvm.internal.s.h(context, "getContext(...)");
        n.StoredPaymentMethodItem storedPaymentMethodItemA = kg.v.a(storedPaymentMethodModel, context);
        fg.o oVar = R().f30398f;
        oVar.f30416g.setText(storedPaymentMethodItemA.getTitle());
        oVar.f30415f.setText(storedPaymentMethodItemA.getSubtitle());
        AppCompatTextView textViewDetail = oVar.f30415f;
        kotlin.jvm.internal.s.h(textViewDetail, "textViewDetail");
        String subtitle = storedPaymentMethodItemA.getSubtitle();
        textViewDetail.setVisibility(subtitle == null || subtitle.length() == 0 ? 8 : 0);
        RoundCornerImageView imageViewLogo = oVar.f30411b;
        kotlin.jvm.internal.s.h(imageViewLogo, "imageViewLogo");
        ol.p.i(imageViewLogo, z().M().getEnvironment(), storedPaymentMethodItemA.getImageId(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return e0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        String type = S().getType();
        if (type == null || type.length() == 0) {
            throw new ComponentException("Stored payment method is empty or not found.", null, 2, null);
        }
        this._binding = fg.k.c(inflater, container, false);
        LinearLayout root = R().getRoot();
        kotlin.jvm.internal.s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = z.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        X();
        V();
        d0();
        c0();
        b0();
    }
}
