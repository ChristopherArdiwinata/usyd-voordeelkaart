package rd0;

import android.app.Activity;
import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.product.GSESGroup;
import com.ovolab.asw.consumer2.network.model.product.GSESItem;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ee0.y0;
import java.util.Iterator;
import java.util.List;
import kotlin.C3047i2;
import kotlin.C3350j;
import kotlin.C3423nc;
import kotlin.C3543w0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import n5.g;
import nl.kruidvat.customer.app.model.gses.GSESData;
import nl.kruidvat.customer.app.model.gses.GSESFootprintInfo;
import nl.kruidvat.customer.app.model.gses.GSESGeneralGroupInfo;
import nl.kruidvat.customer.app.model.gses.GSESScoreEnum;
import nl.kruidvat.customer.app.model.gses.ProductGSESModel;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductGsesComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001a%\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\b\u001a-\u0010\u0010\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\rH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\rH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aA\u0010\u001f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010$\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&²\u0006\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Ll30/j0;", "C", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz3/q;I)V", "Lkotlin/Function0;", "onMoreInfoClick", "F", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/a;Lz3/q;I)V", "R", "U", "Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "generalGroup", "Lkotlin/Function1;", "", "onToolTip", "l0", "(Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;Lz30/l;Lz3/q;I)V", OTUXParamsKeys.OT_UX_TITLE, "", "Lcom/ovolab/asw/consumer2/network/model/product/GSESItem;", "items", "M", "(Ljava/lang/String;Ljava/util/List;Lz30/l;Lz3/q;I)V", "data", "O", "(Lcom/ovolab/asw/consumer2/network/model/product/GSESItem;Lz30/l;Lz3/q;I)V", "text", "tooltipText", "Lo4/m;", "modifier", "i0", "(Ljava/lang/String;Ljava/lang/String;Lz30/l;Lo4/m;Lz3/q;II)V", "unit", "Lx5/b4;", "style", "n0", "(Ljava/lang/String;Ljava/lang/String;Lo4/m;Lx5/b4;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {
    public static final void C(final Product product, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        kotlin.jvm.internal.s.i(product, "product");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1116421826);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1116421826, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESBannerComponent (ProductGsesComponent.kt:79)");
            }
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, o0.c(nl.kruidvat.customer.app.core.c.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            final nl.kruidvat.customer.app.core.c cVar = (nl.kruidvat.customer.app.core.c) objE;
            final Activity activity = (Activity) interfaceC3901qJ.Q(d0.f.a());
            boolean zG = interfaceC3901qJ.G(activity) | interfaceC3901qJ.G(cVar);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: rd0.g0
                    @Override // z30.a
                    public final Object invoke() {
                        return n0.D(activity, cVar);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            F(product, (z30.a) objE2, interfaceC3901qJ, i12 & 14);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.E(product, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(Activity activity, nl.kruidvat.customer.app.core.c cVar) {
        if (activity != null) {
            cVar.E(activity);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(Product product, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        C(product, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(final Product product, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        GSESGeneralGroupInfo generalGroup;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-879986075);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-879986075, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESBannerComponentContent (ProductGsesComponent.kt:91)");
            }
            List<GSESGroup> gsesGroups = product.getGsesGroups();
            l30.j0 j0Var = null;
            ProductGSESModel productGSESModelF = gsesGroups != null ? nl.kruidvat.customer.app.model.gses.a.f(gsesGroups) : null;
            final GSESScoreEnum gsesProductImpactRating = (productGSESModelF == null || (generalGroup = productGSESModelF.getGeneralGroup()) == null) ? null : generalGroup.getGsesProductImpactRating();
            if (gsesProductImpactRating == null) {
                interfaceC3901qJ.Y(815476007);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(815476008);
                e.c cVarI = o4.e.INSTANCE.i();
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: rd0.i0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(n0.G(((Float) obj).floatValue()));
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                j00.q.q(null, (z30.l) objE, cVarI, null, null, null, h4.m.e(-1957493062, true, new z30.r() { // from class: rd0.j0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return n0.H(gsesProductImpactRating, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1573296, 57);
                interfaceC3901qJ.R();
                j0Var = l30.j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901qJ.Y(816185784);
                e.c cVarI2 = o4.e.INSTANCE.i();
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: rd0.k0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(n0.I(((Float) obj).floatValue()));
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                j00.q.q(null, (z30.l) objE2, cVarI2, null, null, null, h4.m.e(-347985280, true, new z30.r() { // from class: rd0.l0
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return n0.J(aVar, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1573296, 57);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(441948529);
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.m0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.L(product, aVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(float f11) {
        return f11 <= 1.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(GSESScoreEnum gSESScoreEnum, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1957493062, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESBannerComponentContent.<anonymous>.<anonymous> (ProductGsesComponent.kt:100)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(12));
            e.c cVarI = o4.e.INSTANCE.i();
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            k.c(gSESScoreEnum, interfaceC3901q, 0);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_banner_subtext, interfaceC3901q, 6), null, ce0.a.u0(), null, l6.x.g(13), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(float f11) {
        return f11 <= 1.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(final z30.a aVar, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-347985280, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESBannerComponentContent.<anonymous> (ProductGsesComponent.kt:118)");
            }
            t2.j jVar = t2.j.f70622a;
            float f11 = 8;
            j.f fVarR = jVar.r(l6.i.j(f11));
            e.Companion companion = o4.e.INSTANCE;
            e.c cVarI = companion.i();
            m.Companion companion2 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion2);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            k.e(interfaceC3901q, 0);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.r(l6.i.j(f11)), companion.k(), interfaceC3901q, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, companion2);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_empty_banner_subtext, interfaceC3901q, 6), null, ce0.a.u0(), null, l6.x.g(16), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_empty_banner_more_info, interfaceC3901q, 6);
            long jG = l6.x.g(13);
            long jG2 = l6.x.g(16);
            b6.m mVarB = ce0.c.b();
            long jV0 = ce0.a.v0();
            TextStyle textStyle = new TextStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773119, null);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: rd0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return n0.K(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(strB, n2.f0.p(companion2, false, null, null, null, (z30.a) objE, 15, null), jV0, null, jG, null, null, mVarB, 0L, null, null, jG2, 0, false, 0, 0, null, textStyle, interfaceC3901q, 12607872, 12582960, 128872);
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(Product product, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        F(product, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void M(final String str, final List<GSESItem> list, z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.l<? super String, l30.j0> lVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(838309060);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(list) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(838309060, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESFootprintComponent (ProductGsesComponent.kt:297)");
            }
            m.Companion companion = o4.m.INSTANCE;
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, companion);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i13 = i12;
            C3423nc.o(str, null, ce0.a.u0(), null, l6.x.g(20), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901qJ, (i13 & 14) | 14180736, 48, 259882);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_footprint_subheader, interfaceC3901q2, 6), null, ce0.a.v0(), null, l6.x.g(13), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q2, 12607872, 48, 259946);
            o4.m mVarP = e3.p(companion, 0.0f, l6.i.j(8), 1, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.r(l6.i.j(16)), companion2.k(), interfaceC3901q2, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarP);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB2);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            interfaceC3901q2.Y(906997317);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                O((GSESItem) it.next(), lVar, interfaceC3901q2, (i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            }
            lVar2 = lVar;
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            lVar2 = lVar;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.y
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.N(str, list, lVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(String str, List list, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        M(str, list, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void O(final com.ovolab.asw.consumer2.network.model.product.GSESItem r71, final z30.l<? super java.lang.String, l30.j0> r72, kotlin.InterfaceC3901q r73, final int r74) {
        /*
            Method dump skipped, instruction units count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rd0.n0.O(com.ovolab.asw.consumer2.network.model.product.GSESItem, z30.l, z3.q, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(GSESItem gSESItem, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        O(gSESItem, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void R(final Product product, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        kotlin.jvm.internal.s.i(product, "product");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2005663009);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2005663009, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESFullComponent (ProductGsesComponent.kt:153)");
            }
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, o0.c(nl.kruidvat.customer.app.core.c.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            final nl.kruidvat.customer.app.core.c cVar = (nl.kruidvat.customer.app.core.c) objE;
            final Activity activity = (Activity) interfaceC3901qJ.Q(d0.f.a());
            boolean zG = interfaceC3901qJ.G(activity) | interfaceC3901qJ.G(cVar);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: rd0.w
                    @Override // z30.a
                    public final Object invoke() {
                        return n0.S(activity, cVar);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            U(product, (z30.a) objE2, interfaceC3901qJ, i12 & 14);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.T(product, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(Activity activity, nl.kruidvat.customer.app.core.c cVar) {
        if (activity != null) {
            cVar.E(activity);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(Product product, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        R(product, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void U(final Product product, final z30.a<l30.j0> onMoreInfoClick, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        boolean z11;
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onMoreInfoClick, "onMoreInfoClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1899093790);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onMoreInfoClick) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1899093790, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESFullComponentContent (ProductGsesComponent.kt:165)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            List<GSESGroup> gsesGroups = product.getGsesGroups();
            if (gsesGroups == null || gsesGroups.isEmpty()) {
                gsesGroups = null;
            }
            if (gsesGroups == null) {
                interfaceC3901qJ.Y(1701356129);
                interfaceC3901qJ.R();
                z11 = true;
            } else {
                interfaceC3901qJ.Y(1701356130);
                ProductGSESModel productGSESModelF = nl.kruidvat.customer.app.model.gses.a.f(gsesGroups);
                GSESGeneralGroupInfo generalGroup = productGSESModelF.getGeneralGroup();
                if ((generalGroup != null ? generalGroup.getGsesProductImpactRating() : null) == null) {
                    interfaceC3901qJ.R();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                    if (interfaceC3878m4M != null) {
                        interfaceC3878m4M.a(new z30.p() { // from class: rd0.m
                            @Override // z30.p
                            public final Object invoke(Object obj, Object obj2) {
                                return n0.X(product, onMoreInfoClick, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                t2.j jVar = t2.j.f70622a;
                j.f fVarR = jVar.r(l6.i.j(16));
                m.Companion companion2 = o4.m.INSTANCE;
                e.Companion companion3 = o4.e.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion3.k(), interfaceC3901qJ, 6);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, companion2);
                g.Companion companion4 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion4.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
                C3970z5.g(interfaceC3901qC, companion4.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
                t2.j0 j0Var = t2.j0.f70646a;
                GSESGeneralGroupInfo generalGroup2 = productGSESModelF.getGeneralGroup();
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == companion.a()) {
                    objE2 = new z30.l() { // from class: rd0.n
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n0.Y(interfaceC3848i2, (String) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                l0(generalGroup2, (z30.l) objE2, interfaceC3901qJ, 48);
                InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.r(l6.i.j(32)), companion3.k(), interfaceC3901qJ, 6);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion2);
                z30.a<n5.g> aVarB2 = companion4.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB2);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion4.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                C3970z5.g(interfaceC3901qC2, companion4.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                GSESFootprintInfo circularFootprint = productGSESModelF.getCircularFootprint();
                if (circularFootprint == null) {
                    interfaceC3901qJ.Y(785451515);
                } else {
                    interfaceC3901qJ.Y(785451516);
                    GSESData info = circularFootprint.getInfo();
                    String label = info != null ? info.getLabel() : null;
                    GSESData info2 = circularFootprint.getInfo();
                    String value = info2 != null ? info2.getValue() : null;
                    GSESData info3 = circularFootprint.getInfo();
                    String str = label + " " + value + (info3 != null ? info3.getUnit() : null);
                    List<GSESItem> items = circularFootprint.getItems();
                    if (items == null) {
                        items = kotlin.collections.u.n();
                    }
                    Object objE3 = interfaceC3901qJ.E();
                    if (objE3 == companion.a()) {
                        objE3 = new z30.l() { // from class: rd0.o
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return n0.Z(interfaceC3848i2, (String) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE3);
                    }
                    M(str, items, (z30.l) objE3, interfaceC3901qJ, 384);
                    l30.j0 j0Var2 = l30.j0.f45804a;
                }
                interfaceC3901qJ.R();
                GSESFootprintInfo environmentalFootprint = productGSESModelF.getEnvironmentalFootprint();
                if (environmentalFootprint == null) {
                    interfaceC3901qJ.Y(785796731);
                } else {
                    interfaceC3901qJ.Y(785796732);
                    GSESData info4 = environmentalFootprint.getInfo();
                    String label2 = info4 != null ? info4.getLabel() : null;
                    GSESData info5 = environmentalFootprint.getInfo();
                    String value2 = info5 != null ? info5.getValue() : null;
                    GSESData info6 = environmentalFootprint.getInfo();
                    String str2 = label2 + " " + value2 + (info6 != null ? info6.getUnit() : null);
                    List<GSESItem> items2 = environmentalFootprint.getItems();
                    if (items2 == null) {
                        items2 = kotlin.collections.u.n();
                    }
                    Object objE4 = interfaceC3901qJ.E();
                    if (objE4 == companion.a()) {
                        objE4 = new z30.l() { // from class: rd0.p
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return n0.a0(interfaceC3848i2, (String) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE4);
                    }
                    M(str2, items2, (z30.l) objE4, interfaceC3901qJ, 384);
                    l30.j0 j0Var3 = l30.j0.f45804a;
                }
                interfaceC3901qJ.R();
                GSESFootprintInfo healthFootprint = productGSESModelF.getHealthFootprint();
                if (healthFootprint == null) {
                    interfaceC3901qJ.Y(786135003);
                } else {
                    interfaceC3901qJ.Y(786135004);
                    GSESData info7 = healthFootprint.getInfo();
                    String label3 = info7 != null ? info7.getLabel() : null;
                    GSESData info8 = healthFootprint.getInfo();
                    String value3 = info8 != null ? info8.getValue() : null;
                    GSESData info9 = healthFootprint.getInfo();
                    String str3 = label3 + " " + value3 + (info9 != null ? info9.getUnit() : null);
                    List<GSESItem> items3 = healthFootprint.getItems();
                    if (items3 == null) {
                        items3 = kotlin.collections.u.n();
                    }
                    Object objE5 = interfaceC3901qJ.E();
                    if (objE5 == companion.a()) {
                        objE5 = new z30.l() { // from class: rd0.q
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return n0.b0(interfaceC3848i2, (String) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE5);
                    }
                    M(str3, items3, (z30.l) objE5, interfaceC3901qJ, 384);
                    l30.j0 j0Var4 = l30.j0.f45804a;
                }
                interfaceC3901qJ.R();
                o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_footer_button, interfaceC3901qJ, 6);
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, r1.j(ce0.a.u0()), null, null, 12, null);
                boolean z12 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
                Object objE6 = interfaceC3901qJ.E();
                if (z12 || objE6 == companion.a()) {
                    objE6 = new z30.a() { // from class: rd0.r
                        @Override // z30.a
                        public final Object invoke() {
                            return n0.c0(onMoreInfoClick);
                        }
                    };
                    interfaceC3901qJ.w(objE6);
                }
                z11 = true;
                C3047i2.b(strB, mVarH, null, false, accessibleIconParams, false, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE6, interfaceC3901qJ, 48, 0, ErrorCodes.PROTOCOL_EXCEPTION);
                interfaceC3901qJ.y();
                interfaceC3901qJ.y();
                l30.j0 j0Var5 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            final String strV = V(interfaceC3848i2);
            if (strV == null) {
                interfaceC3901qJ.Y(1703256491);
            } else {
                interfaceC3901qJ.Y(1703256492);
                Object objE7 = interfaceC3901qJ.E();
                if (objE7 == companion.a()) {
                    objE7 = new z30.a() { // from class: rd0.s
                        @Override // z30.a
                        public final Object invoke() {
                            return n0.d0(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE7);
                }
                C3350j.b((z30.a) objE7, h4.m.e(-1443912831, z11, new z30.p() { // from class: rd0.t
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return n0.e0(interfaceC3848i2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901qJ, 54), null, null, null, null, h4.m.e(-2116826276, z11, new z30.p() { // from class: rd0.u
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return n0.g0(strV, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901qJ, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, interfaceC3901qJ, 1572918, 0, 16316);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var6 = l30.j0.f45804a;
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new z30.p() { // from class: rd0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.h0(product, onMoreInfoClick, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String V(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void W(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(Product product, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        U(product, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        W(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        W(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        W(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(InterfaceC3848i2 interfaceC3848i2, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        W(interfaceC3848i2, it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d0(InterfaceC3848i2 interfaceC3848i2) {
        W(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1443912831, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESFullComponentContent.<anonymous>.<anonymous> (ProductGsesComponent.kt:224)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: rd0.x
                    @Override // z30.a
                    public final Object invoke() {
                        return n0.f0(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3543w0.g((z30.a) objE, null, false, null, null, null, null, null, null, h.f65668a.h(), interfaceC3901q, 805306374, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(InterfaceC3848i2 interfaceC3848i2) {
        W(interfaceC3848i2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2116826276, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESFullComponentContent.<anonymous>.<anonymous> (ProductGsesComponent.kt:222)");
            }
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0(Product product, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        U(product, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i0(final java.lang.String r61, java.lang.String r62, z30.l<? super java.lang.String, l30.j0> r63, o4.m r64, kotlin.InterfaceC3901q r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rd0.n0.i0(java.lang.String, java.lang.String, z30.l, o4.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(z30.l lVar, String str) {
        lVar.invoke(str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k0(String str, String str2, z30.l lVar, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i0(str, str2, lVar, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void l0(final GSESGeneralGroupInfo gSESGeneralGroupInfo, final z30.l<? super String, l30.j0> lVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        String str;
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q3;
        InterfaceC3901q interfaceC3901q4;
        GSESData gsesCradleToGate;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-501724100);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(gSESGeneralGroupInfo) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-501724100, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.gses.ProductGSESHeaderComponent (ProductGsesComponent.kt:236)");
            }
            float f11 = 8;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            GSESData gsesProductImpactRatingPerc = gSESGeneralGroupInfo != null ? gSESGeneralGroupInfo.getGsesProductImpactRatingPerc() : null;
            if (gsesProductImpactRatingPerc == null) {
                interfaceC3901qJ.Y(-1407553177);
                interfaceC3901qJ.R();
                interfaceC3901q3 = interfaceC3901qJ;
                str = " ";
                i13 = 1;
                i14 = 6;
            } else {
                interfaceC3901qJ.Y(-1407553176);
                String label = gsesProductImpactRatingPerc.getLabel();
                String value = gsesProductImpactRatingPerc.getValue();
                String unit = gsesProductImpactRatingPerc.getUnit();
                str = " ";
                i13 = 1;
                i14 = 6;
                C3423nc.o(label + " " + value + unit, null, ce0.a.u0(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901qJ, 14180736, 48, 259882);
                interfaceC3901q3 = interfaceC3901qJ;
                interfaceC3901q3.R();
            }
            GSESData gtinToGPCClassification = gSESGeneralGroupInfo != null ? gSESGeneralGroupInfo.getGtinToGPCClassification() : null;
            if (gtinToGPCClassification == null) {
                interfaceC3901q3.Y(-1407195189);
                interfaceC3901q3.R();
                interfaceC3901q4 = interfaceC3901q3;
            } else {
                interfaceC3901q3.Y(-1407195188);
                GSESData gsesGPCClassAverage = gSESGeneralGroupInfo.getGsesGPCClassAverage();
                if (gsesGPCClassAverage == null) {
                    interfaceC3901q3.Y(930231527);
                    interfaceC3901q3.R();
                    interfaceC3901q4 = interfaceC3901q3;
                } else {
                    interfaceC3901q3.Y(930231528);
                    String label2 = gtinToGPCClassification.getLabel();
                    String strK = label2 != null ? y0.k(label2, gtinToGPCClassification.getValue()) : null;
                    InterfaceC3901q interfaceC3901q5 = interfaceC3901q3;
                    C3423nc.o(strK + str + gsesGPCClassAverage.getValue() + gsesGPCClassAverage.getUnit(), null, ce0.a.u0(), null, l6.x.g(16), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q5, 12607872, 48, 259946);
                    interfaceC3901q4 = interfaceC3901q5;
                    interfaceC3901q4.R();
                    l30.j0 j0Var2 = l30.j0.f45804a;
                }
                interfaceC3901q4.R();
            }
            interfaceC3901q2 = interfaceC3901q4;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_header_subtext, interfaceC3901q4, i14), null, ce0.a.v0(), null, l6.x.g(13), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q2, 12607872, 48, 259946);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_header_what_is_title, interfaceC3901q4, i14), e3.p(companion, 0.0f, l6.i.j(f11), i13, null), ce0.a.u0(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q2, 14180784, 48, 259880);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_details_gses_header_what_is_description, interfaceC3901q4, i14), null, ce0.a.u0(), null, l6.x.g(13), null, null, ce0.c.b(), 0L, null, null, l6.x.g(16), 0, false, 0, 0, null, null, interfaceC3901q2, 12607872, 48, 259946);
            i0((gSESGeneralGroupInfo == null || (gsesCradleToGate = gSESGeneralGroupInfo.getGsesCradleToGate()) == null) ? null : gsesCradleToGate.getValue(), "gsesCradleToGate", lVar, null, interfaceC3901q2, ((i12 << 3) & 896) | 48, 8);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rd0.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n0.m0(gSESGeneralGroupInfo, lVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m0(GSESGeneralGroupInfo gSESGeneralGroupInfo, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l0(gSESGeneralGroupInfo, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n0(final java.lang.String r38, java.lang.String r39, o4.m r40, final x5.TextStyle r41, kotlin.InterfaceC3901q r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rd0.n0.n0(java.lang.String, java.lang.String, o4.m, x5.b4, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o0(String str, String str2, o4.m mVar, TextStyle textStyle, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n0(str, str2, mVar, textStyle, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
