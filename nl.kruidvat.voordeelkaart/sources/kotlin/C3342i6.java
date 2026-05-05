package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import i2.CubicBezierEasing;
import i2.g0;
import i2.l;
import i2.o0;
import i2.x0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import l6.i;
import l6.u;
import m20.a;
import o4.m;
import u4.e;
import u5.ProgressBarRangeInfo;
import u5.i0;
import v4.h4;
import x4.Stroke;
import x4.d;
import x4.f;
import y3.r;
import y3.v;

/* JADX INFO: renamed from: v3.i6, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001ae\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0015\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aK\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001f\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010!\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 \"\u001a\u0010&\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010)\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%\"\u001a\u0010,\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%\"\u001a\u0010/\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010%\"\u001a\u00105\u001a\u0002008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u001a\u00108\u001a\u0002008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104\"\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0001098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0001098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010;\"\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0001098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010;¨\u0006A"}, d2 = {"Lkotlin/Function0;", "", "progress", "Lo4/m;", "modifier", "Lv4/r1;", "color", "trackColor", "Lv4/h4;", "strokeCap", "Ll6/i;", "gapSize", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "drawStopIndicator", "p", "(Lz30/a;Lo4/m;JJIFLz30/l;Lz3/q;II)V", "startFraction", "endFraction", "strokeWidth", "z", "(Lx4/f;FFJFI)V", "l", "(Lo4/m;JFJILz3/q;II)V", "k", "(Lo4/m;JFJIFLz3/q;II)V", "startAngle", "sweep", "Lx4/k;", "stroke", "x", "(Lx4/f;FFJLx4/k;)V", "y", "a", "F", "getLinearIndicatorWidth", "()F", "LinearIndicatorWidth", "b", "getLinearIndicatorHeight", "LinearIndicatorHeight", "c", a.f49006c, "StopIndicatorTrailingSpace", "d", "getCircularIndicatorDiameter", "CircularIndicatorDiameter", "Li2/y;", "e", "Li2/y;", "getLinearIndeterminateProgressEasing", "()Li2/y;", "LinearIndeterminateProgressEasing", "f", "getCircularProgressEasing", "CircularProgressEasing", "Li2/o0;", "A", "()Li2/o0;", "circularIndeterminateGlobalRotationAnimationSpec", "C", "circularIndeterminateRotationAnimationSpec", "B", "circularIndeterminateProgressAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3342i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78269a = i.j(240);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78270b = r.f89387a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78271c = i.j(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f78272d = y3.i.f89054a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CubicBezierEasing f78273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CubicBezierEasing f78274f;

    static {
        v vVar = v.f89466a;
        f78273e = vVar.a();
        f78274f = vVar.c();
    }

    public static final o0<Float> A() {
        return l.e(l.l(6000, 0, g0.e(), 2, null), null, 0L, 6, null);
    }

    public static final o0<Float> B() {
        return l.e(l.f(new z30.l() { // from class: v3.f6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3342i6.v((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final o0<Float> C() {
        return l.e(l.f(new z30.l() { // from class: v3.g6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3342i6.w((x0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final float D() {
        return f78271c;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(o4.m r32, long r33, float r35, long r36, int r38, float r39, kotlin.InterfaceC3901q r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3342i6.k(o4.m, long, float, long, int, float, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0142  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void l(o4.m r20, long r21, float r23, long r24, int r26, kotlin.InterfaceC3901q r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3342i6.l(o4.m, long, float, long, int, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(InterfaceC3928t5 interfaceC3928t5, int i11, float f11, float f12, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, long j11, Stroke stroke, long j12, f fVar) {
        float fFloatValue = ((Number) interfaceC3928t5.getValue()).floatValue() * 360.0f;
        if (!h4.e(i11, h4.INSTANCE.a()) && Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) <= Float.intBitsToFloat((int) (fVar.a() >> 32))) {
            f11 = i.j(f11 + f12);
        }
        float fJ1 = (f11 / ((float) (((double) fVar.J1(Float.intBitsToFloat((int) (fVar.a() >> 32)))) * 3.141592653589793d))) * 360.0f;
        float fFloatValue2 = ((Number) interfaceC3928t52.getValue()).floatValue() + ((Number) interfaceC3928t53.getValue()).floatValue();
        long jC2 = fVar.c2();
        d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().h(fFloatValue2, jC2);
            x(fVar, fFloatValue + Math.min(fFloatValue, fJ1), (360.0f - fFloatValue) - (Math.min(fFloatValue, fJ1) * 2), j11, stroke);
            y(fVar, 0.0f, fFloatValue, j12, stroke);
            drawContext.e().n();
            drawContext.g(jA);
            return j0.f45804a;
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(m mVar, long j11, float f11, long j12, int i11, float f12, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        k(mVar, j11, f11, j12, i11, f12, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(m mVar, long j11, float f11, long j12, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        l(mVar, j11, f11, j12, i11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final z30.a<java.lang.Float> r30, o4.m r31, long r32, long r34, int r36, float r37, z30.l<? super x4.f, l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3342i6.p(z30.a, o4.m, long, long, int, float, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(z30.a aVar, m mVar, long j11, long j12, int i11, float f11, z30.l lVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        p(aVar, mVar, j11, j12, i11, f11, lVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(long j11, int i11, f fVar) {
        C3562x5 c3562x5 = C3562x5.f79670a;
        c3562x5.a(fVar, c3562x5.l(), j11, i11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float s(z30.a aVar) {
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        if (fFloatValue > 1.0f) {
            return 1.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(z30.a aVar, i0 i0Var) {
        Object objInvoke = aVar.invoke();
        if (Float.isNaN(((Number) objInvoke).floatValue())) {
            objInvoke = null;
        }
        Float f11 = (Float) objInvoke;
        u5.g0.o0(i0Var, new ProgressBarRangeInfo(f11 != null ? f11.floatValue() : 0.0f, k.c(0.0f, 1.0f), 0, 4, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(int i11, float f11, z30.a aVar, long j11, long j12, z30.l lVar, f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.a() & 4294967295L));
        if (!h4.e(i11, h4.INSTANCE.a()) && Float.intBitsToFloat((int) (4294967295L & fVar.a())) <= Float.intBitsToFloat((int) (fVar.a() >> 32))) {
            f11 = i.j(f11 + fVar.J1(fIntBitsToFloat));
        }
        float fJ1 = f11 / fVar.J1(Float.intBitsToFloat((int) (fVar.a() >> 32)));
        float fFloatValue = ((Number) aVar.invoke()).floatValue();
        float fMin = fFloatValue + Math.min(fFloatValue, fJ1);
        if (fMin <= 1.0f) {
            z(fVar, fMin, 1.0f, j11, fIntBitsToFloat, i11);
        }
        z(fVar, 0.0f, fFloatValue, j12, fIntBitsToFloat, i11);
        lVar.invoke(fVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(x0.b bVar) {
        bVar.d(6000);
        bVar.e(bVar.f(Float.valueOf(0.87f), 3000), f78274f);
        bVar.f(Float.valueOf(0.1f), 6000);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(x0.b bVar) {
        bVar.d(6000);
        Float fValueOf = Float.valueOf(90.0f);
        bVar.e(bVar.f(fValueOf, 300), v.f89466a.b());
        bVar.f(fValueOf, 1500);
        Float fValueOf2 = Float.valueOf(180.0f);
        bVar.f(fValueOf2, 1800);
        bVar.f(fValueOf2, 3000);
        Float fValueOf3 = Float.valueOf(270.0f);
        bVar.f(fValueOf3, 3300);
        bVar.f(fValueOf3, 4500);
        Float fValueOf4 = Float.valueOf(360.0f);
        bVar.f(fValueOf4, 4800);
        bVar.f(fValueOf4, 6000);
        return j0.f45804a;
    }

    private static final void x(f fVar, float f11, float f12, long j11, Stroke stroke) {
        float f13 = 2;
        float width = stroke.getWidth() / f13;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.a() >> 32)) - (f13 * width);
        f.H0(fVar, j11, f11, f12, false, e.e((((long) Float.floatToRawIntBits(width)) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), u4.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), 0.0f, stroke, null, 0, 832, null);
    }

    private static final void y(f fVar, float f11, float f12, long j11, Stroke stroke) {
        x(fVar, f11, f12, j11, stroke);
    }

    private static final void z(f fVar, float f11, float f12, long j11, float f13, int i11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.a() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.a() & 4294967295L));
        float f14 = 2;
        float f15 = fIntBitsToFloat2 / f14;
        boolean z11 = fVar.getLayoutDirection() == u.Ltr;
        float f16 = (z11 ? f11 : 1.0f - f12) * fIntBitsToFloat;
        float f17 = (z11 ? f12 : 1.0f - f11) * fIntBitsToFloat;
        if (h4.e(i11, h4.INSTANCE.a()) || fIntBitsToFloat2 > fIntBitsToFloat) {
            f.c0(fVar, j11, e.e((((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), e.e((((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), f13, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f18 = f13 / f14;
        float f19 = fIntBitsToFloat - f18;
        if (f16 < f18) {
            f16 = f18;
        }
        if (f16 > f19) {
            f16 = f19;
        }
        if (f17 < f18) {
            f17 = f18;
        }
        if (f17 <= f19) {
            f19 = f17;
        }
        if (Math.abs(f12 - f11) > 0.0f) {
            f.c0(fVar, j11, e.e((((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), e.e((((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L)), f13, i11, null, 0.0f, null, 0, 480, null);
        }
    }
}
