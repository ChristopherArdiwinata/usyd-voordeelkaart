package a5;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import v4.s1;

/* JADX INFO: compiled from: VectorPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\n\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020#*\u00020#2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"La5/d;", "image", "La5/q;", "g", "(La5/d;Lz3/q;I)La5/q;", "Ll6/e;", "Ll6/i;", "defaultWidth", "defaultHeight", "Lu4/k;", "e", "(Ll6/e;FF)J", "defaultSize", "", "viewportWidth", "viewportHeight", "f", "(JFF)J", "Lv4/r1;", "tintColor", "Lv4/c1;", "tintBlendMode", "Lv4/s1;", "b", "(JI)Lv4/s1;", "viewportSize", "", "name", "intrinsicColorFilter", "", "autoMirror", "a", "(La5/q;JJLjava/lang/String;Lv4/s1;Z)La5/q;", "density", "imageVector", "La5/c;", "root", "d", "(Ll6/e;La5/d;La5/c;)La5/q;", "La5/n;", "currentGroup", "c", "(La5/c;La5/n;)La5/c;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final q a(q qVar, long j11, long j12, String str, s1 s1Var, boolean z11) {
        qVar.v(j11);
        qVar.r(z11);
        qVar.t(s1Var);
        qVar.w(j12);
        qVar.u(str);
        return qVar;
    }

    private static final s1 b(long j11, int i11) {
        if (j11 != 16) {
            return s1.INSTANCE.a(j11, i11);
        }
        return null;
    }

    public static final c c(c cVar, n nVar) {
        int iN = nVar.n();
        for (int i11 = 0; i11 < iN; i11++) {
            p pVarC = nVar.c(i11);
            if (pVarC instanceof s) {
                g gVar = new g();
                s sVar = (s) pVarC;
                gVar.l(sVar.f());
                gVar.m(sVar.getPathFillType());
                gVar.k(sVar.getName());
                gVar.i(sVar.getFill());
                gVar.j(sVar.getFillAlpha());
                gVar.n(sVar.getStroke());
                gVar.o(sVar.getStrokeAlpha());
                gVar.s(sVar.getStrokeLineWidth());
                gVar.p(sVar.getStrokeLineCap());
                gVar.q(sVar.getStrokeLineJoin());
                gVar.r(sVar.getStrokeLineMiter());
                gVar.v(sVar.getTrimPathStart());
                gVar.t(sVar.getTrimPathEnd());
                gVar.u(sVar.getTrimPathOffset());
                cVar.i(i11, gVar);
            } else if (pVarC instanceof n) {
                c cVar2 = new c();
                n nVar2 = (n) pVarC;
                cVar2.p(nVar2.getName());
                cVar2.s(nVar2.getRotation());
                cVar2.t(nVar2.getScaleX());
                cVar2.u(nVar2.getScaleY());
                cVar2.v(nVar2.getTranslationX());
                cVar2.w(nVar2.getTranslationY());
                cVar2.q(nVar2.getPivotX());
                cVar2.r(nVar2.getPivotY());
                cVar2.o(nVar2.d());
                c(cVar2, nVar2);
                cVar.i(i11, cVar2);
            }
        }
        return cVar;
    }

    public static final q d(l6.e eVar, d dVar, c cVar) {
        long jE = e(eVar, dVar.getDefaultWidth(), dVar.getDefaultHeight());
        return a(new q(cVar), jE, f(jE, dVar.getViewportWidth(), dVar.getViewportHeight()), dVar.getName(), b(dVar.getTintColor(), dVar.getTintBlendMode()), dVar.getAutoMirror());
    }

    private static final long e(l6.e eVar, float f11, float f12) {
        float fO1 = eVar.O1(f11);
        float fO12 = eVar.O1(f12);
        return u4.k.d((((long) Float.floatToRawIntBits(fO1)) << 32) | (((long) Float.floatToRawIntBits(fO12)) & 4294967295L));
    }

    private static final long f(long j11, float f11, float f12) {
        if (Float.isNaN(f11)) {
            f11 = Float.intBitsToFloat((int) (j11 >> 32));
        }
        if (Float.isNaN(f12)) {
            f12 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        }
        return u4.k.d((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L));
    }

    public static final q g(d dVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1413834416, i11, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:169)");
        }
        l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
        float genId = dVar.getGenId();
        boolean zE = interfaceC3901q.e((((long) Float.floatToRawIntBits(eVar.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(genId) << 32));
        Object objE = interfaceC3901q.E();
        if (zE || objE == InterfaceC3901q.INSTANCE.a()) {
            c cVar = new c();
            c(cVar, dVar.getRoot());
            j0 j0Var = j0.f45804a;
            objE = d(eVar, dVar, cVar);
            interfaceC3901q.w(objE);
        }
        q qVar = (q) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return qVar;
    }
}
