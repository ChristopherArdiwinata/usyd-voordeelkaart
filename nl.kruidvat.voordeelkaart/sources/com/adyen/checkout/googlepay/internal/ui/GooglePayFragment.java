package com.adyen.checkout.googlepay.internal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import com.adyen.checkout.googlepay.internal.ui.GooglePayFragment;
import com.adyen.threeds2.R;
import i70.g;
import jh.f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import sr.j;
import tr.i;
import vr.c;
import z30.p;

/* JADX INFO: compiled from: GooglePayFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R>\u0010\u001f\u001a,\u0012(\u0012&\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b \u001c*\u0012\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010\u001a0\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/adyen/checkout/googlepay/internal/ui/GooglePayFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ljh/f;", "delegate", "Ll30/j0;", "x", "(Ljh/f;)V", "onDestroyView", "Lhh/a;", "a", "Lhh/a;", "_binding", "b", "Ljh/f;", "Landroidx/activity/result/ActivityResultLauncher;", "Lsr/j;", "Ltr/i;", "kotlin.jvm.PlatformType", "c", "Landroidx/activity/result/ActivityResultLauncher;", "googlePayLauncher", "v", "()Lhh/a;", "binding", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GooglePayFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private hh.a _binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ActivityResultLauncher<j<i>> googlePayLauncher;

    /* JADX INFO: compiled from: GooglePayFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.googlepay.internal.ui.GooglePayFragment$initialize$1", f = "GooglePayFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsr/j;", "Ltr/i;", "it", "Ll30/j0;", "<anonymous>", "(Lsr/j;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<j<i>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13805b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<i> jVar, Continuation<? super j0> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = GooglePayFragment.this.new a(continuation);
            aVar.f13805b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f13804a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            GooglePayFragment.this.googlePayLauncher.a((j) this.f13805b);
            return j0.f45804a;
        }
    }

    public GooglePayFragment() {
        ActivityResultLauncher<j<i>> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new c(), new ActivityResultCallback() { // from class: jh.g
            @Override // androidx.view.result.ActivityResultCallback
            public final void a(Object obj) {
                GooglePayFragment.w(this.f42193a, (vr.a) obj);
            }
        });
        s.h(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.googlePayLauncher = activityResultLauncherRegisterForActivityResult;
    }

    private final hh.a v() {
        hh.a aVar = this._binding;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(GooglePayFragment this$0, vr.a aVar) {
        s.i(this$0, "this$0");
        f fVar = this$0.delegate;
        if (fVar != null) {
            s.f(aVar);
            fVar.D(aVar);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        s.i(inflater, "inflater");
        this._binding = hh.a.c(inflater, container, false);
        FrameLayout root = v().getRoot();
        s.h(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.delegate = null;
        this._binding = null;
        super.onDestroyView();
    }

    public final void x(f delegate) {
        s.i(delegate, "delegate");
        this.delegate = delegate;
        g gVarP = i70.i.P(delegate.s(), new a(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner));
    }
}
