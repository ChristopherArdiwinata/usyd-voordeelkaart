package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import g5.g;
import h4.m;
import i2.g0;
import i2.k;
import i2.l;
import k4.d;
import k4.v;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l6.i;
import l6.z;
import n5.g;
import o4.e;
import o4.m;
import t2.i0;
import t2.s;
import t2.y;
import u4.e;
import w3.b2;
import w3.c2;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.n7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aW\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lt2/i0;", "Lkotlin/Function0;", "Ll30/j0;", "content", "g", "(Lt2/i0;Lz30/p;Lz3/q;I)V", "Lv3/s7;", "sheetState", "Lp2/y1;", "orientation", "Lkotlin/Function1;", "", "onFling", "Lg5/a;", "f", "(Lv3/s7;Lp2/y1;Lz30/l;)Lg5/a;", "", "skipPartiallyExpanded", "Lv3/u7;", "confirmValueChange", "initialValue", "skipHiddenState", "Ll6/i;", "positionalThreshold", "velocityThreshold", "k", "(ZLz30/l;Lv3/u7;ZFFLz3/q;II)Lv3/s7;", "a", "F", "DragHandleVerticalPadding", "Li2/k;", "b", "Li2/k;", "BottomSheetAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3418n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78747a = i.j(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k<Float> f78748b = l.l(300, 0, g0.d(), 2, null);

    /* JADX INFO: renamed from: v3.n7$a */
    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"v3/n7$a", "Lg5/a;", "", "Lu4/e;", "b", "(F)J", "Ll6/z;", "c", "(J)F", "a", "available", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "T1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements g5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Float, j0> f78750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EnumC2622y1 f78751c;

        /* JADX WARN: Multi-variable type inference failed */
        a(C3493s7 c3493s7, z30.l<? super Float, j0> lVar, EnumC2622y1 enumC2622y1) {
            this.f78749a = c3493s7;
            this.f78750b = lVar;
            this.f78751c = enumC2622y1;
        }

        private final float a(long j11) {
            return Float.intBitsToFloat((int) (this.f78751c == EnumC2622y1.Horizontal ? j11 >> 32 : j11 & 4294967295L));
        }

        private final long b(float f11) {
            EnumC2622y1 enumC2622y1 = this.f78751c;
            float f12 = enumC2622y1 == EnumC2622y1.Horizontal ? f11 : 0.0f;
            if (enumC2622y1 != EnumC2622y1.Vertical) {
                f11 = 0.0f;
            }
            return e.e((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        }

        private final float c(long j11) {
            return this.f78751c == EnumC2622y1.Horizontal ? z.h(j11) : z.i(j11);
        }

        @Override // g5.a
        public long M1(long available, int source) {
            float fA = a(available);
            return (fA >= 0.0f || !g.d(source, g.INSTANCE.b())) ? e.INSTANCE.c() : b(this.f78749a.h().o(fA));
        }

        @Override // g5.a
        public Object T1(long j11, Continuation<? super z> continuation) {
            float fC = c(j11);
            float fR = this.f78749a.r();
            float fE = this.f78749a.h().p().e();
            if (fC >= 0.0f || fR <= fE) {
                j11 = z.INSTANCE.a();
            } else {
                this.f78750b.invoke(kotlin.coroutines.jvm.internal.b.c(fC));
            }
            return z.b(j11);
        }

        @Override // g5.a
        public Object W(long j11, long j12, Continuation<? super z> continuation) {
            this.f78750b.invoke(kotlin.coroutines.jvm.internal.b.c(c(j12)));
            return z.b(j12);
        }

        @Override // g5.a
        public long W0(long consumed, long available, int source) {
            return g.d(source, g.INSTANCE.b()) ? b(this.f78749a.h().o(a(available))) : e.INSTANCE.c();
        }
    }

    /* JADX INFO: renamed from: v3.n7$b */
    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements q<InterfaceC3274dd, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f78752a;

        /* JADX INFO: renamed from: v3.n7$b$a */
        /* JADX INFO: compiled from: SheetDefaults.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f78753a;

            a(String str) {
                this.f78753a = str;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-999924215, i11, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
                }
                C3423nc.o(this.f78753a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        b(String str) {
            this.f78752a = str;
        }

        public final void a(InterfaceC3274dd interfaceC3274dd, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = i11 | ((i11 & 8) == 0 ? interfaceC3901q.X(interfaceC3274dd) : interfaceC3901q.G(interfaceC3274dd) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2059851063, i12, -1, "androidx.compose.material3.DragHandleWithTooltip.<anonymous>.<anonymous> (SheetDefaults.kt:439)");
            }
            C3229ad.g(interfaceC3274dd, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, m.e(-999924215, true, new a(this.f78752a), interfaceC3901q, 54), interfaceC3901q, (i12 & 14) | 805306368, 255);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3274dd interfaceC3274dd, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3274dd, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final g5.a f(C3493s7 c3493s7, EnumC2622y1 enumC2622y1, z30.l<? super Float, j0> lVar) {
        return new a(c3493s7, lVar, enumC2622y1);
    }

    public static final void g(final i0 i0Var, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1033612924);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(i0Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1033612924, i13, -1, "androidx.compose.material3.DragHandleWithTooltip (SheetDefaults.kt:432)");
            }
            b2.Companion companion = b2.INSTANCE;
            String strA = c2.a(b2.a(C3357j6.f78345c), interfaceC3901qJ, 0);
            m.Companion companion2 = o4.m.INSTANCE;
            e.Companion companion3 = o4.e.INSTANCE;
            o4.m mVarC = i0Var.c(companion2, companion3.g());
            InterfaceC2455v0 interfaceC2455v0I = s.i(companion3.o(), false);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarC);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            p<n5.g, Integer, j0> pVarC = companion4.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            y yVar = y.f70889a;
            C3229ad.j(C3513tc.f79422a.e(C3483rc.INSTANCE.a(), 0.0f, interfaceC3901qJ, 390, 2), h4.m.e(2059851063, true, new b(strA), interfaceC3901qJ, 54), C3229ad.v(false, false, null, interfaceC3901qJ, 0, 7), null, null, false, false, false, pVar, interfaceC3901qJ, ((i13 << 21) & 234881024) | 48, 248);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.m7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3418n7.h(i0Var, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(i0 i0Var, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        g(i0Var, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final C3493s7 k(boolean z11, z30.l<? super EnumC3523u7, Boolean> lVar, EnumC3523u7 enumC3523u7, boolean z12, float f11, float f12, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        final z30.l<? super EnumC3523u7, Boolean> lVar2;
        final boolean z13 = (i12 & 1) != 0 ? false : z11;
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: v3.i7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3418n7.m((EnumC3523u7) obj));
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar2 = (z30.l) objE;
        } else {
            lVar2 = lVar;
        }
        final EnumC3523u7 enumC3523u72 = (i12 & 4) != 0 ? EnumC3523u7.Hidden : enumC3523u7;
        final boolean z14 = (i12 & 8) != 0 ? false : z12;
        final float fI = (i12 & 16) != 0 ? C3381l0.f78528a.i() : f11;
        final float fL = (i12 & 32) != 0 ? C3381l0.f78528a.l() : f12;
        if (C3804c0.m()) {
            C3804c0.q(-20307384, i11, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:514)");
        }
        final l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
        boolean z15 = true;
        boolean zX = interfaceC3901q.X(eVar) | ((((57344 & i11) ^ 24576) > 16384 && interfaceC3901q.c(fI)) || (i11 & 24576) == 16384);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: v3.j7
                @Override // z30.a
                public final Object invoke() {
                    return Float.valueOf(C3418n7.n(eVar, fI));
                }
            };
            interfaceC3901q.w(objE2);
        }
        final z30.a<Float> aVar = (z30.a) objE2;
        boolean zX2 = interfaceC3901q.X(eVar) | ((((458752 & i11) ^ 196608) > 131072 && interfaceC3901q.c(fL)) || (i11 & 196608) == 131072);
        Object objE3 = interfaceC3901q.E();
        if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.a() { // from class: v3.k7
                @Override // z30.a
                public final Object invoke() {
                    return Float.valueOf(C3418n7.o(eVar, fL));
                }
            };
            interfaceC3901q.w(objE3);
        }
        final z30.a<Float> aVar2 = (z30.a) objE3;
        Object[] objArr = {Boolean.valueOf(z13), lVar2, Boolean.valueOf(z14)};
        v<C3493s7, EnumC3523u7> vVarC = C3493s7.INSTANCE.c(z13, aVar, aVar2, lVar2, z14);
        boolean zX3 = ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(lVar2)) || (i11 & 48) == 32) | ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.b(z13)) || (i11 & 6) == 4) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.d(enumC3523u72.ordinal())) || (i11 & 384) == 256);
        if ((((i11 & 7168) ^ 3072) <= 2048 || !interfaceC3901q.b(z14)) && (i11 & 3072) != 2048) {
            z15 = false;
        }
        boolean z16 = zX3 | z15;
        Object objE4 = interfaceC3901q.E();
        if (z16 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: v3.l7
                @Override // z30.a
                public final Object invoke() {
                    return C3418n7.l(z13, aVar, aVar2, enumC3523u72, lVar2, z14);
                }
            };
            interfaceC3901q.w(objE4);
        }
        C3493s7 c3493s7 = (C3493s7) d.e(objArr, vVarC, (z30.a) objE4, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3493s7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3493s7 l(boolean z11, z30.a aVar, z30.a aVar2, EnumC3523u7 enumC3523u7, z30.l lVar, boolean z12) {
        return new C3493s7(z11, aVar, aVar2, enumC3523u7, lVar, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(EnumC3523u7 enumC3523u7) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float n(l6.e eVar, float f11) {
        return eVar.O1(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float o(l6.e eVar, float f11) {
        return eVar.O1(f11);
    }
}
