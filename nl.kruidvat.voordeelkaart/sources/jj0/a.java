package jj0;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import pj0.c;
import tj0.DefinitionParameters;
import vj0.d;
import y60.w;

/* JADX INFO: compiled from: Koin.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00062\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010%\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010)\u0012\u0004\b,\u0010\u0003\u001a\u0004\b*\u0010+R \u00102\u001a\u00020-8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010.\u0012\u0004\b1\u0010\u0003\u001a\u0004\b/\u00100R \u00108\u001a\u0002038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u00104\u0012\u0004\b7\u0010\u0003\u001a\u0004\b5\u00106R \u0010>\u001a\u0002098\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010:\u0012\u0004\b=\u0010\u0003\u001a\u0004\b;\u0010<R \u0010D\u001a\u00020?8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010@\u0012\u0004\bC\u0010\u0003\u001a\u0004\bA\u0010BR \u0010J\u001a\u00020E8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010F\u0012\u0004\bI\u0010\u0003\u001a\u0004\bG\u0010HR \u0010P\u001a\u00020K8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bO\u0010\u0003\u001a\u0004\bL\u0010N¨\u0006Q"}, d2 = {"Ljj0/a;", "", "<init>", "()V", "Lpj0/c;", "logger", "Ll30/j0;", "l", "(Lpj0/c;)V", "T", "Lg40/d;", "clazz", "Luj0/a;", "qualifier", "Lkotlin/Function0;", "Ltj0/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "d", "(Lg40/d;Luj0/a;Lz30/a;)Ljava/lang/Object;", "", "Lorg/koin/core/scope/ScopeID;", "scopeId", "source", "Luj0/d;", "scopeArchetype", "Lxj0/a;", "b", "(Ljava/lang/String;Luj0/a;Ljava/lang/Object;Luj0/d;)Lxj0/a;", "c", "(Ljava/lang/String;)V", "", "Lqj0/a;", "modules", "", "allowOverride", "createEagerInstances", "j", "(Ljava/util/List;ZZ)V", "a", "value", "Lpj0/c;", "f", "()Lpj0/c;", "getLogger$annotations", "Lwj0/a;", "Lwj0/a;", "h", "()Lwj0/a;", "getResolver$annotations", "resolver", "Lvj0/d;", "Lvj0/d;", "i", "()Lvj0/d;", "getScopeRegistry$annotations", "scopeRegistry", "Lvj0/a;", "Lvj0/a;", "e", "()Lvj0/a;", "getInstanceRegistry$annotations", "instanceRegistry", "Lvj0/c;", "Lvj0/c;", "getPropertyRegistry", "()Lvj0/c;", "getPropertyRegistry$annotations", "propertyRegistry", "Lnj0/a;", "Lnj0/a;", "getExtensionManager", "()Lnj0/a;", "getExtensionManager$annotations", "extensionManager", "Lvj0/b;", "g", "Lvj0/b;", "()Lvj0/b;", "getOptionRegistry$annotations", "optionRegistry", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c logger = new pj0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final wj0.a resolver = new wj0.a(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final d scopeRegistry = new d(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final vj0.a instanceRegistry = new vj0.a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final vj0.c propertyRegistry = new vj0.c(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final nj0.a extensionManager = new nj0.a(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final vj0.b optionRegistry = new vj0.b();

    public static /* synthetic */ void k(a aVar, List list, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        aVar.j(list, z11, z12);
    }

    public final void a() {
        this.logger.a("Create eager instances ...");
        long jB = w.a.f90095a.b();
        this.instanceRegistry.b();
        long jH = w.a.C1321a.h(jB);
        this.logger.a("Created eager instances in " + yj0.a.a(jH) + " ms");
    }

    public final xj0.a b(String scopeId, uj0.a qualifier, Object source, uj0.d scopeArchetype) {
        s.i(scopeId, "scopeId");
        s.i(qualifier, "qualifier");
        return this.scopeRegistry.b(scopeId, qualifier, source, scopeArchetype);
    }

    public final void c(String scopeId) {
        s.i(scopeId, "scopeId");
        this.scopeRegistry.c(scopeId);
    }

    public final <T> T d(g40.d<?> clazz, uj0.a qualifier, z30.a<? extends DefinitionParameters> parameters) {
        s.i(clazz, "clazz");
        return (T) this.scopeRegistry.getRootScope().b(clazz, qualifier, parameters);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final vj0.a getInstanceRegistry() {
        return this.instanceRegistry;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final c getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final vj0.b getOptionRegistry() {
        return this.optionRegistry;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final wj0.a getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final d getScopeRegistry() {
        return this.scopeRegistry;
    }

    public final void j(List<qj0.a> modules, boolean allowOverride, boolean createEagerInstances) {
        s.i(modules, "modules");
        Set<qj0.a> setA = qj0.b.a(modules);
        this.instanceRegistry.f(setA, allowOverride);
        this.scopeRegistry.g(setA);
        if (createEagerInstances) {
            a();
        }
    }

    public final void l(c logger) {
        s.i(logger, "logger");
        this.logger = logger;
    }
}
