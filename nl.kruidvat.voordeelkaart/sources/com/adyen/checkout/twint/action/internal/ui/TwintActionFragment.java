package com.adyen.checkout.twint.action.internal.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import ch.twint.payment.sdk.exceptions.TwintCodeEmptyOrBlankException;
import ch.twint.payment.sdk.exceptions.TwintMethodCalledBeforeOnCreateException;
import ch.twint.payment.sdk.exceptions.TwintResultPendingException;
import com.adyen.checkout.twint.action.internal.ui.b;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import i70.g;
import i70.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import sf.b;
import vb.c;
import vb.d;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: TwintActionFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/adyen/checkout/twint/action/internal/ui/TwintActionFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lcom/adyen/checkout/twint/action/internal/ui/b;", "event", "Ll30/j0;", "y", "(Lcom/adyen/checkout/twint/action/internal/ui/b;)V", "Lvb/d;", "result", "z", "(Lvb/d;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lel/b;", "delegate", "Lf70/o0;", "coroutineScope", "Landroid/content/Context;", "localizedContext", "w", "(Lel/b;Lf70/o0;Landroid/content/Context;)V", "onDestroyView", "Lcl/a;", "a", "Lcl/a;", "_binding", "b", "Lel/b;", "twintActionDelegate", "Lvb/c;", "c", "Lvb/c;", "twint", "d", "Lvb/d;", "queuedTwintResult", "v", "()Lcl/a;", "binding", "twint-action_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TwintActionFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private cl.a _binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private el.b twintActionDelegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c twint = new c(this, new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private d queuedTwintResult;

    /* JADX INFO: compiled from: TwintActionFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends kotlin.jvm.internal.a implements p<com.adyen.checkout.twint.action.internal.ui.b, Continuation<? super j0>, Object> {
        a(Object obj) {
            super(2, obj, TwintActionFragment.class, "onPayEvent", "onPayEvent(Lcom/adyen/checkout/twint/action/internal/ui/TwintFlowType;)V", 4);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.adyen.checkout.twint.action.internal.ui.b bVar, Continuation<? super j0> continuation) {
            return TwintActionFragment.x((TwintActionFragment) this.f45098a, bVar, continuation);
        }
    }

    /* JADX INFO: compiled from: TwintActionFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends kotlin.jvm.internal.p implements l<d, j0> {
        b(Object obj) {
            super(1, obj, TwintActionFragment.class, "onTwintResult", "onTwintResult(Lch/twint/payment/sdk/TwintPayResult;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(d dVar) {
            m(dVar);
            return j0.f45804a;
        }

        public final void m(d p02) {
            s.i(p02, "p0");
            ((TwintActionFragment) this.receiver).z(p02);
        }
    }

    private final cl.a v() {
        cl.a aVar = this._binding;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object x(TwintActionFragment twintActionFragment, com.adyen.checkout.twint.action.internal.ui.b bVar, Continuation continuation) throws TwintCodeEmptyOrBlankException, TwintMethodCalledBeforeOnCreateException, TwintResultPendingException {
        twintActionFragment.y(bVar);
        return j0.f45804a;
    }

    private final void y(com.adyen.checkout.twint.action.internal.ui.b event) throws TwintCodeEmptyOrBlankException, TwintMethodCalledBeforeOnCreateException, TwintResultPendingException {
        c cVar;
        if (event instanceof b.Recurring) {
            c cVar2 = this.twint;
            if (cVar2 != null) {
                cVar2.e(((b.Recurring) event).getToken());
                return;
            }
            return;
        }
        if (!(event instanceof b.OneTime) || (cVar = this.twint) == null) {
            return;
        }
        cVar.d(((b.OneTime) event).getToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(d result) {
        j0 j0Var;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = TwintActionFragment.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onTwintResult", null);
        }
        el.b bVar = this.twintActionDelegate;
        if (bVar != null) {
            bVar.I(result);
            j0 j0Var2 = j0.f45804a;
            if (companion.a().b(aVar)) {
                String name2 = TwintActionFragment.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion.a().a(aVar, "CO." + name2, "onTwintResult: clearing queue", null);
            }
            this.queuedTwintResult = null;
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            if (companion.a().b(aVar)) {
                String name3 = TwintActionFragment.class.getName();
                s.f(name3);
                String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = r.I0(strC13, "Kt");
                }
                companion.a().a(aVar, "CO." + name3, "onTwintResult: setting queue", null);
            }
            this.queuedTwintResult = result;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        this._binding = cl.a.c(inflater, container, false);
        FrameLayout root = v().getRoot();
        s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.twint = null;
        this._binding = null;
        super.onDestroyView();
    }

    public final void w(el.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = TwintActionFragment.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initialize", null);
        }
        v().f13107b.q(delegate, coroutineScope, localizedContext);
        this.twintActionDelegate = delegate;
        g gVarP = i.P(delegate.s(), new a(this));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i.K(gVarP, C1418y.a(viewLifecycleOwner));
        d dVar = this.queuedTwintResult;
        if (dVar != null) {
            if (companion.a().b(aVar)) {
                String name2 = TwintActionFragment.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion.a().a(aVar, "CO." + name2, "initialize: executing queue", null);
            }
            z(dVar);
        }
    }
}
