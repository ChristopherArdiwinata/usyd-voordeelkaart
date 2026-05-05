package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l9.l1;

/* JADX INFO: compiled from: HintHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll9/l1;", "previous", "Ll9/y;", "loadType", "", "a", "(Ll9/l1;Ll9/l1;Ll9/y;)Z", "paging-common"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {
    public static final boolean a(l1 l1Var, l1 l1Var2, y loadType) {
        kotlin.jvm.internal.s.i(l1Var, "<this>");
        kotlin.jvm.internal.s.i(loadType, "loadType");
        if (l1Var2 == null) {
            return true;
        }
        if ((l1Var2 instanceof l1.b) && (l1Var instanceof l1.a)) {
            return true;
        }
        if ((l1Var instanceof l1.b) && (l1Var2 instanceof l1.a)) {
            return false;
        }
        return (l1Var.getOriginalPageOffsetFirst() == l1Var2.getOriginalPageOffsetFirst() && l1Var.getOriginalPageOffsetLast() == l1Var2.getOriginalPageOffsetLast() && l1Var2.e(loadType) <= l1Var.e(loadType)) ? false : true;
    }
}
