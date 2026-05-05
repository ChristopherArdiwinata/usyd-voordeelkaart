package kotlin;

import android.content.res.Resources;
import com.adyen.threeds2.R;
import e3.a;
import e3.c;
import f3.g;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o3.g2;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ContextMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\u0011\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo3/g2;", "manager", "Lkotlin/Function0;", "Ll30/j0;", "content", "b", "(Lo3/g2;Lz30/p;Lz3/q;I)V", "Le3/a;", "Landroid/content/res/Resources;", "resources", "Lc3/d4;", "item", "", "enabled", "Lkotlin/Function1;", "Lf3/g;", "onClick", "d", "(Le3/a;Landroid/content/res/Resources;Lc3/d4;ZLz30/l;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 {
    public static final void b(final g2 g2Var, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2080741862);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2080741862, i12, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:33)");
            }
            y0.d(g2Var, pVar, interfaceC3901qJ, i12 & R.styleable.AppCompatTheme_windowNoTitle);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.l1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m1.c(g2Var, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(g2 g2Var, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(g2Var, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void d(a aVar, Resources resources, d4 d4Var, boolean z11, l<? super g, j0> lVar) {
        if (z11) {
            c.a(aVar, d4Var.getKey(), resources.getString(d4Var.getStringId()), d4Var.getDrawableId(), lVar);
        }
    }
}
