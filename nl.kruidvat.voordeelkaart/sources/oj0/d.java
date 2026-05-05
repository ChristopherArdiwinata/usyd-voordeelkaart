package oj0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: ResolutionContext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0017\u0010$\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b\u0015\u0010#R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Loj0/d;", "", "Lpj0/c;", "logger", "Lxj0/a;", "scope", "Lg40/d;", "clazz", "Luj0/a;", "qualifier", "Ltj0/a;", "parameters", "<init>", "(Lpj0/c;Lxj0/a;Lg40/d;Luj0/a;Ltj0/a;)V", "s", "h", "(Lxj0/a;)Loj0/d;", "a", "Lpj0/c;", "c", "()Lpj0/c;", "b", "Lxj0/a;", "f", "()Lxj0/a;", "Lg40/d;", "()Lg40/d;", "d", "Luj0/a;", "e", "()Luj0/a;", "Ltj0/a;", "()Ltj0/a;", "", "Ljava/lang/String;", "()Ljava/lang/String;", "debugTag", "Luj0/d;", "g", "Luj0/d;", "()Luj0/d;", "i", "(Luj0/d;)V", "scopeArchetype", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pj0.c logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final xj0.a scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g40.d<?> clazz;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final uj0.a qualifier;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final DefinitionParameters parameters;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String debugTag;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private uj0.d scopeArchetype;

    public d(pj0.c logger, xj0.a scope, g40.d<?> clazz, uj0.a aVar, DefinitionParameters definitionParameters) {
        s.i(logger, "logger");
        s.i(scope, "scope");
        s.i(clazz, "clazz");
        this.logger = logger;
        this.scope = scope;
        this.clazz = clazz;
        this.qualifier = aVar;
        this.parameters = definitionParameters;
        this.debugTag = "t:'" + ak0.a.a(clazz) + "' - q:'" + aVar + '\'';
    }

    public final g40.d<?> a() {
        return this.clazz;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDebugTag() {
        return this.debugTag;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final pj0.c getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DefinitionParameters getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final uj0.a getQualifier() {
        return this.qualifier;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final xj0.a getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final uj0.d getScopeArchetype() {
        return this.scopeArchetype;
    }

    public final d h(xj0.a s11) {
        s.i(s11, "s");
        d dVar = new d(this.logger, s11, this.clazz, this.qualifier, this.parameters);
        dVar.scopeArchetype = s11.getScopeArchetype();
        return dVar;
    }

    public final void i(uj0.d dVar) {
        this.scopeArchetype = dVar;
    }

    public /* synthetic */ d(pj0.c cVar, xj0.a aVar, g40.d dVar, uj0.a aVar2, DefinitionParameters definitionParameters, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, aVar, dVar, (i11 & 8) != 0 ? null : aVar2, (i11 & 16) != 0 ? null : definitionParameters);
    }
}
