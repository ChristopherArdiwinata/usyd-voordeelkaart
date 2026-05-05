package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfFeaturedComponent;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.utils.l0;

/* JADX INFO: compiled from: QuickLinksComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0016\u0010\u0010\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0013²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;", "componentQuickLinks", "Lcom/ovolab/aswgandalf/model/GandalfFeaturedComponent;", "componentFeatured", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "Ll30/j0;", "onObjectWithUrlSelected", "e", "(Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;Lcom/ovolab/aswgandalf/model/GandalfFeaturedComponent;Lz30/p;Lz3/q;II)V", "", "a", "I", "ITEMS_PER_PAGE", "b", "selectedItemPos", "Lnl/kruidvat/customer/app/ui/gandalf/composable/z5;", "adapter", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f53609a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f53610b;

    /* JADX INFO: compiled from: QuickLinksComponent.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"nl/kruidvat/customer/app/ui/gandalf/composable/m6$a", "Lnl/kruidvat/customer/utils/l0$c;", "", "snapPosition", "Ll30/j0;", "a", "(I)V", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements l0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ me0.f f53611a;

        a(me0.f fVar) {
            this.f53611a = fVar;
        }

        @Override // nl.kruidvat.customer.utils.l0.c
        public void a(int snapPosition) {
            if (m6.f53610b == snapPosition) {
                return;
            }
            m6.f53610b = snapPosition;
            RecyclerView.h adapter = this.f53611a.f49746b.getAdapter();
            if (adapter != null) {
                adapter.j();
            }
        }

        @Override // nl.kruidvat.customer.utils.l0.c
        public void b(int snapPosition) {
            if (m6.f53610b == snapPosition) {
                return;
            }
            m6.f53610b = snapPosition;
            RecyclerView.h adapter = this.f53611a.f49746b.getAdapter();
            if (adapter != null) {
                adapter.j();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(com.ovolab.aswgandalf.model.GandalfQuickLinksComponent r16, com.ovolab.aswgandalf.model.GandalfFeaturedComponent r17, z30.p<? super android.net.Uri, ? super java.lang.String, l30.j0> r18, kotlin.InterfaceC3901q r19, final int r20, final int r21) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.m6.e(com.ovolab.aswgandalf.model.GandalfQuickLinksComponent, com.ovolab.aswgandalf.model.GandalfFeaturedComponent, z30.p, z3.q, int, int):void");
    }

    private static final z5 f(InterfaceC3848i2<z5> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void g(InterfaceC3848i2<z5> interfaceC3848i2, z5 z5Var) {
        interfaceC3848i2.setValue(z5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout h(GandalfFeaturedComponent gandalfFeaturedComponent, GandalfQuickLinksComponent gandalfQuickLinksComponent, final z30.p pVar, InterfaceC3848i2 interfaceC3848i2, final Context context) {
        List<GandalfIconLinkComponent> listN;
        List<GandalfIconLinkComponent> gandalfIconLinkComponents;
        kotlin.jvm.internal.s.i(context, "context");
        final me0.f fVarC = me0.f.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(fVarC, "inflate(...)");
        me0.h hVarC = me0.h.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(hVarC, "inflate(...)");
        LinearLayout mainContainer = hVarC.f49752b;
        kotlin.jvm.internal.s.h(mainContainer, "mainContainer");
        mainContainer.removeAllViews();
        mainContainer.addView(fVarC.getRoot());
        nl.kruidvat.customer.utils.l0 l0Var = new nl.kruidvat.customer.utils.l0(f53609a);
        l0Var.b(fVarC.f49746b);
        l0Var.D(new a(fVarC));
        LinearLayout root = hVarC.getRoot();
        boolean z11 = false;
        if (gandalfFeaturedComponent == null || root.getLayoutParams() == null) {
            final androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(context, 0);
            RecyclerView rvQuickLinks = fVarC.f49746b;
            kotlin.jvm.internal.s.h(rvQuickLinks, "rvQuickLinks");
            te0.i.a(rvQuickLinks, new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.k6
                @Override // z30.a
                public final Object invoke() {
                    return m6.i(context, fVarC, iVar);
                }
            });
            fVarC.f49746b.j(iVar);
            l0Var.b(fVarC.f49746b);
        } else {
            root.getLayoutParams().width = nl.kruidvat.customer.utils.i0.f54851a.a(context);
            androidx.recyclerview.widget.i iVar2 = new androidx.recyclerview.widget.i(context, 0);
            Drawable drawableF = b7.a.f(context, nl.kruidvat.voordeelkaart.R.drawable.space_16dp);
            if (drawableF != null) {
                iVar2.l(drawableF);
                fVarC.f49746b.j(iVar2);
            }
            l0Var.b(null);
        }
        if (gandalfQuickLinksComponent == null || (listN = gandalfQuickLinksComponent.getGandalfIconLinkComponents()) == null) {
            List<GandalfIconLinkComponent> gandalfIconLinkComponents2 = gandalfFeaturedComponent != null ? gandalfFeaturedComponent.getGandalfIconLinkComponents() : null;
            listN = gandalfIconLinkComponents2 == null ? kotlin.collections.u.n() : gandalfIconLinkComponents2;
        }
        if (gandalfFeaturedComponent != null && (gandalfIconLinkComponents = gandalfFeaturedComponent.getGandalfIconLinkComponents()) != null) {
            z11 = !gandalfIconLinkComponents.isEmpty();
        }
        g(interfaceC3848i2, new z5(listN, z11, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.l6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m6.j(pVar, (GandalfIconLinkComponent) obj);
            }
        }));
        fVarC.f49746b.setAdapter(f(interfaceC3848i2));
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(Context context, me0.f fVar, androidx.recyclerview.widget.i iVar) {
        Drawable drawableF = b7.a.f(context, nl.kruidvat.voordeelkaart.R.drawable.quicklinks_separator);
        if (drawableF != null) {
            iVar.l(drawableF);
        }
        fVar.f49746b.j(iVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(z30.p pVar, GandalfIconLinkComponent it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (pVar != null) {
            String strU = nl.kruidvat.customer.app.core.c.INSTANCE.u(it.getLocalizedUrl());
            if (strU == null) {
                strU = "";
            }
            pVar.invoke(Uri.parse(strU), it.getName());
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(GandalfQuickLinksComponent gandalfQuickLinksComponent, GandalfFeaturedComponent gandalfFeaturedComponent, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(gandalfQuickLinksComponent, gandalfFeaturedComponent, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
