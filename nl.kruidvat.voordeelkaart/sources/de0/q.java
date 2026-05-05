package de0;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n2.f0;
import n2.w0;
import n5.g;
import t2.e3;
import t2.y;
import u5.i0;
import u5.w;
import v4.e4;
import v4.r1;

/* JADX INFO: compiled from: TooltipPopup.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aG\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a_\u0010\u0014\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u0000*\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b!\u0010\"¨\u0006%²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function1;", "Ll30/j0;", "requesterView", "Lkotlin/Function0;", "tooltipContent", "r", "(Lo4/m;Lz30/q;Lz30/q;Lz3/q;II)V", "Lde0/r;", "position", "Lv4/e4;", "backgroundShape", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Ll6/i;", "arrowHeight", "horizontalPadding", "onDismissRequest", "content", "C", "(Lde0/r;Lv4/e4;JFFLz30/a;Lz30/p;Lz3/q;II)V", "", "arrowPositionX", "o", "(Lo4/m;FLz30/p;Lz3/q;II)V", "Landroid/view/View;", "view", "Ll5/a0;", "coordinates", "J", "(Landroid/view/View;Ll5/a0;)Lde0/r;", "onClick", "K", "(Lo4/m;Lz30/a;)Lo4/m;", "", "isShowTooltip", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: TooltipPopup.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24060a;

        static {
            int[] iArr = new int[de0.a.values().length];
            try {
                iArr[de0.a.TopCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[de0.a.BottomCenter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24060a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(InterfaceC3848i2 interfaceC3848i2) {
        u(interfaceC3848i2, !s(interfaceC3848i2));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(View view, InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 coordinates) {
        kotlin.jvm.internal.s.i(coordinates, "coordinates");
        kotlin.jvm.internal.s.f(view);
        w(interfaceC3848i2, J(view, coordinates));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void C(final de0.TooltipPopupPosition r27, v4.e4 r28, long r29, float r31, float r32, z30.a<l30.j0> r33, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: de0.q.C(de0.r, v4.e4, long, float, float, z30.a, z30.p, z3.q, int, int):void");
    }

    private static final float D(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    private static final void E(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(InterfaceC3827f2 interfaceC3827f2, float f11) {
        E(interfaceC3827f2, f11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(float f11, long j11, e4 e4Var, InterfaceC3827f2 interfaceC3827f2, final z30.p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(208810591, i11, -1, "nl.kruidvat.customer.app.ui.tooltip.TooltipPopup.<anonymous> (TooltipPopup.kt:134)");
            }
            o(n2.j.c(e3.p(o4.m.INSTANCE, f11, 0.0f, 2, null), j11, e4Var), D(interfaceC3827f2), h4.m.e(925894106, true, new z30.p() { // from class: de0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.H(pVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 384, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(z30.p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(925894106, i11, -1, "nl.kruidvat.customer.app.ui.tooltip.TooltipPopup.<anonymous>.<anonymous> (TooltipPopup.kt:143)");
            }
            pVar.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(TooltipPopupPosition tooltipPopupPosition, e4 e4Var, long j11, float f11, float f12, z30.a aVar, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        C(tooltipPopupPosition, e4Var, j11, f11, f12, aVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final TooltipPopupPosition J(View view, InterfaceC2371a0 interfaceC2371a0) {
        kotlin.jvm.internal.s.i(view, "view");
        if (interfaceC2371a0 == null) {
            return new TooltipPopupPosition(0L, null, 0.0f, 7, null);
        }
        view.getWindowVisibleDisplayFrame(new Rect());
        u4.g gVarE = C2375b0.e(interfaceC2371a0, false, 1, null);
        float right = gVarE.getRight() - ((gVarE.getRight() - gVarE.getLeft()) / 2);
        return new TooltipPopupPosition(l6.o.d((((long) ((int) (interfaceC2371a0.b() & 4294967295L))) & 4294967295L) | (((long) ((int) (right - r0.centerX()))) << 32)), de0.a.TopCenter, right, null);
    }

    public static final o4.m K(o4.m mVar, final z30.a<j0> onClick) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        return o4.k.c(mVar, null, new z30.q() { // from class: de0.n
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q.L(onClick, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m L(final z30.a aVar, o4.m composed, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composed, "$this$composed");
        interfaceC3901q.Y(-1165079788);
        if (C3804c0.m()) {
            C3804c0.q(-1165079788, i11, -1, "nl.kruidvat.customer.app.ui.tooltip.noRippleClickable.<anonymous> (TooltipPopup.kt:365)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = r2.l.a();
            interfaceC3901q.w(objE);
        }
        r2.m mVar = (r2.m) objE;
        boolean zX = interfaceC3901q.X(aVar);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: de0.o
                @Override // z30.a
                public final Object invoke() {
                    return q.M(aVar);
                }
            };
            interfaceC3901q.w(objE2);
        }
        o4.m mVarL = f0.l(composed, mVar, null, false, null, null, (z30.a) objE2, 28, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    public static final void o(o4.m mVar, final float f11, final z30.p<? super InterfaceC3901q, ? super Integer, j0> content, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        o4.m mVar3;
        kotlin.jvm.internal.s.i(content, "content");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1494275633);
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
            i13 |= interfaceC3901qJ.c(f11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(content) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1494275633, i13, -1, "nl.kruidvat.customer.app.ui.tooltip.BubbleLayout (TooltipPopup.kt:251)");
            }
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(c1.h());
            float fO1 = ((l6.e) interfaceC3901qJ.Q(c1.h())).O1(l6.i.j(16));
            float f12 = 6;
            float fO12 = ((l6.e) interfaceC3901qJ.Q(c1.h())).O1(l6.i.j(f12));
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = Float.valueOf(eVar.O1(l6.i.j(f12)));
                interfaceC3901qJ.w(objE);
            }
            float fFloatValue = ((Number) objE).floatValue();
            o4.m mVarB = w0.b(n2.p.h(n2.j.c(mVar3, r1.INSTANCE.i(), new s(fO1, fFloatValue, fO12, f11)), l6.i.j(1), ce0.a.j(), new s(fO1, fFloatValue, fO12, f11)), false, null, 3, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: de0.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q.p((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarC = w.c(mVarB, true, (z30.l) objE2);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            content.invoke(interfaceC3901qJ, Integer.valueOf((i13 >> 6) & 14));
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
            final o4.m mVar4 = mVar3;
            interfaceC3878m4M.a(new z30.p() { // from class: de0.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.q(mVar4, f11, content, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(o4.m mVar, float f11, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, f11, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void r(o4.m mVar, final z30.q<? super o4.m, ? super InterfaceC3901q, ? super Integer, j0> requesterView, final z30.q<? super z30.a<j0>, ? super InterfaceC3901q, ? super Integer, j0> tooltipContent, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        final View view;
        final InterfaceC3848i2 interfaceC3848i2;
        int i14;
        kotlin.jvm.internal.s.i(requesterView, "requesterView");
        kotlin.jvm.internal.s.i(tooltipContent, "tooltipContent");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(404903855);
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
            i13 |= interfaceC3901qJ.G(requesterView) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(tooltipContent) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(404903855, i13, -1, "nl.kruidvat.customer.app.ui.tooltip.TooltipPopup (TooltipPopup.kt:46)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(new TooltipPopupPosition(0L, null, 0.0f, 7, null), null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE2;
            View rootView = ((View) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.h())).getRootView();
            if (s(interfaceC3848i22)) {
                interfaceC3901qJ.Y(-2072005354);
                TooltipPopupPosition tooltipPopupPositionV = v(interfaceC3848i23);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: de0.p
                        @Override // z30.a
                        public final Object invoke() {
                            return q.x(interfaceC3848i22);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                i14 = i13;
                view = rootView;
                interfaceC3848i2 = interfaceC3848i23;
                C(tooltipPopupPositionV, null, 0L, 0.0f, 0.0f, (z30.a) objE3, h4.m.e(-624802234, true, new z30.p() { // from class: de0.d
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return q.y(tooltipContent, interfaceC3848i22, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1769472, 30);
            } else {
                view = rootView;
                interfaceC3848i2 = interfaceC3848i23;
                i14 = i13;
                interfaceC3901qJ.Y(-2074125165);
            }
            interfaceC3901qJ.R();
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: de0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return q.A(interfaceC3848i22);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            o4.m mVarK = K(mVar3, (z30.a) objE4);
            boolean zG = interfaceC3901qJ.G(view);
            Object objE5 = interfaceC3901qJ.E();
            if (zG || objE5 == companion.a()) {
                objE5 = new z30.l() { // from class: de0.f
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q.B(view, interfaceC3848i2, (InterfaceC2371a0) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            requesterView.invoke(C2396g1.a(mVarK, (z30.l) objE5), interfaceC3901qJ, Integer.valueOf(i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: de0.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.t(mVar3, requesterView, tooltipContent, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean s(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(o4.m mVar, z30.q qVar, z30.q qVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(mVar, qVar, qVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void u(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final TooltipPopupPosition v(InterfaceC3848i2<TooltipPopupPosition> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void w(InterfaceC3848i2<TooltipPopupPosition> interfaceC3848i2, TooltipPopupPosition tooltipPopupPosition) {
        interfaceC3848i2.setValue(tooltipPopupPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(InterfaceC3848i2 interfaceC3848i2) {
        u(interfaceC3848i2, !s(interfaceC3848i2));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(z30.q qVar, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-624802234, i11, -1, "nl.kruidvat.customer.app.ui.tooltip.TooltipPopup.<anonymous> (TooltipPopup.kt:59)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: de0.j
                    @Override // z30.a
                    public final Object invoke() {
                        return q.z(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            qVar.invoke((z30.a) objE, interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(InterfaceC3848i2 interfaceC3848i2) {
        u(interfaceC3848i2, !s(interfaceC3848i2));
        return j0.f45804a;
    }
}
