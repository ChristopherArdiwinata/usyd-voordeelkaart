package kotlin;

import com.adyen.threeds2.R;
import f70.b2;
import k70.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: j70.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lj70/t;", "Lp30/h;", "currentContext", "Ll30/j0;", "b", "(Lj70/t;Lp30/h;)V", "Lf70/b2;", "collectJob", "d", "(Lf70/b2;Lf70/b2;)Lf70/b2;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2366w {
    public static final void b(final C2364t<?> c2364t, h hVar) {
        if (((Number) hVar.fold(0, new p() { // from class: j70.v
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2366w.c(c2364t, ((Integer) obj).intValue(), (h.b) obj2));
            }
        })).intValue() == c2364t.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c2364t.collectContext + ",\n\t\tbut emission happened in " + hVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(C2364t c2364t, int i11, h.b bVar) {
        h.c<?> key = bVar.getKey();
        h.b bVar2 = c2364t.collectContext.get(key);
        if (key != b2.INSTANCE) {
            if (bVar != bVar2) {
                return Integer.MIN_VALUE;
            }
            return i11 + 1;
        }
        b2 b2Var = (b2) bVar2;
        s.g(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        b2 b2VarD = d((b2) bVar, b2Var);
        if (b2VarD == b2Var) {
            return b2Var == null ? i11 : i11 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + b2VarD + ", expected child of " + b2Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final b2 d(b2 b2Var, b2 b2Var2) {
        while (b2Var != null) {
            if (b2Var == b2Var2 || !(b2Var instanceof a0)) {
                return b2Var;
            }
            b2Var = ((a0) b2Var).Y();
        }
        return null;
    }
}
