package n2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import v4.SolidColor;
import v4.e4;
import v4.q3;
import v4.u3;
import v4.x3;
import x4.Stroke;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lo4/m;", "Ln2/x;", "border", "Lv4/e4;", "shape", "g", "(Lo4/m;Ln2/x;Lv4/e4;)Lo4/m;", "Ll6/i;", OTUXParamsKeys.OT_UX_WIDTH, "Lv4/r1;", "color", "h", "(Lo4/m;FJLv4/e4;)Lo4/m;", "Lv4/j1;", "brush", "j", "(Lo4/m;FLv4/j1;Lv4/e4;)Lo4/m;", "Ls4/e;", "Ls4/l;", "m", "(Ls4/e;)Ls4/l;", "Lu4/e;", "topLeft", "Lu4/k;", "borderSize", "", "fillArea", "", "strokeWidthPx", "o", "(Ls4/e;Lv4/j1;JJZF)Ls4/l;", "Lv4/q3;", "targetPath", "Lu4/i;", "roundedRect", "strokeWidth", "l", "(Lv4/q3;Lu4/i;FZ)Lv4/q3;", "widthPx", "k", "(FLu4/i;)Lu4/i;", "Lu4/a;", "value", "q", "(JF)J", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final o4.m g(o4.m mVar, BorderStroke borderStroke, e4 e4Var) {
        return j(mVar, borderStroke.getWidth(), borderStroke.getBrush(), e4Var);
    }

    public static final o4.m h(o4.m mVar, float f11, long j11, e4 e4Var) {
        return j(mVar, f11, new SolidColor(j11, null), e4Var);
    }

    public static /* synthetic */ o4.m i(o4.m mVar, float f11, long j11, e4 e4Var, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            e4Var = x3.a();
        }
        return h(mVar, f11, j11, e4Var);
    }

    public static final o4.m j(o4.m mVar, float f11, v4.j1 j1Var, e4 e4Var) {
        return mVar.x(new BorderModifierNodeElement(f11, j1Var, e4Var, null));
    }

    private static final u4.i k(float f11, u4.i iVar) {
        return new u4.i(f11, f11, iVar.j() - f11, iVar.d() - f11, q(iVar.getTopLeftCornerRadius(), f11), q(iVar.getTopRightCornerRadius(), f11), q(iVar.getBottomRightCornerRadius(), f11), q(iVar.getBottomLeftCornerRadius(), f11), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q3 l(q3 q3Var, u4.i iVar, float f11, boolean z11) {
        q3Var.reset();
        q3.q(q3Var, iVar, null, 2, null);
        if (!z11) {
            q3 q3VarA = v4.x0.a();
            q3.q(q3VarA, k(f11, iVar), null, 2, null);
            q3Var.s(q3Var, q3VarA, u3.INSTANCE.a());
        }
        return q3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l m(s4.e eVar) {
        return eVar.h(new z30.l() { // from class: n2.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.n((x4.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(x4.c cVar) {
        cVar.q2();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l o(s4.e eVar, final v4.j1 j1Var, long j11, long j12, boolean z11, float f11) {
        final long jC = z11 ? u4.e.INSTANCE.c() : j11;
        final long jA = z11 ? eVar.a() : j12;
        final x4.g stroke = z11 ? x4.j.f85798b : new Stroke(f11, 0.0f, 0, 0, null, 30, null);
        return eVar.h(new z30.l() { // from class: n2.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.p(j1Var, jC, jA, stroke, (x4.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(v4.j1 j1Var, long j11, long j12, x4.g gVar, x4.c cVar) {
        cVar.q2();
        x4.f.q0(cVar, j1Var, j11, j12, 0.0f, gVar, null, 0, 104, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(long j11, float f11) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j11 >> 32)) - f11);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j11 & 4294967295L)) - f11);
        return u4.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L));
    }
}
