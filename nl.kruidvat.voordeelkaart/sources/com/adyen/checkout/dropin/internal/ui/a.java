package com.adyen.checkout.dropin.internal.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u0;
import androidx.view.C1406m;
import androidx.view.C1418y;
import androidx.view.InterfaceC1410q;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.core.exception.CancellationException;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import l30.j0;
import mf.a;
import sf.b;

/* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0002%&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u0017\u0010&\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010\u0012J\u001f\u0010+\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\nJ\u0017\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010\u0004R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010.\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010A\u001a\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR.\u0010X\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020' U*\n\u0012\u0004\u0012\u00020'\u0018\u00010T0T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/a;", "Lcom/adyen/checkout/dropin/internal/ui/f;", "Ldf/a;", "<init>", "()V", "Ll30/j0;", "T", m20.a.f49005b, "", "Z", "()Z", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "V", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "Ldf/m;", "componentError", "Q", "(Ldf/m;)V", "b0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "a", "b", "", "requiredPermission", "Lsf/f;", "permissionCallback", "c", "(Ljava/lang/String;Lsf/f;)V", "Lcom/adyen/checkout/components/core/action/Action;", "action", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lcom/adyen/checkout/components/core/action/Action;)V", "B", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/content/Intent;", "intent", "R", "(Landroid/content/Intent;)V", "onDestroyView", "Lfg/e;", "d", "Lfg/e;", "_binding", "Ljg/g;", "e", "Ll30/m;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Ljg/g;", "actionComponentViewModel", "f", "K", "()Lcom/adyen/checkout/components/core/action/Action;", "Ldf/i;", "g", "N", "()Ldf/i;", "checkoutConfiguration", "Lad/a;", "h", "Lad/a;", "actionComponent", "i", "Lsf/f;", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "j", "Landroidx/activity/result/ActivityResultLauncher;", "requestPermissionLauncher", "M", "()Lfg/e;", "binding", "Lcom/adyen/checkout/dropin/internal/ui/a$b;", "O", "()Lcom/adyen/checkout/dropin/internal/ui/a$b;", "navigationSource", "k", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends com.adyen.checkout.dropin.internal.ui.f implements df.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private fg.e _binding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m actionComponentViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m action;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m checkoutConfiguration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ad.a actionComponent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private sf.f permissionCallback;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ActivityResultLauncher<String[]> requestPermissionLauncher;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f13559l = {o0.h(new f0(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/Action;", 0)), o0.h(new f0(a.class, "checkoutConfiguration", "getCheckoutConfiguration()Lcom/adyen/checkout/components/core/CheckoutConfiguration;", 0))};

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/a$a;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/action/Action;", "action", "Ldf/i;", "checkoutConfiguration", "Lcom/adyen/checkout/dropin/internal/ui/a;", "a", "(Lcom/adyen/checkout/components/core/action/Action;Ldf/i;)Lcom/adyen/checkout/dropin/internal/ui/a;", "", "ACTION", "Ljava/lang/String;", "CHECKOUT_CONFIGURATION", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(Action action, df.i checkoutConfiguration) {
            kotlin.jvm.internal.s.i(action, "action");
            kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ACTION", action);
            bundle.putParcelable("CHECKOUT_CONFIGURATION", checkoutConfiguration);
            aVar.setArguments(bundle);
            return aVar;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "ACTION", "NO_SOURCE", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ACTION = new b("ACTION", 0);
        public static final b NO_SOURCE = new b("NO_SOURCE", 1);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{ACTION, NO_SOURCE};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13567a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.NO_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13567a = iArr;
        }
    }

    /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.ActionComponentDialogFragment$initObservers$1", f = "ActionComponentDialogFragment.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljg/f;", "it", "Ll30/j0;", "<anonymous>", "(Ljg/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<jg.f, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13569b;

        /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class C0219a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13571a;

            static {
                int[] iArr = new int[jg.f.values().length];
                try {
                    iArr[jg.f.HANDLE_ACTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f13571a = iArr;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jg.f fVar, Continuation<? super j0> continuation) {
            return ((d) create(fVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = a.this.new d(continuation);
            dVar.f13569b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13568a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (C0219a.f13571a[((jg.f) this.f13569b).ordinal()] == 1) {
                a aVar = a.this;
                aVar.P(aVar.K());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ActionComponentDialogFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<j0> {
        e() {
            super(0);
        }

        public final void a() {
            a.this.A().p();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyArguments.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0002\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/adyen/checkout/dropin/internal/util/LazyArgumentsKt$argumentDelegate$1", "Llg/b;", "argumentsFactory", "Lg40/l;", "prop", "Ll30/m;", "a", "(Ljava/lang/Object;Lg40/l;)Ll30/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements lg.b<Fragment, Action> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13574b;

        /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyArguments.kt */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"A", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class C0220a extends kotlin.jvm.internal.u implements z30.a<Action> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f13575b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f13576c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Fragment f13577d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0220a(Object obj, String str, Fragment fragment) {
                super(0);
                this.f13575b = obj;
                this.f13576c = str;
                this.f13577d = fragment;
            }

            @Override // z30.a
            public final Action invoke() {
                Bundle arguments = this.f13577d.getArguments();
                Object obj = arguments != null ? arguments.get(this.f13576c) : null;
                if (obj != null) {
                    return (Action) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.adyen.checkout.components.core.action.Action");
            }
        }

        public f(String str, Fragment fragment) {
            this.f13573a = str;
            this.f13574b = fragment;
        }

        @Override // lg.b
        public l30.m<Action> a(Fragment argumentsFactory, g40.l<?> prop) {
            kotlin.jvm.internal.s.i(prop, "prop");
            return l30.n.b(new C0220a(argumentsFactory, this.f13573a, this.f13574b));
        }
    }

    /* JADX INFO: compiled from: LazyArguments.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0002\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/adyen/checkout/dropin/internal/util/LazyArgumentsKt$argumentDelegate$1", "Llg/b;", "argumentsFactory", "Lg40/l;", "prop", "Ll30/m;", "a", "(Ljava/lang/Object;Lg40/l;)Ll30/m;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements lg.b<Fragment, df.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13579b;

        /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyArguments.kt */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"A", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class C0221a extends kotlin.jvm.internal.u implements z30.a<df.i> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f13580b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f13581c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Fragment f13582d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0221a(Object obj, String str, Fragment fragment) {
                super(0);
                this.f13580b = obj;
                this.f13581c = str;
                this.f13582d = fragment;
            }

            @Override // z30.a
            public final df.i invoke() {
                Bundle arguments = this.f13582d.getArguments();
                Object obj = arguments != null ? arguments.get(this.f13581c) : null;
                if (obj != null) {
                    return (df.i) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.adyen.checkout.components.core.CheckoutConfiguration");
            }
        }

        public g(String str, Fragment fragment) {
            this.f13578a = str;
            this.f13579b = fragment;
        }

        @Override // lg.b
        public l30.m<df.i> a(Fragment argumentsFactory, g40.l<?> prop) {
            kotlin.jvm.internal.s.i(prop, "prop");
            return l30.n.b(new C0221a(argumentsFactory, this.f13578a, this.f13579b));
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.a<Fragment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13583b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment) {
            super(0);
            this.f13583b = fragment;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f13583b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1;", "a", "()Landroidx/lifecycle/g1;"}, k = 3, mv = {1, 9, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.a<g1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13584b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(z30.a aVar) {
            super(0);
            this.f13584b = aVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g1 invoke() {
            return (g1) this.f13584b.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class j extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l30.m f13585b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(l30.m mVar) {
            super(0);
            this.f13585b = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return u0.c(this.f13585b).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class k extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13587c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(z30.a aVar, l30.m mVar) {
            super(0);
            this.f13586b = aVar;
            this.f13587c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13586b;
            if (aVar != null && (creationExtras = (CreationExtras) aVar.invoke()) != null) {
                return creationExtras;
            }
            g1 g1VarC = u0.c(this.f13587c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return interfaceC1410q != null ? interfaceC1410q.getDefaultViewModelCreationExtras() : CreationExtras.b.f7773c;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    public static final class l extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f13588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l30.m f13589c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment, l30.m mVar) {
            super(0);
            this.f13588b = fragment;
            this.f13589c = mVar;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            g1 g1VarC = u0.c(this.f13589c);
            InterfaceC1410q interfaceC1410q = g1VarC instanceof InterfaceC1410q ? (InterfaceC1410q) g1VarC : null;
            return (interfaceC1410q == null || (defaultViewModelProviderFactory = interfaceC1410q.getDefaultViewModelProviderFactory()) == null) ? this.f13588b.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public a() {
        l30.m mVarA = l30.n.a(l30.q.NONE, new i(new h(this)));
        this.actionComponentViewModel = u0.b(this, o0.c(jg.g.class), new j(mVarA), new k(null, mVarA), new l(this, mVarA));
        f fVar = new f("ACTION", this);
        g40.l<?>[] lVarArr = f13559l;
        this.action = fVar.a(this, lVarArr[0]);
        this.checkoutConfiguration = new g("CHECKOUT_CONFIGURATION", this).a(this, lVarArr[1]);
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new androidx.view.result.contract.a(), new ActivityResultCallback() { // from class: jg.a
            @Override // androidx.view.result.ActivityResultCallback
            public final void a(Object obj) {
                com.adyen.checkout.dropin.internal.ui.a.a0(this.f42101a, (Map) obj);
            }
        });
        kotlin.jvm.internal.s.h(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Action K() {
        return (Action) this.action.getValue();
    }

    private final jg.g L() {
        return (jg.g) this.actionComponentViewModel.getValue();
    }

    private final fg.e M() {
        fg.e eVar = this._binding;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final df.i N() {
        return (df.i) this.checkoutConfiguration.getValue();
    }

    private final b O() {
        return b0() ? b.ACTION : b.NO_SOURCE;
    }

    private final void Q(df.m componentError) {
        if (componentError.getException() instanceof CancellationException) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Flow was cancelled by user", null);
            }
            Z();
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = a.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, componentError.a(), null);
        }
        f.a aVarA = A();
        String string = getString(eg.l.f26444a);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        aVarA.s(null, string, componentError.a(), true);
    }

    private final void S() {
        i70.g gVarP = i70.i.P(C1406m.b(L().t(), getViewLifecycleOwner().getLifecycle(), null, 2, null), new d(null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        i70.i.K(gVarP, C1418y.a(viewLifecycleOwner));
    }

    private final void T() {
        DropInBottomSheetToolbar dropInBottomSheetToolbar = M().f30370b;
        dropInBottomSheetToolbar.setOnButtonClickListener(new View.OnClickListener() { // from class: jg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.adyen.checkout.dropin.internal.ui.a.U(this.f42110a, view);
            }
        });
        int i11 = c.f13567a[O().ordinal()];
        if (i11 != 1 && i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        jg.o oVar = jg.o.CLOSE_BUTTON;
        dropInBottomSheetToolbar.setMode(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(a this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.Z();
    }

    private final void V(ActionComponentData actionComponentData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onActionComponentDataChanged", null);
        }
        if (actionComponentData != null) {
            A().j(actionComponentData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(a this$0, String requiredPermission, DialogInterface dialogInterface) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(requiredPermission, "$requiredPermission");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = this$0.getClass().getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Permission " + requiredPermission + " requested", null);
        }
        this$0.requestPermissionLauncher.a(new String[]{requiredPermission});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(a this$0, View view) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        this$0.A().q();
    }

    private final boolean Z() {
        int i11 = c.f13567a[O().ordinal()];
        if (i11 == 1) {
            A().q();
        } else if (i11 == 2) {
            A().u();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(a this$0, Map resultsMap) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(resultsMap, "resultsMap");
        Iterator it = resultsMap.entrySet().iterator();
        j0 j0Var = null;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (((Boolean) entry.getValue()).booleanValue()) {
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = this$0.getClass().getName();
                    kotlin.jvm.internal.s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "Permission " + str + " granted", null);
                }
                sf.f fVar = this$0.permissionCallback;
                if (fVar != null) {
                    fVar.a(str);
                }
            } else {
                sf.a aVar2 = sf.a.DEBUG;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = this$0.getClass().getName();
                    kotlin.jvm.internal.s.f(name2);
                    String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = x60.r.I0(strC12, "Kt");
                    }
                    sf.b bVarA2 = companion2.a();
                    bVarA2.a(aVar2, "CO." + name2, "Permission " + str + " denied", null);
                }
                sf.f fVar2 = this$0.permissionCallback;
                if (fVar2 != null) {
                    fVar2.c(str);
                }
            }
            this$0.permissionCallback = null;
            j0Var = j0.f45804a;
        }
        if (j0Var == null) {
            throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
        }
    }

    private final boolean b0() {
        return !ad.a.f1579e.d(K());
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f
    public boolean B() {
        return Z();
    }

    public final void P(Action action) {
        kotlin.jvm.internal.s.i(action, "action");
        ad.a aVar = this.actionComponent;
        if (aVar == null) {
            kotlin.jvm.internal.s.y("actionComponent");
            aVar = null;
        }
        androidx.fragment.app.u uVarRequireActivity = requireActivity();
        kotlin.jvm.internal.s.h(uVarRequireActivity, "requireActivity(...)");
        aVar.v(action, uVarRequireActivity);
    }

    public final void R(Intent intent) {
        kotlin.jvm.internal.s.i(intent, "intent");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        ad.a aVar2 = null;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "handleAction", null);
        }
        ad.a aVar3 = this.actionComponent;
        if (aVar3 == null) {
            kotlin.jvm.internal.s.y("actionComponent");
        } else {
            aVar2 = aVar3;
        }
        aVar2.w(intent);
    }

    @Override // df.a
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        V(actionComponentData);
    }

    @Override // df.a
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onError", null);
        }
        Q(componentError);
    }

    @Override // df.a
    public void c(final String requiredPermission, sf.f permissionCallback) {
        kotlin.jvm.internal.s.i(requiredPermission, "requiredPermission");
        kotlin.jvm.internal.s.i(permissionCallback, "permissionCallback");
        this.permissionCallback = permissionCallback;
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Permission request information dialog shown", null);
        }
        new b.a(requireContext()).p(eg.l.f26460q).h(eg.l.f26459p).k(new DialogInterface.OnDismissListener() { // from class: jg.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                com.adyen.checkout.dropin.internal.ui.a.W(this.f42112a, requiredPermission, dialogInterface);
            }
        }).m(kl.h.f44854h, new DialogInterface.OnClickListener() { // from class: jg.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.adyen.checkout.dropin.internal.ui.a.X(dialogInterface, i11);
            }
        }).s();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f, androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.s.i(dialog, "dialog");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCancel", null);
        }
        if (b0()) {
            A().q();
        } else {
            A().u();
        }
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreate", null);
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f, com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(kl.i.f44869l);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.s.i(inflater, "inflater");
        this._binding = fg.e.c(inflater);
        LinearLayout root = M().getRoot();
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
        ad.a aVar2 = null;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onViewCreated", null);
        }
        S();
        T();
        try {
        } catch (CheckoutException e11) {
            e = e11;
        }
        try {
            ad.a aVar3 = (ad.a) a.C0744a.b(new cd.b(z().getAnalyticsManager(), z().L(), null, 4, null), this, N(), this, null, 8, null);
            this.actionComponent = aVar3;
            if (aVar3 == null) {
                kotlin.jvm.internal.s.y("actionComponent");
                aVar3 = null;
            }
            aVar3.d(new e());
            if (b0()) {
                MaterialButton materialButton = M().f30371c;
                kotlin.jvm.internal.s.f(materialButton);
                materialButton.setVisibility(0);
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: jg.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        com.adyen.checkout.dropin.internal.ui.a.Y(this.f42103a, view2);
                    }
                });
            }
            AdyenComponentView adyenComponentView = M().f30372d;
            ad.a aVar4 = this.actionComponent;
            if (aVar4 == null) {
                kotlin.jvm.internal.s.y("actionComponent");
            } else {
                aVar2 = aVar4;
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.s.h(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            adyenComponentView.g(aVar2, viewLifecycleOwner);
        } catch (CheckoutException e12) {
            e = e12;
            Q(new df.m(e));
        }
    }
}
