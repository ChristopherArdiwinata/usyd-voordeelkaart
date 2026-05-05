package n5;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;
import v4.f3;
import v4.q3;
import v4.r3;

/* JADX INFO: compiled from: LayoutNodeDrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0007*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ^\u00100\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0001\u0010+\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b0\u00101J^\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0001\u0010+\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b4\u00105JL\u00109\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u00106\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00172\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b9\u0010:JL\u0010;\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00172\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b;\u0010<JD\u0010?\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=2\u0006\u00106\u001a\u00020\"2\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b?\u0010@Jd\u0010H\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020A2\u0006\u0010E\u001a\u00020\u000b2\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.2\u0006\u0010G\u001a\u00020FH\u0096\u0001¢\u0006\u0004\bH\u0010IJT\u0010L\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u00106\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010K\u001a\u00020J2\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\bL\u0010MJT\u0010N\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00106\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010K\u001a\u00020J2\u0006\u00108\u001a\u0002072\b\b\u0001\u0010+\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\bN\u0010OJL\u0010R\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u0010P\u001a\u00020%2\u0006\u0010Q\u001a\u00020\"2\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\bR\u0010SJd\u0010X\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020%2\u0006\u0010W\u001a\u00020V2\u0006\u00106\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u00172\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\bX\u0010YJD\u0010\\\u001a\u00020\u00072\u0006\u0010[\u001a\u00020Z2\u0006\u00103\u001a\u0002022\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b\\\u0010]JD\u0010^\u001a\u00020\u00072\u0006\u0010[\u001a\u00020Z2\u0006\u0010!\u001a\u00020 2\b\b\u0001\u0010+\u001a\u00020%2\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0096\u0001¢\u0006\u0004\b^\u0010_J\u0014\u0010a\u001a\u00020%*\u00020`H\u0097\u0001¢\u0006\u0004\ba\u0010bJ\u0014\u0010d\u001a\u00020%*\u00020cH\u0097\u0001¢\u0006\u0004\bd\u0010eJ\u0014\u0010g\u001a\u00020f*\u00020`H\u0097\u0001¢\u0006\u0004\bg\u0010hJ\u0014\u0010i\u001a\u00020f*\u00020cH\u0097\u0001¢\u0006\u0004\bi\u0010jJ\u0014\u0010k\u001a\u00020`*\u00020fH\u0097\u0001¢\u0006\u0004\bk\u0010lJ\u0014\u0010m\u001a\u00020`*\u00020%H\u0097\u0001¢\u0006\u0004\bm\u0010bJ\u0014\u0010n\u001a\u00020`*\u00020cH\u0097\u0001¢\u0006\u0004\bn\u0010eJ\u0014\u0010o\u001a\u00020c*\u00020%H\u0097\u0001¢\u0006\u0004\bo\u0010pJ\u0014\u0010q\u001a\u00020c*\u00020`H\u0097\u0001¢\u0006\u0004\bq\u0010pJ\u0014\u0010s\u001a\u00020\u0017*\u00020rH\u0097\u0001¢\u0006\u0004\bs\u0010tJ\u0014\u0010u\u001a\u00020r*\u00020\u0017H\u0097\u0001¢\u0006\u0004\bu\u0010tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u007f\u001a\u00020|8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0016\u0010Q\u001a\u00020\"8VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0015\u0010\f\u001a\u00020\u00178VX\u0096\u0005¢\u0006\u0007\u001a\u0005\bv\u0010\u0081\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0088\u0001\u001a\u00020%8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008a\u0001\u001a\u00020%8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0087\u0001¨\u0006\u008b\u0001"}, d2 = {"Ln5/l0;", "Lx4/f;", "Lx4/c;", "Lx4/a;", "canvasDrawScope", "<init>", "(Lx4/a;)V", "Ll30/j0;", "q2", "()V", "Ly4/c;", "Ll6/s;", "size", "Lkotlin/Function1;", "block", "s1", "(Ly4/c;JLz30/l;)V", "Ln5/t;", "Lv4/l1;", "canvas", "layer", "o", "(Ln5/t;Lv4/l1;Ly4/c;)V", "Lu4/k;", "Ln5/f1;", "coordinator", "Lo4/m$c;", "drawNode", "h", "(Lv4/l1;JLn5/f1;Lo4/m$c;Ly4/c;)V", "l", "(Lv4/l1;JLn5/f1;Ln5/t;Ly4/c;)V", "Lv4/j1;", "brush", "Lu4/e;", "start", "end", "", "strokeWidth", "Lv4/h4;", "cap", "Lv4/r3;", "pathEffect", "alpha", "Lv4/s1;", "colorFilter", "Lv4/c1;", "blendMode", "S1", "(Lv4/j1;JJFILv4/r3;FLv4/s1;I)V", "Lv4/r1;", "color", "z1", "(JJJFILv4/r3;FLv4/s1;I)V", "topLeft", "Lx4/g;", "style", "L0", "(Lv4/j1;JJFLx4/g;Lv4/s1;I)V", "o0", "(JJJFLx4/g;Lv4/s1;I)V", "Lv4/f3;", "image", "S0", "(Lv4/f3;JFLx4/g;Lv4/s1;I)V", "Ll6/o;", "srcOffset", "srcSize", "dstOffset", "dstSize", "Lv4/y2;", "filterQuality", "V1", "(Lv4/f3;JJJJFLx4/g;Lv4/s1;II)V", "Lu4/a;", "cornerRadius", "O", "(Lv4/j1;JJJFLx4/g;Lv4/s1;I)V", "e0", "(JJJJLx4/g;FLv4/s1;I)V", "radius", "center", "z0", "(JFJFLx4/g;Lv4/s1;I)V", "startAngle", "sweepAngle", "", "useCenter", "t1", "(JFFZJJFLx4/g;Lv4/s1;I)V", "Lv4/q3;", "path", "l2", "(Lv4/q3;JFLx4/g;Lv4/s1;I)V", "I0", "(Lv4/q3;Lv4/j1;FLx4/g;Lv4/s1;I)V", "Ll6/i;", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "i2", "(J)J", "b0", "a", "Lx4/a;", "getCanvasDrawScope", "()Lx4/a;", "b", "Ln5/t;", "Lx4/d;", "Q1", "()Lx4/d;", "drawContext", "c2", "()J", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 implements x4.f, x4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x4.a canvasDrawScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private t drawNode;

    /* JADX INFO: compiled from: LayoutNodeDrawScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<x4.f, l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f51280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<x4.f, l30.j0> f51281d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(t tVar, z30.l<? super x4.f, l30.j0> lVar) {
            super(1);
            this.f51280c = tVar;
            this.f51281d = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [n5.t] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2, types: [n5.t] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [x4.d] */
        /* JADX WARN: Type inference failed for: r2v5 */
        public final void a(x4.f fVar) throws Throwable {
            l0 l0Var;
            l6.e density;
            l6.u layoutDirection;
            v4.l1 l1VarE;
            long jA;
            y4.c graphicsLayer;
            z30.l<x4.f, l30.j0> lVar;
            l6.e density2;
            l6.u layoutDirection2;
            v4.l1 l1VarE2;
            long jA2;
            y4.c graphicsLayer2;
            ?? drawContext = l0.this.drawNode;
            l0.this.drawNode = this.f51280c;
            try {
                l0Var = l0.this;
                density = fVar.getDrawContext().getDensity();
                layoutDirection = fVar.getDrawContext().getLayoutDirection();
                l1VarE = fVar.getDrawContext().e();
                jA = fVar.getDrawContext().a();
                graphicsLayer = fVar.getDrawContext().getGraphicsLayer();
                lVar = this.f51281d;
                density2 = l0Var.getDrawContext().getDensity();
                layoutDirection2 = l0Var.getDrawContext().getLayoutDirection();
                l1VarE2 = l0Var.getDrawContext().e();
                jA2 = l0Var.getDrawContext().a();
                graphicsLayer2 = l0Var.getDrawContext().getGraphicsLayer();
            } catch (Throwable th2) {
                th = th2;
                l0.this.drawNode = drawContext;
                throw th;
            }
            try {
                drawContext = l0Var.getDrawContext();
                drawContext.b(density);
                drawContext.c(layoutDirection);
                drawContext.i(l1VarE);
                drawContext.g(jA);
                drawContext.f(graphicsLayer);
                l1VarE.q();
                try {
                    lVar.invoke(l0Var);
                    l1VarE.n();
                    x4.d drawContext2 = l0Var.getDrawContext();
                    drawContext2.b(density2);
                    drawContext2.c(layoutDirection2);
                    drawContext2.i(l1VarE2);
                    drawContext2.g(jA2);
                    drawContext2.f(graphicsLayer2);
                    l0.this.drawNode = drawContext;
                } finally {
                }
            } catch (Throwable th3) {
                th = th3;
                drawContext = drawContext;
                l0.this.drawNode = drawContext;
                throw th;
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x4.f fVar) throws Throwable {
            a(fVar);
            return l30.j0.f45804a;
        }
    }

    public l0(x4.a aVar) {
        this.canvasDrawScope = aVar;
    }

    @Override // x4.f
    public void I0(q3 path, v4.j1 brush, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.I0(path, brush, alpha, style, colorFilter, blendMode);
    }

    @Override // l6.e
    public float I1(int i11) {
        return this.canvasDrawScope.I1(i11);
    }

    @Override // l6.e
    public float J1(float f11) {
        return this.canvasDrawScope.J1(f11);
    }

    @Override // x4.f
    public void L0(v4.j1 brush, long topLeft, long size, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.L0(brush, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // x4.f
    public void O(v4.j1 brush, long topLeft, long size, long cornerRadius, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.O(brush, topLeft, size, cornerRadius, alpha, style, colorFilter, blendMode);
    }

    @Override // l6.e
    public int O0(float f11) {
        return this.canvasDrawScope.O0(f11);
    }

    @Override // l6.e
    public float O1(float f11) {
        return this.canvasDrawScope.O1(f11);
    }

    @Override // x4.f
    /* JADX INFO: renamed from: Q1 */
    public x4.d getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // x4.f
    public void S0(f3 image, long topLeft, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.S0(image, topLeft, alpha, style, colorFilter, blendMode);
    }

    @Override // x4.f
    public void S1(v4.j1 brush, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.S1(brush, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // x4.f
    public void V1(f3 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, x4.g style, v4.s1 colorFilter, int blendMode, int filterQuality) {
        this.canvasDrawScope.V1(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, filterQuality);
    }

    @Override // l6.e
    public float X0(long j11) {
        return this.canvasDrawScope.X0(j11);
    }

    @Override // l6.e
    public int X1(long j11) {
        return this.canvasDrawScope.X1(j11);
    }

    @Override // x4.f
    public long a() {
        return this.canvasDrawScope.a();
    }

    @Override // l6.m
    public long a0(float f11) {
        return this.canvasDrawScope.a0(f11);
    }

    @Override // l6.e
    public long b0(long j11) {
        return this.canvasDrawScope.b0(j11);
    }

    @Override // x4.f
    public long c2() {
        return this.canvasDrawScope.c2();
    }

    @Override // x4.f
    public void e0(long color, long topLeft, long size, long cornerRadius, x4.g style, float alpha, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.e0(color, topLeft, size, cornerRadius, style, alpha, colorFilter, blendMode);
    }

    @Override // l6.m
    public float g0(long j11) {
        return this.canvasDrawScope.g0(j11);
    }

    @Override // l6.e
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // x4.f
    public l6.u getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    public final void h(v4.l1 canvas, long size, f1 coordinator, m.c drawNode, y4.c layer) {
        int iA = h1.a(4);
        m.c cVarJ = drawNode;
        b4.c cVar = null;
        while (cVarJ != null) {
            if (cVarJ instanceof t) {
                l(canvas, size, coordinator, (t) cVarJ, layer);
            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                int i11 = 0;
                for (m.c delegate = ((m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i11++;
                        if (i11 == 1) {
                            cVarJ = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new b4.c(new m.c[16], 0);
                            }
                            if (cVarJ != null) {
                                cVar.b(cVarJ);
                                cVarJ = null;
                            }
                            cVar.b(delegate);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            cVarJ = k.j(cVar);
        }
    }

    @Override // l6.e
    public long i2(long j11) {
        return this.canvasDrawScope.i2(j11);
    }

    public final void l(v4.l1 canvas, long size, f1 coordinator, t drawNode, y4.c layer) {
        t tVar = this.drawNode;
        this.drawNode = drawNode;
        x4.a aVar = this.canvasDrawScope;
        l6.u layoutDirection = coordinator.getLayoutDirection();
        l6.e density = aVar.getDrawContext().getDensity();
        l6.u layoutDirection2 = aVar.getDrawContext().getLayoutDirection();
        v4.l1 l1VarE = aVar.getDrawContext().e();
        long jA = aVar.getDrawContext().a();
        y4.c graphicsLayer = aVar.getDrawContext().getGraphicsLayer();
        x4.d drawContext = aVar.getDrawContext();
        drawContext.b(coordinator);
        drawContext.c(layoutDirection);
        drawContext.i(canvas);
        drawContext.g(size);
        drawContext.f(layer);
        canvas.q();
        try {
            drawNode.l(this);
            canvas.n();
            x4.d drawContext2 = aVar.getDrawContext();
            drawContext2.b(density);
            drawContext2.c(layoutDirection2);
            drawContext2.i(l1VarE);
            drawContext2.g(jA);
            drawContext2.f(graphicsLayer);
            this.drawNode = tVar;
        } catch (Throwable th2) {
            canvas.n();
            x4.d drawContext3 = aVar.getDrawContext();
            drawContext3.b(density);
            drawContext3.c(layoutDirection2);
            drawContext3.i(l1VarE);
            drawContext3.g(jA);
            drawContext3.f(graphicsLayer);
            throw th2;
        }
    }

    @Override // x4.f
    public void l2(q3 path, long color, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.l2(path, color, alpha, style, colorFilter, blendMode);
    }

    public final void o(t tVar, v4.l1 l1Var, y4.c cVar) {
        f1 f1VarL = k.l(tVar, h1.a(4));
        f1VarL.getLayoutNode().o0().l(l1Var, l6.t.e(f1VarL.b()), f1VarL, tVar, cVar);
    }

    @Override // x4.f
    public void o0(long color, long topLeft, long size, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.o0(color, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // l6.e
    public long p0(float f11) {
        return this.canvasDrawScope.p0(f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // x4.c
    public void q2() {
        v4.l1 l1VarE = getDrawContext().e();
        t tVar = this.drawNode;
        if (tVar == null) {
            k5.a.d("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new KotlinNothingValueException();
        }
        m.c cVarB = m0.b(tVar);
        if (cVarB == 0) {
            f1 f1VarL = k.l(tVar, h1.a(4));
            if (f1VarL.X2() == tVar.getNode()) {
                f1VarL = f1VarL.getWrapped();
                kotlin.jvm.internal.s.f(f1VarL);
            }
            f1VarL.x3(l1VarE, getDrawContext().getGraphicsLayer());
            return;
        }
        int iA = h1.a(4);
        b4.c cVar = null;
        while (cVarB != 0) {
            if (cVarB instanceof t) {
                o((t) cVarB, l1VarE, getDrawContext().getGraphicsLayer());
            } else if ((cVarB.getKindSet() & iA) != 0 && (cVarB instanceof m)) {
                m.c delegate = ((m) cVarB).getDelegate();
                int i11 = 0;
                cVarB = cVarB;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i11++;
                        if (i11 == 1) {
                            cVarB = delegate;
                        } else {
                            if (cVar == null) {
                                cVar = new b4.c(new m.c[16], 0);
                            }
                            if (cVarB != 0) {
                                cVar.b(cVarB);
                                cVarB = 0;
                            }
                            cVar.b(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    cVarB = cVarB;
                }
                if (i11 == 1) {
                }
            }
            cVarB = k.j(cVar);
        }
    }

    @Override // x4.f
    public void s1(y4.c cVar, long j11, z30.l<? super x4.f, l30.j0> lVar) {
        cVar.F(this, getLayoutDirection(), j11, new a(this.drawNode, lVar));
    }

    @Override // x4.f
    public void t1(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.t1(color, startAngle, sweepAngle, useCenter, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // x4.f
    public void z0(long color, float radius, long center, float alpha, x4.g style, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.z0(color, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // x4.f
    public void z1(long color, long start, long end, float strokeWidth, int cap, r3 pathEffect, float alpha, v4.s1 colorFilter, int blendMode) {
        this.canvasDrawScope.z1(color, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    public /* synthetic */ l0(x4.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new x4.a() : aVar);
    }
}
