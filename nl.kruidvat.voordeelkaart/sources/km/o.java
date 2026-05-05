package km;

import java.util.List;

/* JADX INFO: compiled from: TextKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends g<om.b> {

    /* JADX INFO: compiled from: TextKeyframeAnimation.java */
    class a extends wm.c<om.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ wm.b f44936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ wm.c f44937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ om.b f44938f;

        a(wm.b bVar, wm.c cVar, om.b bVar2) {
            this.f44936d = bVar;
            this.f44937e = cVar;
            this.f44938f = bVar2;
        }

        @Override // wm.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public om.b a(wm.b<om.b> bVar) {
            this.f44936d.h(bVar.f(), bVar.a(), bVar.g().f58256a, bVar.b().f58256a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.f44937e.a(this.f44936d);
            om.b bVarB = bVar.c() == 1.0f ? bVar.b() : bVar.g();
            this.f44938f.a(str, bVarB.f58257b, bVarB.f58258c, bVarB.f58259d, bVarB.f58260e, bVarB.f58261f, bVarB.f58262g, bVarB.f58263h, bVarB.f58264i, bVarB.f58265j, bVarB.f58266k, bVarB.f58267l, bVarB.f58268m);
            return this.f44938f;
        }
    }

    public o(List<wm.a<om.b>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
    public om.b i(wm.a<om.b> aVar, float f11) {
        om.b bVar;
        wm.c<A> cVar = this.f44892e;
        if (cVar == 0) {
            return (f11 != 1.0f || (bVar = aVar.f84320c) == null) ? aVar.f84319b : bVar;
        }
        float f12 = aVar.f84324g;
        Float f13 = aVar.f84325h;
        float fFloatValue = f13 == null ? Float.MAX_VALUE : f13.floatValue();
        om.b bVar2 = aVar.f84319b;
        om.b bVar3 = bVar2;
        om.b bVar4 = aVar.f84320c;
        return (om.b) cVar.b(f12, fFloatValue, bVar3, bVar4 == null ? bVar2 : bVar4, f11, d(), f());
    }

    public void s(wm.c<String> cVar) {
        super.o(new a(new wm.b(), cVar, new om.b()));
    }
}
