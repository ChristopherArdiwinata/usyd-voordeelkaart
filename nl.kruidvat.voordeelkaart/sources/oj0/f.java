package oj0;

import com.adyen.threeds2.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import org.koin.core.error.MissingScopeValueException;
import z30.l;

/* JADX INFO: compiled from: ScopedInstanceFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R:\u0010\u001a\u001a&\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00028\u00000\u0014j\u0012\u0012\b\u0012\u00060\u0015j\u0002`\u0016\u0012\u0004\u0012\u00028\u0000`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Loj0/f;", "T", "Loj0/b;", "Loj0/d;", "context", "", "g", "(Loj0/d;)Z", "Lxj0/a;", "scope", "Ll30/j0;", "e", "(Lxj0/a;)V", "b", "(Loj0/d;)Ljava/lang/Object;", "c", "Z", "getHoldInstance", "()Z", "holdInstance", "Ljava/util/HashMap;", "", "Lorg/koin/core/scope/ScopeID;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "values", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f<T> extends b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean holdInstance;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private HashMap<String, T> values;

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(f fVar, d dVar) {
        if (!fVar.g(dVar) && fVar.holdInstance) {
            fVar.values.put(dVar.getScope().getId(), (T) super.a(dVar));
        }
        return j0.f45804a;
    }

    @Override // oj0.b
    public T b(final d context) throws MissingScopeValueException {
        s.i(context, "context");
        if (!s.e(context.getScope().getScopeQualifier(), c().getScopeQualifier()) && !s.e(context.getScopeArchetype(), c().getScopeQualifier())) {
            throw new IllegalStateException(("Wrong Scope qualifier: trying to open instance for " + context.getScope().getId() + " in " + c()).toString());
        }
        ck0.b.f13105a.h(this, new z30.a() { // from class: oj0.e
            @Override // z30.a
            public final Object invoke() {
                return f.f(this.f58144a, context);
            }
        });
        T t11 = this.values.get(context.getScope().getId());
        if (t11 != null) {
            return t11;
        }
        throw new MissingScopeValueException("Factory.get -Scoped instance not found for " + context.getScope().getId() + " in " + c());
    }

    public void e(xj0.a scope) {
        if (scope != null) {
            l<T, j0> lVarA = c().b().a();
            if (lVarA != null) {
                lVarA.invoke(this.values.get(scope.getId()));
            }
            this.values.remove(scope.getId());
        }
    }

    public boolean g(d context) {
        xj0.a scope;
        return this.values.get((context == null || (scope = context.getScope()) == null) ? null : scope.getId()) != null;
    }
}
