package qa0;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessibilityExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/accessibility/AccessibilityManager;", "a", "(Lz3/q;I)Landroid/view/accessibility/AccessibilityManager;", "", "b", "(Lz3/q;I)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final AccessibilityManager a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1844408680, i11, -1, "nl.kruidvat.customer.app.ui.accessibility.getAccessibilityManager (AccessibilityExt.kt:8)");
        }
        Object systemService = ((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d())).getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return accessibilityManager;
    }

    public static final boolean b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-159464946, i11, -1, "nl.kruidvat.customer.app.ui.accessibility.isTalkbackEnabled (AccessibilityExt.kt:19)");
        }
        boolean z11 = false;
        AccessibilityManager accessibilityManagerA = a(interfaceC3901q, 0);
        if (accessibilityManagerA != null && accessibilityManagerA.isTouchExplorationEnabled()) {
            z11 = true;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return z11;
    }
}
