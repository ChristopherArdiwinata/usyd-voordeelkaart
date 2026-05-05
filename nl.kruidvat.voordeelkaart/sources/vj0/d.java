package vj0;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.koin.core.error.ScopeAlreadyCreatedException;

/* JADX INFO: compiled from: ScopeRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0014\u001a\u00020\u00132\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\b2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R$\u0010&\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R \u0010,\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010'\u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lvj0/d;", "", "Ljj0/a;", "_koin", "<init>", "(Ljj0/a;)V", "Lqj0/a;", "module", "Ll30/j0;", "f", "(Lqj0/a;)V", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "Luj0/a;", "qualifier", "source", "Luj0/d;", "scopeArchetype", "Lxj0/a;", "b", "(Ljava/lang/String;Luj0/a;Ljava/lang/Object;Luj0/d;)Lxj0/a;", "c", "(Ljava/lang/String;)V", "scope", "d", "(Lxj0/a;)V", "", "modules", "g", "(Ljava/util/Set;)V", "a", "Ljj0/a;", "", "Ljava/util/Set;", "_scopeDefinitions", "", "Ljava/util/Map;", "_scopes", "Lxj0/a;", "e", "()Lxj0/a;", "getRootScope$annotations", "()V", "rootScope", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final uj0.c f81181f = uj0.b.a("_root_");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jj0.a _koin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Set<uj0.a> _scopeDefinitions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, xj0.a> _scopes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final xj0.a rootScope;

    /* JADX INFO: renamed from: vj0.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScopeRegistry.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lvj0/d$a;", "", "<init>", "()V", "Luj0/c;", "rootScopeQualifier", "Luj0/c;", "a", "()Luj0/c;", "getRootScopeQualifier$annotations", "", "ROOT_SCOPE_ID", "Ljava/lang/String;", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final uj0.c a() {
            return d.f81181f;
        }

        private Companion() {
        }
    }

    public d(jj0.a _koin) {
        s.i(_koin, "_koin");
        this._koin = _koin;
        ck0.b bVar = ck0.b.f13105a;
        Set<uj0.a> setG = bVar.g();
        this._scopeDefinitions = setG;
        Map<String, xj0.a> mapF = bVar.f();
        this._scopes = mapF;
        xj0.a aVar = new xj0.a(f81181f, "_root_", true, null, _koin, 8, null);
        this.rootScope = aVar;
        setG.add(aVar.getScopeQualifier());
        mapF.put(aVar.getId(), aVar);
    }

    private final void f(qj0.a module) {
        this._scopeDefinitions.addAll(module.d());
    }

    public final xj0.a b(String scopeId, uj0.a qualifier, Object source, uj0.d scopeArchetype) throws ScopeAlreadyCreatedException {
        s.i(scopeId, "scopeId");
        s.i(qualifier, "qualifier");
        this._koin.getLogger().a("| (+) Scope - id:'" + scopeId + "' q:'" + qualifier + '\'');
        if (!this._scopeDefinitions.contains(qualifier)) {
            this._koin.getLogger().a("| Scope '" + qualifier + "' not defined. Creating it ...");
            this._scopeDefinitions.add(qualifier);
        }
        if (this._scopes.containsKey(scopeId)) {
            throw new ScopeAlreadyCreatedException("Scope with id '" + scopeId + "' is already created");
        }
        xj0.a aVar = new xj0.a(qualifier, scopeId, false, scopeArchetype, this._koin, 4, null);
        if (source != null) {
            this._koin.getLogger().a("|- Scope source set id:'" + scopeId + "' -> " + source);
            aVar.t(source);
        }
        aVar.o(this.rootScope);
        this._scopes.put(scopeId, aVar);
        return aVar;
    }

    public final void c(String scopeId) {
        s.i(scopeId, "scopeId");
        xj0.a aVar = this._scopes.get(scopeId);
        if (aVar != null) {
            d(aVar);
        }
    }

    public final void d(xj0.a scope) {
        s.i(scope, "scope");
        this._koin.getInstanceRegistry().d(scope);
        this._scopes.remove(scope.getId());
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final xj0.a getRootScope() {
        return this.rootScope;
    }

    public final void g(Set<qj0.a> modules) {
        s.i(modules, "modules");
        Iterator<T> it = modules.iterator();
        while (it.hasNext()) {
            f((qj0.a) it.next());
        }
    }
}
