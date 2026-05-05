package km;

import java.util.List;

/* JADX INFO: compiled from: ColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends g<Integer> {
    public b(List<wm.a<Integer>> list) {
        super(list);
    }

    public int r() {
        return s(b(), d());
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
    public int s(wm.a<Integer> aVar, float f11) {
        float f12;
        Float f13;
        if (aVar.f84319b == null || aVar.f84320c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        wm.c<A> cVar = this.f44892e;
        if (cVar == 0 || (f13 = aVar.f84325h) == null) {
            f12 = f11;
        } else {
            f12 = f11;
            Integer num = (Integer) cVar.b(aVar.f84324g, f13.floatValue(), aVar.f84319b, aVar.f84320c, f12, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return vm.c.c(vm.j.b(f12, 0.0f, 1.0f), aVar.f84319b.intValue(), aVar.f84320c.intValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // km.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer i(wm.a<Integer> aVar, float f11) {
        return Integer.valueOf(s(aVar, f11));
    }
}
