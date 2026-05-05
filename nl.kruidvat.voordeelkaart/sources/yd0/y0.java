package yd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.store.PickupLocation;
import com.ovolab.asw.consumer2.network.model.store.StoreAddress;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3007e2;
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
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: StoreItemComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lo4/m;", "modifier", "Lyd0/v;", "store", "Lkotlin/Function0;", "Ll30/j0;", "onStoreSelect", "Lkotlin/Function1;", "onStoreDetail", "h", "(Lo4/m;Lyd0/v;Lz30/a;Lz30/l;Lz3/q;II)V", "", "text", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "f", "(Lo4/m;Ljava/lang/String;JLz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {
    public static final void f(o4.m mVar, final String text, final long j11, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(text, "text");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1611069233);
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
            i13 |= interfaceC3901qJ.X(text) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1611069233, i13, -1, "nl.kruidvat.customer.app.ui.store.StoreItemAvailablePickupLabel (StoreItemComposable.kt:210)");
            }
            float f11 = 4;
            o4.m mVarH = n2.p.h(s4.f.a(mVar4, b3.g.c(l6.i.j(f11))), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f11)));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVar5 = mVar4;
            C3423nc.o(text, e3.o(o4.m.INSTANCE, l6.i.j(8), l6.i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j11, l6.x.g(10), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(12), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, (i13 >> 3) & 14, 0, 131068);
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
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.x0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.g(mVar3, text, j11, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, String str, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, str, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final PickupStoreResponseUiModel store, final z30.a<l30.j0> onStoreSelect, final z30.l<? super PickupStoreResponseUiModel, l30.j0> onStoreDetail, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        o4.m mVar3;
        int i14;
        m.Companion companion;
        int i15;
        int i16;
        m.Companion companion2;
        m.Companion companion3;
        float f11;
        int i17;
        StoreMasterData storeMasterData;
        StoreAddress address;
        StoreMasterData storeMasterData2;
        StoreAddress address2;
        StoreMasterData storeMasterData3;
        StoreAddress address3;
        kotlin.jvm.internal.s.i(store, "store");
        kotlin.jvm.internal.s.i(onStoreSelect, "onStoreSelect");
        kotlin.jvm.internal.s.i(onStoreDetail, "onStoreDetail");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1470616851);
        int i18 = i12 & 1;
        if (i18 != 0) {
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
            i13 |= interfaceC3901qJ.G(store) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onStoreSelect) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onStoreDetail) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i19 = i13;
        if (interfaceC3901qJ.q((i19 & 1171) != 1170, i19 & 1)) {
            o4.m mVar4 = i18 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1470616851, i19, -1, "nl.kruidvat.customer.app.ui.store.StoreItemComposable (StoreItemComposable.kt:66)");
            }
            boolean zG = ((i19 & 7168) == 2048) | interfaceC3901qJ.G(store);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yd0.t0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.i(onStoreDetail, store);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            float f12 = 16;
            o4.m mVarR = e3.r(ee0.l0.l(mVar4, (z30.a) objE), 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion4.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            t2.j0 j0Var = t2.j0.f70646a;
            StringBuilder sb2 = new StringBuilder();
            PickupLocation pickupLocation = store.getPickupStoreResponse().getPickupLocation();
            String addressLine = (pickupLocation == null || (storeMasterData3 = pickupLocation.getStoreMasterData()) == null || (address3 = storeMasterData3.getAddress()) == null) ? null : address3.getAddressLine();
            PickupLocation pickupLocation2 = store.getPickupStoreResponse().getPickupLocation();
            String postalCode = (pickupLocation2 == null || (storeMasterData2 = pickupLocation2.getStoreMasterData()) == null || (address2 = storeMasterData2.getAddress()) == null) ? null : address2.getPostalCode();
            PickupLocation pickupLocation3 = store.getPickupStoreResponse().getPickupLocation();
            String city = (pickupLocation3 == null || (storeMasterData = pickupLocation3.getStoreMasterData()) == null || (address = storeMasterData.getAddress()) == null) ? null : address.getCity();
            if (addressLine != null && addressLine.length() != 0) {
                sb2.append(addressLine);
                sb2.append("\n");
            }
            if (postalCode != null && postalCode.length() != 0) {
                sb2.append(postalCode);
                sb2.append(", ");
            }
            if (city != null && city.length() != 0) {
                sb2.append(city);
            }
            String string = sb2.toString();
            m.Companion companion6 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(e3.p(companion6, l6.i.j(f12), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), companion4.i(), interfaceC3901qJ, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH);
            z30.a<n5.g> aVarB2 = companion5.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            o4.m mVarA = u3.f70811a.a(companion6, 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion4.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA);
            z30.a<n5.g> aVarB3 = companion5.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion5.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
            C3970z5.g(interfaceC3901qC3, companion5.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
            o4.m mVarH2 = x3.h(companion6, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.j(), companion4.l(), interfaceC3901qJ, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB4 = companion5.b();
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
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0B2, companion5.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion5.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion5.c());
            C3970z5.g(interfaceC3901qC4, companion5.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion5.e());
            o4.m mVarI = x3.i(companion6, l6.i.j(20));
            z4.c cVarC = s5.d.c(2131165878, interfaceC3901qJ, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_kv_logo, interfaceC3901qJ, 6);
            long jH = v4.r1.INSTANCE.h();
            int i21 = z4.c.f91912g;
            mVar3 = mVar4;
            C3559x2.e(cVarC, strB, mVarI, jH, interfaceC3901qJ, i21 | 3456, 0);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
            PickupLocation pickupLocation4 = store.getPickupStoreResponse().getPickupLocation();
            Double distance = pickupLocation4 != null ? pickupLocation4.getDistance() : null;
            if (distance == null) {
                interfaceC3901q2.Y(1549479014);
                interfaceC3901q2.R();
                i16 = 8;
                companion = companion6;
                i15 = i19;
                i14 = 16;
            } else {
                interfaceC3901q2.Y(1549479015);
                double dDoubleValue = distance.doubleValue();
                o4.m mVarC = n2.j.c(s4.f.a(e3.r(companion6, l6.i.j(8), 0.0f, 0.0f, 0.0f, 14, null), b3.g.f()), ce0.a.D0(), b3.g.f());
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.e(), false);
                int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
                o4.m mVarE5 = o4.k.e(interfaceC3901q2, mVarC);
                z30.a<n5.g> aVarB5 = companion5.b();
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
                C3970z5.i(interfaceC3901qC5, interfaceC2455v0I, companion5.d());
                C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion5.f());
                C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion5.c());
                C3970z5.g(interfaceC3901qC5, companion5.a());
                C3970z5.i(interfaceC3901qC5, mVarE5, companion5.e());
                t2.y yVar = t2.y.f70889a;
                i14 = 16;
                companion = companion6;
                i15 = i19;
                i16 = 8;
                C3423nc.o(dDoubleValue + " KM", e3.n(companion6, l6.i.j(4)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.x0(), l6.x.g(10), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(12), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, 48, 0, 131068);
                interfaceC3901q2 = interfaceC3901q2;
                interfaceC3901q2.y();
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            float f13 = i16;
            o4.m mVarR2 = e3.r(companion, 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null);
            long jG = l6.x.g(i14);
            long jG2 = l6.x.g(20);
            InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
            C3423nc.o(string, mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(store.getIsSelectable() ? ce0.a.u0() : ce0.a.o0(), jG, FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 48, 0, 131068);
            String strA = store.a();
            if (strA == null) {
                interfaceC3901q3.Y(570975563);
                interfaceC3901q3.R();
                companion2 = companion;
            } else {
                interfaceC3901q3.Y(570975564);
                m.Companion companion7 = companion;
                o4.m mVarR3 = e3.r(companion7, 0.0f, l6.i.j(f13), 0.0f, 0.0f, 13, null);
                companion2 = companion7;
                f(mVarR3, strA, store.getIsSelectable() ? ce0.a.J0() : ce0.a.p0(), interfaceC3901q3, 6, 0);
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901q3.R();
            }
            interfaceC3901q3.y();
            o4.m mVarR4 = x3.r(companion2, l6.i.j(f12));
            Object objE2 = interfaceC3901q3.E();
            InterfaceC3901q.Companion companion8 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion8.a()) {
                objE2 = new z30.l() { // from class: yd0.u0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.j((u5.i0) obj);
                    }
                };
                interfaceC3901q3.w(objE2);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901q3, 6), null, u5.w.a(mVarR4, (z30.l) objE2), ce0.a.B(), interfaceC3901q3, i21 | 3120, 0);
            interfaceC3901qJ = interfaceC3901q3;
            interfaceC3901qJ.y();
            if (store.getIsSelectable()) {
                interfaceC3901qJ.Y(1081521334);
                final String str = s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_select, interfaceC3901qJ, 6) + " " + string;
                float fG = k00.a.g(36, interfaceC3901qJ, 6);
                float fJ = l6.i.j(1);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_select, interfaceC3901qJ, 6);
                TextStyle textStyle = new TextStyle(ce0.a.s(), l6.x.g(i14), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                long jY = ce0.a.Y();
                long jI = ce0.a.i();
                m.Companion companion9 = companion2;
                o4.m mVarR5 = e3.r(companion9, l6.i.j(f12), l6.i.j(f12), l6.i.j(f12), 0.0f, 8, null);
                companion3 = companion9;
                boolean zX = interfaceC3901qJ.X(str);
                Object objE3 = interfaceC3901qJ.E();
                if (zX || objE3 == companion8.a()) {
                    objE3 = new z30.l() { // from class: yd0.v0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return y0.k(str, (u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                f11 = f12;
                i17 = 1;
                C3007e2.h(strB2, textStyle, u5.w.a(mVarR5, (z30.l) objE3), jY, 0L, jI, fJ, null, false, null, null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, onStoreSelect, interfaceC3901qJ, 1772544, 0, (i15 << 3) & 7168, 8380304);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                companion3 = companion2;
                f11 = f12;
                i17 = 1;
                interfaceC3901qJ.Y(1074311013);
            }
            interfaceC3901qJ.R();
            C3353j2.h(e3.r(companion3, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), l6.i.j(i17), ce0.a.j(), interfaceC3901qJ, 432, 0);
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
            final o4.m mVar5 = mVar3;
            interfaceC3878m4M.a(new z30.p() { // from class: yd0.w0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.l(mVar5, store, onStoreSelect, onStoreDetail, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.l lVar, PickupStoreResponseUiModel pickupStoreResponseUiModel) {
        lVar.invoke(pickupStoreResponseUiModel);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.s(clearAndSetSemantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(String str, u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        u5.g0.b0(clearAndSetSemantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, PickupStoreResponseUiModel pickupStoreResponseUiModel, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, pickupStoreResponseUiModel, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
