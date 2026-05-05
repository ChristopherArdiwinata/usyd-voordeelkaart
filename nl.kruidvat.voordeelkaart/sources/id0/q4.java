package id0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3019f4;
import kotlin.C3210z3;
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
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductSearchOfflineNote.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "", "text", "", "isSaved", "Lkotlin/Function0;", "Ll30/j0;", "onAddNote", "onRemoveNote", "k", "(Lo4/m;Ljava/lang/String;ZLz30/a;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q4 {
    public static final void k(o4.m mVar, final String text, final boolean z11, final z30.a<l30.j0> onAddNote, final z30.a<l30.j0> onRemoveNote, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        final boolean z12;
        t2.j jVar;
        final z30.a<l30.j0> aVar;
        final z30.a<l30.j0> aVar2;
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(onAddNote, "onAddNote");
        kotlin.jvm.internal.s.i(onRemoveNote, "onRemoveNote");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1706559679);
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
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onAddNote) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onRemoveNote) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1706559679, i13, -1, "nl.kruidvat.customer.app.ui.plp.ProductSearchOfflineNote (ProductSearchOfflineNote.kt:39)");
            }
            final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_add_note, new Object[]{text}, interfaceC3901qJ, 6);
            final String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_remove_note, new Object[]{text}, interfaceC3901qJ, 6);
            t2.j jVar2 = t2.j.f70622a;
            j.f fVarR = jVar2.r(l6.i.j(16));
            e.Companion companion = o4.e.INSTANCE;
            e.c cVarI = companion.i();
            o4.m mVarH = t2.x3.h(mVar4, 0.0f, 1, null);
            int i15 = i13 & 896;
            int i16 = i13 & 57344;
            int i17 = i13 & 7168;
            boolean zX = (i16 == 16384) | (i15 == 256) | interfaceC3901qJ.X(strC2) | interfaceC3901qJ.X(strC) | (i17 == 2048);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                z12 = z11;
                jVar = jVar2;
                objE = new z30.l() { // from class: id0.g4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q4.l(z12, strC2, strC, onRemoveNote, onAddNote, (u5.i0) obj);
                    }
                };
                aVar = onRemoveNote;
                aVar2 = onAddNote;
                interfaceC3901qJ.w(objE);
            } else {
                z12 = z11;
                aVar2 = onAddNote;
                aVar = onRemoveNote;
                jVar = jVar2;
            }
            o4.m mVarC = u5.w.c(mVarH, true, (z30.l) objE);
            boolean z13 = (i16 == 16384) | (i15 == 256) | (i17 == 2048);
            Object objE2 = interfaceC3901qJ.E();
            if (z13 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: id0.h4
                    @Override // z30.a
                    public final Object invoke() {
                        return q4.n(z12, aVar, aVar2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarL = ee0.l0.l(mVarC, (z30.a) objE2);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            m.Companion companion3 = o4.m.INSTANCE;
            Object objE3 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
            if (objE3 == companion4.a()) {
                objE3 = new z30.l() { // from class: id0.i4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q4.o((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            gb0.m1.c(u5.w.a(companion3, (z30.l) objE3), interfaceC3901qJ, 0, 0);
            j.m mVarT = jVar.t(l6.i.j(4), companion.i());
            o4.m mVarE2 = t2.t3.e(u3Var, companion3, 1.0f, false, 2, null);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion4.a()) {
                objE4 = new z30.l() { // from class: id0.j4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q4.p((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            o4.m mVarA = u5.w.a(mVarE2, (z30.l) objE4);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarT, companion.k(), interfaceC3901qJ, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA);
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
            C3970z5.i(interfaceC3901qC2, mVarE3, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i18 = (i13 >> 3) & 14;
            o4.m mVar5 = mVar4;
            C3423nc.o(text, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, i18, 0, 131070);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_note_action, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.x0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (z11) {
                interfaceC3901qJ.Y(312670970);
                long jU0 = ce0.a.u0();
                long jU02 = ce0.a.u0();
                float fJ = l6.i.j(32);
                Object objE5 = interfaceC3901qJ.E();
                if (objE5 == companion4.a()) {
                    objE5 = new z30.l() { // from class: id0.k4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q4.q((u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE5);
                }
                o4.m mVarA2 = u5.w.a(companion3, (z30.l) objE5);
                Object objE6 = interfaceC3901qJ.E();
                if (objE6 == companion4.a()) {
                    objE6 = new z30.a() { // from class: id0.l4
                        @Override // z30.a
                        public final Object invoke() {
                            return q4.r();
                        }
                    };
                    interfaceC3901qJ.w(objE6);
                }
                C3019f4.b(mVarA2, fJ, jU0, 0L, jU02, (z30.a) objE6, interfaceC3901qJ, 221616, 8);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(312935741);
                float fJ2 = l6.i.j(36);
                Object objE7 = interfaceC3901qJ.E();
                if (objE7 == companion4.a()) {
                    objE7 = new z30.l() { // from class: id0.m4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return q4.s((u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE7);
                }
                o4.m mVarA3 = u5.w.a(companion3, (z30.l) objE7);
                Object objE8 = interfaceC3901qJ.E();
                if (objE8 == companion4.a()) {
                    objE8 = new z30.a() { // from class: id0.n4
                        @Override // z30.a
                        public final Object invoke() {
                            return q4.t();
                        }
                    };
                    interfaceC3901qJ.w(objE8);
                }
                C3210z3.v0(mVarA3, true, fJ2, "", (z30.a) objE8, interfaceC3901qJ, 28080, 0);
                interfaceC3901qJ.R();
            }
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
            interfaceC3878m4M.a(new z30.p() { // from class: id0.o4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q4.u(mVar3, text, z11, onAddNote, onRemoveNote, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(final boolean z11, String str, String str2, final z30.a aVar, final z30.a aVar2, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        if (!z11) {
            str = str2;
        }
        u5.g0.b0(semantics, str);
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.x(semantics, null, new z30.a() { // from class: id0.p4
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(q4.m(z11, aVar, aVar2));
            }
        }, 1, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(boolean z11, z30.a aVar, z30.a aVar2) {
        if (z11) {
            aVar.invoke();
            return true;
        }
        aVar2.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(boolean z11, z30.a aVar, z30.a aVar2) {
        if (z11) {
            aVar.invoke();
        } else {
            aVar2.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(o4.m mVar, String str, boolean z11, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, str, z11, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
