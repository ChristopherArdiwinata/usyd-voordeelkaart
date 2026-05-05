package ob0;

import android.content.Context;
import b3.RoundedCornerShape;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import de0.q;
import ee0.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2024g5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.g;
import nl.kruidvat.customer.utils.ConnectionUiState;
import o4.e;
import o4.m;
import t2.e3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import x4.Stroke;

/* JADX INFO: compiled from: CartToolbarComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfb0/g5;", "cartType", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Lkotlin/Function0;", "Ll30/j0;", "onCartTypeSelection", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "onMore", "n", "(Lo4/m;Lfb0/g5;Lcom/ovolab/asw/consumer2/network/model/user/User;Lz30/a;Lnl/kruidvat/customer/utils/n;Lz30/a;Lz3/q;II)V", "onClick", "y", "(Lo4/m;Lfb0/g5;Lz30/a;Lz3/q;II)V", "Lnl/kruidvat/customer/utils/m;", "isConnectedState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: compiled from: CartToolbarComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57113a;

        static {
            int[] iArr = new int[EnumC2024g5.values().length];
            try {
                iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f57113a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(boolean z11, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        g0.q0(semantics, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(o4.m mVar, EnumC2024g5 enumC2024g5, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        y(mVar, enumC2024g5, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r26, final kotlin.EnumC2024g5 r27, com.ovolab.asw.consumer2.network.model.user.User r28, final z30.a<l30.j0> r29, nl.kruidvat.customer.utils.n r30, final z30.a<l30.j0> r31, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ob0.n.n(o4.m, fb0.g5, com.ovolab.asw.consumer2.network.model.user.User, z30.a, nl.kruidvat.customer.utils.n, z30.a, z3.q, int, int):void");
    }

    private static final ConnectionUiState o(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, -2.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(User user, EnumC2024g5 enumC2024g5, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-498482273, i11, -1, "nl.kruidvat.customer.app.ui.cart.toolbar.CartToolbarComposable.<anonymous>.<anonymous> (CartToolbarComposable.kt:91)");
            }
            String firstName = user != null ? user.getFirstName() : null;
            o4.m mVarA = x3.A(e3.p(o4.m.INSTANCE, l6.i.j(8), 0.0f, 2, null), null, false, 3, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ob0.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.r((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            p.b(w.d(mVarA, false, (z30.l) objE, 1, null), firstName, enumC2024g5, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, -1.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(EnumC2024g5 enumC2024g5, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(797972641, i11, -1, "nl.kruidvat.customer.app.ui.cart.toolbar.CartToolbarComposable.<anonymous>.<anonymous> (CartToolbarComposable.kt:84)");
            }
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ob0.g
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.t((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            y(w.d(companion, false, (z30.l) objE, 1, null), enumC2024g5, aVar, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.F0(semantics, -2.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(final boolean z11, final z30.a aVar, final Context context, t3 TopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(TopAppBar, "$this$TopAppBar");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(TopAppBar) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(674423498, i11, -1, "nl.kruidvat.customer.app.ui.cart.toolbar.CartToolbarComposable.<anonymous>.<anonymous> (CartToolbarComposable.kt:100)");
            }
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVarA = s4.f.a(n2.j.c(TopAppBar.c(companion, companion2.i()), ce0.a.C0(), b3.g.c(l6.i.j(360))), b3.g.f());
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ob0.a
                    @Override // z30.a
                    public final Object invoke() {
                        return n.v(z11, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = l0.l(mVarA, (z30.a) objE);
            boolean zG = interfaceC3901q.G(context);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: ob0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.w(context, (i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            o4.m mVarA2 = w.a(mVarL, (z30.l) objE2);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarA2);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_more, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_content_description_more_icon, interfaceC3901q, 6), e3.n(companion, l6.i.j(4)), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3456, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(boolean z11, z30.a aVar) {
        if (!z11) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(Context context, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_content_description_more_icon);
        s.h(string, "getString(...)");
        g0.b0(clearAndSetSemantics, string);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        g0.F0(clearAndSetSemantics, 0.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(o4.m mVar, EnumC2024g5 enumC2024g5, User user, z30.a aVar, nl.kruidvat.customer.utils.n nVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, enumC2024g5, user, aVar, nVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void y(o4.m mVar, final EnumC2024g5 enumC2024g5, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        String strB;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-83879416);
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
            i13 |= interfaceC3901qJ.d(enumC2024g5.ordinal()) ? 32 : 16;
        }
        int i15 = 256;
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        boolean z11 = false;
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-83879416, i13, -1, "nl.kruidvat.customer.app.ui.cart.toolbar.CartTypeButtons (CartToolbarComposable.kt:132)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                r30.a<EnumC2024g5> aVarB = EnumC2024g5.b();
                ArrayList arrayList = new ArrayList();
                for (EnumC2024g5 enumC2024g52 : aVarB) {
                    if (enumC2024g52 != EnumC2024g5.OFFLINE_MIXED) {
                        arrayList.add(enumC2024g52);
                    }
                }
                interfaceC3901qJ.w(arrayList);
                objE = arrayList;
            }
            List list = (List) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: ob0.h
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.z((x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarB = s4.k.b(mVar3, (z30.l) objE2);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarB);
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
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), companion.l(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            u3 u3Var = u3.f70811a;
            float f11 = 8;
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(f11));
            interfaceC3901qJ.Y(229051438);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EnumC2024g5 enumC2024g53 = (EnumC2024g5) it.next();
                final boolean z12 = (enumC2024g53 == enumC2024g5 || (enumC2024g53 == EnumC2024g5.OFFLINE && enumC2024g5 == EnumC2024g5.OFFLINE_MIXED)) ? true : z11;
                m.Companion companion4 = o4.m.INSTANCE;
                boolean z13 = (i13 & 896) == i15 ? true : z11;
                Object objE3 = interfaceC3901qJ.E();
                if (z13 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: ob0.i
                        @Override // z30.a
                        public final Object invoke() {
                            return n.A(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                float f12 = f11;
                o4.m mVarA = s4.f.a(n2.p.g(q.K(companion4, (z30.a) objE3), n2.y.a(k00.a.g(2, interfaceC3901qJ, 6), z12 ? ce0.a.u0() : r1.INSTANCE.h()), roundedCornerShapeC), roundedCornerShapeC);
                boolean zB = interfaceC3901qJ.b(z12);
                Object objE4 = interfaceC3901qJ.E();
                if (zB || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.l() { // from class: ob0.j
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return n.B(z12, (i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                o4.m mVarD = w.d(mVarA, false, (z30.l) objE4, 1, null);
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(o4.e.INSTANCE.e(), false);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarD);
                g.Companion companion5 = n5.g.INSTANCE;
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
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
                Iterator it2 = it;
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion5.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
                C3970z5.g(interfaceC3901qC3, companion5.a());
                C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
                y yVar2 = y.f70889a;
                o4.m mVarO = e3.o(companion4, l6.i.j(16), l6.i.j(f12));
                long jB = ce0.a.B();
                int[] iArr = a.f57113a;
                z4.c cVarC = s5.d.c(iArr[enumC2024g53.ordinal()] == 1 ? nl.kruidvat.voordeelkaart.R.drawable.ic_online_cart : nl.kruidvat.voordeelkaart.R.drawable.ic_store_account, interfaceC3901qJ, 0);
                if (iArr[enumC2024g53.ordinal()] == 1) {
                    interfaceC3901qJ.Y(-1512201682);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_type_online, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(-1512199185);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_type_offline, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                }
                C3559x2.e(cVarC, strB, mVarO, jB, interfaceC3901qJ, z4.c.f91912g | 3456, 0);
                interfaceC3901qJ.y();
                f11 = f12;
                i13 = i13;
                z11 = false;
                it = it2;
                i15 = 256;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: ob0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n.C(mVar3, enumC2024g5, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(x4.f drawBehind) {
        s.i(drawBehind, "$this$drawBehind");
        long j11 = ce0.a.j();
        float fO1 = drawBehind.O1(l6.i.j(8));
        x4.f.e2(drawBehind, j11, 0L, 0L, u4.a.b((((long) Float.floatToRawIntBits(fO1)) << 32) | (((long) Float.floatToRawIntBits(fO1)) & 4294967295L)), new Stroke(drawBehind.O1(l6.i.j(1)), 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 230, null);
        return j0.f45804a;
    }
}
