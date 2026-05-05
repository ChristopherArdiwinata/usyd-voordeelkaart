package kotlin;

import com.adyen.threeds2.R;
import i2.m1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.u;
import u4.e;
import u4.k;
import v4.h4;
import v4.r1;
import x4.d;
import x4.f;
import y3.a0;
import y3.i;
import y3.r;

/* JADX INFO: renamed from: v3.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R \u0010!\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\u0012R \u0010$\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\"\u0010\u0012R \u0010'\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0010\u0012\u0004\b&\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,R\u0011\u0010/\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b%\u0010.R\u0011\u00100\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010.R\u0011\u00102\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0011\u00103\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010.¨\u00064"}, d2 = {"Lv3/x5;", "", "<init>", "()V", "Lx4/f;", "drawScope", "Ll6/i;", "stopSize", "Lv4/r1;", "color", "Lv4/h4;", "strokeCap", "Ll30/j0;", "a", "(Lx4/f;FJI)V", "b", "F", "g", "()F", "CircularStrokeWidth", "c", "I", "j", "()I", "LinearStrokeCap", "d", "getCircularDeterminateStrokeCap-KaPHkGw", "CircularDeterminateStrokeCap", "e", "CircularIndeterminateStrokeCap", "f", "l", "getLinearTrackStopIndicatorSize-D9Ej5fM$annotations", "LinearTrackStopIndicatorSize", "i", "getLinearIndicatorTrackGapSize-D9Ej5fM$annotations", "LinearIndicatorTrackGapSize", "h", "getCircularIndicatorTrackGapSize-D9Ej5fM$annotations", "CircularIndicatorTrackGapSize", "Li2/m1;", "", "Li2/m1;", "getProgressAnimationSpec", "()Li2/m1;", "ProgressAnimationSpec", "(Lz3/q;I)J", "linearColor", "circularColor", "k", "linearTrackColor", "circularIndeterminateTrackColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3562x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3562x5 f79670a = new C3562x5();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float CircularStrokeWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final int LinearStrokeCap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final int CircularDeterminateStrokeCap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final int CircularIndeterminateStrokeCap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float LinearTrackStopIndicatorSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LinearIndicatorTrackGapSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float CircularIndicatorTrackGapSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final m1<Float> ProgressAnimationSpec;

    static {
        i iVar = i.f89054a;
        CircularStrokeWidth = iVar.c();
        h4.Companion companion = h4.INSTANCE;
        LinearStrokeCap = companion.b();
        CircularDeterminateStrokeCap = companion.b();
        CircularIndeterminateStrokeCap = companion.b();
        r rVar = r.f89387a;
        LinearTrackStopIndicatorSize = rVar.b();
        LinearIndicatorTrackGapSize = rVar.c();
        CircularIndicatorTrackGapSize = iVar.b();
        ProgressAnimationSpec = new m1<>(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    private C3562x5() {
    }

    private static final void b(f fVar, int i11, long j11, float f11, float f12) {
        if (h4.e(i11, h4.INSTANCE.b())) {
            float f13 = f11 / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.a() >> 32)) - f13) - f12;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) / 2.0f;
            f.Z0(fVar, j11, f13, e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)))), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (fVar.a() >> 32)) - f11) - f12;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) - f11) / 2.0f;
        f.i0(fVar, j11, e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L)), k.d((((long) Float.floatToRawIntBits(f11)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f11)))), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
    }

    public final void a(f drawScope, float stopSize, long color, int strokeCap) {
        float fMin = Math.min(drawScope.O1(stopSize), Float.intBitsToFloat((int) (drawScope.a() & 4294967295L)));
        float fO1 = drawScope.O1(C3342i6.D());
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.a() & 4294967295L)) - fMin) / 2;
        float f11 = fIntBitsToFloat > fO1 ? fO1 : fIntBitsToFloat;
        if (drawScope.getLayoutDirection() != u.Rtl) {
            b(drawScope, strokeCap, color, fMin, f11);
            return;
        }
        long jC2 = drawScope.c2();
        d drawContext = drawScope.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().g(-1.0f, 1.0f, jC2);
            b(drawScope, strokeCap, color, fMin, f11);
        } finally {
            drawContext.e().n();
            drawContext.g(jA);
        }
    }

    public final long c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1803349725, i11, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:817)");
        }
        long j11 = C3292f1.j(a0.f88884a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final int d() {
        return CircularIndeterminateStrokeCap;
    }

    public final long e(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1947901123, i11, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:838)");
        }
        long jG = r1.INSTANCE.g();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jG;
    }

    public final float f() {
        return CircularIndicatorTrackGapSize;
    }

    public final float g() {
        return CircularStrokeWidth;
    }

    public final long h(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-914312983, i11, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:813)");
        }
        long j11 = C3292f1.j(a0.f88884a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final float i() {
        return LinearIndicatorTrackGapSize;
    }

    public final int j() {
        return LinearStrokeCap;
    }

    public final long k(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1677541593, i11, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:821)");
        }
        long j11 = C3292f1.j(a0.f88884a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final float l() {
        return LinearTrackStopIndicatorSize;
    }
}
