package km;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends a<qm.o, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final qm.o f44925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f44926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f44927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Path f44928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<jm.s> f44929m;

    public m(List<wm.a<qm.o>> list) {
        super(list);
        this.f44925i = new qm.o();
        this.f44926j = new Path();
    }

    @Override // km.a
    protected boolean p() {
        List<jm.s> list = this.f44929m;
        return (list == null || list.isEmpty()) ? false : true;
    }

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
    public Path i(wm.a<qm.o> aVar, float f11) {
        qm.o oVar = aVar.f84319b;
        qm.o oVar2 = aVar.f84320c;
        this.f44925i.c(oVar, oVar2 == null ? oVar : oVar2, f11);
        qm.o oVarI = this.f44925i;
        List<jm.s> list = this.f44929m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oVarI = this.f44929m.get(size).i(oVarI);
            }
        }
        vm.j.h(oVarI, this.f44926j);
        if (this.f44892e == null) {
            return this.f44926j;
        }
        if (this.f44927k == null) {
            this.f44927k = new Path();
            this.f44928l = new Path();
        }
        vm.j.h(oVar, this.f44927k);
        if (oVar2 != null) {
            vm.j.h(oVar2, this.f44928l);
        }
        wm.c<A> cVar = this.f44892e;
        float f12 = aVar.f84324g;
        float fFloatValue = aVar.f84325h.floatValue();
        Path path = this.f44927k;
        return (Path) cVar.b(f12, fFloatValue, path, oVar2 == null ? path : this.f44928l, f11, e(), f());
    }

    public void s(List<jm.s> list) {
        this.f44929m = list;
    }
}
