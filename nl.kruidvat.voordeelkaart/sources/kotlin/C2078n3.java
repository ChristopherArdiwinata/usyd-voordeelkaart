package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.f0;
import t2.j;
import u5.g0;
import u5.i0;
import z30.l;
import z4.c;

/* JADX INFO: renamed from: fb0.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartMoreActionsBottomSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aW\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lfb0/g5;", "cartType", "", "isOnlineCartEmpty", "isOfflineCartEmpty", "hasStrikeThroughItems", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "Lkotlin/Function1;", "Lfb0/d3;", "onMoreItemSelected", "i", "(Lfb0/g5;ZZZLz30/a;Lz30/l;Lz3/q;II)V", "Lo4/m;", "modifier", "Lz4/c;", "icon", "", "text", "Lv4/r1;", "tint", "showDivider", "isEnabled", "onSelectOption", "n", "(Lo4/m;Lz4/c;Ljava/lang/String;JZZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2078n3 {

    /* JADX INFO: renamed from: fb0.n3$a */
    /* JADX INFO: compiled from: CartMoreActionsBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29290a;

        static {
            int[] iArr = new int[EnumC2024g5.values().length];
            try {
                iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29290a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final kotlin.EnumC2024g5 r32, boolean r33, boolean r34, boolean r35, final z30.a<l30.j0> r36, final z30.l<? super kotlin.d3, l30.j0> r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2078n3.i(fb0.g5, boolean, boolean, boolean, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 j(EnumC2024g5 enumC2024g5, boolean z11, final l lVar, boolean z12, boolean z13, m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        ArrayList arrayList;
        boolean z14;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(modifier, "modifier");
        int i12 = (i11 & 6) == 0 ? i11 | (interfaceC3901q2.X(modifier) ? 4 : 2) : i11;
        int i13 = 32;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q2.G(aVar) ? 32 : 16;
        }
        int i14 = i12;
        int i15 = 1;
        int i16 = 0;
        if (interfaceC3901q2.q((i14 & 147) != 146, i14 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2004319230, i14, -1, "nl.kruidvat.customer.app.ui.cart.CartMoreActionsBottomSheet.<anonymous> (CartMoreActionsBottomSheet.kt:51)");
            }
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            m mVarE = k.e(interfaceC3901q2, modifier);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (a.f29290a[enumC2024g5.ordinal()] == 1) {
                interfaceC3901q2.Y(2124209659);
                r30.a<EnumC2006e3> aVarD = EnumC2006e3.d();
                ArrayList arrayList2 = new ArrayList();
                for (EnumC2006e3 enumC2006e3 : aVarD) {
                    EnumC2006e3 enumC2006e32 = enumC2006e3;
                    if (enumC2006e32.getCartType() == EnumC2024g5.ONLINE && enumC2006e32.getAction() != d3.ORDER_CONFIRMATION) {
                        arrayList2.add(enumC2006e3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (((EnumC2006e3) obj).getCartType() == EnumC2024g5.ONLINE) {
                        arrayList3.add(obj);
                    }
                }
                int i17 = 0;
                for (Object obj2 : arrayList3) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        u.x();
                    }
                    final EnumC2006e3 enumC2006e33 = (EnumC2006e3) obj2;
                    m.Companion companion2 = m.INSTANCE;
                    boolean z15 = i17 != arrayList3.size() - i15 ? i15 : i16;
                    c cVarC = d.c(enumC2006e33.getIcon(), interfaceC3901q2, i16);
                    boolean z16 = !z11;
                    String strB = f.b(enumC2006e33.getText(), interfaceC3901q2, i16);
                    long tint = !z11 ? enumC2006e33.getTint() : ce0.a.v0();
                    boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.d(enumC2006e33.ordinal()) | ((i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == i13);
                    Object objE = interfaceC3901q2.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: fb0.l3
                            @Override // z30.a
                            public final Object invoke() {
                                return C2078n3.k(lVar, enumC2006e33, aVar);
                            }
                        };
                        interfaceC3901q2.w(objE);
                    }
                    n(companion2, cVarC, strB, tint, z15, z16, (z30.a) objE, interfaceC3901q2, (c.f91912g << 3) | 6, 0);
                    i16 = 0;
                    i17 = i18;
                    i15 = 1;
                    i13 = 32;
                }
                interfaceC3901q2.R();
            } else {
                int i19 = 0;
                interfaceC3901q2.Y(2125406414);
                r30.a<EnumC2006e3> aVarD2 = EnumC2006e3.d();
                ArrayList arrayList4 = new ArrayList();
                for (EnumC2006e3 enumC2006e34 : aVarD2) {
                    if (enumC2006e34.getCartType() == EnumC2024g5.OFFLINE) {
                        arrayList4.add(enumC2006e34);
                    }
                }
                int i21 = 0;
                for (Object obj3 : arrayList4) {
                    int i22 = i21 + 1;
                    if (i21 < 0) {
                        u.x();
                    }
                    final EnumC2006e3 enumC2006e35 = (EnumC2006e3) obj3;
                    d3 d3Var = d3.RESET_OFFLINE;
                    d3 d3Var2 = d3.DELETE_SELECTED_OFFLINE;
                    d3 action = enumC2006e35.getAction();
                    if ((action.compareTo(d3Var) < 0 || action.compareTo(d3Var2) > 0 || z12) && !z13) {
                        arrayList = arrayList4;
                        z14 = 1;
                    } else {
                        arrayList = arrayList4;
                        z14 = i19;
                    }
                    m.Companion companion3 = m.INSTANCE;
                    boolean z17 = i21 != arrayList.size() + (-1) ? 1 : i19;
                    c cVarC2 = d.c(enumC2006e35.getIcon(), interfaceC3901q2, i19);
                    String strB2 = f.b(enumC2006e35.getText(), interfaceC3901q2, i19);
                    long tint2 = z14 != 0 ? enumC2006e35.getTint() : ce0.a.v0();
                    boolean zX2 = ((i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q2.X(lVar) | interfaceC3901q2.d(enumC2006e35.ordinal());
                    Object objE2 = interfaceC3901q2.E();
                    if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.a() { // from class: fb0.m3
                            @Override // z30.a
                            public final Object invoke() {
                                return C2078n3.l(aVar, lVar, enumC2006e35);
                            }
                        };
                        interfaceC3901q2.w(objE2);
                    }
                    n(companion3, cVarC2, strB2, tint2, z17, z14, (z30.a) objE2, interfaceC3901q2, (c.f91912g << 3) | 6, 0);
                    interfaceC3901q2 = interfaceC3901q;
                    arrayList4 = arrayList;
                    i21 = i22;
                    i19 = 0;
                }
                interfaceC3901q.R();
            }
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
    public static final j0 k(l lVar, EnumC2006e3 enumC2006e3, z30.a aVar) {
        lVar.invoke(enumC2006e3.getAction());
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.a aVar, l lVar, EnumC2006e3 enumC2006e3) {
        if (aVar != null) {
        }
        lVar.invoke(enumC2006e3.getAction());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(EnumC2024g5 enumC2024g5, boolean z11, boolean z12, boolean z13, z30.a aVar, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(enumC2024g5, z11, z12, z13, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void n(o4.m r72, final z4.c r73, final java.lang.String r74, long r75, boolean r77, boolean r78, final z30.a<l30.j0> r79, kotlin.InterfaceC3901q r80, final int r81, final int r82) {
        /*
            Method dump skipped, instruction units count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2078n3.n(o4.m, z4.c, java.lang.String, long, boolean, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(boolean z11, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        if (!z11) {
            g0.i(semantics);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.s(clearAndSetSemantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(m mVar, c cVar, String str, long j11, boolean z11, boolean z12, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, cVar, str, j11, z11, z12, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
