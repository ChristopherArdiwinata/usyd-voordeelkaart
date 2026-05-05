package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3126q1;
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
import l00.a;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import v4.j1;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: KVTileComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "modifier", "", "image", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "g", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d2 {
    public static final void g(o4.m mVar, final String str, final String str2, final String str3, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1348112989);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1348112989, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.KVTileComposable (KVTileComposable.kt:55)");
            }
            e.Companion companion = o4.e.INSTANCE;
            o4.e eVarB = companion.b();
            int i15 = i13;
            float f11 = 16;
            float f12 = 8;
            o4.m mVarO = t2.e3.o(t2.x3.k(t2.x3.h(mVar4, 0.0f, 1, null), k00.a.g(190, interfaceC3901qJ, 6), 0.0f, 2, null), l6.i.j(f11), l6.i.j(f12));
            boolean z11 = (i15 & 57344) == 16384;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.y1
                    @Override // z30.a
                    public final Object invoke() {
                        return d2.h(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarO, (z30.a) objE);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion2.a()) {
                objE2 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.z1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d2.i((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarD = u5.w.d(mVarL, false, (z30.l) objE2, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(eVarB, false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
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
            o4.m mVarG = yVar.g(companion4);
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion2.a()) {
                objE3 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.a2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d2.j((s4.e) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            o4.m mVar5 = mVar4;
            C3126q1.b(str, s4.k.c(mVarG, (z30.l) objE3), null, null, null, null, null, interfaceC3901qJ, (i15 >> 3) & 14, R.styleable.AppCompatTheme_windowMinWidthMajor);
            o4.m mVarR = t2.e3.r(t2.e3.p(t2.x3.h(companion4, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null);
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarR);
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
            String str4 = str2 == null ? "" : str2;
            C3423nc.o(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            j.f fVarR = jVar.r(l6.i.j(f12));
            e.c cVarA = companion.a();
            o4.m mVarH = t2.x3.h(companion4, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarA, interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarH);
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
            t2.u3 u3Var = t2.u3.f70811a;
            String str5 = str3 == null ? "" : str3;
            int iC = c80.d.c(3, 4, interfaceC3901qJ, 54, 0);
            C3423nc.o(str5, t2.t3.e(u3Var, companion4, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, iC, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 384, 110588);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_next, interfaceC3901qJ, 6);
            long jC = ce0.a.C();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_read_more, interfaceC3901qJ, 6);
            o4.m mVarR2 = t2.x3.r(companion4, k00.a.d(24, 0.0f, new a.Max(l6.i.j(32), null), interfaceC3901qJ, 6, 1));
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion2.a()) {
                objE4 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.b2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d2.l((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3559x2.e(cVarC, strB, u5.w.d(mVarR2, false, (z30.l) objE4, 1, null), jC, interfaceC3901q2, z4.c.f91912g | 3072, 0);
            interfaceC3901q2.y();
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
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.c2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d2.m(mVar3, str, str2, str3, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l j(s4.e drawWithCache) {
        kotlin.jvm.internal.s.i(drawWithCache, "$this$drawWithCache");
        j1.Companion companion = v4.j1.INSTANCE;
        r1.Companion companion2 = v4.r1.INSTANCE;
        final v4.j1 j1VarE = j1.Companion.e(companion, kotlin.collections.u.q(v4.r1.j(companion2.g()), v4.r1.j(companion2.a())), Float.intBitsToFloat((int) (drawWithCache.a() & 4294967295L)) / 3.5f, Float.intBitsToFloat((int) (drawWithCache.a() & 4294967295L)), 0, 8, null);
        return drawWithCache.h(new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.x1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d2.k(j1VarE, (x4.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(v4.j1 j1Var, x4.c onDrawWithContent) {
        kotlin.jvm.internal.s.i(onDrawWithContent, "$this$onDrawWithContent");
        onDrawWithContent.q2();
        x4.f.q0(onDrawWithContent, j1Var, 0L, 0L, 0.0f, null, null, v4.c1.INSTANCE.r(), 62, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, String str, String str2, String str3, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, str, str2, str3, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
