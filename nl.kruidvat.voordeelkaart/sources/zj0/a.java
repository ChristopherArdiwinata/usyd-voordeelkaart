package zj0;

import com.adyen.threeds2.R;
import g40.d;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import mj0.KoinDefinition;

/* JADX INFO: compiled from: DefinitionBinding.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", m20.a.f49005b, "Lmj0/e;", "Lg40/d;", "clazz", "a", "(Lmj0/e;Lg40/d;)Lmj0/e;", "koin-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final <S> KoinDefinition<? extends S> a(KoinDefinition<? extends S> koinDefinition, d<S> clazz) {
        String value;
        s.i(koinDefinition, "<this>");
        s.i(clazz, "clazz");
        koinDefinition.a().c().i(u.Q0(koinDefinition.a().c().g(), clazz));
        uj0.a qualifier = koinDefinition.a().c().getQualifier();
        uj0.a scopeQualifier = koinDefinition.a().c().getScopeQualifier();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ak0.a.a(clazz));
        sb2.append(':');
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(':');
        sb2.append(scopeQualifier);
        koinDefinition.getModule().i(sb2.toString(), koinDefinition.a());
        return koinDefinition;
    }
}
