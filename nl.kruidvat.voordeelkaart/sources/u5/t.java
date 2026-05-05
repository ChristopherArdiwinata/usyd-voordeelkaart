package u5;

import com.adyen.threeds2.R;
import f2.q0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lu5/s;", "Lu5/q;", "a", "(Lu5/s;)Lu5/q;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final q a(s sVar) {
        q qVarI = sVar.i();
        if (qVarI != null && qVarI.getIsMergingSemanticsOfDescendants() && !qVarI.getIsClearingSemantics()) {
            qVarI = qVarI.g();
            q0 q0Var = new q0(sVar.o().size());
            q0Var.r(sVar.o());
            while (q0Var.h()) {
                s sVar2 = (s) q0Var.B(q0Var._size - 1);
                q qVarI2 = sVar2.i();
                if (qVarI2 != null && !qVarI2.getIsMergingSemanticsOfDescendants()) {
                    qVarI.q(qVarI2);
                    if (!qVarI2.getIsClearingSemantics()) {
                        q0Var.r(sVar2.o());
                    }
                }
            }
        }
        return qVarI;
    }
}
