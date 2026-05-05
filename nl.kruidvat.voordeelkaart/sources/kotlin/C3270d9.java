package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import f70.y0;
import i2.h0;
import i2.o;
import kotlin.C3270d9;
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
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import o4.k;
import o4.m;
import t2.y;
import u5.g0;
import u5.i;
import u5.i0;
import u5.w;
import v4.c3;
import v4.e3;
import v4.m4;
import v4.x2;
import v4.x3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 *0\b\u0002\u0010!\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006\""}, d2 = {"Lv3/e9;", "hostState", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Lv3/t8;", "Ll30/j0;", "snackbar", "f", "(Lv3/e9;Lo4/m;Lz30/q;Lz3/q;II)V", "Lv3/v8;", "", "hasAction", "Landroidx/compose/ui/platform/i;", "accessibilityManager", "", "m", "(Lv3/v8;ZLandroidx/compose/ui/platform/i;)J", "current", "content", "d", "(Lv3/t8;Lo4/m;Lz30/q;Lz3/q;II)V", "Li2/k;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Lz3/t5;", "j", "(Li2/k;ZLz30/a;Lz3/q;II)Lz3/t5;", "l", "(Li2/k;ZLz3/q;I)Lz3/t5;", "FadeInFadeOutTransition", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3270d9 {

    /* JADX INFO: renamed from: v3.d9$a */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements q<p<? super InterfaceC3901q, ? super Integer, ? extends j0>, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f77714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f77715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3428o2<InterfaceC3509t8> f77716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f77717d;

        a(InterfaceC3509t8 interfaceC3509t8, InterfaceC3509t8 interfaceC3509t82, C3428o2<InterfaceC3509t8> c3428o2, String str) {
            this.f77714a = interfaceC3509t8;
            this.f77715b = interfaceC3509t82;
            this.f77716c = c3428o2;
            this.f77717d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 h(final InterfaceC3509t8 interfaceC3509t8, C3428o2 c3428o2) {
            if (!s.e(interfaceC3509t8, c3428o2.getCurrent())) {
                u.K(c3428o2.b(), new l() { // from class: v3.c9
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3270d9.a.l(interfaceC3509t8, (FadeInFadeOutAnimationItem) obj));
                    }
                });
                InterfaceC3884n3 scope = c3428o2.getScope();
                if (scope != null) {
                    scope.invalidate();
                }
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l(InterfaceC3509t8 interfaceC3509t8, FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
            return s.e(fadeInFadeOutAnimationItem.c(), interfaceC3509t8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(boolean z11, String str, final InterfaceC3509t8 interfaceC3509t8, i0 i0Var) {
            if (z11) {
                g0.k0(i0Var, i.INSTANCE.b());
            }
            g0.k(i0Var, null, new z30.a() { // from class: v3.b9
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(C3270d9.a.n(interfaceC3509t8));
                }
            }, 1, null);
            g0.l0(i0Var, str);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(InterfaceC3509t8 interfaceC3509t8) {
            interfaceC3509t8.dismiss();
            return true;
        }

        public final void e(p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = i11 | (interfaceC3901q.G(pVar) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1952400805, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
            }
            final boolean zE = s.e(this.f77714a, this.f77715b);
            h0 h0VarB = C3296f5.b(y3.u.FastEffects, interfaceC3901q, 6);
            boolean zX = interfaceC3901q.X(this.f77714a) | interfaceC3901q.G(this.f77716c);
            final InterfaceC3509t8 interfaceC3509t8 = this.f77714a;
            final C3428o2<InterfaceC3509t8> c3428o2 = this.f77716c;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: v3.z8
                    @Override // z30.a
                    public final Object invoke() {
                        return C3270d9.a.h(interfaceC3509t8, c3428o2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            InterfaceC3928t5 interfaceC3928t5J = C3270d9.j(h0VarB, zE, (z30.a) objE, interfaceC3901q, 0, 0);
            InterfaceC3928t5 interfaceC3928t5L = C3270d9.l(C3296f5.b(y3.u.FastSpatial, interfaceC3901q, 6), zE, interfaceC3901q, 0);
            m mVarD = c3.d(m.INSTANCE, (124895 & 1) != 0 ? 1.0f : ((Number) interfaceC3928t5L.getValue()).floatValue(), (124895 & 2) != 0 ? 1.0f : ((Number) interfaceC3928t5L.getValue()).floatValue(), (124895 & 4) == 0 ? ((Number) interfaceC3928t5J.getValue()).floatValue() : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? m4.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? x3.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? e3.a() : 0L, (32768 & 124895) != 0 ? e3.a() : 0L, (124895 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? x2.INSTANCE.a() : 0);
            boolean zB = interfaceC3901q.b(zE) | interfaceC3901q.X(this.f77714a) | interfaceC3901q.X(this.f77717d);
            final String str = this.f77717d;
            final InterfaceC3509t8 interfaceC3509t82 = this.f77714a;
            Object objE2 = interfaceC3901q.E();
            if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: v3.a9
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3270d9.a.m(zE, str, interfaceC3509t82, (i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            m mVarD2 = w.d(mVarD, false, (l) objE2, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarD2);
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
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(p<? super InterfaceC3901q, ? super Integer, ? extends j0> pVar, InterfaceC3901q interfaceC3901q, Integer num) {
            e(pVar, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.d9$b */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC3509t8, InterfaceC3901q, Integer, j0> f77718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f77719b;

        /* JADX WARN: Multi-variable type inference failed */
        b(q<? super InterfaceC3509t8, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3509t8 interfaceC3509t8) {
            this.f77718a = qVar;
            this.f77719b = interfaceC3509t8;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1893791890, i11, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:382)");
            }
            q<InterfaceC3509t8, InterfaceC3901q, Integer, j0> qVar = this.f77718a;
            InterfaceC3509t8 interfaceC3509t8 = this.f77719b;
            s.f(interfaceC3509t8);
            qVar.invoke(interfaceC3509t8, interfaceC3901q, 0);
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

    /* JADX INFO: renamed from: v3.d9$c */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {231}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3509t8 f77721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.i f77722c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC3509t8 interfaceC3509t8, androidx.compose.ui.platform.i iVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f77721b = interfaceC3509t8;
            this.f77722c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f77721b, this.f77722c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f77720a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3509t8 interfaceC3509t8 = this.f77721b;
                if (interfaceC3509t8 != null) {
                    long jM = C3270d9.m(interfaceC3509t8.getVisuals().getDuration(), this.f77721b.getVisuals().getActionLabel() != null, this.f77722c);
                    this.f77720a = 1;
                    if (y0.b(jM, this) == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f77721b.dismiss();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.d9$d */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77723a;

        static {
            int[] iArr = new int[EnumC3537v8.values().length];
            try {
                iArr[EnumC3537v8.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3537v8.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3537v8.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77723a = iArr;
        }
    }

    /* JADX INFO: renamed from: v3.d9$e */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", l = {409}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f77725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f77726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i2.k<Float> f77727d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f77728e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(i2.b<Float, o> bVar, boolean z11, i2.k<Float> kVar, z30.a<j0> aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f77725b = bVar;
            this.f77726c = z11;
            this.f77727d = kVar;
            this.f77728e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f77725b, this.f77726c, this.f77727d, this.f77728e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object objF = q30.b.f();
            int i11 = this.f77724a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<Float, o> bVar = this.f77725b;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f77726c ? 1.0f : 0.0f);
                i2.k<Float> kVar = this.f77727d;
                this.f77724a = 1;
                eVar = this;
                if (i2.b.h(bVar, fC, kVar, null, null, eVar, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                eVar = this;
            }
            eVar.f77728e.invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.d9$f */
    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {419}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f77730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f77731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i2.k<Float> f77732d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(i2.b<Float, o> bVar, boolean z11, i2.k<Float> kVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f77730b = bVar;
            this.f77731c = z11;
            this.f77732d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f77730b, this.f77731c, this.f77732d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f77729a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<Float, o> bVar = this.f77730b;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f77731c ? 1.0f : 0.8f);
                i2.k<Float> kVar = this.f77732d;
                this.f77729a = 1;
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void d(final kotlin.InterfaceC3509t8 r16, o4.m r17, final z30.q<? super kotlin.InterfaceC3509t8, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r18, kotlin.InterfaceC3901q r19, final int r20, final int r21) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3270d9.d(v3.t8, o4.m, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(InterfaceC3509t8 interfaceC3509t8, m mVar, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(interfaceC3509t8, mVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void f(final C3285e9 c3285e9, m mVar, q<? super InterfaceC3509t8, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final m mVar2;
        final q<? super InterfaceC3509t8, ? super InterfaceC3901q, ? super Integer, j0> qVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1077081618);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(c3285e9) ? 4 : 2) | i11;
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
                mVar = m.INSTANCE;
            }
            m mVar3 = mVar;
            if (i15 != 0) {
                qVar = C3367k1.f78417a.a();
            }
            if (C3804c0.m()) {
                C3804c0.q(-1077081618, i13, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            InterfaceC3509t8 interfaceC3509t8B = c3285e9.b();
            androidx.compose.ui.platform.i iVar = (androidx.compose.ui.platform.i) interfaceC3901qJ.Q(c1.c());
            boolean zX = interfaceC3901qJ.X(interfaceC3509t8B) | interfaceC3901qJ.G(iVar);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new c(interfaceC3509t8B, iVar, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(interfaceC3509t8B, (p) objE, interfaceC3901qJ, 0);
            q<? super InterfaceC3509t8, ? super InterfaceC3901q, ? super Integer, j0> qVar3 = qVar;
            d(c3285e9.b(), mVar3, qVar3, interfaceC3901qJ, i13 & 1008, 0);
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
            interfaceC3878m4M.a(new p() { // from class: v3.w8
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3270d9.g(c3285e9, mVar2, qVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(C3285e9 c3285e9, m mVar, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(c3285e9, mVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3928t5<Float> j(i2.k<Float> kVar, boolean z11, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 4) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: v3.y8
                    @Override // z30.a
                    public final Object invoke() {
                        return C3270d9.k();
                    }
                };
                interfaceC3901q.w(objE);
            }
            aVar = (z30.a) objE;
        }
        z30.a<j0> aVar2 = aVar;
        if (C3804c0.m()) {
            C3804c0.q(1431889134, i11, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:405)");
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
            Object eVar = new e(bVar, z11, kVar, aVar2, null);
            interfaceC3901q.w(eVar);
            objE3 = eVar;
        }
        C3833g1.f(boolValueOf, (p) objE3, interfaceC3901q, (i11 >> 3) & 14);
        InterfaceC3928t5<Float> interfaceC3928t5I = bVar.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3928t5<Float> l(i2.k<Float> kVar, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1966809761, i11, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:415)");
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
            objE2 = new f(bVar, z11, kVar, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(boolValueOf, (p) objE2, interfaceC3901q, (i11 >> 3) & 14);
        InterfaceC3928t5<Float> interfaceC3928t5I = bVar.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    public static final long m(EnumC3537v8 enumC3537v8, boolean z11, androidx.compose.ui.platform.i iVar) {
        long j11;
        int i11 = d.f77723a[enumC3537v8.ordinal()];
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
