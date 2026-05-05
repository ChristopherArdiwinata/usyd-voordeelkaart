package a5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import v4.j1;
import v4.q3;
import v4.t3;
import v4.w0;
import v4.x0;
import x4.Stroke;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010#\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\u00020,2\u0006\u0010\r\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R*\u0010;\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001e\u001a\u0004\b9\u0010 \"\u0004\b:\u0010\"R.\u0010=\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b4\u0010\u0018\"\u0004\b<\u0010\u001aR*\u0010A\u001a\u00020>2\u0006\u0010\r\u001a\u00020>8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010.\u001a\u0004\b?\u00100\"\u0004\b@\u00102R*\u0010E\u001a\u00020B2\u0006\u0010\r\u001a\u00020B8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\bC\u00100\"\u0004\bD\u00102R*\u0010H\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\bF\u0010 \"\u0004\bG\u0010\"R*\u0010K\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010\"R*\u0010N\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001e\u001a\u0004\bL\u0010 \"\u0004\bM\u0010\"R*\u0010Q\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001e\u001a\u0004\bO\u0010 \"\u0004\bP\u0010\"R\u0016\u0010T\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010SR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010SR\u0016\u0010V\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010SR\u0018\u0010Y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010[R\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010[R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010`\u001a\u0004\b-\u0010aR\u0014\u0010d\u001a\u00020Z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010c¨\u0006e"}, d2 = {"La5/g;", "La5/l;", "<init>", "()V", "Ll30/j0;", "w", "x", "Lx4/f;", "a", "(Lx4/f;)V", "", "toString", "()Ljava/lang/String;", "value", "b", "Ljava/lang/String;", "getName", "k", "(Ljava/lang/String;)V", "name", "Lv4/j1;", "c", "Lv4/j1;", "e", "()Lv4/j1;", "i", "(Lv4/j1;)V", "fill", "", "d", "F", "getFillAlpha", "()F", "j", "(F)V", "fillAlpha", "", "La5/h;", "Ljava/util/List;", "getPathData", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "pathData", "Lv4/s3;", "f", "I", "getPathFillType-Rg-k1Os", "()I", "m", "(I)V", "pathFillType", "g", "getStrokeAlpha", "o", "strokeAlpha", "h", "getStrokeLineWidth", "s", "strokeLineWidth", "n", "stroke", "Lv4/h4;", "getStrokeLineCap-KaPHkGw", "p", "strokeLineCap", "Lv4/i4;", "getStrokeLineJoin-LxFBmk8", "q", "strokeLineJoin", "getStrokeLineMiter", "r", "strokeLineMiter", "getTrimPathStart", "v", "trimPathStart", "getTrimPathEnd", "t", "trimPathEnd", "getTrimPathOffset", "u", "trimPathOffset", "", "Z", "isPathDirty", "isStrokeDirty", "isTrimPathDirty", "Lx4/k;", "Lx4/k;", "strokeStyle", "Lv4/q3;", "Lv4/q3;", "path", "renderPath", "_tmpPath", "Lv4/t3;", "Ll30/m;", "()Lv4/t3;", "pathMeasure", "()Lv4/q3;", "tmpPath", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j1 fill;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float fillAlpha;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<? extends h> pathData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int pathFillType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float strokeAlpha;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float strokeLineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private j1 stroke;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int strokeLineCap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int strokeLineJoin;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float strokeLineMiter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float trimPathStart;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float trimPathEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float trimPathOffset;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isPathDirty;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isStrokeDirty;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isTrimPathDirty;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Stroke strokeStyle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final q3 path;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private q3 renderPath;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private q3 _tmpPath;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final l30.m pathMeasure;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv4/t3;", "a", "()Lv4/t3;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<t3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f735b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t3 invoke() {
            return w0.a();
        }
    }

    public g() {
        super(null);
        this.name = "";
        this.fillAlpha = 1.0f;
        this.pathData = o.d();
        this.pathFillType = o.a();
        this.strokeAlpha = 1.0f;
        this.strokeLineCap = o.b();
        this.strokeLineJoin = o.c();
        this.strokeLineMiter = 4.0f;
        this.trimPathEnd = 1.0f;
        this.isPathDirty = true;
        this.isStrokeDirty = true;
        q3 q3VarA = x0.a();
        this.path = q3VarA;
        this.renderPath = q3VarA;
        this.pathMeasure = l30.n.a(l30.q.NONE, a.f735b);
    }

    private final t3 f() {
        return (t3) this.pathMeasure.getValue();
    }

    private final q3 h() {
        q3 q3Var = this._tmpPath;
        if (q3Var != null) {
            return q3Var;
        }
        q3 q3VarA = x0.a();
        this._tmpPath = q3VarA;
        return q3VarA;
    }

    private final void w() {
        k.c(this.pathData, this.path);
        x();
    }

    private final void x() {
        if (this.trimPathStart == 0.0f && this.trimPathEnd == 1.0f) {
            this.renderPath = this.path;
            return;
        }
        if (kotlin.jvm.internal.s.e(this.renderPath, this.path)) {
            this.renderPath = x0.a();
        } else {
            int iV = this.renderPath.v();
            this.renderPath.n();
            this.renderPath.j(iV);
        }
        f().b(this.path, false);
        float length = f().getLength();
        float f11 = this.trimPathStart;
        float f12 = this.trimPathOffset;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.trimPathEnd + f12) % 1.0f) * length;
        if (f13 <= f14) {
            f().a(f13, f14, this.renderPath, true);
            return;
        }
        q3 q3VarH = h();
        q3VarH.reset();
        f().a(f13, length, q3VarH, true);
        q3.w(this.renderPath, q3VarH, 0L, 2, null);
        q3VarH.reset();
        f().a(0.0f, f14, q3VarH, true);
        q3.w(this.renderPath, q3VarH, 0L, 2, null);
    }

    @Override // a5.l
    public void a(x4.f fVar) {
        Stroke stroke;
        if (this.isPathDirty) {
            w();
        } else if (this.isTrimPathDirty) {
            x();
        }
        this.isPathDirty = false;
        this.isTrimPathDirty = false;
        j1 j1Var = this.fill;
        if (j1Var != null) {
            x4.f.F1(fVar, this.renderPath, j1Var, this.fillAlpha, null, null, 0, 56, null);
        }
        j1 j1Var2 = this.stroke;
        if (j1Var2 != null) {
            Stroke stroke2 = this.strokeStyle;
            if (this.isStrokeDirty || stroke2 == null) {
                Stroke stroke3 = new Stroke(this.strokeLineWidth, this.strokeLineMiter, this.strokeLineCap, this.strokeLineJoin, null, 16, null);
                this.strokeStyle = stroke3;
                this.isStrokeDirty = false;
                stroke = stroke3;
            } else {
                stroke = stroke2;
            }
            x4.f.F1(fVar, this.renderPath, j1Var2, this.strokeAlpha, stroke, null, 0, 48, null);
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final j1 getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final j1 getStroke() {
        return this.stroke;
    }

    public final void i(j1 j1Var) {
        this.fill = j1Var;
        c();
    }

    public final void j(float f11) {
        this.fillAlpha = f11;
        c();
    }

    public final void k(String str) {
        this.name = str;
        c();
    }

    public final void l(List<? extends h> list) {
        this.pathData = list;
        this.isPathDirty = true;
        c();
    }

    public final void m(int i11) {
        this.pathFillType = i11;
        this.renderPath.j(i11);
        c();
    }

    public final void n(j1 j1Var) {
        this.stroke = j1Var;
        c();
    }

    public final void o(float f11) {
        this.strokeAlpha = f11;
        c();
    }

    public final void p(int i11) {
        this.strokeLineCap = i11;
        this.isStrokeDirty = true;
        c();
    }

    public final void q(int i11) {
        this.strokeLineJoin = i11;
        this.isStrokeDirty = true;
        c();
    }

    public final void r(float f11) {
        this.strokeLineMiter = f11;
        this.isStrokeDirty = true;
        c();
    }

    public final void s(float f11) {
        this.strokeLineWidth = f11;
        this.isStrokeDirty = true;
        c();
    }

    public final void t(float f11) {
        this.trimPathEnd = f11;
        this.isTrimPathDirty = true;
        c();
    }

    public String toString() {
        return this.path.toString();
    }

    public final void u(float f11) {
        this.trimPathOffset = f11;
        this.isTrimPathDirty = true;
        c();
    }

    public final void v(float f11) {
        this.trimPathStart = f11;
        this.isTrimPathDirty = true;
        c();
    }
}
