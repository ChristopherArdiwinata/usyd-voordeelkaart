package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;
import t4.p;
import t4.s;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lo4/m;", "e", "(Lo4/m;)Lo4/m;", "Lo4/m$c;", "Landroid/view/View;", "g", "(Lo4/m$c;)Landroid/view/View;", "other", "", "d", "(Landroid/view/View;Landroid/view/View;)Z", "Lt4/s;", "focusOwner", "hostView", "embeddedView", "Landroid/graphics/Rect;", "f", "(Lt4/s;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final o4.m e(o4.m mVar) {
        return p.a(mVar.x(i.f5111d)).x(m.f5123d).x(k.f5118d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect f(s sVar, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        u4.g gVarE = sVar.e();
        if (gVarE == null) {
            return null;
        }
        return new Rect((((int) gVarE.getLeft()) + iArr[0]) - iArr2[0], (((int) gVarE.getTop()) + iArr[1]) - iArr2[1], (((int) gVarE.getRight()) + iArr[0]) - iArr2[0], (((int) gVarE.getBottom()) + iArr[1]) - iArr2[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View g(m.c cVar) {
        View viewC0 = n5.k.q(cVar.getNode()).c0();
        if (viewC0 != null) {
            return viewC0;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }
}
