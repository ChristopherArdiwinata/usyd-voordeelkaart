package sb0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.Locale;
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
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: CheckoutStoreSelectorComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "modifier", "Lib0/j;", "order", "", "isAvailable", "Lkotlin/Function0;", "Ll30/j0;", "onStoreSelection", "g", "(Lo4/m;Lib0/j;ZLz30/a;Lz3/q;II)V", "m", "(Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b5 {
    public static final void g(o4.m mVar, final KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, final boolean z11, final z30.a<l30.j0> onStoreSelection, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        m.Companion companion;
        kotlin.jvm.internal.s.i(onStoreSelection, "onStoreSelection");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-379697461);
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
            i13 |= interfaceC3901qJ.G(kVOnlineOrderEntryUiModel) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onStoreSelection) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-379697461, i13, -1, "nl.kruidvat.customer.app.ui.checkout.CheckoutStoreSelectorComposable (CheckoutStoreSelectorComposable.kt:52)");
            }
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            float f11 = 8;
            o4.m mVarH = n2.p.h(mVar4, l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f11)));
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new z30.l() { // from class: sb0.v4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.h((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarC = u5.w.c(mVarH, true, (z30.l) objE);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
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
            m.Companion companion5 = o4.m.INSTANCE;
            float f12 = 16;
            o4.m mVarH2 = t2.x3.h(t2.e3.r(companion5, l6.i.j(f12), l6.i.j(f12), l6.i.j(f12), 0.0f, 8, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.j(), companion3.i(), interfaceC3901qJ, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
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
            o4.m mVar5 = mVar4;
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            o4.m mVarE3 = t2.t3.e(t2.u3.f70811a, companion5, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion3.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarE3);
            z30.a<n5.g> aVarB3 = companion4.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion4.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
            C3970z5.g(interfaceC3901qC3, companion4.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion4.e());
            o4.m mVarI = t2.x3.i(companion5, l6.i.j(20));
            z4.c cVarC = s5.d.c(2131165878, interfaceC3901qJ, 6);
            long jH = v4.r1.INSTANCE.h();
            int i15 = z4.c.f91912g;
            C3559x2.e(cVarC, "logo", mVarI, jH, interfaceC3901qJ, i15 | 3504, 0);
            final String pickupFormattedAddress = kVOnlineOrderEntryUiModel != null ? kVOnlineOrderEntryUiModel.getPickupFormattedAddress() : null;
            if (pickupFormattedAddress == null) {
                interfaceC3901qJ.Y(-1406245058);
                interfaceC3901qJ.R();
                companion = companion5;
            } else {
                interfaceC3901qJ.Y(-1406245057);
                o4.m mVarR = t2.e3.r(companion5, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                boolean zG = interfaceC3901qJ.G(context) | interfaceC3901qJ.X(pickupFormattedAddress);
                Object objE2 = interfaceC3901qJ.E();
                if (zG || objE2 == companion2.a()) {
                    objE2 = new z30.l() { // from class: sb0.w4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return b5.i(context, pickupFormattedAddress, (u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                companion = companion5;
                C3423nc.o(pickupFormattedAddress, u5.w.d(mVarR, false, (z30.l) objE2, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (z11) {
                interfaceC3901qJ.Y(-1409512953);
            } else {
                interfaceC3901qJ.Y(-1405338462);
                m(interfaceC3901qJ, 0);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            o4.m mVarA = s4.f.a(companion, b3.g.f());
            boolean z12 = (i13 & 7168) == 2048;
            Object objE3 = interfaceC3901qJ.E();
            if (z12 || objE3 == companion2.a()) {
                objE3 = new z30.a() { // from class: sb0.x4
                    @Override // z30.a
                    public final Object invoke() {
                        return b5.j(onStoreSelection);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            o4.m mVarL = ee0.l0.l(mVarA, (z30.a) objE3);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion2.a()) {
                objE4 = new z30.l() { // from class: sb0.y4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.k((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_edit, interfaceC3901qJ, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_icon_store_selector, interfaceC3901qJ, 6), u5.w.d(mVarL, false, (z30.l) objE4, 1, null), ce0.a.B(), interfaceC3901qJ, i15 | 3072, 0);
            interfaceC3901qJ.y();
            if (kVOnlineOrderEntryUiModel == null) {
                interfaceC3901qJ.Y(-1944021412);
            } else {
                interfaceC3901qJ.Y(-1944021411);
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                C3353j2.h(t2.e3.r(companion, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), k00.a.g(1, interfaceC3901qJ, 6), ce0.a.j(), interfaceC3901q2, 390, 0);
                interfaceC3901qJ = interfaceC3901q2;
                yd0.t1.j(t2.e3.n(companion, l6.i.j(f12)), kVOnlineOrderEntryUiModel, true, interfaceC3901qJ, 390, 0);
                l30.j0 j0Var3 = l30.j0.f45804a;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.z4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b5.l(mVar3, kVOnlineOrderEntryUiModel, z11, onStoreSelection, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(Context context, String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_checkout_current_pickup_in_store, str);
        kotlin.jvm.internal.s.h(string, "getString(...)");
        u5.g0.b0(semantics, string);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, kVOnlineOrderEntryUiModel, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void m(InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(15847491);
        if (interfaceC3901qJ.q(i11 != 0, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(15847491, i11, -1, "nl.kruidvat.customer.app.ui.checkout.StoreUnavailablePickupLabel (CheckoutStoreSelectorComposable.kt:137)");
            }
            String upperCase = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_pickup_click_and_collect_max_lying_packages_label, interfaceC3901qJ, 6).toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(upperCase, t2.e3.n(n2.p.h(t2.e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(4))), l6.i.j(6)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.p0(), l6.x.g(10), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.3d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(15), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: sb0.a5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b5.n(i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        m(interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
