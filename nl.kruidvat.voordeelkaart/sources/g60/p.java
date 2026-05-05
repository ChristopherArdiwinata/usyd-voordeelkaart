package g60;

import java.util.List;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f31409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q50.d f31410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.m f31411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q50.h f31412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q50.j f31413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q50.a f31414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i60.s f31415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0 f31416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0 f31417i;

    public p(n components, q50.d nameResolver, p40.m containingDeclaration, q50.h typeTable, q50.j versionRequirementTable, q50.a metadataVersion, i60.s sVar, x0 x0Var, List<o50.t> typeParameters) {
        String strA;
        kotlin.jvm.internal.s.i(components, "components");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(typeParameters, "typeParameters");
        this.f31409a = components;
        this.f31410b = nameResolver;
        this.f31411c = containingDeclaration;
        this.f31412d = typeTable;
        this.f31413e = versionRequirementTable;
        this.f31414f = metadataVersion;
        this.f31415g = sVar;
        this.f31416h = new x0(this, x0Var, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (sVar == null || (strA = sVar.a()) == null) ? "[container not found]" : strA);
        this.f31417i = new l0(this);
    }

    public static /* synthetic */ p b(p pVar, p40.m mVar, List list, q50.d dVar, q50.h hVar, q50.j jVar, q50.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            dVar = pVar.f31410b;
        }
        q50.d dVar2 = dVar;
        if ((i11 & 8) != 0) {
            hVar = pVar.f31412d;
        }
        q50.h hVar2 = hVar;
        if ((i11 & 16) != 0) {
            jVar = pVar.f31413e;
        }
        q50.j jVar2 = jVar;
        if ((i11 & 32) != 0) {
            aVar = pVar.f31414f;
        }
        return pVar.a(mVar, list, dVar2, hVar2, jVar2, aVar);
    }

    public final p a(p40.m descriptor, List<o50.t> typeParameterProtos, q50.d nameResolver, q50.h typeTable, q50.j versionRequirementTable, q50.a metadataVersion) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        kotlin.jvm.internal.s.i(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        return new p(this.f31409a, nameResolver, descriptor, typeTable, q50.k.b(metadataVersion) ? versionRequirementTable : this.f31413e, metadataVersion, this.f31415g, this.f31416h, typeParameterProtos);
    }

    public final n c() {
        return this.f31409a;
    }

    public final i60.s d() {
        return this.f31415g;
    }

    public final p40.m e() {
        return this.f31411c;
    }

    public final l0 f() {
        return this.f31417i;
    }

    public final q50.d g() {
        return this.f31410b;
    }

    public final j60.n h() {
        return this.f31409a.u();
    }

    public final x0 i() {
        return this.f31416h;
    }

    public final q50.h j() {
        return this.f31412d;
    }

    public final q50.j k() {
        return this.f31413e;
    }
}
