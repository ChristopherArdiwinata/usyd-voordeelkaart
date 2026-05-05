package w3;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessibilityServiceStateProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "listenToTouchExplorationState", "listenToSwitchAccessState", "listenToVoiceAccessState", "Lz3/t5;", "n", "(ZZZLz3/q;II)Lz3/t5;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/Lifecycle$a;", "Ll30/j0;", "handleEvent", "Lkotlin/Function0;", "onDispose", "h", "(Landroidx/lifecycle/LifecycleOwner;Lz30/l;Lz30/a;Lz3/q;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w3/h$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a f82548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f82549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f82550c;

        public a(z30.a aVar, LifecycleOwner lifecycleOwner, InterfaceC1415v interfaceC1415v) {
            this.f82548a = aVar;
            this.f82549b = lifecycleOwner;
            this.f82550c = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f82548a.invoke();
            this.f82549b.getLifecycle().d(this.f82550c);
        }
    }

    private static final void h(final LifecycleOwner lifecycleOwner, final z30.l<? super Lifecycle.a, l30.j0> lVar, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1868327245);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(lifecycleOwner) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: w3.c
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return h.l((Lifecycle.a) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                lVar = (z30.l) objE;
            }
            if (i15 != 0) {
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: w3.d
                        @Override // z30.a
                        public final Object invoke() {
                            return h.m();
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                aVar = (z30.a) objE2;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1868327245, i13, -1, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)");
            }
            boolean zG = ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901qJ.G(lifecycleOwner) | ((i13 & 896) == 256);
            Object objE3 = interfaceC3901qJ.E();
            if (zG || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: w3.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h.i(lifecycleOwner, lVar, aVar, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.c(lifecycleOwner, (z30.l) objE3, interfaceC3901qJ, i13 & 14);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final z30.l<? super Lifecycle.a, l30.j0> lVar2 = lVar;
        final z30.a<l30.j0> aVar2 = aVar;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: w3.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(lifecycleOwner, lVar2, aVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 i(LifecycleOwner lifecycleOwner, final z30.l lVar, z30.a aVar, C3812d1 c3812d1) {
        InterfaceC1415v interfaceC1415v = new InterfaceC1415v() { // from class: w3.g
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner2, Lifecycle.a aVar2) {
                h.j(lVar, lifecycleOwner2, aVar2);
            }
        };
        lifecycleOwner.getLifecycle().a(interfaceC1415v);
        return new a(aVar, lifecycleOwner, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(z30.l lVar, LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        lVar.invoke(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(LifecycleOwner lifecycleOwner, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(lifecycleOwner, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(Lifecycle.a aVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m() {
        return l30.j0.f45804a;
    }

    public static final InterfaceC3928t5<Boolean> n(boolean z11, boolean z12, boolean z13, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        boolean z14 = true;
        if ((i12 & 1) != 0) {
            z11 = true;
        }
        if ((i12 & 2) != 0) {
            z12 = true;
        }
        if ((i12 & 4) != 0) {
            z13 = true;
        }
        if (C3804c0.m()) {
            C3804c0.q(432241692, i11, -1, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)");
        }
        Object systemService = ((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d())).getSystemService("accessibility");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        final AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z15 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.b(z11)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z12)) || (i11 & 48) == 32);
        if ((((i11 & 896) ^ 384) <= 256 || !interfaceC3901q.b(z13)) && (i11 & 384) != 256) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objE = interfaceC3901q.E();
        if (z16 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new q1(z11, z12, z13);
            interfaceC3901q.w(objE);
        }
        final q1 q1Var = (q1) objE;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901q.Q(v8.c.c());
        boolean zX = interfaceC3901q.X(q1Var) | interfaceC3901q.G(accessibilityManager);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: w3.a
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return h.o(q1Var, accessibilityManager, (Lifecycle.a) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.l lVar = (z30.l) objE2;
        boolean zX2 = interfaceC3901q.X(q1Var) | interfaceC3901q.G(accessibilityManager);
        Object objE3 = interfaceC3901q.E();
        if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: w3.b
                @Override // z30.a
                public final Object invoke() {
                    return h.p(q1Var, accessibilityManager);
                }
            };
            interfaceC3901q.w(objE3);
        }
        h(lifecycleOwner, lVar, (z30.a) objE3, interfaceC3901q, 0, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return q1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(q1 q1Var, AccessibilityManager accessibilityManager, Lifecycle.a aVar) {
        if (aVar == Lifecycle.a.ON_RESUME) {
            q1Var.m(accessibilityManager);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(q1 q1Var, AccessibilityManager accessibilityManager) {
        q1Var.o(accessibilityManager);
        return l30.j0.f45804a;
    }
}
