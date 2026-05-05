package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ln5/j0;", "", "a", "(Ln5/j0;)Z", "isOutMostLookaheadRoot", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {
    public static final boolean a(j0 j0Var) {
        if (j0Var.getLookaheadRoot() == null) {
            return false;
        }
        j0 j0VarC0 = j0Var.C0();
        return (j0VarC0 != null ? j0VarC0.getLookaheadRoot() : null) == null || j0Var.getLayoutDelegate().getDetachedFromParentLookaheadPass();
    }
}
