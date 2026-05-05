package n5;

import com.adyen.threeds2.R;
import kotlin.AbstractC2370a;
import kotlin.C2434q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ln5/s0;", "Ll5/a;", "alignmentLine", "", "b", "(Ln5/s0;Ll5/a;)I", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(s0 s0Var, AbstractC2370a abstractC2370a) {
        s0 s0VarV1 = s0Var.v1();
        if (!(s0VarV1 != null)) {
            k5.a.c("Child of " + s0Var + " cannot be null when calculating alignment line");
        }
        if (s0Var.x1().l().containsKey(abstractC2370a)) {
            Integer num = s0Var.x1().l().get(abstractC2370a);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iP = s0VarV1.P(abstractC2370a);
        if (iP == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        s0VarV1.Y1(true);
        s0Var.W1(true);
        s0Var.R1();
        s0VarV1.Y1(false);
        s0Var.W1(false);
        return iP + (abstractC2370a instanceof C2434q ? l6.o.j(s0VarV1.getPosition()) : l6.o.i(s0VarV1.getPosition()));
    }
}
