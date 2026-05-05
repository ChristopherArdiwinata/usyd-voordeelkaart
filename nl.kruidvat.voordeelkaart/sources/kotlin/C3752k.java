package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import h5.c;
import h5.h0;
import h5.t0;
import kotlin.C2560j1;
import kotlin.C3681p2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.d0;
import l30.j0;
import l30.v;
import n2.h2;
import o4.e;
import q2.o;
import t2.h3;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: y2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a½\u0001\u0010$\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0 H\u0001¢\u0006\u0004\b$\u0010%\u001a[\u0010)\u001a\b\u0012\u0004\u0012\u00020(0&2\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0 2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0&H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lo4/m;", "modifier", "Ly2/h1;", "state", "Lt2/h3;", "contentPadding", "", "reverseLayout", "Lp2/y1;", "orientation", "Lp2/c3;", "flingBehavior", "userScrollEnabled", "Ln2/h2;", "overscrollEffect", "", "beyondViewportPageCount", "Ll6/i;", "pageSpacing", "Ly2/o;", "pageSize", "Lg5/a;", "pageNestedScrollConnection", "Lkotlin/Function1;", "", "key", "Lo4/e$b;", "horizontalAlignment", "Lo4/e$c;", "verticalAlignment", "Lq2/o;", "snapPosition", "Lkotlin/Function2;", "Ly2/u0;", "Ll30/j0;", "pageContent", "f", "(Lo4/m;Ly2/h1;Lt2/h3;ZLp2/y1;Lp2/c3;ZLn2/h2;IFLy2/o;Lg5/a;Lz30/l;Lo4/e$b;Lo4/e$c;Lq2/o;Lz30/r;Lz3/q;III)V", "Lkotlin/Function0;", "pageCount", "Ly2/k0;", "k", "(Ly2/h1;Lz30/r;Lz30/l;Lz30/a;Lz3/q;I)Lz30/a;", "j", "(Lo4/m;Ly2/h1;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3752k {

    /* JADX INFO: renamed from: y2.k$a */
    /* JADX INFO: compiled from: LazyLayoutPager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88718a;

        /* JADX INFO: renamed from: y2.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutPager.kt */
        @f(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", l = {285}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1308a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f88719a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f88720b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AbstractC3745h1 f88721c;

            /* JADX INFO: renamed from: y2.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LazyLayoutPager.kt */
            @f(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", l = {287, 291}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
            static final class C1309a extends k implements p<c, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f88722b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f88723c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f88724d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Object f88725e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ AbstractC3745h1 f88726f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1309a(AbstractC3745h1 abstractC3745h1, Continuation<? super C1309a> continuation) {
                    super(2, continuation);
                    this.f88726f = abstractC3745h1;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(c cVar, Continuation<? super j0> continuation) {
                    return ((C1309a) create(cVar, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C1309a c1309a = new C1309a(this.f88726f, continuation);
                    c1309a.f88725e = obj;
                    return c1309a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
                
                    if (r11 == r0) goto L17;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    /*
                        r10 = this;
                        java.lang.Object r0 = q30.b.f()
                        int r1 = r10.f88724d
                        r2 = 2
                        r3 = 0
                        r4 = 1
                        if (r1 == 0) goto L2f
                        if (r1 == r4) goto L27
                        if (r1 != r2) goto L1f
                        java.lang.Object r1 = r10.f88723c
                        h5.z r1 = (h5.PointerInputChange) r1
                        java.lang.Object r4 = r10.f88722b
                        h5.z r4 = (h5.PointerInputChange) r4
                        java.lang.Object r5 = r10.f88725e
                        h5.c r5 = (h5.c) r5
                        l30.v.b(r11)
                        goto L68
                    L1f:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r0)
                        throw r11
                    L27:
                        java.lang.Object r1 = r10.f88725e
                        h5.c r1 = (h5.c) r1
                        l30.v.b(r11)
                        goto L44
                    L2f:
                        l30.v.b(r11)
                        java.lang.Object r11 = r10.f88725e
                        r1 = r11
                        h5.c r1 = (h5.c) r1
                        h5.p r11 = h5.p.Initial
                        r10.f88725e = r1
                        r10.f88724d = r4
                        java.lang.Object r11 = kotlin.C2517a3.e(r1, r3, r11, r10)
                        if (r11 != r0) goto L44
                        goto L67
                    L44:
                        h5.z r11 = (h5.PointerInputChange) r11
                        y2.h1 r4 = r10.f88726f
                        u4.e$a r5 = u4.e.INSTANCE
                        long r5 = r5.c()
                        r4.t0(r5)
                        r4 = 0
                        r5 = r1
                        r1 = r4
                        r4 = r11
                    L55:
                        if (r1 != 0) goto L91
                        h5.p r11 = h5.p.Initial
                        r10.f88725e = r5
                        r10.f88722b = r4
                        r10.f88723c = r1
                        r10.f88724d = r2
                        java.lang.Object r11 = r5.r0(r11, r10)
                        if (r11 != r0) goto L68
                    L67:
                        return r0
                    L68:
                        h5.n r11 = (h5.n) r11
                        java.util.List r6 = r11.c()
                        int r7 = r6.size()
                        r8 = r3
                    L73:
                        if (r8 >= r7) goto L85
                        java.lang.Object r9 = r6.get(r8)
                        h5.z r9 = (h5.PointerInputChange) r9
                        boolean r9 = h5.o.c(r9)
                        if (r9 != 0) goto L82
                        goto L55
                    L82:
                        int r8 = r8 + 1
                        goto L73
                    L85:
                        java.util.List r11 = r11.c()
                        java.lang.Object r11 = r11.get(r3)
                        r1 = r11
                        h5.z r1 = (h5.PointerInputChange) r1
                        goto L55
                    L91:
                        y2.h1 r11 = r10.f88726f
                        long r0 = r1.getPosition()
                        long r2 = r4.getPosition()
                        long r0 = u4.e.p(r0, r2)
                        r11.t0(r0)
                        l30.j0 r11 = l30.j0.f45804a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.C3752k.a.C1308a.C1309a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1308a(h0 h0Var, AbstractC3745h1 abstractC3745h1, Continuation<? super C1308a> continuation) {
                super(2, continuation);
                this.f88720b = h0Var;
                this.f88721c = abstractC3745h1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1308a(this.f88720b, this.f88721c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1308a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f88719a;
                if (i11 == 0) {
                    v.b(obj);
                    h0 h0Var = this.f88720b;
                    C1309a c1309a = new C1309a(this.f88721c, null);
                    this.f88719a = 1;
                    if (C2560j1.d(h0Var, c1309a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        a(AbstractC3745h1 abstractC3745h1) {
            this.f88718a = abstractC3745h1;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objF = p0.f(new C1308a(h0Var, this.f88718a, null), continuation);
            return objF == q30.b.f() ? objF : j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final o4.m r32, kotlin.AbstractC3745h1 r33, final t2.h3 r34, final boolean r35, final kotlin.EnumC2622y1 r36, final kotlin.InterfaceC2527c3 r37, final boolean r38, final n2.h2 r39, int r40, float r41, final kotlin.InterfaceC3764o r42, g5.a r43, final z30.l<? super java.lang.Integer, ? extends java.lang.Object> r44, final o4.e.b r45, final o4.e.c r46, final q2.o r47, final z30.r<? super kotlin.InterfaceC3777u0, ? super java.lang.Integer, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r48, kotlin.InterfaceC3901q r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3752k.f(o4.m, y2.h1, t2.h3, boolean, p2.y1, p2.c3, boolean, n2.h2, int, float, y2.o, g5.a, z30.l, o4.e$b, o4.e$c, q2.o, z30.r, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, AbstractC3745h1 abstractC3745h1, h3 h3Var, boolean z11, EnumC2622y1 enumC2622y1, InterfaceC2527c3 interfaceC2527c3, boolean z12, h2 h2Var, int i11, float f11, InterfaceC3764o interfaceC3764o, g5.a aVar, l lVar, e.b bVar, e.c cVar, o oVar, r rVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        f(mVar, abstractC3745h1, h3Var, z11, enumC2622y1, interfaceC2527c3, z12, h2Var, i11, f11, interfaceC3764o, aVar, lVar, bVar, cVar, oVar, rVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    private static final o4.m j(o4.m mVar, AbstractC3745h1 abstractC3745h1) {
        return mVar.x(t0.c(o4.m.INSTANCE, abstractC3745h1, new a(abstractC3745h1)));
    }

    private static final z30.a<C3753k0> k(final AbstractC3745h1 abstractC3745h1, r<? super InterfaceC3777u0, ? super Integer, ? super InterfaceC3901q, ? super Integer, j0> rVar, l<? super Integer, ? extends Object> lVar, final z30.a<Integer> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1052364153, i11, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:257)");
        }
        final InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(rVar, interfaceC3901q, (i11 >> 3) & 14);
        final InterfaceC3928t5 interfaceC3928t5P2 = C3837g5.p(lVar, interfaceC3901q, (i11 >> 6) & 14);
        boolean zX = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(abstractC3745h1)) || (i11 & 6) == 4) | interfaceC3901q.X(interfaceC3928t5P) | interfaceC3901q.X(interfaceC3928t5P2) | ((((i11 & 7168) ^ 3072) > 2048 && interfaceC3901q.X(aVar)) || (i11 & 3072) == 2048);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            final InterfaceC3928t5 interfaceC3928t5D = C3837g5.d(C3837g5.o(), new z30.a() { // from class: y2.i
                @Override // z30.a
                public final Object invoke() {
                    return C3752k.l(interfaceC3928t5P, interfaceC3928t5P2, aVar);
                }
            });
            objE = new d0(C3837g5.d(C3837g5.o(), new z30.a() { // from class: y2.j
                @Override // z30.a
                public final Object invoke() {
                    return C3752k.m(interfaceC3928t5D, abstractC3745h1);
                }
            })) { // from class: y2.k.b
                @Override // g40.m
                public Object get() {
                    return ((InterfaceC3928t5) this.receiver).getValue();
                }
            };
            interfaceC3901q.w(objE);
        }
        g40.m mVar = (g40.m) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3744h0 l(InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, z30.a aVar) {
        return new C3744h0((r) interfaceC3928t5.getValue(), (l) interfaceC3928t52.getValue(), ((Number) aVar.invoke()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3753k0 m(InterfaceC3928t5 interfaceC3928t5, AbstractC3745h1 abstractC3745h1) {
        C3744h0 c3744h0 = (C3744h0) interfaceC3928t5.getValue();
        return new C3753k0(abstractC3745h1, c3744h0, new C3681p2(abstractC3745h1.M(), c3744h0));
    }
}
