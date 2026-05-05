package kotlin;

import com.adyen.threeds2.R;
import g5.g;
import h5.m0;
import i2.a2;
import kotlin.C2571l2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import l30.j0;
import l30.v;
import n2.h2;
import o4.n;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\"&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u001a\u0010)\u001a\u00020$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u001a\u0010/\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0018\u00102\u001a\u00020\u0005*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lo4/m;", "Lp2/u2;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseDirection", "Lp2/i1;", "flingBehavior", "Lr2/m;", "interactionSource", "k", "(Lo4/m;Lp2/u2;Lp2/y1;ZZLp2/i1;Lr2/m;)Lo4/m;", "Ln2/h2;", "overscrollEffect", "Lp2/x;", "bringIntoViewSpec", "j", "(Lo4/m;Lp2/u2;Lp2/y1;Ln2/h2;ZZLp2/i1;Lr2/m;Lp2/x;)Lo4/m;", "Lp2/z2;", "Lu4/e;", "offset", "n", "(Lp2/z2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lh5/m0;", "a", "Lz30/l;", "f", "()Lz30/l;", "CanDragCalculation", "Lp2/f2;", "b", "Lp2/f2;", "NoOpScrollScope", "Lo4/n;", "c", "Lo4/n;", "g", "()Lo4/n;", "DefaultScrollMotionDurationScale", "Ll6/e;", "d", "Ll6/e;", "i", "()Ll6/e;", "UnityDensity", "h", "(Lp2/i1;)Z", "shouldBeTriggeredByMouseWheel", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2571l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<m0, Boolean> f59753a = new l() { // from class: p2.k2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Boolean.valueOf(C2571l2.b((m0) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2541f2 f59754b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f59755c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l6.e f59756d = new c();

    /* JADX INFO: renamed from: p2.l2$a */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"p2/l2$a", "Lo4/n;", "", "b0", "()F", "scaleFactor", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements n {
        a() {
        }

        @Override // o4.n
        public float b0() {
            return 1.0f;
        }

        @Override // p30.h
        public /* bridge */ <R> R fold(R r11, p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) n.a.a(this, r11, pVar);
        }

        @Override // p30.h.b, p30.h
        public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
            return (E) n.a.b(this, cVar);
        }

        @Override // p30.h
        public /* bridge */ h minusKey(h.c<?> cVar) {
            return n.a.c(this, cVar);
        }

        @Override // p30.h
        public /* bridge */ h plus(h hVar) {
            return n.a.d(this, hVar);
        }
    }

    /* JADX INFO: renamed from: p2.l2$c */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"p2/l2$c", "Ll6/e;", "", "getDensity", "()F", "density", "N1", "fontScale", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements l6.e {
        c() {
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1 */
        public float getFontScale() {
            return 1.0f;
        }

        @Override // l6.e
        public float getDensity() {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: p2.l2$d */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", l = {1118}, m = "semanticsScrollBy-d-4ec7I", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59760d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59759c = obj;
            this.f59760d |= Integer.MIN_VALUE;
            return C2571l2.n(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.l2$e */
    /* JADX INFO: compiled from: Scrollable.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", l = {1119}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/v1;", "Ll30/j0;", "<anonymous>", "(Lp2/v1;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<InterfaceC2610v1, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2627z2 f59763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f59764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0 f59765e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C2627z2 c2627z2, long j11, k0 k0Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f59763c = c2627z2;
            this.f59764d = j11;
            this.f59765e = k0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(k0 k0Var, C2627z2 c2627z2, InterfaceC2610v1 interfaceC2610v1, float f11, float f12) {
            k0Var.f45119a += c2627z2.z(c2627z2.G(interfaceC2610v1.b(c2627z2.H(c2627z2.z(f11 - k0Var.f45119a)), g.INSTANCE.b())));
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f59763c, this.f59764d, this.f59765e, continuation);
            eVar.f59762b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59761a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2610v1 interfaceC2610v1 = (InterfaceC2610v1) this.f59762b;
                float fG = this.f59763c.G(this.f59764d);
                final k0 k0Var = this.f59765e;
                final C2627z2 c2627z2 = this.f59763c;
                p pVar = new p() { // from class: p2.m2
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return C2571l2.e.m(k0Var, c2627z2, interfaceC2610v1, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f59761a = 1;
                if (a2.m(0.0f, fG, 0.0f, null, pVar, this, 12, null) == objF) {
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

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2610v1 interfaceC2610v1, Continuation<? super j0> continuation) {
            return ((e) create(interfaceC2610v1, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(m0 m0Var) {
        return !(m0Var == null ? false : m0.i(m0Var.getValue(), m0.INSTANCE.b()));
    }

    public static final l<m0, Boolean> f() {
        return f59753a;
    }

    public static final n g() {
        return f59755c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC2555i1 interfaceC2555i1) {
        return !(interfaceC2555i1 instanceof InterfaceC2551h2);
    }

    public static final l6.e i() {
        return f59756d;
    }

    public static final o4.m j(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, h2 h2Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x) {
        return mVar.x(new C2561j2(interfaceC2607u2, enumC2622y1, h2Var, z11, z12, interfaceC2555i1, mVar2, interfaceC2616x));
    }

    public static final o4.m k(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2) {
        return l(mVar, interfaceC2607u2, enumC2622y1, null, z11, z12, interfaceC2555i1, mVar2, null, 128, null);
    }

    public static /* synthetic */ o4.m l(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, h2 h2Var, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, InterfaceC2616x interfaceC2616x, int i11, Object obj) {
        InterfaceC2616x interfaceC2616x2;
        o4.m mVar3;
        InterfaceC2607u2 interfaceC2607u22;
        EnumC2622y1 enumC2622y12;
        h2 h2Var2;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        boolean z14 = (i11 & 16) != 0 ? false : z12;
        InterfaceC2555i1 interfaceC2555i12 = (i11 & 32) != 0 ? null : interfaceC2555i1;
        r2.m mVar4 = (i11 & 64) != 0 ? null : mVar2;
        if ((i11 & 128) != 0) {
            interfaceC2616x2 = null;
            mVar3 = mVar;
            enumC2622y12 = enumC2622y1;
            h2Var2 = h2Var;
            interfaceC2607u22 = interfaceC2607u2;
        } else {
            interfaceC2616x2 = interfaceC2616x;
            mVar3 = mVar;
            interfaceC2607u22 = interfaceC2607u2;
            enumC2622y12 = enumC2622y1;
            h2Var2 = h2Var;
        }
        return j(mVar3, interfaceC2607u22, enumC2622y12, h2Var2, z13, z14, interfaceC2555i12, mVar4, interfaceC2616x2);
    }

    public static /* synthetic */ o4.m m(o4.m mVar, InterfaceC2607u2 interfaceC2607u2, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC2555i1 interfaceC2555i1, r2.m mVar2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        return k(mVar, interfaceC2607u2, enumC2622y1, z13, z12, (i11 & 16) != 0 ? null : interfaceC2555i1, (i11 & 32) != 0 ? null : mVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(kotlin.C2627z2 r10, long r11, kotlin.coroutines.Continuation<? super u4.e> r13) {
        /*
            boolean r0 = r13 instanceof kotlin.C2571l2.d
            if (r0 == 0) goto L13
            r0 = r13
            p2.l2$d r0 = (kotlin.C2571l2.d) r0
            int r1 = r0.f59760d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59760d = r1
            goto L18
        L13:
            p2.l2$d r0 = new p2.l2$d
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f59759c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59760d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.f59758b
            kotlin.jvm.internal.k0 r10 = (kotlin.jvm.internal.k0) r10
            java.lang.Object r11 = r0.f59757a
            p2.z2 r11 = (kotlin.C2627z2) r11
            l30.v.b(r13)
            r8 = r10
            r10 = r11
            goto L5b
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            l30.v.b(r13)
            kotlin.jvm.internal.k0 r8 = new kotlin.jvm.internal.k0
            r8.<init>()
            n2.b2 r13 = n2.b2.Default
            p2.l2$e r4 = new p2.l2$e
            r9 = 0
            r5 = r10
            r6 = r11
            r4.<init>(r5, r6, r8, r9)
            r0.f59757a = r5
            r0.f59758b = r8
            r0.f59760d = r3
            java.lang.Object r10 = r5.B(r13, r4, r0)
            if (r10 != r1) goto L5a
            return r1
        L5a:
            r10 = r5
        L5b:
            float r11 = r8.f45119a
            long r10 = r10.H(r11)
            u4.e r10 = u4.e.d(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2571l2.n(p2.z2, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: p2.l2$b */
    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"p2/l2$b", "Lp2/f2;", "", "pixels", "d", "(F)F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC2541f2 {
        b() {
        }

        @Override // kotlin.InterfaceC2541f2
        public float d(float pixels) {
            return pixels;
        }
    }
}
