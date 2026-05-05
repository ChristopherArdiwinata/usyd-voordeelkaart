package km;

import java.util.List;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends g<wm.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final wm.d f44924i;

    public l(List<wm.a<wm.d>> list) {
        super(list);
        this.f44924i = new wm.d();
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
    public wm.d i(wm.a<wm.d> aVar, float f11) {
        wm.d dVar;
        float f12;
        wm.d dVar2 = aVar.f84319b;
        if (dVar2 == null || (dVar = aVar.f84320c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        wm.d dVar3 = dVar2;
        wm.d dVar4 = dVar;
        wm.c<A> cVar = this.f44892e;
        if (cVar != 0) {
            f12 = f11;
            wm.d dVar5 = (wm.d) cVar.b(aVar.f84324g, aVar.f84325h.floatValue(), dVar3, dVar4, f12, e(), f());
            if (dVar5 != null) {
                return dVar5;
            }
        } else {
            f12 = f11;
        }
        this.f44924i.d(vm.j.i(dVar3.b(), dVar4.b(), f12), vm.j.i(dVar3.c(), dVar4.c(), f12));
        return this.f44924i;
    }
}
