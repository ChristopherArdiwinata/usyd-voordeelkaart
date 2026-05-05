package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfTextComponent;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LongTextComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfTextComponent;", "component", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "Ll30/j0;", "onObjectWithUrlSelected", "d", "(Lcom/ovolab/aswgandalf/model/GandalfTextComponent;Lz30/p;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h2 {
    public static final void d(final GandalfTextComponent gandalfTextComponent, final z30.p<? super Uri, ? super String, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(578250408);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(gandalfTextComponent) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i15 = i12 & 2;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                gandalfTextComponent = null;
            }
            if (i15 != 0) {
                pVar = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(578250408, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.LongTextComponent (LongTextComponent.kt:14)");
            }
            boolean zG = interfaceC3901qJ.G(gandalfTextComponent) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.e2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h2.e(gandalfTextComponent, pVar, (Context) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            androidx.compose.ui.viewinterop.e.a((z30.l) objE, null, null, interfaceC3901qJ, 0, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.f2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h2.g(gandalfTextComponent, pVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout e(GandalfTextComponent gandalfTextComponent, final z30.p pVar, Context context) {
        List<GandalfIconLinkComponent> gandalfIconLinkComponents;
        kotlin.jvm.internal.s.i(context, "context");
        final me0.i iVarC = me0.i.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(iVarC, "inflate(...)");
        me0.j jVarC = me0.j.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(jVarC, "inflate(...)");
        LinearLayout mainContainer = jVarC.f49759b;
        kotlin.jvm.internal.s.h(mainContainer, "mainContainer");
        mainContainer.removeAllViews();
        mainContainer.addView(iVarC.getRoot());
        if (gandalfTextComponent != null && (gandalfIconLinkComponents = gandalfTextComponent.getGandalfIconLinkComponents()) != null && !gandalfIconLinkComponents.isEmpty()) {
            iVarC.f49757e.setLinks(gandalfIconLinkComponents);
            iVarC.f49756d.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.g2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h2.f(iVarC, pVar, view);
                }
            });
        }
        return jVarC.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(me0.i iVar, z30.p pVar, View view) {
        String marqueeString = iVar.f49757e.getMarqueeString();
        String actualUrlLink = iVar.f49757e.getActualUrlLink();
        if (pVar != null) {
            pVar.invoke(Uri.parse(actualUrlLink), marqueeString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(GandalfTextComponent gandalfTextComponent, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(gandalfTextComponent, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
