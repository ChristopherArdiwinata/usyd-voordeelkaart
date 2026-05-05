package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u70.l;
import u70.m;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lx70/b;", "Lu70/f;", "desc", "Ly70/q0;", "b", "(Lx70/b;Lu70/f;)Ly70/q0;", "Lz70/c;", "module", "a", "(Lu70/f;Lz70/c;)Lu70/f;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {
    public static final u70.f a(u70.f fVar, z70.c module) {
        u70.f fVarA;
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(module, "module");
        if (!kotlin.jvm.internal.s.e(fVar.getKind(), l.a.f75370a)) {
            return fVar.getIsInline() ? a(fVar.g(0), module) : fVar;
        }
        u70.f fVarB = u70.b.b(module, fVar);
        return (fVarB == null || (fVarA = a(fVarB, module)) == null) ? fVar : fVarA;
    }

    public static final q0 b(x70.b bVar, u70.f desc) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(desc, "desc");
        u70.l kind = desc.getKind();
        if (kind instanceof u70.d) {
            return q0.POLY_OBJ;
        }
        if (kotlin.jvm.internal.s.e(kind, m.b.f75373a)) {
            return q0.LIST;
        }
        if (!kotlin.jvm.internal.s.e(kind, m.c.f75374a)) {
            return q0.OBJ;
        }
        u70.f fVarA = a(desc.g(0), bVar.getSerializersModule());
        u70.l kind2 = fVarA.getKind();
        if ((kind2 instanceof u70.e) || kotlin.jvm.internal.s.e(kind2, l.b.f75371a)) {
            return q0.MAP;
        }
        if (bVar.getConfiguration().getAllowStructuredMapKeys()) {
            return q0.LIST;
        }
        throw w.c(fVarA);
    }
}
