package vj0;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import oj0.f;
import oj0.h;
import org.koin.core.error.DefinitionOverrideException;

/* JADX INFO: compiled from: InstanceRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\b2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b \u0010!J3\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020$H\u0000¢\u0006\u0004\b'\u0010(J5\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010)2\b\u0010%\u001a\u0004\u0018\u00010$2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b-\u0010.J=\u00100\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010)2\b\u0010%\u001a\u0004\u0018\u00010$2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"2\u0006\u0010&\u001a\u00020$2\u0006\u0010/\u001a\u00020+H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b4\u00105J\r\u00107\u001a\u000206¢\u0006\u0004\b7\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010;R(\u0010>\u001a\u0016\u0012\b\u0012\u00060\u001aj\u0002`\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010=R$\u0010?\u001a\u0012\u0012\u0004\u0012\u000206\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010=¨\u0006@"}, d2 = {"Lvj0/a;", "", "Ljj0/a;", "_koin", "<init>", "(Ljj0/a;)V", "Lqj0/a;", "module", "Ll30/j0;", "a", "(Lqj0/a;)V", "", "allowOverride", "e", "(Lqj0/a;Z)V", "", "Loj0/h;", "instances", "c", "(Ljava/util/Collection;)V", "", "modules", "f", "(Ljava/util/Set;Z)V", "b", "()V", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "Loj0/b;", "factory", "logWarning", "j", "(ZLjava/lang/String;Loj0/b;Z)V", "Lg40/d;", "clazz", "Luj0/a;", "qualifier", "scopeQualifier", "g", "(Lg40/d;Luj0/a;Luj0/a;)Loj0/b;", "T", "klass", "Loj0/d;", "context", "i", "(Luj0/a;Lg40/d;Loj0/d;)Ljava/lang/Object;", "instanceContext", "h", "(Luj0/a;Lg40/d;Luj0/a;Loj0/d;)Ljava/lang/Object;", "Lxj0/a;", "scope", "d", "(Lxj0/a;)V", "", "l", "()I", "Ljj0/a;", "get_koin", "()Ljj0/a;", "", "Ljava/util/Map;", "_instances", "eagerInstances", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jj0.a _koin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, oj0.b<?>> _instances;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, h<?>> eagerInstances;

    public a(jj0.a _koin) {
        s.i(_koin, "_koin");
        this._koin = _koin;
        ck0.b bVar = ck0.b.f13105a;
        this._instances = bVar.f();
        this.eagerInstances = bVar.f();
    }

    private final void a(qj0.a module) {
        for (h<?> hVar : module.a()) {
            this.eagerInstances.put(Integer.valueOf(hVar.c().hashCode()), hVar);
        }
    }

    private final void c(Collection<? extends h<?>> instances) {
        oj0.d dVar = new oj0.d(this._koin.getLogger(), this._koin.getScopeRegistry().getRootScope(), o0.c(oj0.c.class), null, null, 24, null);
        Iterator<T> it = instances.iterator();
        while (it.hasNext()) {
            ((h) it.next()).b(dVar);
        }
    }

    private final void e(qj0.a module, boolean allowOverride) throws DefinitionOverrideException {
        for (Map.Entry<String, oj0.b<?>> entry : module.c().entrySet()) {
            k(this, allowOverride, entry.getKey(), entry.getValue(), false, 8, null);
        }
    }

    public static /* synthetic */ void k(a aVar, boolean z11, String str, oj0.b bVar, boolean z12, int i11, Object obj) throws DefinitionOverrideException {
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        aVar.j(z11, str, bVar, z12);
    }

    public final void b() {
        h[] hVarArr = (h[]) this.eagerInstances.values().toArray(new h[0]);
        ArrayList arrayListG = u.g(Arrays.copyOf(hVarArr, hVarArr.length));
        this.eagerInstances.clear();
        c(arrayListG);
    }

    public final void d(xj0.a scope) {
        s.i(scope, "scope");
        oj0.b[] bVarArr = (oj0.b[]) this._instances.values().toArray(new oj0.b[0]);
        ArrayList arrayList = new ArrayList();
        for (oj0.b bVar : bVarArr) {
            if (bVar instanceof f) {
                arrayList.add(bVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((f) it.next()).e(scope);
        }
    }

    public final void f(Set<qj0.a> modules, boolean allowOverride) {
        s.i(modules, "modules");
        for (qj0.a aVar : modules) {
            e(aVar, allowOverride);
            a(aVar);
        }
    }

    public final oj0.b<?> g(g40.d<?> clazz, uj0.a qualifier, uj0.a scopeQualifier) {
        String value;
        s.i(clazz, "clazz");
        s.i(scopeQualifier, "scopeQualifier");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ak0.a.a(clazz));
        sb2.append(':');
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(':');
        sb2.append(scopeQualifier);
        return this._instances.get(sb2.toString());
    }

    public final <T> T h(uj0.a qualifier, g40.d<?> clazz, uj0.a scopeQualifier, oj0.d instanceContext) {
        s.i(clazz, "clazz");
        s.i(scopeQualifier, "scopeQualifier");
        s.i(instanceContext, "instanceContext");
        oj0.b<?> bVarG = g(clazz, qualifier, scopeQualifier);
        T t11 = bVarG != null ? (T) bVarG.b(instanceContext) : null;
        if (t11 == null) {
            return null;
        }
        return t11;
    }

    public final <T> T i(uj0.a qualifier, g40.d<?> klass, oj0.d context) {
        s.i(klass, "klass");
        s.i(context, "context");
        uj0.d scopeArchetype = context.getScope().getScopeArchetype();
        if (scopeArchetype == null) {
            return null;
        }
        context.i(scopeArchetype);
        return (T) h(qualifier, klass, scopeArchetype, context);
    }

    public final void j(boolean allowOverride, String mapping, oj0.b<?> factory, boolean logWarning) throws DefinitionOverrideException {
        Object next;
        s.i(mapping, "mapping");
        s.i(factory, "factory");
        if (this._instances.get(mapping) != null) {
            if (!allowOverride) {
                qj0.b.b(factory, mapping);
            } else if (logWarning) {
                this._koin.getLogger().g("(+) override index '" + mapping + "' -> '" + factory.c() + '\'');
                Iterator<T> it = this.eagerInstances.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (s.e(((h) next).c(), factory.c())) {
                            break;
                        }
                    }
                }
                if (((h) next) != null) {
                    this.eagerInstances.remove(Integer.valueOf(factory.c().hashCode()));
                }
            }
        }
        this._koin.getLogger().a("(+) index '" + mapping + "' -> '" + factory.c() + '\'');
        this._instances.put(mapping, factory);
    }

    public final int l() {
        return this._instances.size();
    }
}
