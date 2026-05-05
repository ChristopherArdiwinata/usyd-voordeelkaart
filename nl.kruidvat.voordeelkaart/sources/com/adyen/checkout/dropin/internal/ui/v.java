package com.adyen.checkout.dropin.internal.ui;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.b;
import androidx.core.view.s0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C1406m;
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
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.dropin.internal.ui.n;
import com.adyen.checkout.dropin.internal.ui.w;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout;
import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kg.PaymentMethodHeader;
import kg.PaymentMethodModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.t0;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001RB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\rJ\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010.J\u0015\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010IR\u0014\u0010M\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/v;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "Lcom/adyen/checkout/dropin/internal/ui/n$d;", "Lcom/adyen/checkout/dropin/internal/ui/n$e;", "<init>", "()V", "Ll30/j0;", "T", "d0", m20.a.f49005b, "R", "", "V", "()Z", "", "paymentMethodName", "Lkg/u;", "storedPaymentMethodModel", "a0", "(Ljava/lang/String;Lkg/u;)V", "X", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "draggedItem", "N", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "B", "f", "(Lkg/u;)V", "Lkg/n;", "paymentMethod", "n", "(Lkg/n;)V", "Lkg/l;", "header", "h", "(Lkg/l;)V", "g", "id", "W", "(Ljava/lang/String;)V", "Lfg/j;", "d", "Lfg/j;", "_binding", "Lcom/adyen/checkout/dropin/internal/ui/x;", "e", "Ll30/m;", "Q", "()Lcom/adyen/checkout/dropin/internal/ui/x;", "paymentMethodsListViewModel", "Lcom/adyen/checkout/dropin/internal/ui/n;", "Lcom/adyen/checkout/dropin/internal/ui/n;", "paymentMethodAdapter", "Lef/r;", "Lef/r;", "component", "O", "()Lfg/j;", "binding", "Lcom/adyen/checkout/dropin/internal/ui/v$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Lcom/adyen/checkout/dropin/internal/ui/v$a;", "navigationSource", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v extends com.adyen.checkout.dropin.internal.ui.f implements n.d, n.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private fg.j _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m paymentMethodsListViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private n paymentMethodAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ef.r component;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/v$a;", "", "<init>", "(Ljava/lang/String;I)V", "PRESELECTED_PAYMENT_METHOD", "NO_SOURCE", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a PRESELECTED_PAYMENT_METHOD = new a("PRESELECTED_PAYMENT_METHOD", 0);
        public static final a NO_SOURCE = new a("NO_SOURCE", 1);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{PRESELECTED_PAYMENT_METHOD, NO_SOURCE};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13734a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.PRESELECTED_PAYMENT_METHOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.NO_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13734a = iArr;
        }
    }

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.PaymentMethodListDialogFragment$initObservers$1", f = "PaymentMethodListDialogFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lkg/m;", "paymentMethods", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends kg.m>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13736b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends kg.m> list, Continuation<? super j0> continuation) {
            return ((c) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = v.this.new c(continuation);
            cVar.f13736b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13735a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List list = (List) this.f13736b;
            v vVar = v.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = vVar.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "paymentMethods changed", null);
            }
            n nVar = v.this.paymentMethodAdapter;
            if (nVar != null) {
                nVar.E(list);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.PaymentMethodListDialogFragment$initObservers$2", f = "PaymentMethodListDialogFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/w;", "event", "Ll30/j0;", "<anonymous>", "(Lcom/adyen/checkout/dropin/internal/ui/w;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<w, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13739b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w wVar, Continuation<? super j0> continuation) {
            return ((d) create(wVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = v.this.new d(continuation);
            dVar.f13739b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13738a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            w wVar = (w) this.f13739b;
            if (wVar instanceof w.c) {
                w.c cVar = (w.c) wVar;
                v.this.a0(cVar.getPaymentMethodName(), cVar.getStoredPaymentMethodModel());
            } else if (wVar instanceof w.e) {
                v.this.A().k(((w.e) wVar).getStoredPaymentMethod(), false);
            } else if (wVar instanceof w.RequestPaymentsCall) {
                v.this.A().i(((w.RequestPaymentsCall) wVar).a());
            } else if (wVar instanceof w.ShowError) {
                v vVar = v.this;
                sf.a aVar = sf.a.ERROR;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = vVar.getClass().getName();
                    kotlin.jvm.internal.s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, ((w.ShowError) wVar).getComponentError().a(), null);
                }
                f.a aVarA = v.this.A();
                String string = v.this.getString(kl.h.f44852f);
                kotlin.jvm.internal.s.h(string, "getString(...)");
                aVarA.s(null, string, ((w.ShowError) wVar).getComponentError().a(), true);
            } else if (wVar instanceof w.AdditionalDetails) {
                v.this.A().j(((w.AdditionalDetails) wVar).getData());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;", "it", "Ll30/j0;", "a", "(Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenSwipeToRevealLayout;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<AdyenSwipeToRevealLayout, j0> {
        e() {
            super(1);
        }

        public final void a(AdyenSwipeToRevealLayout it) {
            kotlin.jvm.internal.s.i(it, "it");
            v vVar = v.this;
            RecyclerView recyclerViewPaymentMethods = vVar.O().f30392c;
            kotlin.jvm.internal.s.h(recyclerViewPaymentMethods, "recyclerViewPaymentMethods");
            vVar.N(recyclerViewPaymentMethods, it);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AdyenSwipeToRevealLayout adyenSwipeToRevealLayout) {
            a(adyenSwipeToRevealLayout);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.a<j0> {
        f(Object obj) {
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

    /* JADX INFO: compiled from: PaymentMethodListDialogFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: compiled from: ViewModelExt.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/adyen/checkout/dropin/internal/ui/v$g$a", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements ViewModelProvider.Factory {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v f13743b;

            public a(v vVar) {
                this.f13743b = vVar;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends d1> T c(Class<T> modelClass) {
                kotlin.jvm.internal.s.i(modelClass, "modelClass");
                Application application = this.f13743b.requireActivity().getApplication();
                kotlin.jvm.internal.s.h(application, "getApplication(...)");
                return new x(application, this.f13743b.z().P(), this.f13743b.z().V(), this.f13743b.z().K(), this.f13743b.z().getCheckoutConfiguration(), this.f13743b.z().M(), this.f13743b.z().L());
            }
        }

        g() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            return new a(v.this);
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13744b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment) {
            super(0);
            this.f13744b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f13744b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {1, 9, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.a<g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13745b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(z30.a aVar) {
            super(0);
            this.f13745b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            return (g1) this.f13745b.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class j extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f13746b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(l30.m mVar) {
            super(0);
            this.f13746b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return u0.c(this.f13746b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class k extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13748c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(z30.a aVar, l30.m mVar) {
            super(0);
            this.f13747b = aVar;
            this.f13748c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13747b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            g1 g1VarC = u0.c(this.f13748c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    public v() {
        g gVar = new g();
        l30.m mVarA = l30.n.a(l30.q.NONE, new i(new h(this)));
        this.paymentMethodsListViewModel = u0.b(this, o0.c(x.class), new j(mVarA), new k(null, mVarA), gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(RecyclerView recyclerView, AdyenSwipeToRevealLayout draggedItem) {
        for (AdyenSwipeToRevealLayout adyenSwipeToRevealLayout : w60.k.v(s0.a(recyclerView), AdyenSwipeToRevealLayout.class)) {
            if (!kotlin.jvm.internal.s.e(adyenSwipeToRevealLayout, draggedItem)) {
                adyenSwipeToRevealLayout.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fg.j O() {
        fg.j jVar = this._binding;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final a P() {
        return z().y0() ? a.PRESELECTED_PAYMENT_METHOD : a.NO_SOURCE;
    }

    private final x Q() {
        return (x) this.paymentMethodsListViewModel.getValue();
    }

    private final void R() {
        i70.g gVarP = i70.i.P(C1406m.b(Q().w(), getViewLifecycleOwner().getLifecycle(), null, 2, null), new c(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner));
        i70.g gVarP2 = i70.i.P(C1406m.b(Q().u(), getViewLifecycleOwner().getLifecycle(), null, 2, null), new d(null));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP2, C1418y.a(viewLifecycleOwner2));
    }

    private final void S() {
        this.paymentMethodAdapter = new n(this, this, new e());
        O().f30392c.setAdapter(this.paymentMethodAdapter);
    }

    private final void T() {
        O().f30391b.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.v.U(this.f42111a, view);
            }
        });
        d0();
        O().f30391b.setTitle(getString(eg.l.f26468y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(v this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.V();
    }

    private final boolean V() {
        int i11 = b.f13734a[P().ordinal()];
        if (i11 == 1) {
            A().r();
        } else if (i11 == 2) {
            A().u();
        }
        return true;
    }

    private final void X() {
        new b.a(requireContext()).p(eg.l.f26455l).h(eg.l.f26452i).j(eg.l.f26453j, new DialogInterface.OnClickListener() { // from class: jg.d0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.v.Y(dialogInterface, i11);
            }
        }).m(eg.l.f26454k, new DialogInterface.OnClickListener() { // from class: jg.e0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.v.Z(this.f42114a, dialogInterface, i11);
            }
        }).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(v this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.A().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(String paymentMethodName, kg.u storedPaymentMethodModel) {
        b.a aVar = new b.a(requireContext());
        t0 t0Var = t0.f45130a;
        String string = getResources().getString(eg.l.f26463t);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{paymentMethodName}, 1));
        kotlin.jvm.internal.s.h(str, "format(...)");
        b.a aVarJ = aVar.q(str).j(eg.l.f26462s, new DialogInterface.OnClickListener() { // from class: jg.f0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.v.b0(dialogInterface, i11);
            }
        });
        rl.h hVar = rl.h.f65999a;
        Amount amount = z().M().getAmount();
        Locale shopperLocale = z().M().getShopperLocale();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext, "requireContext(...)");
        b.a aVarN = aVarJ.n(rl.h.b(hVar, amount, shopperLocale, contextRequireContext, 0, 0, 0, 56, null), new DialogInterface.OnClickListener() { // from class: jg.g0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.v.c0(this.f42121a, dialogInterface, i11);
            }
        });
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.s.h(contextRequireContext2, "requireContext(...)");
        aVarN.i(kg.v.a(storedPaymentMethodModel, contextRequireContext2).getPopUpMessage());
        aVarN.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(v this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.Q().D();
    }

    private final void d0() {
        jg.o oVar;
        int i11 = b.f13734a[P().ordinal()];
        if (i11 == 1) {
            oVar = jg.o.BACK_BUTTON;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            oVar = jg.o.CLOSE_BUTTON;
        }
        O().f30391b.setMode(oVar);
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return V();
    }

    public final void W(String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        Q().G(id2);
        d0();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.n.d
    public void f(kg.u storedPaymentMethodModel) {
        kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = v.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onStoredPaymentMethodSelected", null);
        }
        StoredPaymentMethod storedPaymentMethodU = z().U(storedPaymentMethodModel.getId());
        this.component = hg.a.b(this, storedPaymentMethodU, z().getCheckoutConfiguration(), z().L(), Q(), z().getAnalyticsManager(), new f(A()));
        Q().E(storedPaymentMethodU, storedPaymentMethodModel);
    }

    @Override // com.adyen.checkout.dropin.internal.ui.n.e
    public void g(kg.u storedPaymentMethodModel) {
        kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
        A().t(new StoredPaymentMethod(null, null, null, null, null, null, storedPaymentMethodModel.getId(), null, null, null, null, null, null, 8127, null));
    }

    @Override // com.adyen.checkout.dropin.internal.ui.n.d
    public void h(PaymentMethodHeader header) {
        kotlin.jvm.internal.s.i(header, "header");
        if (header.getType() == 3) {
            X();
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.n.d
    public void n(PaymentMethodModel paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = v.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onPaymentMethodSelected - " + paymentMethod.getType(), null);
        }
        A().x(Q().v(paymentMethod));
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f, androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        super.onAttach(context);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = v.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onAttach", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = v.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreateView", null);
        }
        this._binding = fg.j.c(inflater, container, false);
        LinearLayout root = O().getRoot();
        kotlin.jvm.internal.s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.paymentMethodAdapter = null;
        O().f30392c.setAdapter(null);
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = v.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        T();
        S();
        R();
    }
}
