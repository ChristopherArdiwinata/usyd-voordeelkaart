package h3;

import android.view.ActionMode;
import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lh3/f1;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lh3/s0;", "textActionModeCallback", "Landroid/view/ActionMode;", "b", "(Landroid/view/View;Lh3/s0;)Landroid/view/ActionMode;", "actionMode", "Ll30/j0;", "a", "(Landroid/view/ActionMode;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f34151a = new f1();

    private f1() {
    }

    public final void a(ActionMode actionMode) {
        g1.f34154a.a(actionMode);
    }

    public final ActionMode b(View view, s0 textActionModeCallback) {
        return g1.f34154a.b(view, new k0(textActionModeCallback), 1);
    }
}
