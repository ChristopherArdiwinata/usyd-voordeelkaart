package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import h3.r0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import n2.q0;
import o2.ContextMenuState;
import o2.r;
import o2.u;
import o3.g2;
import o3.t2;
import p30.i;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0080@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo3/g2;", "manager", "Lkotlin/Function0;", "Ll30/j0;", "content", "d", "(Lo3/g2;Lz30/p;Lz3/q;I)V", "Lc3/w3;", "h", "(Lo3/g2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @f(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$2$1$1", f = "CommonContextMenuArea.kt", l = {R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<w3> f12130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g2 f12131d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<w3> interfaceC3848i2, g2 g2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12130c = interfaceC3848i2;
            this.f12131d = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12130c, this.f12131d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3848i2 interfaceC3848i2;
            Object objF = q30.b.f();
            int i11 = this.f12129b;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3848i2<w3> interfaceC3848i22 = this.f12130c;
                g2 g2Var = this.f12131d;
                this.f12128a = interfaceC3848i22;
                this.f12129b = 1;
                Object objH = y0.h(g2Var, this);
                if (objH == objF) {
                    return objF;
                }
                interfaceC3848i2 = interfaceC3848i22;
                obj = objH;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3848i2 = (InterfaceC3848i2) this.f12128a;
                v.b(obj);
            }
            interfaceC3848i2.setValue(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @f(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt", f = "CommonContextMenuArea.kt", l = {212}, m = "getContextMenuItemsAvailability", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f12133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12134c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12133b = obj;
            this.f12134c |= Integer.MIN_VALUE;
            return y0.h(null, this);
        }
    }

    public static final void d(final g2 g2Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final p<? super InterfaceC3901q, ? super Integer, j0> pVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1533506138);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1533506138, i12, -1, "androidx.compose.foundation.text.CommonContextMenuArea (CommonContextMenuArea.kt:46)");
            }
            if (q0.isNewContextMenuEnabled) {
                interfaceC3901qJ.Y(-885604480);
                r0.m(g2Var.R(), pVar, interfaceC3901qJ, i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0);
                interfaceC3901qJ.R();
                pVar2 = pVar;
            } else {
                interfaceC3901qJ.Y(-885475365);
                Object objE = interfaceC3901qJ.E();
                InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
                if (objE == companion.a()) {
                    objE = new ContextMenuState(null, 1, null);
                    interfaceC3901qJ.w(objE);
                }
                final ContextMenuState contextMenuState = (ContextMenuState) objE;
                Object objE2 = interfaceC3901qJ.E();
                if (objE2 == companion.a()) {
                    objE2 = C3833g1.j(i.f60821a, interfaceC3901qJ);
                    interfaceC3901qJ.w(objE2);
                }
                final o0 o0Var = (o0) objE2;
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    objE3 = C3886n5.e(w3.b(w3.INSTANCE.a()), null, 2, null);
                    interfaceC3901qJ.w(objE3);
                }
                final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
                Object objE4 = interfaceC3901qJ.E();
                if (objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: c3.v0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.e(contextMenuState);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                z30.a aVar = (z30.a) objE4;
                l<r, j0> lVarK = t2.k(g2Var, contextMenuState, interfaceC3848i2);
                boolean zY = g2Var.Y();
                boolean zG = interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.G(g2Var);
                Object objE5 = interfaceC3901qJ.E();
                if (zG || objE5 == companion.a()) {
                    objE5 = new z30.a() { // from class: c3.w0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.f(o0Var, interfaceC3848i2, g2Var);
                        }
                    };
                    interfaceC3901qJ.w(objE5);
                }
                pVar2 = pVar;
                o2.i.i(contextMenuState, aVar, lVarK, null, zY, (z30.a) objE5, pVar2, interfaceC3901qJ, ((i12 << 15) & 3670016) | 54, 8);
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            pVar2 = pVar;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.x0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.g(g2Var, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(ContextMenuState contextMenuState) {
        u.a(contextMenuState);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(o0 o0Var, InterfaceC3848i2 interfaceC3848i2, g2 g2Var) {
        k.d(o0Var, null, f70.q0.UNDISPATCHED, new a(interfaceC3848i2, g2Var, null), 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(g2 g2Var, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(g2Var, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(o3.g2 r4, kotlin.coroutines.Continuation<? super kotlin.w3> r5) {
        /*
            boolean r0 = r5 instanceof c3.y0.b
            if (r0 == 0) goto L13
            r0 = r5
            c3.y0$b r0 = (c3.y0.b) r0
            int r1 = r0.f12134c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12134c = r1
            goto L18
        L13:
            c3.y0$b r0 = new c3.y0$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f12133b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f12134c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f12132a
            o3.g2 r4 = (o3.g2) r4
            l30.v.b(r5)
            goto L43
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            l30.v.b(r5)
            r0.f12132a = r4
            r0.f12134c = r3
            java.lang.Object r5 = r4.X0(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            boolean r5 = r4.x()
            boolean r0 = r4.z()
            boolean r1 = r4.y()
            boolean r2 = r4.A()
            boolean r4 = r4.w()
            int r4 = kotlin.w3.d(r5, r0, r1, r2, r4)
            c3.w3 r4 = kotlin.w3.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.y0.h(o3.g2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
