package km;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends g<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f44918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f44919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f44920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PathMeasure f44921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i f44922m;

    public j(List<? extends wm.a<PointF>> list) {
        super(list);
        this.f44918i = new PointF();
        this.f44919j = new float[2];
        this.f44920k = new float[2];
        this.f44921l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // km.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF i(wm.a<PointF> aVar, float f11) {
        float f12;
        i iVar = (i) aVar;
        Path pathK = iVar.k();
        wm.c<A> cVar = this.f44892e;
        if (cVar == 0 || aVar.f84325h == null) {
            f12 = f11;
        } else {
            f12 = f11;
            PointF pointF = (PointF) cVar.b(iVar.f84324g, iVar.f84325h.floatValue(), (PointF) iVar.f84319b, (PointF) iVar.f84320c, e(), f12, f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathK == null) {
            return aVar.f84319b;
        }
        if (this.f44922m != iVar) {
            this.f44921l.setPath(pathK, false);
            this.f44922m = iVar;
        }
        float length = this.f44921l.getLength();
        float f13 = f12 * length;
        this.f44921l.getPosTan(f13, this.f44919j, this.f44920k);
        PointF pointF2 = this.f44918i;
        float[] fArr = this.f44919j;
        pointF2.set(fArr[0], fArr[1]);
        if (f13 < 0.0f) {
            PointF pointF3 = this.f44918i;
            float[] fArr2 = this.f44920k;
            pointF3.offset(fArr2[0] * f13, fArr2[1] * f13);
        } else if (f13 > length) {
            PointF pointF4 = this.f44918i;
            float[] fArr3 = this.f44920k;
            float f14 = f13 - length;
            pointF4.offset(fArr3[0] * f14, fArr3[1] * f14);
        }
        return this.f44918i;
    }
}
