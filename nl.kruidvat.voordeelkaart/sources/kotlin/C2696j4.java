package kotlin;

import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.i;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import f70.y0;
import i2.g0;
import i2.k;
import i2.l;
import i2.o;
import i2.t2;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3884n3;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import o4.e;
import t2.y;
import u5.i0;
import u5.w;
import v4.c3;
import v4.e3;
import v4.m4;
import v4.x2;
import v4.x3;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p3.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *0\b\u0002\u0010!\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006\""}, d2 = {"Lp3/k4;", "hostState", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Lp3/x3;", "Ll30/j0;", "snackbar", "r", "(Lp3/k4;Lo4/m;Lz30/q;Lz3/q;II)V", "Lp3/z3;", "", "hasAction", "Landroidx/compose/ui/platform/i;", "accessibilityManager", "", "w", "(Lp3/z3;ZLandroidx/compose/ui/platform/i;)J", "current", "content", "j", "(Lp3/x3;Lo4/m;Lz30/q;Lz3/q;II)V", "Li2/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Lz3/t5;", "t", "(Li2/k;ZLz30/a;Lz3/q;II)Lz3/t5;", "v", "(Li2/k;ZLz3/q;I)Lz3/t5;", "FadeInFadeOutTransition", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2696j4 {

    /* JADX INFO: renamed from: p3.j4$a */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @f(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {166}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2787x3 f60447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f60448c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2787x3 interfaceC2787x3, i iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60447b = interfaceC2787x3;
            this.f60448c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60447b, this.f60448c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60446a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC2787x3 interfaceC2787x3 = this.f60447b;
                if (interfaceC2787x3 != null) {
                    long jW = C2696j4.w(interfaceC2787x3.getDuration(), this.f60447b.a() != null, this.f60448c);
                    this.f60446a = 1;
                    if (y0.b(jW, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f60447b.dismiss();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p3.j4$b */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60449a;

        static {
            int[] iArr = new int[EnumC2799z3.values().length];
            try {
                iArr[EnumC2799z3.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2799z3.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2799z3.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60449a = iArr;
        }
    }

    /* JADX INFO: renamed from: p3.j4$c */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @f(c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", l = {344}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f60451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f60452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<Float> f60453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f60454e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i2.b<Float, o> bVar, boolean z11, k<Float> kVar, z30.a<j0> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60451b = bVar;
            this.f60452c = z11;
            this.f60453d = kVar;
            this.f60454e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f60451b, this.f60452c, this.f60453d, this.f60454e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objF = q30.b.f();
            int i11 = this.f60450a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<Float, o> bVar = this.f60451b;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f60452c ? 1.0f : 0.0f);
                k<Float> kVar = this.f60453d;
                this.f60450a = 1;
                cVar = this;
                if (i2.b.h(bVar, fC, kVar, null, null, cVar, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                cVar = this;
            }
            cVar.f60454e.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p3.j4$d */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @f(c = "androidx.compose.material.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {354}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f60456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f60457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<Float> f60458d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i2.b<Float, o> bVar, boolean z11, k<Float> kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60456b = bVar;
            this.f60457c = z11;
            this.f60458d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f60456b, this.f60457c, this.f60458d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60455a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<Float, o> bVar = this.f60456b;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f60457c ? 1.0f : 0.8f);
                k<Float> kVar = this.f60458d;
                this.f60455a = 1;
                if (i2.b.h(bVar, fC, kVar, null, null, this, 12, null) == objF) {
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void j(final kotlin.InterfaceC2787x3 r19, o4.m r20, final z30.q<? super kotlin.InterfaceC2787x3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r21, kotlin.InterfaceC3901q r22, final int r23, final int r24) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2696j4.j(p3.x3, o4.m, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(final InterfaceC2787x3 interfaceC2787x3, InterfaceC2787x3 interfaceC2787x32, List list, final C2652d2 c2652d2, final String str, p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.G(pVar) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1032415134, i12, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)");
            }
            final boolean zE = s.e(interfaceC2787x3, interfaceC2787x32);
            int i13 = zE ? 150 : 75;
            int i14 = (!zE || n6.b.b(list).size() == 1) ? 0 : 75;
            t2 t2VarK = l.k(i13, i14, g0.e());
            boolean zG = interfaceC3901q.G(interfaceC2787x3) | interfaceC3901q.G(c2652d2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: p3.e4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2696j4.l(interfaceC2787x3, c2652d2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            InterfaceC3928t5<Float> interfaceC3928t5T = t(t2VarK, zE, (z30.a) objE, interfaceC3901q, 0, 0);
            InterfaceC3928t5<Float> interfaceC3928t5V = v(l.k(i13, i14, g0.d()), zE, interfaceC3901q, 0);
            o4.m mVarD = c3.d(o4.m.INSTANCE, (124895 & 1) != 0 ? 1.0f : interfaceC3928t5V.getValue().floatValue(), (124895 & 2) != 0 ? 1.0f : interfaceC3928t5V.getValue().floatValue(), (124895 & 4) == 0 ? interfaceC3928t5T.getValue().floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? m4.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? x3.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? e3.a() : 0L, (32768 & 124895) != 0 ? e3.a() : 0L, (124895 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? x2.INSTANCE.a() : 0);
            boolean zB = interfaceC3901q.b(zE) | interfaceC3901q.X(str) | interfaceC3901q.G(interfaceC2787x3);
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: p3.f4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2696j4.n(zE, str, interfaceC2787x3, (i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            o4.m mVarD2 = w.d(mVarD, false, (z30.l) objE2, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD2);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, Integer.valueOf(i12 & 14));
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
    public static final j0 l(final InterfaceC2787x3 interfaceC2787x3, C2652d2 c2652d2) {
        if (!s.e(interfaceC2787x3, c2652d2.getCurrent())) {
            u.K(c2652d2.b(), new z30.l() { // from class: p3.i4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2696j4.m(interfaceC2787x3, (FadeInFadeOutAnimationItem) obj));
                }
            });
            InterfaceC3884n3 scope = c2652d2.getScope();
            if (scope != null) {
                scope.invalidate();
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(InterfaceC2787x3 interfaceC2787x3, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
        return s.e(fadeInFadeOutAnimationItem.c(), interfaceC2787x3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(boolean z11, String str, final InterfaceC2787x3 interfaceC2787x3, i0 i0Var) {
        if (z11) {
            u5.g0.k0(i0Var, u5.i.INSTANCE.b());
        }
        u5.g0.l0(i0Var, str);
        u5.g0.k(i0Var, null, new z30.a() { // from class: p3.g4
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2696j4.o(interfaceC2787x3));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(InterfaceC2787x3 interfaceC2787x3) {
        interfaceC2787x3.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(q qVar, InterfaceC2787x3 interfaceC2787x3, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2017516783, i11, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:317)");
            }
            s.f(interfaceC2787x3);
            qVar.invoke(interfaceC2787x3, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(InterfaceC2787x3 interfaceC2787x3, o4.m mVar, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(interfaceC2787x3, mVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void r(final C2703k4 c2703k4, o4.m mVar, q<? super InterfaceC2787x3, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        final q<? super InterfaceC2787x3, ? super InterfaceC3901q, ? super Integer, j0> qVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1351125615);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(c2703k4) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        int i15 = i12 & 4;
        if (i15 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            if (i15 != 0) {
                qVar = C2671g0.f60310a.b();
            }
            if (C3804c0.m()) {
                C3804c0.q(1351125615, i13, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)");
            }
            InterfaceC2787x3 interfaceC2787x3A = c2703k4.a();
            i iVar = (i) interfaceC3901qJ.Q(c1.c());
            boolean zG = interfaceC3901qJ.G(interfaceC2787x3A) | interfaceC3901qJ.G(iVar);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(interfaceC2787x3A, iVar, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(interfaceC2787x3A, (p) objE, interfaceC3901qJ, 0);
            q<? super InterfaceC2787x3, ? super InterfaceC3901q, ? super Integer, j0> qVar3 = qVar;
            j(c2703k4.a(), mVar3, qVar3, interfaceC3901qJ, i13 & 1008, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
            qVar2 = qVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
            qVar2 = qVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.a4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2696j4.s(c2703k4, mVar2, qVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(C2703k4 c2703k4, o4.m mVar, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(c2703k4, mVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final InterfaceC3928t5<Float> t(k<Float> kVar, boolean z11, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 4) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: p3.h4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2696j4.u();
                    }
                };
                interfaceC3901q.w(objE);
            }
            aVar = (z30.a) objE;
        }
        z30.a<j0> aVar2 = aVar;
        if (C3804c0.m()) {
            C3804c0.q(1016418159, i11, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)");
        }
        Object objE2 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE2 == companion.a()) {
            objE2 = i2.c.b(!z11 ? 1.0f : 0.0f, 0.0f, 2, null);
            interfaceC3901q.w(objE2);
        }
        i2.b bVar = (i2.b) objE2;
        Boolean boolValueOf = Boolean.valueOf(z11);
        boolean zG = interfaceC3901q.G(bVar) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z11)) || (i11 & 48) == 32) | interfaceC3901q.G(kVar) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.X(aVar2)) || (i11 & 384) == 256);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            Object cVar = new c(bVar, z11, kVar, aVar2, null);
            interfaceC3901q.w(cVar);
            objE3 = cVar;
        }
        C3833g1.f(boolValueOf, (p) objE3, interfaceC3901q, (i11 >> 3) & 14);
        InterfaceC3928t5<Float> interfaceC3928t5I = bVar.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u() {
        return j0.f45804a;
    }

    private static final InterfaceC3928t5<Float> v(k<Float> kVar, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(2003504988, i11, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = i2.c.b(!z11 ? 1.0f : 0.8f, 0.0f, 2, null);
            interfaceC3901q.w(objE);
        }
        i2.b bVar = (i2.b) objE;
        Boolean boolValueOf = Boolean.valueOf(z11);
        boolean zG = interfaceC3901q.G(bVar) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z11)) || (i11 & 48) == 32) | interfaceC3901q.G(kVar);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == companion.a()) {
            objE2 = new d(bVar, z11, kVar, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(boolValueOf, (p) objE2, interfaceC3901q, (i11 >> 3) & 14);
        InterfaceC3928t5<Float> interfaceC3928t5I = bVar.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    public static final long w(EnumC2799z3 enumC2799z3, boolean z11, i iVar) {
        long j11;
        int i11 = b.f60449a[enumC2799z3.ordinal()];
        if (i11 == 1) {
            j11 = Long.MAX_VALUE;
        } else if (i11 == 2) {
            j11 = 10000;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j11 = 4000;
        }
        long j12 = j11;
        return iVar == null ? j12 : iVar.a(j12, true, true, z11);
    }
}
