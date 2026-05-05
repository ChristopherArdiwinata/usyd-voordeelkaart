package z40;

import a50.n;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import o50.t;
import q50.h;
import q50.j;

/* JADX INFO: compiled from: Readers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q50.d f91938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f91939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f91940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f91941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f91942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Object> f91943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Integer> f91944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<n> f91945h;

    public e(q50.d strings, h types, j versionRequirements, boolean z11, e eVar, List<? extends Object> contextExtensions) {
        s.i(strings, "strings");
        s.i(types, "types");
        s.i(versionRequirements, "versionRequirements");
        s.i(contextExtensions, "contextExtensions");
        this.f91938a = strings;
        this.f91939b = types;
        this.f91940c = versionRequirements;
        this.f91941d = z11;
        this.f91942e = eVar;
        this.f91943f = contextExtensions;
        this.f91944g = new LinkedHashMap();
        this.f91945h = n.f856a.c();
    }

    public final String a(int i11) {
        return f.a(this.f91938a, i11);
    }

    public final String b(int i11) {
        return this.f91938a.getString(i11);
    }

    public final List<n> c() {
        return this.f91945h;
    }

    public final boolean d() {
        return this.f91941d;
    }

    public final q50.d e() {
        return this.f91938a;
    }

    public final Integer f(int i11) {
        Integer num = this.f91944g.get(Integer.valueOf(i11));
        if (num != null) {
            return num;
        }
        e eVar = this.f91942e;
        if (eVar != null) {
            return eVar.f(i11);
        }
        return null;
    }

    public final h g() {
        return this.f91939b;
    }

    public final j h() {
        return this.f91940c;
    }

    public final e i(List<t> typeParameters) {
        s.i(typeParameters, "typeParameters");
        e eVar = new e(this.f91938a, this.f91939b, this.f91940c, this.f91941d, this, this.f91943f);
        for (t tVar : typeParameters) {
            eVar.f91944g.put(Integer.valueOf(tVar.J()), Integer.valueOf(tVar.I()));
        }
        return eVar;
    }

    public /* synthetic */ e(q50.d dVar, h hVar, j jVar, boolean z11, e eVar, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, hVar, jVar, z11, (i11 & 16) != 0 ? null : eVar, (i11 & 32) != 0 ? u.n() : list);
    }
}
