package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import wo.g;

/* JADX INFO: compiled from: JsonNodeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends g<ro.m> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s f84491h = new s();

    /* JADX INFO: compiled from: JsonNodeDeserializer.java */
    static final class a extends g<dp.a> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected static final a f84492h = new a();

        protected a() {
            super(dp.a.class, Boolean.TRUE);
        }

        public static a i1() {
            return f84492h;
        }

        @Override // wo.g
        protected ro.l<?> T0(boolean z11, boolean z12) {
            return new a(this, z11, z12);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
        public dp.a e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            if (!gVar.k2()) {
                return (dp.a) gVar2.g0(dp.a.class, gVar);
            }
            dp.l lVarX = gVar2.X();
            dp.a aVarA = lVarX.a();
            V0(gVar, gVar2, lVarX, new g.a(), aVarA);
            return aVarA;
        }

        @Override // ro.l
        /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
        public dp.a f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.a aVar) throws IOException {
            if (!gVar.k2()) {
                return (dp.a) gVar2.g0(dp.a.class, gVar);
            }
            V0(gVar, gVar2, gVar2.X(), new g.a(), aVar);
            return aVar;
        }

        protected a(a aVar, boolean z11, boolean z12) {
            super(aVar, z11, z12);
        }
    }

    /* JADX INFO: compiled from: JsonNodeDeserializer.java */
    static final class b extends g<dp.q> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected static final b f84493h = new b();

        protected b() {
            super(dp.q.class, Boolean.TRUE);
        }

        public static b i1() {
            return f84493h;
        }

        @Override // wo.g
        protected ro.l<?> T0(boolean z11, boolean z12) {
            return new b(this, z11, z12);
        }

        @Override // ro.l
        /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
        public dp.q e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            dp.l lVarX = gVar2.X();
            if (!gVar.l2()) {
                return gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME) ? W0(gVar, gVar2, lVarX, new g.a()) : gVar.f2(com.fasterxml.jackson.core.i.END_OBJECT) ? lVarX.k() : (dp.q) gVar2.g0(dp.q.class, gVar);
            }
            dp.q qVarK = lVarX.k();
            V0(gVar, gVar2, lVarX, new g.a(), qVarK);
            return qVarK;
        }

        @Override // ro.l
        /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
        public dp.q f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, dp.q qVar) throws IOException {
            return (gVar.l2() || gVar.f2(com.fasterxml.jackson.core.i.FIELD_NAME)) ? (dp.q) f1(gVar, gVar2, qVar, new g.a()) : (dp.q) gVar2.g0(dp.q.class, gVar);
        }

        protected b(b bVar, boolean z11, boolean z12) {
            super(bVar, z11, z12);
        }
    }

    protected s() {
        super(ro.m.class, null);
    }

    public static ro.l<? extends ro.m> h1(Class<?> cls) {
        return cls == dp.q.class ? b.i1() : cls == dp.a.class ? a.i1() : f84491h;
    }

    @Override // wo.g
    protected ro.l<?> T0(boolean z11, boolean z12) {
        return new s(this, z11, z12);
    }

    @Override // wo.g, uo.i
    public /* bridge */ /* synthetic */ ro.l a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        return super.a(gVar, dVar);
    }

    @Override // ro.l, uo.r
    public Object b(ro.g gVar) {
        return null;
    }

    @Override // wo.g, wo.c0, ro.l
    public /* bridge */ /* synthetic */ Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return super.g(gVar, gVar2, eVar);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public ro.m e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        g.a aVar = new g.a();
        dp.l lVarX = gVar2.X();
        int iA = gVar.A();
        return iA != 1 ? iA != 2 ? iA != 3 ? iA != 5 ? U0(gVar, gVar2) : W0(gVar, gVar2, lVarX, aVar) : V0(gVar, gVar2, lVarX, aVar, lVarX.a()) : lVarX.k() : V0(gVar, gVar2, lVarX, aVar, lVarX.k());
    }

    @Override // ro.l, uo.r
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public ro.m d(ro.g gVar) {
        return gVar.X().d();
    }

    @Override // wo.g, ro.l
    public /* bridge */ /* synthetic */ boolean p() {
        return super.p();
    }

    @Override // wo.g, ro.l
    public /* bridge */ /* synthetic */ hp.g q() {
        return super.q();
    }

    @Override // wo.g, ro.l
    public Boolean r(ro.f fVar) {
        return this.f84388e;
    }

    protected s(s sVar, boolean z11, boolean z12) {
        super(sVar, z11, z12);
    }
}
