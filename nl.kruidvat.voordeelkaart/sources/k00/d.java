package k00;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: TTSExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/Context;", "context", "Lz3/i2;", "", "d", "(Landroid/content/Context;Lz3/q;II)Lz3/i2;", "Landroid/view/accessibility/AccessibilityManager;", "am", "c", "(Landroid/view/accessibility/AccessibilityManager;)Z", "accessibility_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k00/d$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f42933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager.AccessibilityStateChangeListener f42934b;

        public a(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
            this.f42933a = accessibilityManager;
            this.f42934b = accessibilityStateChangeListener;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            AccessibilityManager accessibilityManager = this.f42933a;
            if (accessibilityManager != null) {
                accessibilityManager.removeAccessibilityStateChangeListener(this.f42934b);
            }
        }
    }

    public static final boolean c(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> listN;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return false;
        }
        try {
            listN = accessibilityManager.getEnabledAccessibilityServiceList(1);
        } catch (Throwable unused) {
            listN = u.n();
        }
        s.f(listN);
        return !listN.isEmpty();
    }

    public static final InterfaceC3848i2<Boolean> d(Context context, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        interfaceC3901q.Y(1951149614);
        if ((i12 & 1) != 0) {
            context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        }
        if (C3804c0.m()) {
            C3804c0.q(1951149614, i11, -1, "com.ovolab.common.accessibility.ext.rememberTalkBackEnabledState (TTSExt.kt:15)");
        }
        interfaceC3901q.Y(1849434622);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            try {
                Object systemService = context.getSystemService("accessibility");
                s.g(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                objE = (AccessibilityManager) systemService;
            } catch (Throwable unused) {
                objE = null;
            }
            interfaceC3901q.w(objE);
        }
        final AccessibilityManager accessibilityManager = (AccessibilityManager) objE;
        interfaceC3901q.R();
        interfaceC3901q.Y(1849434622);
        Object objE2 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE2 == companion.a()) {
            objE2 = C3886n5.e(Boolean.valueOf(c(accessibilityManager)), null, 2, null);
            interfaceC3901q.w(objE2);
        }
        final InterfaceC3848i2<Boolean> interfaceC3848i2 = (InterfaceC3848i2) objE2;
        interfaceC3901q.R();
        interfaceC3901q.Y(1849434622);
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: k00.b
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z11) {
                    d.e(accessibilityManager, interfaceC3848i2, z11);
                }
            };
            interfaceC3901q.w(objE3);
        }
        final AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = (AccessibilityManager.AccessibilityStateChangeListener) objE3;
        interfaceC3901q.R();
        j0 j0Var = j0.f45804a;
        interfaceC3901q.Y(-1633490746);
        boolean zG = interfaceC3901q.G(accessibilityManager) | interfaceC3901q.G(accessibilityStateChangeListener);
        Object objE4 = interfaceC3901q.E();
        if (zG || objE4 == companion.a()) {
            objE4 = new l() { // from class: k00.c
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return d.f(accessibilityManager, accessibilityStateChangeListener, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        interfaceC3901q.R();
        C3833g1.c(j0Var, (l) objE4, interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return interfaceC3848i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AccessibilityManager accessibilityManager, InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(c(accessibilityManager)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 f(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener, C3812d1 DisposableEffect) {
        s.i(DisposableEffect, "$this$DisposableEffect");
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        return new a(accessibilityManager, accessibilityStateChangeListener);
    }
}
