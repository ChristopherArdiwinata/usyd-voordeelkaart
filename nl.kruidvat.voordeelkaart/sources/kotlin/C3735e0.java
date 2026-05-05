package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import kotlin.C3905q3;
import kotlin.InterfaceC2527c3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import n2.h2;
import o4.e;
import q2.o;
import t2.h3;
import u5.g0;
import u5.i0;
import u5.w;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: y2.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÃ\u0001\u0010 \u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e0\u001cH\u0007¢\u0006\u0004\b \u0010!\u001aS\u0010*\u001a\u00020\b*\u00020\u00182\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010+\u001a3\u0010/\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Ly2/h1;", "state", "Lo4/m;", "modifier", "Lt2/h3;", "contentPadding", "Ly2/o;", "pageSize", "", "beyondViewportPageCount", "Ll6/i;", "pageSpacing", "Lo4/e$c;", "verticalAlignment", "Lp2/c3;", "flingBehavior", "", "userScrollEnabled", "reverseLayout", "Lkotlin/Function1;", "", "key", "Lg5/a;", "pageNestedScrollConnection", "Lq2/o;", "snapPosition", "Ln2/h2;", "overscrollEffect", "Lkotlin/Function2;", "Ly2/u0;", "Ll30/j0;", "pageContent", "g", "(Ly2/h1;Lo4/m;Lt2/h3;Ly2/o;IFLo4/e$c;Lp2/c3;ZZLz30/l;Lg5/a;Lq2/o;Ln2/h2;Lz30/r;Lz3/q;III)V", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "", "currentPageOffsetFraction", "pageCount", "i", "(Lq2/o;IIIIIIFI)I", "isVertical", "Lf70/o0;", "scope", "j", "(Lo4/m;Ly2/h1;ZLf70/o0;Z)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3735e0 {

    /* JADX INFO: renamed from: y2.e0$a */
    /* JADX INFO: compiled from: Pager.kt */
    @f(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1", f = "Pager.kt", l = {560}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88618b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3745h1 abstractC3745h1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f88618b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f88618b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f88617a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f88618b;
                this.f88617a = 1;
                if (C3757l1.i(abstractC3745h1, this) == objF) {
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

    /* JADX INFO: renamed from: y2.e0$b */
    /* JADX INFO: compiled from: Pager.kt */
    @f(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", f = "Pager.kt", l = {551}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f88620b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC3745h1 abstractC3745h1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f88620b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f88620b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f88619a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f88620b;
                this.f88619a = 1;
                if (C3757l1.h(abstractC3745h1, this) == objF) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final kotlin.AbstractC3745h1 r36, o4.m r37, t2.h3 r38, kotlin.InterfaceC3764o r39, int r40, float r41, o4.e.c r42, kotlin.InterfaceC2527c3 r43, boolean r44, boolean r45, z30.l<? super java.lang.Integer, ? extends java.lang.Object> r46, g5.a r47, q2.o r48, n2.h2 r49, final z30.r<? super kotlin.InterfaceC3777u0, ? super java.lang.Integer, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r50, kotlin.InterfaceC3901q r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3735e0.g(y2.h1, o4.m, t2.h3, y2.o, int, float, o4.e$c, p2.c3, boolean, boolean, z30.l, g5.a, q2.o, n2.h2, z30.r, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(AbstractC3745h1 abstractC3745h1, o4.m mVar, h3 h3Var, InterfaceC3764o interfaceC3764o, int i11, float f11, e.c cVar, InterfaceC2527c3 interfaceC2527c3, boolean z11, boolean z12, l lVar, g5.a aVar, o oVar, h2 h2Var, r rVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        g(abstractC3745h1, mVar, h3Var, interfaceC3764o, i11, f11, cVar, interfaceC2527c3, z11, z12, lVar, aVar, oVar, h2Var, rVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    public static final int i(o oVar, int i11, int i12, int i13, int i14, int i15, int i16, float f11, int i17) {
        return b40.a.e(oVar.a(i11, i12, i14, i15, i16, i17) - (f11 * (i12 + i13)));
    }

    public static final o4.m j(o4.m mVar, final AbstractC3745h1 abstractC3745h1, final boolean z11, final o0 o0Var, boolean z12) {
        return z12 ? mVar.x(w.d(o4.m.INSTANCE, false, new l() { // from class: y2.z
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3735e0.k(z11, abstractC3745h1, o0Var, (i0) obj);
            }
        }, 1, null)) : mVar.x(o4.m.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(boolean z11, final AbstractC3745h1 abstractC3745h1, final o0 o0Var, i0 i0Var) {
        if (z11) {
            g0.L(i0Var, null, new z30.a() { // from class: y2.a0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C3735e0.l(abstractC3745h1, o0Var));
                }
            }, 1, null);
            g0.F(i0Var, null, new z30.a() { // from class: y2.b0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C3735e0.m(abstractC3745h1, o0Var));
                }
            }, 1, null);
        } else {
            g0.H(i0Var, null, new z30.a() { // from class: y2.c0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C3735e0.n(abstractC3745h1, o0Var));
                }
            }, 1, null);
            g0.J(i0Var, null, new z30.a() { // from class: y2.d0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C3735e0.o(abstractC3745h1, o0Var));
                }
            }, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        return p(abstractC3745h1, o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        return q(abstractC3745h1, o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        return p(abstractC3745h1, o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        return q(abstractC3745h1, o0Var);
    }

    private static final boolean p(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        if (!abstractC3745h1.c()) {
            return false;
        }
        k.d(o0Var, null, null, new a(abstractC3745h1, null), 3, null);
        return true;
    }

    private static final boolean q(AbstractC3745h1 abstractC3745h1, o0 o0Var) {
        if (!abstractC3745h1.e()) {
            return false;
        }
        k.d(o0Var, null, null, new b(abstractC3745h1, null), 3, null);
        return true;
    }
}
