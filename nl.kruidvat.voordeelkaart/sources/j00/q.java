package j00;

import com.adyen.threeds2.R;
import kotlin.C2429o2;
import kotlin.C2434q;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2464y0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.e;
import t2.i0;
import t2.j;
import t2.t3;

/* JADX INFO: compiled from: RowColumnAccessibility.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001aq\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aÛ\u0001\u0010'\u001a\u00020\u000f2\u001e\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\u001b2\u001a\b\u0002\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00000\u000e2\u001a\b\u0002\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00000\u000e2\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000\u000e2\u001a\b\u0002\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00000\u000e2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00022$\u0010&\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u0002\u0012\u0004\u0012\u00020\u00000\u000eH\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function1;", "", "", "rowSelector", "Lo4/e$c;", "rowVerticalAlignment", "Lt2/j$e;", "rowHorizontalArrangement", "Lt2/j$m;", "columnVerticalArrangement", "Lo4/e$b;", "columnHorizontalAlignment", "Lkotlin/Function2;", "Lj00/r;", "Ll30/j0;", "content", "q", "(Lo4/m;Lz30/l;Lo4/e$c;Lt2/j$e;Lt2/j$m;Lo4/e$b;Lz30/r;Lz3/q;II)V", "Lt2/t3;", "scope", "B", "(Lt2/t3;Lz3/q;I)Lj00/r;", "Lt2/i0;", "A", "(Lt2/i0;Lz3/q;I)Lj00/r;", "Lkotlin/Function3;", "weight", "columnAlign", "Ll5/o2;", "columnAlignBy", "rowAlign", "Ll5/q;", "rowAlignBy", "rowAlignByBaseline", "Ll5/y0;", "", "alignBy", "t", "(Lz30/q;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/l;Lz30/p;)Lj00/r;", "accessibility_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: RowColumnAccessibility.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"j00/q$a", "Lj00/r;", "Lo4/m;", "", "weight", "", "fill", "a", "(Lo4/m;FZ)Lo4/m;", "accessibility_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.q<o4.m, Float, Boolean, o4.m> f40859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<o4.m, e.b, o4.m> f40860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<o4.m, C2429o2, o4.m> f40861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<o4.m, e.c, o4.m> f40862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p<o4.m, C2434q, o4.m> f40863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<o4.m, o4.m> f40864f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.p<o4.m, z30.l<? super InterfaceC2464y0, Integer>, o4.m> f40865g;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.q<? super o4.m, ? super Float, ? super Boolean, ? extends o4.m> qVar, z30.p<? super o4.m, ? super e.b, ? extends o4.m> pVar, z30.p<? super o4.m, ? super C2429o2, ? extends o4.m> pVar2, z30.p<? super o4.m, ? super e.c, ? extends o4.m> pVar3, z30.p<? super o4.m, ? super C2434q, ? extends o4.m> pVar4, z30.l<? super o4.m, ? extends o4.m> lVar, z30.p<? super o4.m, ? super z30.l<? super InterfaceC2464y0, Integer>, ? extends o4.m> pVar5) {
            this.f40859a = qVar;
            this.f40860b = pVar;
            this.f40861c = pVar2;
            this.f40862d = pVar3;
            this.f40863e = pVar4;
            this.f40864f = lVar;
            this.f40865g = pVar5;
        }

        @Override // j00.r
        public o4.m a(o4.m mVar, float f11, boolean z11) {
            s.i(mVar, "<this>");
            return this.f40859a.invoke(mVar, Float.valueOf(f11), Boolean.valueOf(z11));
        }
    }

    public static final r A(final i0 scope, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(scope, "scope");
        interfaceC3901q.Y(1831380085);
        if (C3804c0.m()) {
            C3804c0.q(1831380085, i11, -1, "com.ovolab.common.accessibility.composable.rememberRowScope (RowColumnAccessibility.kt:69)");
        }
        interfaceC3901q.Y(5004770);
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(scope)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = u(new z30.q() { // from class: j00.n
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.H(scope, (o4.m) obj, ((Float) obj2).floatValue(), ((Boolean) obj3).booleanValue());
                }
            }, new z30.p() { // from class: j00.o
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.I(scope, (o4.m) obj, (e.b) obj2);
                }
            }, new z30.p() { // from class: j00.p
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.J(scope, (o4.m) obj, (C2429o2) obj2);
                }
            }, null, null, null, new z30.p() { // from class: j00.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.K(scope, (o4.m) obj, (z30.l) obj2);
                }
            }, 56, null);
            interfaceC3901q.w(objE);
        }
        r rVar = (r) objE;
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return rVar;
    }

    public static final r B(final t3 scope, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(scope, "scope");
        interfaceC3901q.Y(-899371853);
        if (C3804c0.m()) {
            C3804c0.q(-899371853, i11, -1, "com.ovolab.common.accessibility.composable.rememberRowScope (RowColumnAccessibility.kt:57)");
        }
        interfaceC3901q.Y(5004770);
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(scope)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = u(new z30.q() { // from class: j00.i
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.F(scope, (o4.m) obj, ((Float) obj2).floatValue(), ((Boolean) obj3).booleanValue());
                }
            }, null, null, new z30.p() { // from class: j00.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.G(scope, (o4.m) obj, (e.c) obj2);
                }
            }, new z30.p() { // from class: j00.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.C(scope, (o4.m) obj, (C2434q) obj2);
                }
            }, new z30.l() { // from class: j00.l
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return q.D(scope, (o4.m) obj);
                }
            }, new z30.p() { // from class: j00.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.E(scope, (o4.m) obj, (z30.l) obj2);
                }
            }, 6, null);
            interfaceC3901q.w(objE);
        }
        r rVar = (r) objE;
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m C(t3 t3Var, o4.m rememberRowColumnScope, C2434q a11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(a11, "a");
        return t3Var.f(rememberRowColumnScope, a11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m D(t3 t3Var, o4.m rememberRowColumnScope) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        return t3Var.d(rememberRowColumnScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m E(t3 t3Var, o4.m rememberRowColumnScope, z30.l it) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(it, "it");
        return t3Var.b(rememberRowColumnScope, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m F(t3 t3Var, o4.m rememberRowColumnScope, float f11, boolean z11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        return t3Var.a(rememberRowColumnScope, f11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m G(t3 t3Var, o4.m rememberRowColumnScope, e.c a11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(a11, "a");
        return t3Var.c(rememberRowColumnScope, a11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m H(i0 i0Var, o4.m rememberRowColumnScope, float f11, boolean z11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        return i0Var.a(rememberRowColumnScope, f11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m I(i0 i0Var, o4.m rememberRowColumnScope, e.b a11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(a11, "a");
        return i0Var.c(rememberRowColumnScope, a11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m J(i0 i0Var, o4.m rememberRowColumnScope, C2429o2 a11) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(a11, "a");
        return i0Var.d(rememberRowColumnScope, a11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m K(i0 i0Var, o4.m rememberRowColumnScope, z30.l it) {
        s.i(rememberRowColumnScope, "$this$rememberRowColumnScope");
        s.i(it, "it");
        return i0Var.b(rememberRowColumnScope, it);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(o4.m r19, z30.l<? super java.lang.Float, java.lang.Boolean> r20, o4.e.c r21, t2.j.e r22, t2.j.m r23, o4.e.b r24, final z30.r<? super j00.r, ? super java.lang.Boolean, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r25, kotlin.InterfaceC3901q r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j00.q.q(o4.m, z30.l, o4.e$c, t2.j$e, t2.j$m, o4.e$b, z30.r, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(float f11) {
        return f11 <= 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(o4.m mVar, z30.l lVar, e.c cVar, j.e eVar, j.m mVar2, e.b bVar, z30.r rVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, lVar, cVar, eVar, mVar2, bVar, rVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final r t(z30.q<? super o4.m, ? super Float, ? super Boolean, ? extends o4.m> qVar, z30.p<? super o4.m, ? super e.b, ? extends o4.m> pVar, z30.p<? super o4.m, ? super C2429o2, ? extends o4.m> pVar2, z30.p<? super o4.m, ? super e.c, ? extends o4.m> pVar3, z30.p<? super o4.m, ? super C2434q, ? extends o4.m> pVar4, z30.l<? super o4.m, ? extends o4.m> lVar, z30.p<? super o4.m, ? super z30.l<? super InterfaceC2464y0, Integer>, ? extends o4.m> pVar5) {
        return new a(qVar, pVar, pVar2, pVar3, pVar4, lVar, pVar5);
    }

    static /* synthetic */ r u(z30.q qVar, z30.p pVar, z30.p pVar2, z30.p pVar3, z30.p pVar4, z30.l lVar, z30.p pVar5, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            pVar = new z30.p() { // from class: j00.c
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.v((o4.m) obj2, (e.b) obj3);
                }
            };
        }
        if ((i11 & 4) != 0) {
            pVar2 = new z30.p() { // from class: j00.d
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.w((o4.m) obj2, (C2429o2) obj3);
                }
            };
        }
        if ((i11 & 8) != 0) {
            pVar3 = new z30.p() { // from class: j00.e
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.x((o4.m) obj2, (e.c) obj3);
                }
            };
        }
        if ((i11 & 16) != 0) {
            pVar4 = new z30.p() { // from class: j00.f
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.y((o4.m) obj2, (C2434q) obj3);
                }
            };
        }
        if ((i11 & 32) != 0) {
            lVar = new z30.l() { // from class: j00.g
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return q.z((o4.m) obj2);
                }
            };
        }
        z30.l lVar2 = lVar;
        return t(qVar, pVar, pVar2, pVar3, pVar4, lVar2, pVar5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m v(o4.m mVar, e.b it) {
        s.i(mVar, "<this>");
        s.i(it, "it");
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m w(o4.m mVar, C2429o2 it) {
        s.i(mVar, "<this>");
        s.i(it, "it");
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m x(o4.m mVar, e.c it) {
        s.i(mVar, "<this>");
        s.i(it, "it");
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m y(o4.m mVar, C2434q it) {
        s.i(mVar, "<this>");
        s.i(it, "it");
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m z(o4.m mVar) {
        s.i(mVar, "<this>");
        return mVar;
    }
}
