package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.c1;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import h5.h0;
import h5.t0;
import i2.t2;
import k4.d;
import kotlin.C2517a3;
import kotlin.C2714m1;
import kotlin.C3804c0;
import kotlin.C3833g1;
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
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l6.i;
import l6.o;
import l6.u;
import n2.a0;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.d0;
import t2.e3;
import t2.f0;
import t2.j;
import t2.s;
import t2.s2;
import t2.x3;
import t2.y;
import u4.e;
import u5.g0;
import u5.i0;
import u5.w;
import v4.e4;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p3.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0081\u0001\u0010\u0019\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010%\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0006\u0010$\u001a\u00020\u0013H\u0003¢\u0006\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'\"\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010'\"\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'\"\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061²\u0006\f\u00100\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Lp3/t1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Lp3/s1;", "K", "(Lp3/t1;Lz30/l;Lz3/q;II)Lp3/s1;", "Lt2/i0;", "Ll30/j0;", "drawerContent", "Lo4/m;", "modifier", "drawerState", "gesturesEnabled", "Lv4/e4;", "drawerShape", "Ll6/i;", "drawerElevation", "Lv4/r1;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", "q", "(Lz30/q;Lo4/m;Lp3/s1;ZLv4/e4;FJJJLz30/p;Lz3/q;II)V", "", "a", "b", "pos", "J", "(FFF)F", "open", "onClose", "fraction", "color", "B", "(ZLz30/a;Lz30/a;JLz3/q;I)V", "F", "EndDrawerPadding", "DrawerPositionalThreshold", "c", "DrawerVelocityThreshold", "Li2/t2;", "d", "Li2/t2;", "AnimationSpec", "alpha", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2714m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f60572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f60573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f60574c = i.j(Constants.MINIMAL_ERROR_STATUS_CODE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t2<Float> f60575d = new t2<>(256, 0, null, 6, null);

    /* JADX INFO: renamed from: p3.m1$a */
    /* JADX INFO: compiled from: Drawer.kt */
    @f(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", l = {502}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2755s1 f60577b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2755s1 c2755s1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60577b = c2755s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60577b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60576a;
            if (i11 == 0) {
                v.b(obj);
                C2755s1 c2755s1 = this.f60577b;
                this.f60576a = 1;
                if (c2755s1.e(this) == objF) {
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

    /* JADX INFO: renamed from: p3.m1$b */
    /* JADX INFO: compiled from: Drawer.kt */
    @f(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", l = {530}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2755s1 f60579b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2755s1 c2755s1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60579b = c2755s1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f60579b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60578a;
            if (i11 == 0) {
                v.b(obj);
                C2755s1 c2755s1 = this.f60579b;
                this.f60578a = 1;
                if (c2755s1.e(this) == objF) {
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

    /* JADX INFO: renamed from: p3.m1$c */
    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f60580a;

        c(z30.a<j0> aVar) {
            this.f60580a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(z30.a aVar, e eVar) {
            aVar.invoke();
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            final z30.a<j0> aVar = this.f60580a;
            Object objK = C2517a3.k(h0Var, null, null, null, new l() { // from class: p3.n1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2714m1.c.b(aVar, (e) obj);
                }
            }, continuation, 7, null);
            return objK == q30.b.f() ? objK : j0.f45804a;
        }
    }

    static {
        float f11 = 56;
        f60572a = i.j(f11);
        f60573b = i.j(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(q qVar, o4.m mVar, C2755s1 c2755s1, boolean z11, e4 e4Var, float f11, long j11, long j12, long j13, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(qVar, mVar, c2755s1, z11, e4Var, f11, j11, j12, j13, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void B(final boolean z11, final z30.a<j0> aVar, final z30.a<Float> aVar2, final long j11, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        o4.m mVarC;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1983403750);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(aVar2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1983403750, i12, -1, "androidx.compose.material.Scrim (Drawer.kt:751)");
            }
            final String strA = C2641b5.a(C2634a5.INSTANCE.a(), interfaceC3901qJ, 6);
            if (z11) {
                interfaceC3901qJ.Y(1716213970);
                m.Companion companion = o4.m.INSTANCE;
                int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                boolean z12 = i13 == 32;
                Object objE = interfaceC3901qJ.E();
                if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new c(aVar);
                    interfaceC3901qJ.w(objE);
                }
                o4.m mVarC2 = t0.c(companion, aVar, (PointerInputEventHandler) objE);
                boolean zX = (i13 == 32) | interfaceC3901qJ.X(strA);
                Object objE2 = interfaceC3901qJ.E();
                if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new l() { // from class: p3.y0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C2714m1.C(strA, aVar, (i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                mVarC = w.c(mVarC2, true, (l) objE2);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1716538044);
                interfaceC3901qJ.R();
                mVarC = o4.m.INSTANCE;
            }
            o4.m mVarX = x3.f(o4.m.INSTANCE, 0.0f, 1, null).x(mVarC);
            boolean z13 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256);
            Object objE3 = interfaceC3901qJ.E();
            if (z13 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new l() { // from class: p3.z0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2714m1.E(j11, aVar2, (x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            a0.b(mVarX, (l) objE3, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.a1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2714m1.F(z11, aVar, aVar2, j11, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(String str, final z30.a aVar, i0 i0Var) {
        g0.b0(i0Var, str);
        g0.x(i0Var, null, new z30.a() { // from class: p3.c1
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2714m1.D(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(z30.a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(long j11, z30.a aVar, x4.f fVar) {
        x4.f.i0(fVar, j11, 0L, 0L, ((Number) aVar.invoke()).floatValue(), null, null, 0, R.styleable.AppCompatTheme_windowActionBarOverlay, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(boolean z11, z30.a aVar, z30.a aVar2, long j11, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        B(z11, aVar, aVar2, j11, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final float J(float f11, float f12, float f13) {
        float f14 = (f13 - f11) / (f12 - f11);
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f14 > 1.0f) {
            return 1.0f;
        }
        return f14;
    }

    public static final C2755s1 K(final EnumC2761t1 enumC2761t1, final l<? super EnumC2761t1, Boolean> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: p3.w0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2714m1.L((EnumC2761t1) obj));
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (l) objE;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1435874229, i11, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:390)");
        }
        Object[] objArr = new Object[0];
        k4.v<C2755s1, EnumC2761t1> vVarC = C2755s1.INSTANCE.c(lVar);
        boolean z11 = true;
        boolean z12 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.d(enumC2761t1.ordinal())) || (i11 & 6) == 4;
        if ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.X(lVar)) && (i11 & 48) != 32) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objE2 = interfaceC3901q.E();
        if (z13 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: p3.d1
                @Override // z30.a
                public final Object invoke() {
                    return C2714m1.M(enumC2761t1, lVar);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C2755s1 c2755s1 = (C2755s1) d.e(objArr, vVarC, (z30.a) objE2, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2755s1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(EnumC2761t1 enumC2761t1) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2755s1 M(EnumC2761t1 enumC2761t1, l lVar) {
        return new C2755s1(enumC2761t1, lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, o4.m r32, kotlin.C2755s1 r33, boolean r34, v4.e4 r35, float r36, long r37, long r39, long r41, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r43, kotlin.InterfaceC3901q r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2714m1.q(z30.q, o4.m, p3.s1, boolean, v4.e4, float, long, long, long, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(final C2755s1 c2755s1, final boolean z11, final o0 o0Var, long j11, e4 e4Var, long j12, long j13, float f11, p pVar, final q qVar, d0 d0Var, InterfaceC3901q interfaceC3901q, int i11) {
        d0 d0Var2;
        int i12;
        boolean z12;
        boolean z13;
        if ((i11 & 6) == 0) {
            d0Var2 = d0Var;
            i12 = i11 | (interfaceC3901q.X(d0Var2) ? 4 : 2);
        } else {
            d0Var2 = d0Var;
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1549911011, i12, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:464)");
            }
            long jD = d0Var2.getConstraints();
            if (!l6.c.h(jD)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            final float f12 = -l6.c.l(jD);
            final l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            boolean zX = interfaceC3901q.X(c2755s1) | interfaceC3901q.X(eVar) | interfaceC3901q.c(f12);
            Object objE = interfaceC3901q.E();
            final float f13 = 0.0f;
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: p3.g1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2714m1.s(c2755s1, eVar, f12, f13);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3833g1.h((z30.a) objE, interfaceC3901q, 0);
            if (interfaceC3901q.Q(c1.n()) == u.Rtl) {
                z12 = false;
                z13 = true;
            } else {
                z12 = false;
                z13 = false;
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarE = C2635b.e(companion, c2755s1.f(), EnumC2622y1.Horizontal, z11, z13, null, false, 48, null);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = s.i(companion2.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = k.e(interfaceC3901q, mVarE);
            g.Companion aVar = g.INSTANCE;
            z30.a<g> aVarB = aVar.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, aVar.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, aVar.f());
            p<g, Integer, j0> pVarC = aVar.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE2, aVar.e());
            y yVar = y.f70889a;
            InterfaceC2455v0 interfaceC2455v0I2 = s.i(companion2.o(), false);
            int iA2 = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE3 = k.e(interfaceC3901q, companion);
            z30.a<g> aVarB2 = aVar.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I2, aVar.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, aVar.f());
            p<g, Integer, j0> pVarC2 = aVar.c();
            if (interfaceC3901qC2.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE3, aVar.e());
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            boolean zH = c2755s1.h();
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(c2755s1) | interfaceC3901q.G(o0Var);
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: p3.h1
                    @Override // z30.a
                    public final Object invoke() {
                        return C2714m1.u(z11, c2755s1, o0Var);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar2 = (z30.a) objE2;
            boolean zC = interfaceC3901q.c(f12) | interfaceC3901q.X(c2755s1);
            Object objE3 = interfaceC3901q.E();
            if (zC || objE3 == InterfaceC3901q.INSTANCE.a()) {
                final float f14 = 0.0f;
                objE3 = new z30.a() { // from class: p3.i1
                    @Override // z30.a
                    public final Object invoke() {
                        return Float.valueOf(C2714m1.v(f12, f14, c2755s1));
                    }
                };
                interfaceC3901q.w(objE3);
            }
            B(zH, aVar2, (z30.a) objE3, j11, interfaceC3901q, 0);
            final String strA = C2641b5.a(C2634a5.INSTANCE.e(), interfaceC3901q, 6);
            l6.e eVar2 = (l6.e) interfaceC3901q.Q(c1.h());
            o4.m mVarU = x3.u(companion, eVar2.I1(l6.c.n(jD)), eVar2.I1(l6.c.m(jD)), eVar2.I1(l6.c.l(jD)), eVar2.I1(l6.c.k(jD)));
            boolean zX2 = interfaceC3901q.X(c2755s1);
            Object objE4 = interfaceC3901q.E();
            if (zX2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new l() { // from class: p3.j1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2714m1.w(c2755s1, (l6.e) obj);
                    }
                };
                interfaceC3901q.w(objE4);
            }
            o4.m mVarR = e3.r(s2.c(mVarU, (l) objE4), 0.0f, 0.0f, f60572a, 0.0f, 11, null);
            boolean zX3 = interfaceC3901q.X(strA) | interfaceC3901q.X(c2755s1) | interfaceC3901q.G(o0Var);
            Object objE5 = interfaceC3901q.E();
            if (zX3 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                objE5 = new l() { // from class: p3.k1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2714m1.x(strA, c2755s1, o0Var, (i0) obj);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            C2683h5.f(w.d(mVarR, false, (l) objE5, 1, null), e4Var, j12, j13, null, f11, h4.m.e(1265707871, true, new p() { // from class: p3.l1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2714m1.z(qVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572864, 16);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(C2755s1 c2755s1, l6.e eVar, final float f11, final float f12) {
        c2755s1.k(eVar);
        C2677h.M(c2755s1.f(), C2635b.a(new l() { // from class: p3.b1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2714m1.t(f11, f12, (C2766u0) obj);
            }
        }), null, 2, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(float f11, float f12, C2766u0 c2766u0) {
        c2766u0.a(EnumC2761t1.Closed, f11);
        c2766u0.a(EnumC2761t1.Open, f12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(boolean z11, C2755s1 c2755s1, o0 o0Var) {
        if (z11 && c2755s1.f().r().invoke(EnumC2761t1.Closed).booleanValue()) {
            f70.k.d(o0Var, null, null, new a(c2755s1, null), 3, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float v(float f11, float f12, C2755s1 c2755s1) {
        return J(f11, f12, c2755s1.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o w(C2755s1 c2755s1, l6.e eVar) {
        return o.c(o.d((((long) b40.a.e(c2755s1.j())) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(String str, final C2755s1 c2755s1, final o0 o0Var, i0 i0Var) {
        g0.l0(i0Var, str);
        if (c2755s1.h()) {
            g0.k(i0Var, null, new z30.a() { // from class: p3.x0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C2714m1.y(c2755s1, o0Var));
                }
            }, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(C2755s1 c2755s1, o0 o0Var) {
        if (!c2755s1.f().r().invoke(EnumC2761t1.Closed).booleanValue()) {
            return true;
        }
        f70.k.d(o0Var, null, null, new b(c2755s1, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(q qVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1265707871, i11, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:540)");
            }
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarF);
            g.Companion aVar = g.INSTANCE;
            z30.a<g> aVarB = aVar.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, aVar.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, aVar.f());
            p<g, Integer, j0> pVarC = aVar.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, aVar.e());
            qVar.invoke(t2.j0.f70646a, interfaceC3901q, 6);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
