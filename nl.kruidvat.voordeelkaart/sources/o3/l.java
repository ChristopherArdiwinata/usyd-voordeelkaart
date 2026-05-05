package o3;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.m;
import t2.a4;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import v4.s1;
import x4.a;

/* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u000b*\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010 \u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lo3/v;", "offsetProvider", "", "isStartHandle", "Li6/i;", "direction", "handlesCrossed", "Ll6/l;", "minTouchTargetSize", "", "lineHeight", "Lo4/m;", "modifier", "Ll30/j0;", "n", "(Lo3/v;ZLi6/i;ZJFLo4/m;Lz3/q;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", "o", "(Lo4/m;Lz30/a;ZLz3/q;I)V", "x", "(Lo4/m;Lz30/a;Z)Lo4/m;", "Ls4/e;", "radius", "Lv4/f3;", "w", "(Ls4/e;F)Lv4/f3;", "positionProvider", "Lo4/e;", "handleReferencePoint", "content", "l", "(Lo3/v;Lo4/e;Lz30/p;Lz3/q;I)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.a aVar, boolean z11, v4.f3 f3Var, v4.s1 s1Var, x4.c cVar) {
        cVar.q2();
        if (!((Boolean) aVar.invoke()).booleanValue()) {
            return l30.j0.f45804a;
        }
        if (z11) {
            long jC2 = cVar.c2();
            x4.d drawContext = cVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().g(-1.0f, 1.0f, jC2);
                x4.f.b2(cVar, f3Var, 0L, 0.0f, null, s1Var, 0, 46, null);
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        } else {
            x4.f.b2(cVar, f3Var, 0L, 0.0f, null, s1Var, 0, 46, null);
        }
        return l30.j0.f45804a;
    }

    public static final void l(final v vVar, final o4.e eVar, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1090171650);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(vVar) : interfaceC3901qJ.G(vVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(eVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        boolean z11 = false;
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1090171650, i12, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)");
            }
            boolean z12 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            if ((i12 & 14) == 4 || ((i12 & 8) != 0 && interfaceC3901qJ.X(vVar))) {
                z11 = true;
            }
            boolean z13 = z12 | z11;
            Object objE = interfaceC3901qJ.E();
            if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new s(eVar, vVar);
                interfaceC3901qJ.w(objE);
            }
            androidx.compose.ui.window.c.a((s) objE, null, new androidx.compose.ui.window.v(false, false, false, null, true, false, 15, null), pVar, interfaceC3901qJ, ((i12 << 3) & 7168) | 384, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: o3.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.m(vVar, eVar, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(v vVar, o4.e eVar, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(vVar, eVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final o3.v r19, final boolean r20, final i6.i r21, final boolean r22, long r23, final float r25, final o4.m r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.l.n(o3.v, boolean, i6.i, boolean, long, float, o4.m, z3.q, int, int):void");
    }

    public static final void o(final o4.m mVar, final z30.a<Boolean> aVar, final boolean z11, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2111672474);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2111672474, i12, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            a4.a(x(x3.t(mVar, e1.c(), e1.b()), aVar, z11), interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: o3.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.p(mVar, aVar, z11, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(o4.m mVar, z30.a aVar, boolean z11, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        o(mVar, aVar, z11, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(v vVar, boolean z11, boolean z12, u5.i0 i0Var) {
        long jA = vVar.a();
        i0Var.b(e1.d(), new SelectionHandleInfo(z11 ? kotlin.s2.SelectionStart : kotlin.s2.SelectionEnd, jA, z12 ? c1.Left : c1.Right, (9223372034707292159L & jA) != 9205357640488583168L, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(androidx.compose.ui.platform.h3 h3Var, final long j11, final boolean z11, final o4.m mVar, final v vVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1365123137, i11, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            C3881n0.c(androidx.compose.ui.platform.c1.u().d(h3Var), h4.m.e(1260045569, true, new z30.p() { // from class: o3.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.s(j11, z11, mVar, vVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(long j11, boolean z11, o4.m mVar, final v vVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1260045569, i11, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)");
            }
            if (j11 != 9205357640488583168L) {
                interfaceC3901q.Y(3458246);
                j.e eVarB = z11 ? j.a.f70631a.b() : j.a.f70631a.a();
                o4.m mVarP = x3.p(mVar, l6.l.j(j11), l6.l.i(j11), 0.0f, 0.0f, 12, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(eVarB, o4.e.INSTANCE.l(), interfaceC3901q, 0);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
                g.Companion companion = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
                C3970z5.g(interfaceC3901qC, companion.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                u3 u3Var = u3.f70811a;
                m.Companion companion2 = o4.m.INSTANCE;
                boolean zG = interfaceC3901q.G(vVar);
                Object objE = interfaceC3901q.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: o3.g
                        @Override // z30.a
                        public final Object invoke() {
                            return Boolean.valueOf(l.t(vVar));
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                o(companion2, (z30.a) objE, z11, interfaceC3901q, 6);
                interfaceC3901q.y();
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(4389176);
                boolean zG2 = interfaceC3901q.G(vVar);
                Object objE2 = interfaceC3901q.E();
                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: o3.h
                        @Override // z30.a
                        public final Object invoke() {
                            return Boolean.valueOf(l.u(vVar));
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                o(mVar, (z30.a) objE2, z11, interfaceC3901q, 0);
                interfaceC3901q.R();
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
    public static final boolean t(v vVar) {
        return (vVar.a() & 9223372034707292159L) != 9205357640488583168L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(v vVar) {
        return (vVar.a() & 9223372034707292159L) != 9205357640488583168L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(v vVar, boolean z11, i6.i iVar, boolean z12, long j11, float f11, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(vVar, z11, iVar, z12, j11, f11, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final v4.f3 w(s4.e eVar, float f11) {
        int iCeil = ((int) Math.ceil(f11)) * 2;
        r rVar = r.f55900a;
        v4.f3 f3VarC = rVar.c();
        v4.l1 l1VarA = rVar.a();
        x4.a aVarB = rVar.b();
        if (f3VarC == null || l1VarA == null || iCeil > f3VarC.c() || iCeil > f3VarC.b()) {
            f3VarC = v4.h3.b(iCeil, iCeil, v4.g3.INSTANCE.a(), false, null, 24, null);
            rVar.f(f3VarC);
            l1VarA = v4.n1.a(f3VarC);
            rVar.d(l1VarA);
        }
        v4.f3 f3Var = f3VarC;
        v4.l1 l1Var = l1VarA;
        if (aVarB == null) {
            aVarB = new x4.a();
            rVar.e(aVarB);
        }
        x4.a aVar = aVarB;
        l6.u layoutDirection = eVar.getLayoutDirection();
        float fC = f3Var.c();
        long jD = u4.k.d((((long) Float.floatToRawIntBits(f3Var.b())) & 4294967295L) | (Float.floatToRawIntBits(fC) << 32));
        a.DrawParams drawParams = aVar.getDrawParams();
        l6.e density = drawParams.getDensity();
        l6.u layoutDirection2 = drawParams.getLayoutDirection();
        v4.l1 canvas = drawParams.getCanvas();
        long size = drawParams.getSize();
        a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(eVar);
        drawParams2.k(layoutDirection);
        drawParams2.i(l1Var);
        drawParams2.l(jD);
        l1Var.q();
        x4.f.i0(aVar, v4.r1.INSTANCE.a(), 0L, aVar.a(), 0.0f, null, null, v4.c1.INSTANCE.a(), 58, null);
        x4.f.i0(aVar, v4.t1.d(4278190080L), u4.e.INSTANCE.c(), u4.k.d((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
        x4.f.Z0(aVar, v4.t1.d(4278190080L), f11, u4.e.e((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
        l1Var.n();
        a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density);
        drawParams3.k(layoutDirection2);
        drawParams3.i(canvas);
        drawParams3.l(size);
        return f3Var;
    }

    public static final o4.m x(o4.m mVar, final z30.a<Boolean> aVar, final boolean z11) {
        return o4.k.c(mVar, null, new z30.q() { // from class: o3.j
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l.y(aVar, z11, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m y(final z30.a aVar, final boolean z11, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-196777734);
        if (C3804c0.m()) {
            C3804c0.q(-196777734, i11, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)");
        }
        final long selectionHandleColor = ((SelectionColors) interfaceC3901q.Q(k3.c())).getSelectionHandleColor();
        boolean zE = interfaceC3901q.e(selectionHandleColor) | interfaceC3901q.X(aVar) | interfaceC3901q.b(z11);
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: o3.k
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return l.z(selectionHandleColor, aVar, z11, (s4.e) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarC = s4.k.c(mVar, (z30.l) objE);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l z(long j11, final z30.a aVar, final boolean z11, s4.e eVar) {
        final v4.f3 f3VarW = w(eVar, Float.intBitsToFloat((int) (eVar.a() >> 32)) / 2.0f);
        final v4.s1 s1VarB = s1.Companion.b(v4.s1.INSTANCE, j11, 0, 2, null);
        return eVar.h(new z30.l() { // from class: o3.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l.A(aVar, z11, f3VarW, s1VarB, (x4.c) obj);
            }
        });
    }
}
