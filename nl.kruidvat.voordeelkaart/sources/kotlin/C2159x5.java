package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import kotlin.C3067k2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t4.d0;
import t4.g0;
import t4.v;
import t4.y;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: fb0.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartTypeSelectorBottomSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aC\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lfb0/g5;", "currentCartType", "Lkotlin/Function1;", "Ll30/j0;", "onCartTypeSelection", "Lkotlin/Function0;", "onDismiss", "v", "(Lfb0/g5;Lz30/l;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "A", "(Lo4/m;Lfb0/g5;Lz30/l;Lz30/a;Lz3/q;II)V", "", "text", "hint", "Lz4/c;", "icon", "", "isSelected", "onClick", "q", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz4/c;ZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2159x5 {

    /* JADX INFO: renamed from: fb0.x5$a */
    /* JADX INFO: compiled from: CartTypeSelectorBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29544a;

        static {
            int[] iArr = new int[EnumC2024g5.values().length];
            try {
                iArr[EnumC2024g5.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29544a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void A(m mVar, final EnumC2024g5 enumC2024g5, final l<? super EnumC2024g5, j0> lVar, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final m mVar3;
        d0 d0Var;
        final d0 d0Var2;
        d0 d0Var3;
        int i14;
        final l<? super EnumC2024g5, j0> lVar2 = lVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(326555056);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(lVar2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            m mVar4 = i15 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(326555056, i13, -1, "nl.kruidvat.customer.app.ui.cart.CartTypeSelectorComposable (CartTypeSelectorBottomSheet.kt:76)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new d0();
                interfaceC3901qJ.w(objE);
            }
            final d0 d0Var4 = (d0) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new d0();
                interfaceC3901qJ.w(objE2);
            }
            final d0 d0Var5 = (d0) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = new d0();
                interfaceC3901qJ.w(objE3);
            }
            final d0 d0Var6 = (d0) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new d0();
                interfaceC3901qJ.w(objE4);
            }
            d0 d0Var7 = (d0) objE4;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVar4);
            g.Companion companion2 = g.INSTANCE;
            m mVar5 = mVar4;
            z30.a<g> aVarB = companion2.b();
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
            m.Companion companion3 = m.INSTANCE;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new l() { // from class: fb0.h5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2159x5.B((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            m mVarA = g0.a(w.d(companion3, false, (l) objE5, 1, null), d0Var4);
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new l() { // from class: fb0.o5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2159x5.C(d0Var5, (v) obj);
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            m mVarA2 = y.a(mVarA, (l) objE6);
            int i16 = i13;
            int i17 = 1;
            d0 d0Var8 = d0Var7;
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.cart_type_choose, interfaceC3901qJ, 6), mVarA2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(700), null, null, c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            interfaceC3901qJ.Y(530649844);
            r30.a<EnumC2024g5> aVarB2 = EnumC2024g5.b();
            ArrayList<EnumC2024g5> arrayList = new ArrayList();
            for (EnumC2024g5 enumC2024g52 : aVarB2) {
                if (enumC2024g52 != EnumC2024g5.OFFLINE_MIXED) {
                    arrayList.add(enumC2024g52);
                }
            }
            for (final EnumC2024g5 enumC2024g53 : arrayList) {
                if (a.f29544a[enumC2024g53.ordinal()] == i17) {
                    interfaceC3901qJ.Y(-30975599);
                    m mVarA3 = g0.a(e3.p(m.INSTANCE, 0.0f, i.j(16), i17, null), d0Var5);
                    Object objE7 = interfaceC3901qJ.E();
                    InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                    if (objE7 == companion4.a()) {
                        objE7 = new l() { // from class: fb0.p5
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C2159x5.D(d0Var6, d0Var4, (v) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE7);
                    }
                    m mVarA4 = y.a(mVarA3, (l) objE7);
                    boolean z11 = enumC2024g5 == enumC2024g53 ? i17 : 0;
                    String strB = f.b(nl.kruidvat.voordeelkaart.R.string.cart_type_online, interfaceC3901qJ, 6);
                    String strB2 = f.b(nl.kruidvat.voordeelkaart.R.string.online_cart_type_hint, interfaceC3901qJ, 6);
                    z4.c cVarC = d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_tab_basket, interfaceC3901qJ, 6);
                    boolean zD = interfaceC3901qJ.d(enumC2024g53.ordinal()) | ((i16 & 896) == 256);
                    Object objE8 = interfaceC3901qJ.E();
                    if (zD || objE8 == companion4.a()) {
                        objE8 = new z30.a() { // from class: fb0.q5
                            @Override // z30.a
                            public final Object invoke() {
                                return C2159x5.E(lVar, enumC2024g53);
                            }
                        };
                        interfaceC3901qJ.w(objE8);
                    }
                    d0Var = d0Var4;
                    q(mVarA4, strB, strB2, cVarC, z11, (z30.a) objE8, interfaceC3901qJ, z4.c.f91912g << 9, 0);
                    interfaceC3901qJ.R();
                    d0Var3 = d0Var8;
                    i14 = 1;
                } else {
                    d0Var = d0Var4;
                    interfaceC3901qJ.Y(-30132182);
                    m mVarA5 = g0.a(e3.p(m.INSTANCE, 0.0f, i.j(16), 1, null), d0Var6);
                    Object objE9 = interfaceC3901qJ.E();
                    InterfaceC3901q.Companion companion5 = InterfaceC3901q.INSTANCE;
                    if (objE9 == companion5.a()) {
                        d0Var2 = d0Var8;
                        objE9 = new l() { // from class: fb0.r5
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C2159x5.F(d0Var2, d0Var5, (v) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE9);
                    } else {
                        d0Var2 = d0Var8;
                    }
                    m mVarA6 = y.a(mVarA5, (l) objE9);
                    boolean z12 = enumC2024g5 == enumC2024g53;
                    String strB3 = f.b(nl.kruidvat.voordeelkaart.R.string.cart_type_offline, interfaceC3901qJ, 6);
                    String strB4 = f.b(nl.kruidvat.voordeelkaart.R.string.store_cart_type_hint, interfaceC3901qJ, 6);
                    z4.c cVarC2 = d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_note_list, interfaceC3901qJ, 6);
                    boolean zD2 = ((i16 & 896) == 256) | interfaceC3901qJ.d(enumC2024g53.ordinal());
                    Object objE10 = interfaceC3901qJ.E();
                    if (zD2 || objE10 == companion5.a()) {
                        objE10 = new z30.a() { // from class: fb0.s5
                            @Override // z30.a
                            public final Object invoke() {
                                return C2159x5.G(lVar, enumC2024g53);
                            }
                        };
                        interfaceC3901qJ.w(objE10);
                    }
                    d0Var3 = d0Var2;
                    i14 = 1;
                    q(mVarA6, strB3, strB4, cVarC2, z12, (z30.a) objE10, interfaceC3901qJ, z4.c.f91912g << 9, 0);
                    interfaceC3901qJ.R();
                }
                d0Var8 = d0Var3;
                d0Var4 = d0Var;
                i17 = i14;
            }
            lVar2 = lVar;
            interfaceC3901qJ.R();
            m mVarA7 = g0.a(e3.r(j0Var.c(m.INSTANCE, e.INSTANCE.g()), 0.0f, i.j(16), 0.0f, 0.0f, 13, null), d0Var8);
            Object objE11 = interfaceC3901qJ.E();
            if (objE11 == InterfaceC3901q.INSTANCE.a()) {
                objE11 = new l() { // from class: fb0.t5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2159x5.H(d0Var6, (v) obj);
                    }
                };
                interfaceC3901qJ.w(objE11);
            }
            m mVarA8 = y.a(mVarA7, (l) objE11);
            C3067k2.b(f.b(nl.kruidvat.voordeelkaart.R.string.cart_selector_keep_buying, interfaceC3901qJ, 6), mVarA8, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), 0L, 0L, false, 0.0f, 0.0f, aVar, interfaceC3901qJ, (i16 << 15) & 234881024, 248);
            interfaceC3901qJ = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new p() { // from class: fb0.u5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2159x5.I(mVar3, enumC2024g5, lVar2, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(i0 semantics) {
        s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(d0 d0Var, v focusProperties) {
        s.i(focusProperties, "$this$focusProperties");
        focusProperties.l(d0Var);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(d0 d0Var, d0 d0Var2, v focusProperties) {
        s.i(focusProperties, "$this$focusProperties");
        focusProperties.l(d0Var);
        focusProperties.h(d0Var2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(l lVar, EnumC2024g5 enumC2024g5) {
        lVar.invoke(enumC2024g5);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(d0 d0Var, d0 d0Var2, v focusProperties) {
        s.i(focusProperties, "$this$focusProperties");
        focusProperties.l(d0Var);
        focusProperties.h(d0Var2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(l lVar, EnumC2024g5 enumC2024g5) {
        lVar.invoke(enumC2024g5);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(d0 d0Var, v focusProperties) {
        s.i(focusProperties, "$this$focusProperties");
        focusProperties.h(d0Var);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(m mVar, EnumC2024g5 enumC2024g5, l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        A(mVar, enumC2024g5, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void q(o4.m r69, final java.lang.String r70, final java.lang.String r71, final z4.c r72, boolean r73, final z30.a<l30.j0> r74, kotlin.InterfaceC3901q r75, final int r76, final int r77) {
        /*
            Method dump skipped, instruction units count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2159x5.q(o4.m, java.lang.String, java.lang.String, z4.c, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(boolean z11, i0 semantics) {
        s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.q0(semantics, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        u5.g0.s(clearAndSetSemantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(m mVar, String str, String str2, z4.c cVar, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, str, str2, cVar, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void v(final EnumC2024g5 currentCartType, final l<? super EnumC2024g5, j0> onCartTypeSelection, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(currentCartType, "currentCartType");
        s.i(onCartTypeSelection, "onCartTypeSelection");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-387712214);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.d(currentCartType.ordinal()) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onCartTypeSelection) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-387712214, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartTypeSelectorBottomSheet (CartTypeSelectorBottomSheet.kt:53)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(2088405042, true, new r() { // from class: fb0.k5
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2159x5.w(currentCartType, onCartTypeSelection, (m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 0, (i12 << 9) & 458752, 6, 1015807);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: fb0.l5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2159x5.z(currentCartType, onCartTypeSelection, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(EnumC2024g5 enumC2024g5, final l lVar, m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2088405042, i12, -1, "nl.kruidvat.customer.app.ui.cart.CartTypeSelectorBottomSheet.<anonymous> (CartTypeSelectorBottomSheet.kt:55)");
            }
            m mVarP = e3.p(modifier, i.j(16), 0.0f, 2, null);
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean zX = (i13 == 32) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: fb0.m5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2159x5.x(aVar, lVar, (EnumC2024g5) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            l lVar2 = (l) objE;
            boolean z11 = i13 == 32;
            Object objE2 = interfaceC3901q.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: fb0.n5
                    @Override // z30.a
                    public final Object invoke() {
                        return C2159x5.y(aVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            A(mVarP, enumC2024g5, lVar2, (z30.a) objE2, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(z30.a aVar, l lVar, EnumC2024g5 it) {
        s.i(it, "it");
        if (aVar != null) {
        }
        lVar.invoke(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(EnumC2024g5 enumC2024g5, l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        v(enumC2024g5, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
