package qj0;

import ck0.c;
import com.adyen.threeds2.R;
import g40.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import oj0.h;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010%\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$RZ\u0010.\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0&j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f`'2\u001e\u0010(\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0&j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f`'8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b\u001b\u0010+\"\u0004\b,\u0010-RL\u00105\u001a.\u0012\b\u0012\u00060\u000fj\u0002`\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060/j\u0016\u0012\b\u0012\u00060\u000fj\u0002`\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006`08\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b4\u0010 \u001a\u0004\b)\u00103R0\u00108\u001a\u0012\u0012\u0004\u0012\u0002060&j\b\u0012\u0004\u0012\u000206`'8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010*\u0012\u0004\b7\u0010 \u001a\u0004\b1\u0010+R&\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0000098\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010:\u0012\u0004\b<\u0010 \u001a\u0004\b!\u0010;¨\u0006>"}, d2 = {"Lqj0/a;", "", "", "_createdAtStart", "<init>", "(Z)V", "Loj0/b;", "instanceFactory", "Ll30/j0;", "f", "(Loj0/b;)V", "g", "Loj0/h;", "h", "(Loj0/h;)V", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "factory", "i", "(Ljava/lang/String;Loj0/b;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "e", "()Z", "get_createdAtStart$annotations", "()V", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "value", "c", "Ljava/util/LinkedHashSet;", "()Ljava/util/LinkedHashSet;", "setEagerInstances$koin_core", "(Ljava/util/LinkedHashSet;)V", "eagerInstances", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "d", "Ljava/util/LinkedHashMap;", "()Ljava/util/LinkedHashMap;", "getMappings$annotations", "mappings", "Luj0/a;", "getScopes$annotations", "scopes", "", "Ljava/util/List;", "()Ljava/util/List;", "getIncludedModules$annotations", "includedModules", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean _createdAtStart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private LinkedHashSet<h<?>> eagerInstances;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashMap<String, oj0.b<?>> mappings;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashSet<uj0.a> scopes;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<a> includedModules;

    public a() {
        this(false, 1, null);
    }

    public final LinkedHashSet<h<?>> a() {
        return this.eagerInstances;
    }

    public final List<a> b() {
        return this.includedModules;
    }

    public final LinkedHashMap<String, oj0.b<?>> c() {
        return this.mappings;
    }

    public final LinkedHashSet<uj0.a> d() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean get_createdAtStart() {
        return this._createdAtStart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof a) {
            return s.e(this.id, ((a) other).id);
        }
        return false;
    }

    public final void f(oj0.b<?> instanceFactory) {
        String value;
        s.i(instanceFactory, "instanceFactory");
        mj0.b<?> bVarC = instanceFactory.c();
        d<?> dVarD = bVarC.d();
        uj0.a qualifier = bVarC.getQualifier();
        uj0.a scopeQualifier = bVarC.getScopeQualifier();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ak0.a.a(dVarD));
        sb2.append(':');
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(':');
        sb2.append(scopeQualifier);
        i(sb2.toString(), instanceFactory);
    }

    public final void g(oj0.b<?> instanceFactory) {
        String value;
        s.i(instanceFactory, "instanceFactory");
        mj0.b<?> bVarC = instanceFactory.c();
        Iterator<T> it = bVarC.g().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            uj0.a qualifier = bVarC.getQualifier();
            uj0.a scopeQualifier = bVarC.getScopeQualifier();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ak0.a.a(dVar));
            sb2.append(':');
            if (qualifier == null || (value = qualifier.getValue()) == null) {
                value = "";
            }
            sb2.append(value);
            sb2.append(':');
            sb2.append(scopeQualifier);
            i(sb2.toString(), instanceFactory);
        }
    }

    public final void h(h<?> instanceFactory) {
        s.i(instanceFactory, "instanceFactory");
        this.eagerInstances.add(instanceFactory);
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public final void i(String mapping, oj0.b<?> factory) {
        s.i(mapping, "mapping");
        s.i(factory, "factory");
        this.mappings.put(mapping, factory);
    }

    public a(boolean z11) {
        this._createdAtStart = z11;
        this.id = c.a(ck0.b.f13105a);
        this.eagerInstances = new LinkedHashSet<>();
        this.mappings = new LinkedHashMap<>();
        this.scopes = new LinkedHashSet<>();
        this.includedModules = new ArrayList();
    }

    public /* synthetic */ a(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11);
    }
}
