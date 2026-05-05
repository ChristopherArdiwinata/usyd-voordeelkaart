package rj0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import mj0.KoinDefinition;
import mj0.b;
import oj0.h;
import z30.l;

/* JADX INFO: compiled from: OptionDSL.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aM\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\b\u0002\u0010\u0006\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\t\u0010\n*4\u0010\u000b\u001a\u0004\b\u0000\u0010\u0000\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\f"}, d2 = {"T", "Lmj0/e;", "Lkotlin/Function1;", "Lmj0/b;", "Ll30/j0;", "Lorg/koin/core/module/dsl/DefinitionOptions;", "options", "b", "(Lmj0/e;Lz30/l;)Lmj0/e;", "a", "(Lmj0/b;)V", "DefinitionOptions", "koin-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final void a(b<?> bVar) {
        s.i(bVar, "<this>");
        bVar.j(true);
    }

    public static final <T> KoinDefinition<T> b(KoinDefinition<T> koinDefinition, l<? super b<T>, j0> lVar) {
        s.i(koinDefinition, "<this>");
        if (lVar != null) {
            b<T> bVarC = koinDefinition.a().c();
            uj0.a qualifier = bVarC.getQualifier();
            lVar.invoke(bVarC);
            if (!s.e(bVarC.getQualifier(), qualifier)) {
                koinDefinition.getModule().f(koinDefinition.a());
            }
            if (!bVarC.g().isEmpty()) {
                koinDefinition.getModule().g(koinDefinition.a());
            }
            if (bVarC.get_createdAtStart() && (koinDefinition.a() instanceof h)) {
                koinDefinition.getModule().h((h) koinDefinition.a());
            }
        }
        return koinDefinition;
    }
}
