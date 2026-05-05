package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfBrand;
import com.ovolab.aswgandalf.model.GandalfBrandCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfCategory;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.C1421b;
import kotlin.C3126q1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;

/* JADX INFO: compiled from: BrandCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfBrandCarouselComponent;", "component", "", "isAutoPlayed", "Lkotlin/Function1;", "", "Ll30/j0;", "onClick", "d", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfBrandCarouselComponent;ZLz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final void d(o4.m mVar, final GandalfBrandCarouselComponent component, final boolean z11, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        ArrayList arrayList;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1941474154);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1941474154, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.BrandCarouselComposable (BrandCarouselComposable.kt:22)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i15 = i13;
            String header = component.getHeader();
            String headerColor = component.getHeaderColor();
            c7.f(t2.e3.p(o4.m.INSTANCE, l6.i.j(16), 0.0f, 2, null), header, null, headerColor != null ? v4.r1.j(C1421b.a(headerColor)) : null, null, null, interfaceC3901qJ, 6, 52);
            List<GandalfBrand> gandalfBrands = component.getGandalfBrands();
            if (gandalfBrands != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : gandalfBrands) {
                    GandalfBrand gandalfBrand = (GandalfBrand) obj;
                    if (gandalfBrand.getCategory() != null || gandalfBrand.getBrandUrl() != null) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            w1.f(arrayList, t2.x3.i(o4.m.INSTANCE, l6.i.j(80)), null, z11, l6.i.j(150), 0L, h4.m.e(1872639486, true, new z30.s() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.m
                @Override // z30.s
                public final Object y(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return p.e(onClick, (o4.m) obj2, ((Integer) obj3).intValue(), (GandalfBrand) obj4, (InterfaceC3901q) obj5, ((Integer) obj6).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i15 << 3) & 7168) | 1597488, 36);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.n
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return p.g(mVar3, component, z11, onClick, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(final z30.l lVar, o4.m modifier, int i11, final GandalfBrand item, InterfaceC3901q interfaceC3901q, int i12) {
        GandalfCategory category;
        GandalfImage image;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        kotlin.jvm.internal.s.i(item, "item");
        if (C3804c0.m()) {
            C3804c0.q(1872639486, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.BrandCarouselComposable.<anonymous>.<anonymous> (BrandCarouselComposable.kt:40)");
        }
        String url = (item == null || (category = item.getCategory()) == null || (image = category.getImage()) == null) ? null : image.getUrl();
        InterfaceC2414l interfaceC2414lE = InterfaceC2414l.INSTANCE.e();
        o4.m mVarD = t2.x3.d(modifier, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(item) | interfaceC3901q.X(lVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.o
                @Override // z30.a
                public final Object invoke() {
                    return p.f(item, lVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        C3126q1.b(url, ee0.l0.l(mVarD, (z30.a) objE), null, null, interfaceC2414lE, null, null, interfaceC3901q, 24576, 108);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(GandalfBrand gandalfBrand, z30.l lVar) {
        String brandUrl;
        if (gandalfBrand != null && (brandUrl = gandalfBrand.getBrandUrl()) != null) {
            lVar.invoke(brandUrl);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GandalfBrandCarouselComponent gandalfBrandCarouselComponent, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, gandalfBrandCarouselComponent, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
