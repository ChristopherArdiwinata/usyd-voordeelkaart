package yd0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.lf;
import kotlin.oa;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: DeliveryPromiseComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "modifier", "Lyd0/t;", "deliveryPromise", "Lkotlin/Function0;", "Ll30/j0;", "onSelect", "Lkotlin/Function1;", "onMissingProductsClick", "g", "(Lo4/m;Lyd0/t;Lz30/a;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {
    public static final void g(o4.m mVar, final DeliveryPromiseUiModel deliveryPromise, final z30.a<l30.j0> onSelect, final z30.l<? super DeliveryPromiseUiModel, l30.j0> onMissingProductsClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        z4.c cVarC;
        m.Companion companion;
        kotlin.jvm.internal.s.i(deliveryPromise, "deliveryPromise");
        kotlin.jvm.internal.s.i(onSelect, "onSelect");
        kotlin.jvm.internal.s.i(onMissingProductsClick, "onMissingProductsClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-327100850);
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
            i13 |= interfaceC3901qJ.G(deliveryPromise) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onSelect) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onMissingProductsClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 1171) != 1170, i15 & 1)) {
            final o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-327100850, i15, -1, "nl.kruidvat.customer.app.ui.store.DeliveryPromiseComposable (DeliveryPromiseComposable.kt:51)");
            }
            String strD = deliveryPromise.d();
            if (strD == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: yd0.m
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return s.h(mVar4, deliveryPromise, onSelect, onMissingProductsClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            o4.m mVar5 = mVar4;
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            interfaceC3901qJ.Y(-811288637);
            float f11 = 8;
            o4.m mVarA = s4.f.a(n2.j.c(mVar5, ce0.a.c(), b3.g.c(l6.i.j(f11))), b3.g.c(l6.i.j(f11)));
            if (deliveryPromise.getIsEnabled()) {
                interfaceC3901qJ.Y(1630773346);
                boolean z11 = (i15 & 896) == 256;
                Object objE = interfaceC3901qJ.E();
                if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: yd0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return s.i(onSelect);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                mVarA = ee0.l0.l(mVarA, (z30.a) objE);
            } else {
                interfaceC3901qJ.Y(1630774658);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            o4.m mVarH = n2.p.h(mVarA, l6.i.j(1), deliveryPromise.getIsEnabled() ? ce0.a.i() : ce0.a.j(), b3.g.c(l6.i.j(f11)));
            boolean zG = interfaceC3901qJ.G(deliveryPromise) | interfaceC3901qJ.G(context);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: yd0.o
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.j(deliveryPromise, context, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarC = u5.w.c(mVarH, true, (z30.l) objE2);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarH2 = x3.h(companion4, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f12 = 16;
            o4.m mVarH3 = x3.h(e3.n(companion4, l6.i.j(f12)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(l6.i.j(f11)), companion2.l(), interfaceC3901qJ, 6);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarH3);
            z30.a<n5.g> aVarB3 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            u3 u3Var = u3.f70811a;
            if (deliveryPromise.getIsSelected()) {
                interfaceC3901qJ.Y(510444896);
                cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_selected_entry, interfaceC3901qJ, 6);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(510448094);
                cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_select_entry, interfaceC3901qJ, 6);
                interfaceC3901qJ.R();
            }
            long jH = v4.r1.INSTANCE.h();
            int i16 = z4.c.f91912g;
            C3559x2.e(cVarC, "selection", null, jH, interfaceC3901qJ, i16 | 3120, 4);
            o4.m mVarE4 = t3.e(u3Var, companion4, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901qJ, mVarE4);
            z30.a<n5.g> aVarB4 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
            C3970z5.g(interfaceC3901qC4, companion3.a());
            C3970z5.i(interfaceC3901qC4, mVarE5, companion3.e());
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(strD, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(deliveryPromise.getIsEnabled() ? ce0.a.u0() : ce0.a.j(), jG, FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901q2 = interfaceC3901qJ;
            float f13 = 4;
            o4.m mVarR = e3.r(companion4, 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null);
            String strC = deliveryPromise.c();
            if (strC == null) {
                strC = "";
            }
            long jG3 = l6.x.g(16);
            long jG4 = l6.x.g(20);
            lf.h(strC, mVarR, new TextStyle(deliveryPromise.getIsEnabled() ? ce0.a.u0() : ce0.a.j(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), false, interfaceC3901q2, 48, 8);
            if (deliveryPromise.getIsEnabled()) {
                interfaceC3901q2.Y(-692201246);
                String strG = deliveryPromise.g();
                if (strG == null) {
                    interfaceC3901q2.Y(-692139928);
                    interfaceC3901q2.R();
                    companion = companion4;
                } else if (kotlin.jvm.internal.s.e(strG, s5.f.b(nl.kruidvat.voordeelkaart.R.string.summary_gratis, interfaceC3901q2, 6))) {
                    interfaceC3901q2.Y(-692009945);
                    C3423nc.o(strG, e3.r(companion4, 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.Q(), l6.x.g(16), new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 0, 131068);
                    interfaceC3901q2 = interfaceC3901q2;
                    interfaceC3901q2.R();
                    companion = companion4;
                } else {
                    interfaceC3901q2.Y(-691376553);
                    o4.m mVarR2 = e3.r(companion4, 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null);
                    companion = companion4;
                    oa.A(mVarR2, strG, null, null, null, 0L, null, 0L, false, false, false, false, null, false, null, interfaceC3901q2, 805306374, 0, 32252);
                    interfaceC3901q2 = interfaceC3901q2;
                    interfaceC3901q2.R();
                }
            } else {
                companion = companion4;
                interfaceC3901q2.Y(-697241846);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (deliveryPromise.getHasMissingProduct() && deliveryPromise.getIsEnabled()) {
                interfaceC3901q2.Y(1888791340);
                C3353j2.h(x3.h(companion, 0.0f, 1, null), 0.0f, ce0.a.j(), interfaceC3901q2, 390, 2);
                o4.m mVarH4 = x3.h(companion, 0.0f, 1, null);
                boolean zG2 = interfaceC3901q2.G(deliveryPromise) | ((i15 & 7168) == 2048);
                Object objE3 = interfaceC3901q2.E();
                if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: yd0.p
                        @Override // z30.a
                        public final Object invoke() {
                            return s.k(deliveryPromise, onMissingProductsClick);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                o4.m mVarL = ee0.l0.l(mVarH4, (z30.a) objE3);
                Object objE4 = interfaceC3901q2.E();
                if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.l() { // from class: yd0.q
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return s.l((u5.i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                o4.m mVarC2 = u5.w.c(mVarL, true, (z30.l) objE4);
                InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.h(), companion2.i(), interfaceC3901q2, 54);
                int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
                o4.m mVarE6 = o4.k.e(interfaceC3901q2, mVarC2);
                z30.a<n5.g> aVarB5 = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB5);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC5, interfaceC2455v0B2, companion3.d());
                C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
                C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
                C3970z5.g(interfaceC3901qC5, companion3.a());
                C3970z5.i(interfaceC3901qC5, mVarE6, companion3.e());
                o4.m mVarN = e3.n(companion, l6.i.j(f12));
                InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_missing_products_action, interfaceC3901q2, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 48, 0, 131068);
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right, interfaceC3901q3, 6), "chevron right", x3.r(e3.r(companion, 0.0f, 0.0f, l6.i.j(f12), 0.0f, 11, null), l6.i.j(f12)), ce0.a.u0(), interfaceC3901q3, i16 | 3504, 0);
                interfaceC3901q2 = interfaceC3901q3;
                interfaceC3901q2.y();
            } else {
                interfaceC3901q2.Y(1882416624);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: yd0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s.m(mVar3, deliveryPromise, onSelect, onMissingProductsClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, DeliveryPromiseUiModel deliveryPromiseUiModel, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, deliveryPromiseUiModel, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(DeliveryPromiseUiModel deliveryPromiseUiModel, Context context, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.f());
        deliveryPromiseUiModel.getIsSelected();
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_content_description_is_selected);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        u5.g0.b0(semantics, string);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(DeliveryPromiseUiModel deliveryPromiseUiModel, z30.l lVar) {
        lVar.invoke(deliveryPromiseUiModel);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, DeliveryPromiseUiModel deliveryPromiseUiModel, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, deliveryPromiseUiModel, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
