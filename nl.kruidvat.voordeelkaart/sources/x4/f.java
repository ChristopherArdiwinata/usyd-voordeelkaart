package x4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.o;
import l6.s;
import l6.t;
import v4.c1;
import v4.f3;
import v4.j1;
import v4.l1;
import v4.q3;
import v4.r3;
import v4.s1;
import v4.y2;
import z30.l;

/* JADX INFO: compiled from: DrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 Y2\u00020\u0001:\u0001TJ\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jg\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001b\u0010\u001cJU\u0010!\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b!\u0010\"JU\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b#\u0010$JK\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b'\u0010(Js\u00101\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J_\u00105\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b5\u00106J_\u00107\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b7\u00108JU\u0010;\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b;\u0010<Jm\u0010A\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020?2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bA\u0010BJI\u0010E\u001a\u00020\u00162\u0006\u0010D\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bE\u0010FJI\u0010G\u001a\u00020\u00162\u0006\u0010D\u001a\u00020C2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bG\u0010HJ1\u0010L\u001a\u00020\u0016*\u00020I2\b\b\u0002\u0010\u001e\u001a\u00020+2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160JH\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010:\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010SR\u0014\u0010X\u001a\u00020U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010Wø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006ZÀ\u0006\u0003"}, d2 = {"Lx4/f;", "Ll6/e;", "Lu4/k;", "Lu4/e;", "offset", "K1", "(JJ)J", "Lv4/j1;", "brush", "start", "end", "", "strokeWidth", "Lv4/h4;", "cap", "Lv4/r3;", "pathEffect", "alpha", "Lv4/s1;", "colorFilter", "Lv4/c1;", "blendMode", "Ll30/j0;", "S1", "(Lv4/j1;JJFILv4/r3;FLv4/s1;I)V", "Lv4/r1;", "color", "z1", "(JJJFILv4/r3;FLv4/s1;I)V", "topLeft", "size", "Lx4/g;", "style", "L0", "(Lv4/j1;JJFLx4/g;Lv4/s1;I)V", "o0", "(JJJFLx4/g;Lv4/s1;I)V", "Lv4/f3;", "image", "S0", "(Lv4/f3;JFLx4/g;Lv4/s1;I)V", "Ll6/o;", "srcOffset", "Ll6/s;", "srcSize", "dstOffset", "dstSize", "Lv4/y2;", "filterQuality", "V1", "(Lv4/f3;JJJJFLx4/g;Lv4/s1;II)V", "Lu4/a;", "cornerRadius", "O", "(Lv4/j1;JJJFLx4/g;Lv4/s1;I)V", "e0", "(JJJJLx4/g;FLv4/s1;I)V", "radius", "center", "z0", "(JFJFLx4/g;Lv4/s1;I)V", "startAngle", "sweepAngle", "", "useCenter", "t1", "(JFFZJJFLx4/g;Lv4/s1;I)V", "Lv4/q3;", "path", "l2", "(Lv4/q3;JFLx4/g;Lv4/s1;I)V", "I0", "(Lv4/q3;Lv4/j1;FLx4/g;Lv4/s1;I)V", "Ly4/c;", "Lkotlin/Function1;", "block", "s1", "(Ly4/c;JLz30/l;)V", "Lx4/d;", "Q1", "()Lx4/d;", "drawContext", "c2", "()J", "a", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "A0", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f extends l6.e {

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f85791a;

    /* JADX INFO: renamed from: x4.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\r"}, d2 = {"Lx4/f$a;", "", "<init>", "()V", "Lv4/c1;", "b", "I", "a", "()I", "DefaultBlendMode", "Lv4/y2;", "c", "DefaultFilterQuality", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f85791a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final int DefaultBlendMode = c1.INSTANCE.B();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final int DefaultFilterQuality = y2.INSTANCE.a();

        private Companion() {
        }

        public final int a() {
            return DefaultBlendMode;
        }

        public final int b() {
            return DefaultFilterQuality;
        }
    }

    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<f, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<f, j0> f85795c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l<? super f, j0> lVar) {
            super(1);
            this.f85795c = lVar;
        }

        public final void a(f fVar) {
            f fVar2 = f.this;
            l6.e density = fVar.getDrawContext().getDensity();
            l6.u layoutDirection = fVar.getDrawContext().getLayoutDirection();
            l1 l1VarE = fVar.getDrawContext().e();
            long jA = fVar.getDrawContext().a();
            y4.c cVarH = fVar.getDrawContext().getGraphicsLayer();
            l<f, j0> lVar = this.f85795c;
            l6.e density2 = fVar2.getDrawContext().getDensity();
            l6.u layoutDirection2 = fVar2.getDrawContext().getLayoutDirection();
            l1 l1VarE2 = fVar2.getDrawContext().e();
            long jA2 = fVar2.getDrawContext().a();
            y4.c cVarH2 = fVar2.getDrawContext().getGraphicsLayer();
            d dVarQ1 = fVar2.getDrawContext();
            dVarQ1.b(density);
            dVarQ1.c(layoutDirection);
            dVarQ1.i(l1VarE);
            dVarQ1.g(jA);
            dVarQ1.f(cVarH);
            l1VarE.q();
            try {
                lVar.invoke(fVar2);
            } finally {
                l1VarE.n();
                d dVarQ12 = fVar2.getDrawContext();
                dVarQ12.b(density2);
                dVarQ12.c(layoutDirection2);
                dVarQ12.i(l1VarE2);
                dVarQ12.g(jA2);
                dVarQ12.f(cVarH2);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    static /* synthetic */ void F1(f fVar, q3 q3Var, j1 j1Var, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i12 & 4) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i12 & 8) != 0) {
            gVar = j.f85798b;
        }
        g gVar2 = gVar;
        if ((i12 & 16) != 0) {
            s1Var = null;
        }
        s1 s1Var2 = s1Var;
        if ((i12 & 32) != 0) {
            i11 = INSTANCE.a();
        }
        fVar.I0(q3Var, j1Var, f12, gVar2, s1Var2, i11);
    }

    static /* synthetic */ void H0(f fVar, long j11, float f11, float f12, boolean z11, long j12, long j13, float f13, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        f fVar2;
        long jK1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jC = (i12 & 16) != 0 ? u4.e.INSTANCE.c() : j12;
        if ((i12 & 32) != 0) {
            fVar2 = fVar;
            jK1 = fVar2.K1(fVar.a(), jC);
        } else {
            fVar2 = fVar;
            jK1 = j13;
        }
        fVar2.t1(j11, f11, f12, z11, jC, jK1, (i12 & 64) != 0 ? 1.0f : f13, (i12 & 128) != 0 ? j.f85798b : gVar, (i12 & 256) != 0 ? null : s1Var, (i12 & 512) != 0 ? INSTANCE.a() : i11);
    }

    private default long K1(long j11, long j12) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) - Float.intBitsToFloat((int) (j12 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L)) - Float.intBitsToFloat((int) (j12 & 4294967295L));
        return u4.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    static /* synthetic */ void P0(f fVar, y4.c cVar, long j11, l lVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if ((i11 & 1) != 0) {
            j11 = t.d(fVar.a());
        }
        fVar.s1(cVar, j11, lVar);
    }

    static /* synthetic */ void T0(f fVar, j1 j1Var, long j11, long j12, long j13, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jC = (i12 & 2) != 0 ? u4.e.INSTANCE.c() : j11;
        fVar.O(j1Var, jC, (i12 & 4) != 0 ? fVar.K1(fVar.a(), jC) : j12, (i12 & 8) != 0 ? u4.a.INSTANCE.a() : j13, (i12 & 16) != 0 ? 1.0f : f11, (i12 & 32) != 0 ? j.f85798b : gVar, (i12 & 64) != 0 ? null : s1Var, (i12 & 128) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void Z0(f fVar, long j11, float f11, long j12, float f12, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i12 & 2) != 0) {
            f11 = u4.k.h(fVar.a()) / 2.0f;
        }
        fVar.z0(j11, f11, (i12 & 4) != 0 ? fVar.c2() : j12, (i12 & 8) != 0 ? 1.0f : f12, (i12 & 16) != 0 ? j.f85798b : gVar, (i12 & 32) != 0 ? null : s1Var, (i12 & 64) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void Z1(f fVar, j1 j1Var, long j11, long j12, float f11, int i11, r3 r3Var, float f12, s1 s1Var, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        fVar.S1(j1Var, j11, j12, (i13 & 8) != 0 ? 0.0f : f11, (i13 & 16) != 0 ? Stroke.INSTANCE.a() : i11, (i13 & 32) != 0 ? null : r3Var, (i13 & 64) != 0 ? 1.0f : f12, (i13 & 128) != 0 ? null : s1Var, (i13 & 256) != 0 ? INSTANCE.a() : i12);
    }

    static /* synthetic */ void b2(f fVar, f3 f3Var, long j11, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        fVar.S0(f3Var, (i12 & 2) != 0 ? u4.e.INSTANCE.c() : j11, (i12 & 4) != 0 ? 1.0f : f11, (i12 & 8) != 0 ? j.f85798b : gVar, (i12 & 16) != 0 ? null : s1Var, (i12 & 32) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void c0(f fVar, long j11, long j12, long j13, float f11, int i11, r3 r3Var, float f12, s1 s1Var, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        fVar.z1(j11, j12, j13, (i13 & 8) != 0 ? 0.0f : f11, (i13 & 16) != 0 ? Stroke.INSTANCE.a() : i11, (i13 & 32) != 0 ? null : r3Var, (i13 & 64) != 0 ? 1.0f : f12, (i13 & 128) != 0 ? null : s1Var, (i13 & 256) != 0 ? INSTANCE.a() : i12);
    }

    static /* synthetic */ void e2(f fVar, long j11, long j12, long j13, long j14, g gVar, float f11, s1 s1Var, int i11, int i12, Object obj) {
        f fVar2;
        long jK1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long jC = (i12 & 2) != 0 ? u4.e.INSTANCE.c() : j12;
        if ((i12 & 4) != 0) {
            fVar2 = fVar;
            jK1 = fVar2.K1(fVar.a(), jC);
        } else {
            fVar2 = fVar;
            jK1 = j13;
        }
        fVar2.e0(j11, jC, jK1, (i12 & 8) != 0 ? u4.a.INSTANCE.a() : j14, (i12 & 16) != 0 ? j.f85798b : gVar, (i12 & 32) != 0 ? 1.0f : f11, (i12 & 64) != 0 ? null : s1Var, (i12 & 128) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void i0(f fVar, long j11, long j12, long j13, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jC = (i12 & 2) != 0 ? u4.e.INSTANCE.c() : j12;
        fVar.o0(j11, jC, (i12 & 4) != 0 ? fVar.K1(fVar.a(), jC) : j13, (i12 & 8) != 0 ? 1.0f : f11, (i12 & 16) != 0 ? j.f85798b : gVar, (i12 & 32) != 0 ? null : s1Var, (i12 & 64) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void q0(f fVar, j1 j1Var, long j11, long j12, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jC = (i12 & 2) != 0 ? u4.e.INSTANCE.c() : j11;
        fVar.L0(j1Var, jC, (i12 & 4) != 0 ? fVar.K1(fVar.a(), jC) : j12, (i12 & 8) != 0 ? 1.0f : f11, (i12 & 16) != 0 ? j.f85798b : gVar, (i12 & 32) != 0 ? null : s1Var, (i12 & 64) != 0 ? INSTANCE.a() : i11);
    }

    static /* synthetic */ void q1(f fVar, f3 f3Var, long j11, long j12, long j13, long j14, float f11, g gVar, s1 s1Var, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jB = (i13 & 2) != 0 ? o.INSTANCE.b() : j11;
        long jC = (i13 & 4) != 0 ? s.c((((long) f3Var.b()) & 4294967295L) | (((long) f3Var.c()) << 32)) : j12;
        fVar.V1(f3Var, jB, jC, (i13 & 8) != 0 ? o.INSTANCE.b() : j13, (i13 & 16) != 0 ? jC : j14, (i13 & 32) != 0 ? 1.0f : f11, (i13 & 64) != 0 ? j.f85798b : gVar, (i13 & 128) != 0 ? null : s1Var, (i13 & 256) != 0 ? INSTANCE.a() : i11, (i13 & 512) != 0 ? INSTANCE.b() : i12);
    }

    static /* synthetic */ void t2(f fVar, q3 q3Var, long j11, float f11, g gVar, s1 s1Var, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i12 & 4) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i12 & 8) != 0) {
            gVar = j.f85798b;
        }
        g gVar2 = gVar;
        if ((i12 & 16) != 0) {
            s1Var = null;
        }
        fVar.l2(q3Var, j11, f12, gVar2, s1Var, (i12 & 32) != 0 ? INSTANCE.a() : i11);
    }

    void I0(q3 path, j1 brush, float alpha, g style, s1 colorFilter, int blendMode);

    void L0(j1 brush, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode);

    void O(j1 brush, long topLeft, long size, long cornerRadius, float alpha, g style, s1 colorFilter, int blendMode);

    /* JADX INFO: renamed from: Q1 */
    d getDrawContext();

    void S0(f3 image, long topLeft, float alpha, g style, s1 colorFilter, int blendMode);

    void S1(j1 brush, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, s1 colorFilter, int blendMode);

    default void V1(f3 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, g style, s1 colorFilter, int blendMode, int filterQuality) {
        q1(this, image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, 0, 512, null);
    }

    default long a() {
        return getDrawContext().a();
    }

    default long c2() {
        return u4.l.b(getDrawContext().a());
    }

    void e0(long color, long topLeft, long size, long cornerRadius, g style, float alpha, s1 colorFilter, int blendMode);

    l6.u getLayoutDirection();

    void l2(q3 path, long color, float alpha, g style, s1 colorFilter, int blendMode);

    void o0(long color, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode);

    default void s1(y4.c cVar, long j11, l<? super f, j0> lVar) {
        cVar.F(this, getLayoutDirection(), j11, new b(lVar));
    }

    void t1(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, g style, s1 colorFilter, int blendMode);

    void z0(long color, float radius, long center, float alpha, g style, s1 colorFilter, int blendMode);

    void z1(long color, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, s1 colorFilter, int blendMode);
}
