package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.utils.l0;

/* JADX INFO: compiled from: QuickLinksBoxedComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0016²\u0006\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;", "component", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "Ll30/j0;", "onObjectWithUrlSelected", "e", "(Lcom/ovolab/aswgandalf/model/GandalfQuickLinksComponent;Lz30/p;Lz3/q;II)V", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", "list", "n", "(Ljava/util/List;)Ljava/util/List;", "", "a", "I", "MAX_NUM_ITEMS", "b", "selectedItemPos", "Lnl/kruidvat/customer/app/ui/gandalf/composable/c6;", "adapter", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f53462a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f53463b;

    /* JADX INFO: compiled from: QuickLinksBoxedComponent.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"nl/kruidvat/customer/app/ui/gandalf/composable/h6$a", "Lnl/kruidvat/customer/utils/l0$c;", "", "snapPosition", "Ll30/j0;", "a", "(I)V", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements l0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ me0.g f53464a;

        a(me0.g gVar) {
            this.f53464a = gVar;
        }

        @Override // nl.kruidvat.customer.utils.l0.c
        public void a(int snapPosition) {
            if (h6.f53463b == snapPosition) {
                return;
            }
            h6.f53463b = snapPosition;
            RecyclerView.h adapter = this.f53464a.f49750d.getAdapter();
            if (adapter != null) {
                adapter.j();
            }
        }

        @Override // nl.kruidvat.customer.utils.l0.c
        public void b(int snapPosition) {
            if (h6.f53463b == snapPosition) {
                return;
            }
            h6.f53463b = snapPosition;
            RecyclerView.h adapter = this.f53464a.f49750d.getAdapter();
            if (adapter != null) {
                adapter.j();
            }
        }
    }

    public static final void e(final GandalfQuickLinksComponent gandalfQuickLinksComponent, final z30.p<? super Uri, ? super String, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-314279591);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(gandalfQuickLinksComponent) ? 4 : 2) | i11;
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
                gandalfQuickLinksComponent = null;
            }
            if (i15 != 0) {
                pVar = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(-314279591, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.QuickLinksBoxedComponent (QuickLinksBoxedComponent.kt:39)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zG = interfaceC3901qJ.G(gandalfQuickLinksComponent) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.d6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return h6.h(gandalfQuickLinksComponent, pVar, interfaceC3848i2, (Context) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            androidx.compose.ui.viewinterop.e.a((z30.l) objE2, t2.e3.n(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16)), null, interfaceC3901qJ, 48, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.e6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h6.k(gandalfQuickLinksComponent, pVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final c6 f(InterfaceC3848i2<c6> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void g(InterfaceC3848i2<c6> interfaceC3848i2, c6 c6Var) {
        interfaceC3848i2.setValue(c6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout h(GandalfQuickLinksComponent gandalfQuickLinksComponent, final z30.p pVar, InterfaceC3848i2 interfaceC3848i2, final Context context) {
        List<GandalfIconLinkComponent> listN;
        kotlin.jvm.internal.s.i(context, "context");
        final me0.g gVarC = me0.g.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(gVarC, "inflate(...)");
        me0.h hVarC = me0.h.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(hVarC, "inflate(...)");
        LinearLayout mainContainer = hVarC.f49752b;
        kotlin.jvm.internal.s.h(mainContainer, "mainContainer");
        mainContainer.removeAllViews();
        mainContainer.addView(gVarC.getRoot());
        nl.kruidvat.customer.utils.l0 l0Var = new nl.kruidvat.customer.utils.l0(f53462a);
        l0Var.b(gVarC.f49750d);
        l0Var.D(new a(gVarC));
        final androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(context, 0);
        TextView textView = gVarC.f49748b;
        String title = gandalfQuickLinksComponent != null ? gandalfQuickLinksComponent.getTitle() : null;
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        mainContainer.setBackground(b7.a.f(context, nl.kruidvat.voordeelkaart.R.drawable.bg_border1_cr0_colorblack));
        RecyclerView rvQuickLinks = gVarC.f49750d;
        kotlin.jvm.internal.s.h(rvQuickLinks, "rvQuickLinks");
        te0.i.a(rvQuickLinks, new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.f6
            @Override // z30.a
            public final Object invoke() {
                return h6.i(context, gVarC, iVar);
            }
        });
        l0Var.b(gVarC.f49750d);
        if (gandalfQuickLinksComponent == null || (listN = gandalfQuickLinksComponent.getGandalfIconLinkComponents()) == null) {
            List<GandalfIconLinkComponent> gandalfIconLinkComponents = gandalfQuickLinksComponent != null ? gandalfQuickLinksComponent.getGandalfIconLinkComponents() : null;
            listN = gandalfIconLinkComponents == null ? kotlin.collections.u.n() : gandalfIconLinkComponents;
        }
        List<GandalfIconLinkComponent> listN2 = n(listN);
        g(interfaceC3848i2, new c6(listN2, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.g6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return h6.j(pVar, (GandalfIconLinkComponent) obj);
            }
        }));
        gVarC.f49750d.setLayoutManager(KVUtils.f52869a.c(context, listN2.size()));
        gVarC.f49750d.setAdapter(f(interfaceC3848i2));
        return hVarC.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(Context context, me0.g gVar, androidx.recyclerview.widget.i iVar) {
        Drawable drawableF = b7.a.f(context, nl.kruidvat.voordeelkaart.R.drawable.quicklinks_separator);
        if (drawableF != null) {
            iVar.l(drawableF);
        }
        gVar.f49750d.j(iVar);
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
    public static final l30.j0 k(GandalfQuickLinksComponent gandalfQuickLinksComponent, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(gandalfQuickLinksComponent, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final List<GandalfIconLinkComponent> n(List<GandalfIconLinkComponent> list) {
        List<GandalfIconLinkComponent> listN1 = kotlin.collections.u.n1(list);
        int size = listN1.size();
        int i11 = f53462a;
        return size > i11 ? kotlin.collections.u.b1(listN1, i11) : listN1;
    }
}
