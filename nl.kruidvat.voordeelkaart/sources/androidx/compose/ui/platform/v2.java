package androidx.compose.ui.platform;

import android.view.View;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import u5.AccessibilityAction;
import u5.l;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: SemanticsUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lu5/q;", "configuration", "Lx5/s3;", "c", "(Lu5/q;)Lx5/s3;", "", "b", "(Lu5/q;)Ljava/lang/Float;", "", "Landroidx/compose/ui/platform/t2;", "", "id", "a", "(Ljava/util/List;I)Landroidx/compose/ui/platform/t2;", "Lu5/l;", "", "e", "(I)Ljava/lang/String;", "Landroidx/compose/ui/platform/n0;", "Landroid/view/View;", "d", "(Landroidx/compose/ui/platform/n0;I)Landroid/view/View;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v2 {
    public static final t2 a(List<t2> list, int i11) {
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (list.get(i12).getSemanticsNodeId() == i11) {
                return list.get(i12);
            }
        }
        return null;
    }

    public static final Float b(u5.q qVar) {
        z30.l lVar;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) u5.r.a(qVar, u5.p.f75213a.h());
        if (accessibilityAction == null || (lVar = (z30.l) accessibilityAction.a()) == null || !((Boolean) lVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final TextLayoutResult c(u5.q qVar) {
        z30.l lVar;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) u5.r.a(qVar, u5.p.f75213a.i());
        if (accessibilityAction == null || (lVar = (z30.l) accessibilityAction.a()) == null || !((Boolean) lVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    public static final View d(n0 n0Var, int i11) {
        Object next;
        Iterator<T> it = n0Var.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((n5.j0) ((Map.Entry) next).getKey()).getSemanticsId() == i11) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (androidx.compose.ui.viewinterop.b) entry.getValue();
        }
        return null;
    }

    public static final String e(int i11) {
        l.Companion companion = u5.l.INSTANCE;
        if (u5.l.m(i11, companion.a())) {
            return "android.widget.Button";
        }
        if (u5.l.m(i11, companion.c())) {
            return "android.widget.CheckBox";
        }
        if (u5.l.m(i11, companion.f())) {
            return "android.widget.RadioButton";
        }
        if (u5.l.m(i11, companion.e())) {
            return "android.widget.ImageView";
        }
        if (u5.l.m(i11, companion.d())) {
            return "android.widget.Spinner";
        }
        if (u5.l.m(i11, companion.i())) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
