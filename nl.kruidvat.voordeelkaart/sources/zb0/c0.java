package zb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.DigitalSavingsBalanceState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;

/* JADX INFO: compiled from: DigitalSavingsCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aQ\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a[\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsCarouselComponent;", "", "Lie0/o;", "balances", "Lzb0/v;", "n", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsCarouselComponent;Ljava/util/List;)Ljava/util/List;", "Lo4/m;", "modifier", "component", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpen", "Lkotlin/Function0;", "onOverview", "f", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsCarouselComponent;Ljava/util/List;Lz30/l;Lz30/a;Lz3/q;II)V", "componentsState", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "buttonText", "h", "(Lo4/m;Ljava/util/List;JLjava/lang/String;Lz30/l;Lz30/a;Lz3/q;II)V", "", "isSingleCampaign", "content", "l", "(Lo4/m;ZLz30/q;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {
    public static final void f(o4.m mVar, final GandalfDigitalSavingsCarouselComponent component, final List<DigitalSavingsBalanceState> balances, final z30.l<? super String, l30.j0> onOpen, final z30.a<l30.j0> onOverview, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(balances, "balances");
        kotlin.jvm.internal.s.i(onOpen, "onOpen");
        kotlin.jvm.internal.s.i(onOverview, "onOverview");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1072032801);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(balances) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOpen) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onOverview) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-1072032801, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCarouselComposable (DigitalSavingsCarouselComposable.kt:51)");
            }
            boolean zX = interfaceC3901qJ.X(component) | interfaceC3901qJ.X(balances);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = n(component, balances);
                interfaceC3901qJ.w(objE);
            }
            int i15 = i13 & 14;
            int i16 = i13 << 3;
            h(mVar3, (List) objE, lz.a.c(component.getBackgroundColor(), 0L, 1, null), component.getButtonText(), onOpen, onOverview, interfaceC3901qJ, i15 | (57344 & i16) | (i16 & 458752), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.y
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c0.g(mVar2, component, balances, onOpen, onOverview, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GandalfDigitalSavingsCarouselComponent gandalfDigitalSavingsCarouselComponent, List list, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, gandalfDigitalSavingsCarouselComponent, list, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final List<DigitalSavingBannerUiModel> componentsState, final long j11, final String str, final z30.l<? super String, l30.j0> onOpen, final z30.a<l30.j0> onOverview, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        kotlin.jvm.internal.s.i(componentsState, "componentsState");
        kotlin.jvm.internal.s.i(onOpen, "onOpen");
        kotlin.jvm.internal.s.i(onOverview, "onOverview");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-406775664);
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
            i13 |= interfaceC3901qJ.G(componentsState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onOpen) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 8339) != 8338, i13 & 1)) {
            final o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-406775664, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCarouselComposable (DigitalSavingsCarouselComposable.kt:73)");
            }
            boolean zX = interfaceC3901qJ.X(componentsState);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : componentsState) {
                    if (((DigitalSavingBannerUiModel) obj).getCountdown() != null) {
                        arrayList.add(obj);
                    }
                }
                objE = kotlin.collections.u.b1(arrayList, 2);
                interfaceC3901qJ.w(objE);
            }
            final List list = (List) objE;
            if (list.isEmpty()) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: zb0.z
                        @Override // z30.p
                        public final Object invoke(Object obj2, Object obj3) {
                            return c0.i(mVar4, componentsState, j11, str, onOpen, onOverview, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            o4.m mVar5 = mVar4;
            boolean z11 = list.size() == 1;
            j.f fVarR = t2.j.f70622a.r(k00.a.g(8, interfaceC3901qJ, 6));
            float f11 = 16;
            o4.m mVarP = e3.p(n2.j.d(o4.m.INSTANCE, j11, null, 2, null), 0.0f, l6.i.j(f11), 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarP);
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
            final t2.j0 j0Var = t2.j0.f70646a;
            l(e3.p(x3.h(mVar5, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), z11, h4.m.e(834167026, true, new z30.q() { // from class: zb0.a0
                @Override // z30.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return c0.j(j0Var, list, onOpen, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 384, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: zb0.b0
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return c0.k(mVar3, componentsState, j11, str, onOpen, onOverview, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(o4.m mVar, List list, long j11, String str, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, list, j11, str, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(t2.i0 i0Var, List list, z30.l lVar, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.b(z11) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(834167026, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCarouselComposable.<anonymous>.<anonymous> (DigitalSavingsCarouselComposable.kt:100)");
            }
            o4.m mVarH = z11 ? x3.h(o4.m.INSTANCE, 0.0f, 1, null) : x3.d(t2.i0.e(i0Var, o4.m.INSTANCE, 0.5f, false, 2, null), 0.0f, 1, null);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                u.s(mVarH, (DigitalSavingBannerUiModel) it.next(), z11, lVar, interfaceC3901q, (i11 << 6) & 896, 0);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, List list, long j11, String str, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, list, j11, str, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void l(o4.m mVar, final boolean z11, final z30.q<? super Boolean, ? super InterfaceC3901q, ? super Integer, l30.j0> qVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1163117498);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1163117498, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCarouselLayout (DigitalSavingsCarouselComposable.kt:151)");
            }
            if (((l6.e) interfaceC3901qJ.Q(androidx.compose.ui.platform.c1.h())).getFontScale() <= 1.5d && !z11) {
                interfaceC3901qJ.Y(1363149115);
                j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
                o4.m mVarA = t2.e2.a(mVar, t2.g2.Max);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, o4.e.INSTANCE.l(), interfaceC3901qJ, 6);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarA);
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                u3 u3Var = u3.f70811a;
                qVar.invoke(Boolean.FALSE, interfaceC3901qJ, Integer.valueOf(6 | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1363059990);
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVar);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB2 = companion2.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
                C3970z5.g(interfaceC3901qC2, companion2.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                qVar.invoke(Boolean.TRUE, interfaceC3901qJ, Integer.valueOf(6 | ((i13 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar2 = mVar;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.x
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c0.m(mVar2, z11, qVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, boolean z11, z30.q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, z11, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final List<DigitalSavingBannerUiModel> n(GandalfDigitalSavingsCarouselComponent gandalfDigitalSavingsCarouselComponent, List<DigitalSavingsBalanceState> balances) {
        String accountId;
        Integer fullCard;
        kotlin.jvm.internal.s.i(gandalfDigitalSavingsCarouselComponent, "<this>");
        kotlin.jvm.internal.s.i(balances, "balances");
        List<GandalfDigitalSavingsComponent> gandalfNestedComponents = gandalfDigitalSavingsCarouselComponent.getGandalfNestedComponents();
        ArrayList arrayList = new ArrayList();
        for (GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent : gandalfNestedComponents) {
            GandalfDigitalSavings gandalfPageEntity = gandalfDigitalSavingsComponent.getGandalfPageEntity();
            Object objL = null;
            if (gandalfPageEntity != null && (accountId = gandalfPageEntity.getAccountId()) != null) {
                Iterator<T> it = balances.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.s.e(((DigitalSavingsBalanceState) next).getCampaignId(), accountId)) {
                        objL = next;
                        break;
                    }
                }
                DigitalSavingsBalanceState digitalSavingsBalanceState = (DigitalSavingsBalanceState) objL;
                if (digitalSavingsBalanceState == null) {
                    GandalfDigitalSavings gandalfPageEntity2 = gandalfDigitalSavingsComponent.getGandalfPageEntity();
                    digitalSavingsBalanceState = new DigitalSavingsBalanceState(accountId, 0, 0, (gandalfPageEntity2 == null || (fullCard = gandalfPageEntity2.getFullCard()) == null) ? 0 : fullCard.intValue());
                }
                objL = u.L(gandalfDigitalSavingsComponent, digitalSavingsBalanceState);
            }
            if (objL != null) {
                arrayList.add(objL);
            }
        }
        return arrayList;
    }
}
