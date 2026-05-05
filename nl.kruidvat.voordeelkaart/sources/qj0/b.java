package qj0;

import com.adyen.threeds2.R;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import org.koin.core.error.DefinitionOverrideException;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Loj0/b;", "factory", "", "Lorg/koin/core/definition/IndexKey;", "mapping", "Ll30/j0;", "b", "(Loj0/b;Ljava/lang/String;)V", "", "Lqj0/a;", "modules", "", "a", "(Ljava/util/List;)Ljava/util/Set;", "koin-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final Set<a> a(List<a> modules) {
        s.i(modules, "modules");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m mVar = new m(u.T(modules));
        while (!mVar.isEmpty()) {
            a aVar = (a) mVar.removeLast();
            if (linkedHashSet.add(aVar)) {
                for (a aVar2 : aVar.b()) {
                    if (!linkedHashSet.contains(aVar2)) {
                        mVar.add(aVar2);
                    }
                }
            }
        }
        return linkedHashSet;
    }

    public static final void b(oj0.b<?> factory, String mapping) throws DefinitionOverrideException {
        s.i(factory, "factory");
        s.i(mapping, "mapping");
        throw new DefinitionOverrideException("Already existing definition for " + factory.c() + " at " + mapping);
    }
}
