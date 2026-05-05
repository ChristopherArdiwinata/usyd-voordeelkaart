package n5;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DelegatableNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln5/j;", "Landroid/view/View;", "a", "(Ln5/j;)Landroid/view/View;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final View a(j jVar) {
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objB = n0.b(k.q(jVar));
        kotlin.jvm.internal.s.g(objB, "null cannot be cast to non-null type android.view.View");
        return (View) objB;
    }
}
