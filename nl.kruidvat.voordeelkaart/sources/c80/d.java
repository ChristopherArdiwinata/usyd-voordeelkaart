package c80;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: AccesssibilityExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "maxLines", "threshold", "c", "(ILjava/lang/Integer;Lz3/q;II)I", "Landroid/view/accessibility/AccessibilityManager;", "am", "", "d", "(Landroid/view/accessibility/AccessibilityManager;)Z", "Landroid/content/Context;", "context", "Lz3/i2;", "e", "(Landroid/content/Context;Lz3/q;II)Lz3/i2;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"c80/d$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f12531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager.AccessibilityStateChangeListener f12532b;

        public a(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
            this.f12531a = accessibilityManager;
            this.f12532b = accessibilityStateChangeListener;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            AccessibilityManager accessibilityManager = this.f12531a;
            if (accessibilityManager != null) {
                accessibilityManager.removeAccessibilityStateChangeListener(this.f12532b);
            }
        }
    }

    public static final int c(int i11, Integer num, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        if ((i13 & 2) != 0) {
            num = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(636567651, i12, -1, "nl.kruidvat.customer.accessibility.getAccessibleTextLines (AccesssibilityExt.kt:15)");
        }
        if (k00.a.j(interfaceC3901q, 0)) {
            i11 = num != null ? num.intValue() : i11 + 3;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return i11;
    }

    public static final boolean d(AccessibilityManager accessibilityManager) {
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return false;
        }
        s.f(accessibilityManager.getEnabledAccessibilityServiceList(1));
        return !r2.isEmpty();
    }

    public static final InterfaceC3848i2<Boolean> e(Context context, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        }
        if (C3804c0.m()) {
            C3804c0.q(206329501, i11, -1, "nl.kruidvat.customer.accessibility.rememberTalkBackState (AccesssibilityExt.kt:33)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            Object systemService = context.getSystemService("accessibility");
            objE = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            interfaceC3901q.w(objE);
        }
        final AccessibilityManager accessibilityManager = (AccessibilityManager) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = C3886n5.e(Boolean.valueOf(d(accessibilityManager)), null, 2, null);
            interfaceC3901q.w(objE2);
        }
        final InterfaceC3848i2<Boolean> interfaceC3848i2 = (InterfaceC3848i2) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: c80.b
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z11) {
                    d.f(accessibilityManager, interfaceC3848i2, z11);
                }
            };
            interfaceC3901q.w(objE3);
        }
        final AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = (AccessibilityManager.AccessibilityStateChangeListener) objE3;
        j0 j0Var = j0.f45804a;
        boolean zG = interfaceC3901q.G(accessibilityManager) | interfaceC3901q.G(accessibilityStateChangeListener);
        Object objE4 = interfaceC3901q.E();
        if (zG || objE4 == companion.a()) {
            objE4 = new l() { // from class: c80.c
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return d.g(accessibilityManager, accessibilityStateChangeListener, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        C3833g1.c(j0Var, (l) objE4, interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3848i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(AccessibilityManager accessibilityManager, InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        boolean zD = d(accessibilityManager);
        lk0.a.INSTANCE.h("talkback").a(String.valueOf(zD), new Object[0]);
        interfaceC3848i2.setValue(Boolean.valueOf(zD));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 g(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener, C3812d1 DisposableEffect) {
        s.i(DisposableEffect, "$this$DisposableEffect");
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        return new a(accessibilityManager, accessibilityStateChangeListener);
    }
}
