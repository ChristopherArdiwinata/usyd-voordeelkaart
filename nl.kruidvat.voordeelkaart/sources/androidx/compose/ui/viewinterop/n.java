package androidx.compose.ui.viewinterop;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;
import t4.v;
import t4.z;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/viewinterop/n;", "Lo4/m$c;", "Lt4/z;", "<init>", "()V", "Lt4/v;", "focusProperties", "Ll30/j0;", "j2", "(Lt4/v;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n extends m.c implements z {
    @Override // t4.z
    public void j2(v focusProperties) {
        u4.g gVarA;
        View viewG = h.g(this);
        focusProperties.j(getNode().getIsAttached() && h.g(this).hasFocusable());
        View viewFindFocus = viewG.findFocus();
        if (viewFindFocus == null || (gVarA = t4.l.a(viewFindFocus, viewG)) == null) {
            return;
        }
        focusProperties.m(gVarA);
    }
}
