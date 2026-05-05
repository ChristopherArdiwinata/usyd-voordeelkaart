package com.adyen.checkout.dropin.internal.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u0;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import df.LookupAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import ne.BinLookupData;
import sf.b;
import xg.GiftCardComponentState;

/* JADX INFO: compiled from: DropInBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/f;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Ll30/j0;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "B", "()Z", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDetach", "Lcom/adyen/checkout/dropin/internal/ui/f$a;", "b", "Lcom/adyen/checkout/dropin/internal/ui/f$a;", "_protocol", "Lcom/adyen/checkout/dropin/internal/ui/g;", "c", "Ll30/m;", "z", "()Lcom/adyen/checkout/dropin/internal/ui/g;", "dropInViewModel", "A", "()Lcom/adyen/checkout/dropin/internal/ui/f$a;", "protocol", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a _protocol;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m dropInViewModel = u0.b(this, o0.c(g.class), new c(this), new d(null, this), new b());

    /* JADX INFO: compiled from: DropInBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00022\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0018H&¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\u00022\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0018H&¢\u0006\u0004\b3\u0010,J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/f$a;", "", "Ll30/j0;", "r", "()V", "w", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "", "fromPreselected", "k", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Z)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "x", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "Ldf/o;", "paymentComponentState", "i", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "j", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "", "dialogTitle", "errorMessage", "reason", "terminate", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "u", "Lxg/d;", "giftCardComponentState", "v", "(Lxg/d;)V", "n", "l", "q", "t", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "p", "binValue", "o", "(Ljava/lang/String;)V", "", "Lne/b;", "data", "y", "(Ljava/util/List;)V", "query", "m", "Ldf/n;", "lookupAddress", "h", "(Ldf/n;)Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
        boolean h(LookupAddress lookupAddress);

        void i(df.o<?> paymentComponentState);

        void j(ActionComponentData actionComponentData);

        void k(StoredPaymentMethod storedPaymentMethod, boolean fromPreselected);

        void l();

        void m(String query);

        void n();

        void o(String binValue);

        void p();

        void q();

        void r();

        void s(String dialogTitle, String errorMessage, String reason, boolean terminate);

        void t(StoredPaymentMethod storedPaymentMethod);

        void u();

        void v(GiftCardComponentState giftCardComponentState);

        void w();

        void x(PaymentMethod paymentMethod);

        void y(List<BinLookupData> data);
    }

    /* JADX INFO: compiled from: DropInBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {
        b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            androidx.fragment.app.u uVarRequireActivity = f.this.requireActivity();
            kotlin.jvm.internal.s.h(uVarRequireActivity, "requireActivity(...)");
            return new jg.s(uVarRequireActivity, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13625b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f13625b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return this.f13625b.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f13627c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z30.a aVar, Fragment fragment) {
            super(0);
            this.f13626b = aVar;
            this.f13627c = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13626b;
            return (aVar == null || (creationExtras = (CreationExtras) aVar.invoke()) == null) ? this.f13627c.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(f this$0, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        if (i11 == 4 && keyEvent.getAction() == 1) {
            return this$0.B();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(Dialog dialog, f this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.s.i(dialog, "$dialog");
        kotlin.jvm.internal.s.i(this$0, "this$0");
        FrameLayout frameLayout = (FrameLayout) ((com.google.android.material.bottomsheet.a) dialog).findViewById(xr.g.f87944f);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout);
            bottomSheetBehaviorQ0.Z0(3);
            bottomSheetBehaviorQ0.R0(false);
            bottomSheetBehaviorQ0.L0(false);
            bottomSheetBehaviorQ0.U0(frameLayout.getHeight());
            return;
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = this$0.getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Failed to set BottomSheetBehavior.", null);
        }
    }

    protected final a A() {
        a aVar = this._protocol;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public boolean B() {
        return false;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        super.onAttach(context);
        if (!(getActivity() instanceof a)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        LayoutInflater.Factory activity = getActivity();
        kotlin.jvm.internal.s.g(activity, "null cannot be cast to non-null type com.adyen.checkout.dropin.internal.ui.DropInBottomSheetDialogFragment.Protocol");
        this._protocol = (a) activity;
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.s.i(dialog, "dialog");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCancel", null);
        }
        A().u();
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.s.h(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: jg.m
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                return com.adyen.checkout.dropin.internal.ui.f.C(this.f42130a, dialogInterface, i11, keyEvent);
            }
        });
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: jg.n
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                com.adyen.checkout.dropin.internal.ui.f.D(dialogOnCreateDialog, this, dialogInterface);
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDetach() {
        this._protocol = null;
        super.onDetach();
    }

    protected final g z() {
        return (g) this.dropInViewModel.getValue();
    }
}
