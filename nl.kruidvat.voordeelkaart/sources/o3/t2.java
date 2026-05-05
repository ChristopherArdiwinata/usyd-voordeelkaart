package o3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.d4;
import kotlin.e4;
import kotlin.g4;
import kotlin.n3;
import kotlin.v3;
import kotlin.w3;
import kotlin.y5;
import o2.ContextMenuState;
import o4.m;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0015*\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "isStartHandle", "Li6/i;", "direction", "Lo3/g2;", "manager", "Ll30/j0;", "h", "(ZLi6/i;Lo3/g2;Lz3/q;I)V", "s", "(Lo3/g2;Z)Z", "Ll6/s;", "magnifierSize", "Lu4/e;", "j", "(Lo3/g2;J)J", "Lo2/t;", "contextMenuState", "Lz3/t5;", "Lc3/w3;", "itemsAvailability", "Lkotlin/Function1;", "Lo2/r;", "k", "(Lo3/g2;Lo2/t;Lz3/t5;)Lz30/l;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t2 {

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f55930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f55931b;

        a(g2 g2Var, boolean z11) {
            this.f55930a = g2Var;
            this.f55931b = z11;
        }

        @Override // o3.v
        public final long a() {
            return this.f55930a.b0(this.f55931b);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g4 f55932a;

        b(g4 g4Var) {
            this.f55932a = g4Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h5.h0 h0Var, Continuation<? super l30.j0> continuation) {
            Object objG = v3.g(h0Var, this.f55932a, continuation);
            return objG == q30.b.f() ? objG : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55933a;

        static {
            int[] iArr = new int[kotlin.s2.values().length];
            try {
                iArr[kotlin.s2.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kotlin.s2.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kotlin.s2.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f55933a = iArr;
        }
    }

    public static final void h(final boolean z11, final i6.i iVar, final g2 g2Var, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1344558920);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.d(iVar.ordinal()) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(g2Var) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1344558920, i12, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1356)");
            }
            int i13 = i12 & 14;
            boolean zX = (i13 == 4) | interfaceC3901qJ.X(g2Var);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = g2Var.q0(z11);
                interfaceC3901qJ.w(objE);
            }
            g4 g4Var = (g4) objE;
            boolean zG = interfaceC3901qJ.G(g2Var) | (i13 == 4);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a(g2Var, z11);
                interfaceC3901qJ.w(objE2);
            }
            v vVar = (v) objE2;
            boolean zM = z3.m(g2Var.p0().getSelection());
            float fA0 = g2Var.a0(z11);
            m.Companion companion = o4.m.INSTANCE;
            boolean zG2 = interfaceC3901qJ.G(g4Var);
            Object objE3 = interfaceC3901qJ.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new b(g4Var);
                interfaceC3901qJ.w(objE3);
            }
            l.n(vVar, z11, iVar, zM, 0L, fA0, h5.t0.c(companion, g4Var, (PointerInputEventHandler) objE3), interfaceC3901qJ, (i12 << 3) & 1008, 16);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: o3.n2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t2.i(z11, iVar, g2Var, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(boolean z11, i6.i iVar, g2 g2Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(z11, iVar, g2Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final long j(g2 g2Var, long j11) {
        int iN;
        y5 y5VarN;
        e4 textDelegate;
        x5.e text;
        u4.e eVarU = g2Var.U();
        if (eVarU == null) {
            return u4.e.INSTANCE.b();
        }
        long packedValue = eVarU.getPackedValue();
        x5.e eVarO0 = g2Var.o0();
        if (eVarO0 == null || eVarO0.length() == 0) {
            return u4.e.INSTANCE.b();
        }
        kotlin.s2 s2VarW = g2Var.W();
        int i11 = s2VarW == null ? -1 : c.f55933a[s2VarW.ordinal()];
        if (i11 == -1) {
            return u4.e.INSTANCE.b();
        }
        if (i11 == 1 || i11 == 2) {
            iN = z3.n(g2Var.p0().getSelection());
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iN = z3.i(g2Var.p0().getSelection());
        }
        n3 state = g2Var.getState();
        if (state == null || (y5VarN = state.n()) == null) {
            return u4.e.INSTANCE.b();
        }
        n3 state2 = g2Var.getState();
        if (state2 == null || (textDelegate = state2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return u4.e.INSTANCE.b();
        }
        int iN2 = f40.k.n(g2Var.getOffsetMapping().b(iN), 0, text.length());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (y5VarN.j(packedValue) >> 32));
        TextLayoutResult value = y5VarN.getValue();
        int iQ = value.q(iN2);
        float fS = value.s(iQ);
        float fT = value.t(iQ);
        float fM = f40.k.m(fIntBitsToFloat, Math.min(fS, fT), Math.max(fS, fT));
        if (!l6.s.e(j11, l6.s.INSTANCE.a()) && Math.abs(fIntBitsToFloat - fM) > ((int) (j11 >> 32)) / 2) {
            return u4.e.INSTANCE.b();
        }
        float fV = value.v(iQ);
        return u4.e.e((((long) Float.floatToRawIntBits(fM)) << 32) | (((long) Float.floatToRawIntBits(((value.m(iQ) - fV) / 2) + fV)) & 4294967295L));
    }

    public static final z30.l<o2.r, l30.j0> k(final g2 g2Var, final ContextMenuState contextMenuState, final InterfaceC3928t5<w3> interfaceC3928t5) {
        return new z30.l() { // from class: o3.m2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return t2.l(interfaceC3928t5, g2Var, contextMenuState, (o2.r) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(InterfaceC3928t5 interfaceC3928t5, final g2 g2Var, ContextMenuState contextMenuState, o2.r rVar) {
        int value = ((w3) interfaceC3928t5.getValue()).getValue();
        r(rVar, contextMenuState, d4.Cut, w3.h(value), new z30.a() { // from class: o3.o2
            @Override // z30.a
            public final Object invoke() {
                return t2.m(g2Var);
            }
        });
        r(rVar, contextMenuState, d4.Copy, w3.g(value), new z30.a() { // from class: o3.p2
            @Override // z30.a
            public final Object invoke() {
                return t2.n(g2Var);
            }
        });
        r(rVar, contextMenuState, d4.Paste, w3.i(value), new z30.a() { // from class: o3.q2
            @Override // z30.a
            public final Object invoke() {
                return t2.o(g2Var);
            }
        });
        r(rVar, contextMenuState, d4.SelectAll, w3.j(value), new z30.a() { // from class: o3.r2
            @Override // z30.a
            public final Object invoke() {
                return t2.p(g2Var);
            }
        });
        if (s2.h.a()) {
            r(rVar, contextMenuState, d4.Autofill, w3.f(value), new z30.a() { // from class: o3.s2
                @Override // z30.a
                public final Object invoke() {
                    return t2.q(g2Var);
                }
            });
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(g2 g2Var) {
        g2Var.I();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(g2 g2Var) {
        g2Var.C(false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(g2 g2Var) {
        g2Var.w0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(g2 g2Var) {
        g2Var.y0();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(g2 g2Var) {
        g2Var.v();
        return l30.j0.f45804a;
    }

    private static final void r(o2.r rVar, ContextMenuState contextMenuState, d4 d4Var, boolean z11, z30.a<l30.j0> aVar) {
        if (z11) {
            o2.r.g(rVar, new kotlin.z0(d4Var), null, false, null, new kotlin.a1(aVar, contextMenuState), 14, null);
        }
    }

    public static final boolean s(g2 g2Var, boolean z11) {
        InterfaceC2371a0 interfaceC2371a0M;
        u4.g gVarB;
        n3 state = g2Var.getState();
        if (state == null || (interfaceC2371a0M = state.m()) == null || (gVarB = p1.b(interfaceC2371a0M)) == null) {
            return false;
        }
        return p1.a(gVarB, g2Var.b0(z11));
    }
}
