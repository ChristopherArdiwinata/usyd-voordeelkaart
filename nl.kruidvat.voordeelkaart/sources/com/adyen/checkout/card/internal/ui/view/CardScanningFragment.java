package com.adyen.checkout.card.internal.ui.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.card.internal.ui.view.CardScanningFragment;
import com.adyen.checkout.card.scanning.AdyenCardScannerResult;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import oe.d;
import te.c;
import we.f;
import z30.p;

/* JADX INFO: compiled from: CardScanningFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/adyen/checkout/card/internal/ui/view/CardScanningFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Ll30/j0;", "y", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lte/c;", "delegate", "w", "(Lte/c;)V", "", "requestCode", StatusResponse.RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "Loe/d;", "a", "Loe/d;", "_binding", "b", "Lte/c;", "Lwe/f;", "c", "Lwe/f;", "cardScanner", "v", "()Loe/d;", "binding", "d", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CardScanningFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private d _binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private c delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private f cardScanner;

    /* JADX INFO: compiled from: CardScanningFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.view.CardScanningFragment$resetScanner$1", f = "CardScanningFragment.kt", l = {R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f13450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CardScanningFragment f13451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f13452d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, CardScanningFragment cardScanningFragment, c cVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13450b = fVar;
            this.f13451c = cardScanningFragment;
            this.f13452d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13450b, this.f13451c, this.f13452d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13449a;
            if (i11 == 0) {
                v.b(obj);
                f fVar = this.f13450b;
                Context contextRequireContext = this.f13451c.requireContext();
                s.h(contextRequireContext, "requireContext(...)");
                Environment environment = this.f13452d.getComponentParams().getEnvironment();
                this.f13449a = 1;
                obj = fVar.b(contextRequireContext, environment, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ImageView scanButton = this.f13451c.v().f57926b;
            s.h(scanButton, "scanButton");
            scanButton.setVisibility(zBooleanValue ? 0 : 8);
            this.f13452d.c0(zBooleanValue);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d v() {
        d dVar = this._binding;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(CardScanningFragment this$0, View view) {
        s.i(this$0, "this$0");
        f fVar = this$0.cardScanner;
        Boolean boolValueOf = fVar != null ? Boolean.valueOf(fVar.c(this$0, 101)) : null;
        c cVar = this$0.delegate;
        if (cVar != null) {
            cVar.V(boolValueOf != null ? boolValueOf.booleanValue() : false);
        }
    }

    private final void y() {
        c cVar;
        f fVar = this.cardScanner;
        if (fVar == null || (cVar = this.delegate) == null) {
            return;
        }
        fVar.d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        k.d(C1418y.a(viewLifecycleOwner), null, null, new b(fVar, this, cVar, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 101) {
            return;
        }
        f fVar = this.cardScanner;
        AdyenCardScannerResult adyenCardScannerResultA = fVar != null ? fVar.a(data) : null;
        c cVar = this.delegate;
        if (cVar != null) {
            cVar.G(resultCode, adyenCardScannerResultA != null ? adyenCardScannerResultA.getPan() : null, adyenCardScannerResultA != null ? adyenCardScannerResultA.getExpiryMonth() : null, adyenCardScannerResultA != null ? adyenCardScannerResultA.getExpiryYear() : null);
        }
        y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        this._binding = d.c(inflater, container, false);
        LinearLayout root = v().getRoot();
        s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        this.delegate = null;
        f fVar = this.cardScanner;
        if (fVar != null) {
            fVar.d();
        }
        this.cardScanner = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        s.i(view, "view");
        super.onViewCreated(view, savedInstanceState);
        v().f57926b.setOnClickListener(new View.OnClickListener() { // from class: ve.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CardScanningFragment.x(this.f80578a, view2);
            }
        });
    }

    public final void w(c delegate) {
        s.i(delegate, "delegate");
        this.delegate = delegate;
        this.cardScanner = new f();
        y();
    }
}
