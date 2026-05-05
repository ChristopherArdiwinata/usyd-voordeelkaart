package zb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3835g3;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.s2;
import t2.x3;
import v4.h4;
import x4.Stroke;
import x5.TextStyle;

/* JADX INFO: compiled from: DigitalSavingsCounter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aS\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"", "counter", "total", "Ll6/i;", "counterSize", "", "isAnimated", "hasPadding", "Lv4/r1;", "colorProgress", "colorCircle", "colorBackground", "Ll30/j0;", "c", "(IIFZZJJJLz3/q;II)V", "", "currentProgress", "progressCounter", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: compiled from: DigitalSavingsCounter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCounterKt$DigitalSavingsCounter$1$1", f = "DigitalSavingsCounter.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f92577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f92578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f92579d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, int i12, InterfaceC3827f2 interfaceC3827f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92577b = i11;
            this.f92578c = i12;
            this.f92579d = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92577b, this.f92578c, this.f92579d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f92576a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            InterfaceC3827f2 interfaceC3827f2 = this.f92579d;
            int i11 = this.f92577b;
            f0.e(interfaceC3827f2, i11 > 0 ? this.f92578c / i11 : 0.0f);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v29 */
    public static final void c(final int i11, final int i12, final float f11, final boolean z11, final boolean z12, final long j11, long j12, long j13, InterfaceC3901q interfaceC3901q, final int i13, final int i14) {
        int i15;
        int i16;
        long jN;
        long j14;
        final long j15;
        ?? r62;
        float fJ;
        long j16;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1423218491);
        if ((i13 & 6) == 0) {
            i15 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= interfaceC3901qJ.d(i12) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i15 |= interfaceC3901qJ.c(f11) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i13 & 24576) == 0) {
            i15 |= interfaceC3901qJ.b(z12) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i15 |= interfaceC3901qJ.e(j11) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        int i17 = i14 & 64;
        if (i17 != 0) {
            i15 |= 1572864;
            i16 = i17;
            jN = j12;
        } else {
            i16 = i17;
            jN = j12;
            if ((i13 & 1572864) == 0) {
                i15 |= interfaceC3901qJ.e(jN) ? 1048576 : 524288;
            }
        }
        int i18 = i14 & 128;
        if (i18 != 0) {
            i15 |= 12582912;
            j14 = j13;
        } else {
            j14 = j13;
            if ((i13 & 12582912) == 0) {
                i15 |= interfaceC3901qJ.e(j14) ? 8388608 : 4194304;
            }
        }
        if (interfaceC3901qJ.q((i15 & 4793491) != 4793490, i15 & 1)) {
            if (i16 != 0) {
                jN = ce0.a.n();
            }
            final long j17 = jN;
            long jI = i18 != 0 ? v4.r1.INSTANCE.i() : j14;
            if (C3804c0.m()) {
                C3804c0.q(1423218491, i15, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCounter (DigitalSavingsCounter.kt:50)");
            }
            final float fJ2 = l6.i.j(f11 / 10.0f);
            long jF = l6.x.f(l6.i.j(f11 / 2.0f));
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3835g3.a((z11 || i12 <= 0) ? 0.0f : i11 / i12);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3827f2 interfaceC3827f2 = (InterfaceC3827f2) objE;
            Integer numValueOf = Integer.valueOf(i11);
            int i19 = i15 & 14;
            boolean z13 = ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | (i19 == 4);
            Object objE2 = interfaceC3901qJ.E();
            int i21 = i15;
            if (z13 || objE2 == companion.a()) {
                objE2 = new a(i12, i11, interfaceC3827f2, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(numValueOf, (z30.p) objE2, interfaceC3901qJ, i19);
            final InterfaceC3928t5<Float> interfaceC3928t5E = i2.e.e(d(interfaceC3827f2), i2.l.l(1000, 0, i2.g0.d(), 2, null), 0.0f, null, null, interfaceC3901qJ, 0, 28);
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarC = n2.j.c(companion2, jI, b3.g.f());
            if (z12) {
                fJ = fJ2;
                r62 = 0;
            } else {
                r62 = 0;
                fJ = l6.i.j(0);
            }
            o4.m mVarN = e3.n(mVarC, fJ);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), r62);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, r62));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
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
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.y yVar = t2.y.f70889a;
            o4.e eVarE = companion3.e();
            long j18 = jI;
            o4.m mVarR = x3.r(n2.j.d(s4.f.a(companion2, b3.g.f()), j18, null, 2, null), f11);
            boolean zC = interfaceC3901qJ.c(fJ2) | ((i21 & 3670016) == 1048576) | interfaceC3901qJ.X(interfaceC3928t5E) | ((i21 & 458752) == 131072);
            Object objE3 = interfaceC3901qJ.E();
            if (zC || objE3 == companion.a()) {
                z30.l lVar = new z30.l() { // from class: zb0.d0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return f0.g(fJ2, j17, j11, interfaceC3928t5E, (x4.f) obj);
                    }
                };
                j16 = j17;
                interfaceC3901qJ.w(lVar);
                objE3 = lVar;
            } else {
                j16 = j17;
            }
            o4.m mVarB = s4.k.b(mVarR, (z30.l) objE3);
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(eVarE, false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarB);
            z30.a<n5.g> aVarB2 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I2, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            o4.m mVarF = s2.f(companion2, 0.0f, k00.a.d(-1, 0.0f, null, interfaceC3901qJ, 6, 3), 1, null);
            C3423nc.o(String.valueOf(i11), mVarF, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j11, jF, new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.f(l6.w.h(jF) + 8), null, null, null, 0, 0, null, 16613208, null), interfaceC3901qJ, 0, 0, 131068);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            j15 = j18;
            jN = j16;
        } else {
            interfaceC3901qJ.N();
            j15 = j14;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final long j19 = jN;
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.e0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f0.h(i11, i12, f11, z11, z12, j11, j19, j15, i13, i14, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float d(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    private static final float f(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(float f11, long j11, long j12, InterfaceC3928t5 interfaceC3928t5, x4.f drawBehind) {
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        float fO1 = drawBehind.O1(f11);
        float f12 = fO1 / 2;
        long jE = u4.e.e((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32)) - fO1;
        long jD = u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)) - fO1)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        Stroke stroke = new Stroke(fO1, 0.0f, h4.INSTANCE.b(), 0, null, 26, null);
        x4.f.H0(drawBehind, j11, -90.0f, 360.0f, false, jE, jD, 0.0f, stroke, null, 0, 832, null);
        x4.f.H0(drawBehind, j12, -90.0f, 360.0f * f(interfaceC3928t5), false, jE, jD, 0.0f, stroke, null, 0, 832, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(int i11, int i12, float f11, boolean z11, boolean z12, long j11, long j12, long j13, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        c(i11, i12, f11, z11, z12, j11, j12, j13, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return l30.j0.f45804a;
    }
}
