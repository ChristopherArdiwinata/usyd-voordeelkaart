package d0;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.view.C1400h1;
import androidx.view.C1402i1;
import androidx.view.ComponentActivity;
import com.adyen.threeds2.R;
import kotlin.AbstractC3818e0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/activity/ComponentActivity;", "Lz3/e0;", "parent", "Lkotlin/Function0;", "Ll30/j0;", "content", "a", "(Landroidx/activity/ComponentActivity;Lz3/e0;Lz30/p;)V", "c", "(Landroidx/activity/ComponentActivity;)V", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultActivityContentLayoutParams", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f22949a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(ComponentActivity componentActivity, AbstractC3818e0 abstractC3818e0, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(abstractC3818e0);
            composeView.setContent(pVar);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.setParentCompositionContext(abstractC3818e0);
        composeView2.setContent(pVar);
        c(componentActivity);
        componentActivity.setContentView(composeView2, f22949a);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, AbstractC3818e0 abstractC3818e0, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            abstractC3818e0 = null;
        }
        a(componentActivity, abstractC3818e0, pVar);
    }

    private static final void c(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (C1400h1.a(decorView) == null) {
            C1400h1.b(decorView, componentActivity);
        }
        if (C1402i1.a(decorView) == null) {
            C1402i1.b(decorView, componentActivity);
        }
        if (ba.l.a(decorView) == null) {
            ba.l.b(decorView, componentActivity);
        }
    }
}
