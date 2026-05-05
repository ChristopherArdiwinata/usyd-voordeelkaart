package d3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.adyen.threeds2.R;
import f3.g;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import n2.q0;
import x5.z3;
import z30.l;

/* JADX INFO: compiled from: ProcessText.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Le3/a;", "Landroid/content/Context;", "context", "", "editable", "", "text", "Lx5/z3;", "selection", "Ll30/j0;", "b", "(Le3/a;Landroid/content/Context;ZLjava/lang/CharSequence;J)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void b(e3.a aVar, Context context, final boolean z11, final CharSequence charSequence, final long j11) {
        if (!q0.isSmartSelectionEnabled || z3.h(j11) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List<ResolveInfo> listJ = c.f23019a.j(context2);
        if (listJ.isEmpty()) {
            return;
        }
        aVar.d();
        int size = listJ.size();
        int i11 = 0;
        while (i11 < size) {
            final ResolveInfo resolveInfo = listJ.get(i11);
            e3.c.b(aVar, new f3.a(i11), resolveInfo.loadLabel(packageManager).toString(), 0, new l() { // from class: d3.d
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return e.c(context2, resolveInfo, z11, charSequence, j11, (g) obj);
                }
            }, 4, null);
            i11++;
            context2 = context;
        }
        aVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(Context context, ResolveInfo resolveInfo, boolean z11, CharSequence charSequence, long j11, g gVar) {
        c.f23019a.e().y(context, resolveInfo, Boolean.valueOf(z11), charSequence, z3.b(j11));
        gVar.close();
        return j0.f45804a;
    }
}
