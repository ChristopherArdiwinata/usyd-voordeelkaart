package a5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import v4.SolidColor;
import v4.j1;
import v4.k3;
import v4.q3;
import v4.r1;
import v4.x0;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u001d\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u00101\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R6\u00109\u001a\b\u0012\u0004\u0012\u000203022\f\u0010'\u001a\b\u0012\u0004\u0012\u000203028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010$\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010:\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010?8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010@\u001a\u0004\b\u001f\u0010A\"\u0004\b(\u0010BR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010@R*\u0010I\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010E\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010HR*\u0010P\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010S\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR*\u0010V\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR*\u0010Y\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010K\u001a\u0004\bW\u0010M\"\u0004\bX\u0010OR*\u0010\\\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010K\u001a\u0004\bZ\u0010M\"\u0004\b[\u0010OR*\u0010_\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010K\u001a\u0004\b]\u0010M\"\u0004\b^\u0010OR*\u0010b\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010K\u001a\u0004\b`\u0010M\"\u0004\ba\u0010OR\u0016\u0010c\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010)R\u0014\u0010d\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010+R\u0011\u0010f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b4\u0010e¨\u0006g"}, d2 = {"La5/c;", "La5/l;", "<init>", "()V", "Lv4/j1;", "brush", "Ll30/j0;", "l", "(Lv4/j1;)V", "Lv4/r1;", "color", "m", "(J)V", "node", "n", "(La5/l;)V", "k", "x", "y", "", "index", "instance", "i", "(ILa5/l;)V", "Lx4/f;", "a", "(Lx4/f;)V", "", "toString", "()Ljava/lang/String;", "Lv4/k3;", "b", "[F", "groupMatrix", "", "c", "Ljava/util/List;", "children", "", "value", "d", "Z", "j", "()Z", "isTintable", "e", "J", "g", "()J", "tintColor", "", "La5/h;", "f", "getClipPathData", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "clipPathData", "isClipPathDirty", "Lv4/q3;", "h", "Lv4/q3;", "clipPath", "Lkotlin/Function1;", "Lz30/l;", "()Lz30/l;", "(Lz30/l;)V", "invalidateListener", "wrappedListener", "Ljava/lang/String;", "getName", "p", "(Ljava/lang/String;)V", "name", "", "F", "getRotation", "()F", "s", "(F)V", "rotation", "getPivotX", "q", "pivotX", "getPivotY", "r", "pivotY", "getScaleX", "t", "scaleX", "getScaleY", "u", "scaleY", "getTranslationX", "v", "translationX", "getTranslationY", "w", "translationY", "isMatrixDirty", "willClipPath", "()I", "numChildren", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float[] groupMatrix;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<l> children;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isTintable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long tintColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends h> clipPathData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isClipPathDirty;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private q3 clipPath;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l, j0> invalidateListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final z30.l<l, j0> wrappedListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rotation;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float pivotX;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float pivotY;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isMatrixDirty;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La5/l;", "node", "Ll30/j0;", "a", "(La5/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.l<l, j0> {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            c.this.n(lVar);
            z30.l<l, j0> lVarB = c.this.b();
            if (lVarB != null) {
                lVarB.invoke(lVar);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(l lVar) {
            a(lVar);
            return j0.f45804a;
        }
    }

    public c() {
        super(null);
        this.children = new ArrayList();
        this.isTintable = true;
        this.tintColor = r1.INSTANCE.h();
        this.clipPathData = o.d();
        this.isClipPathDirty = true;
        this.wrappedListener = new a();
        this.name = "";
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMatrixDirty = true;
    }

    private final boolean h() {
        return !this.clipPathData.isEmpty();
    }

    private final void k() {
        this.isTintable = false;
        this.tintColor = r1.INSTANCE.h();
    }

    private final void l(j1 brush) {
        if (this.isTintable && brush != null) {
            if (brush instanceof SolidColor) {
                m(((SolidColor) brush).getValue());
            } else {
                k();
            }
        }
    }

    private final void m(long color) {
        if (this.isTintable && color != 16) {
            long j11 = this.tintColor;
            if (j11 == 16) {
                this.tintColor = color;
            } else {
                if (o.e(j11, color)) {
                    return;
                }
                k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(l node) {
        if (node instanceof g) {
            g gVar = (g) node;
            l(gVar.getFill());
            l(gVar.getStroke());
        } else if (node instanceof c) {
            c cVar = (c) node;
            if (cVar.isTintable && this.isTintable) {
                m(cVar.tintColor);
            } else {
                k();
            }
        }
    }

    private final void x() {
        if (h()) {
            q3 q3VarA = this.clipPath;
            if (q3VarA == null) {
                q3VarA = x0.a();
                this.clipPath = q3VarA;
            }
            k.c(this.clipPathData, q3VarA);
        }
    }

    private final void y() {
        float[] fArrC = this.groupMatrix;
        if (fArrC == null) {
            fArrC = k3.c(null, 1, null);
            this.groupMatrix = fArrC;
        } else {
            k3.i(fArrC);
        }
        float[] fArr = fArrC;
        k3.r(fArr, this.pivotX + this.translationX, this.pivotY + this.translationY, 0.0f, 4, null);
        k3.m(fArr, this.rotation);
        k3.n(fArr, this.scaleX, this.scaleY, 1.0f);
        k3.r(fArr, -this.pivotX, -this.pivotY, 0.0f, 4, null);
    }

    @Override // a5.l
    public void a(x4.f fVar) {
        if (this.isMatrixDirty) {
            y();
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            x();
            this.isClipPathDirty = false;
        }
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            x4.h transform = drawContext.getTransform();
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                transform.b(k3.a(fArr).getValues());
            }
            q3 q3Var = this.clipPath;
            if (h() && q3Var != null) {
                x4.h.k(transform, q3Var, 0, 2, null);
            }
            List<l> list = this.children;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                list.get(i11).a(fVar);
            }
            drawContext.e().n();
            drawContext.g(jA);
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA);
            throw th2;
        }
    }

    @Override // a5.l
    public z30.l<l, j0> b() {
        return this.invalidateListener;
    }

    @Override // a5.l
    public void d(z30.l<? super l, j0> lVar) {
        this.invalidateListener = lVar;
    }

    public final int f() {
        return this.children.size();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTintColor() {
        return this.tintColor;
    }

    public final void i(int index, l instance) {
        if (index < f()) {
            this.children.set(index, instance);
        } else {
            this.children.add(instance);
        }
        n(instance);
        instance.d(this.wrappedListener);
        c();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsTintable() {
        return this.isTintable;
    }

    public final void o(List<? extends h> list) {
        this.clipPathData = list;
        this.isClipPathDirty = true;
        c();
    }

    public final void p(String str) {
        this.name = str;
        c();
    }

    public final void q(float f11) {
        this.pivotX = f11;
        this.isMatrixDirty = true;
        c();
    }

    public final void r(float f11) {
        this.pivotY = f11;
        this.isMatrixDirty = true;
        c();
    }

    public final void s(float f11) {
        this.rotation = f11;
        this.isMatrixDirty = true;
        c();
    }

    public final void t(float f11) {
        this.scaleX = f11;
        this.isMatrixDirty = true;
        c();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VGroup: ");
        sb2.append(this.name);
        List<l> list = this.children;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            l lVar = list.get(i11);
            sb2.append("\t");
            sb2.append(lVar.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public final void u(float f11) {
        this.scaleY = f11;
        this.isMatrixDirty = true;
        c();
    }

    public final void v(float f11) {
        this.translationX = f11;
        this.isMatrixDirty = true;
        c();
    }

    public final void w(float f11) {
        this.translationY = f11;
        this.isMatrixDirty = true;
        c();
    }
}
