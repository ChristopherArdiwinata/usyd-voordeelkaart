package wj0;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CoreResolver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lxj0/a;", "scopes", "", "a", "(Ljava/util/List;)Ljava/util/Set;", "koin-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final Set<xj0.a> a(List<xj0.a> scopes) {
        s.i(scopes, "scopes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m mVar = new m(u.T(scopes));
        while (!mVar.isEmpty()) {
            xj0.a aVar = (xj0.a) mVar.removeLast();
            if (linkedHashSet.add(aVar)) {
                Iterator<xj0.a> it = aVar.g().iterator();
                s.h(it, "iterator(...)");
                while (it.hasNext()) {
                    xj0.a next = it.next();
                    s.h(next, "next(...)");
                    xj0.a aVar2 = next;
                    if (!linkedHashSet.contains(aVar2)) {
                        mVar.add(aVar2);
                    }
                }
            }
        }
        return linkedHashSet;
    }
}
