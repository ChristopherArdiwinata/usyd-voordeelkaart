package rv;

import com.adyen.threeds2.R;
import cx.x;
import java.util.Comparator;
import kotlin.AbstractC2949n;
import kotlin.C2955r;
import kotlin.Metadata;
import pv.w;
import rv.m;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lsv/r;", "context", "", "Lrv/m;", "orderings", "Ljava/util/Comparator;", "Lpv/h;", "Lkotlin/Comparator;", "c", "(Lsv/r;[Lrv/m;)Ljava/util/Comparator;", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparator<pv.h> c(final C2955r c2955r, final m[] mVarArr) {
        return new Comparator() { // from class: rv.s
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return t.d(mVarArr, c2955r, (pv.h) obj, (pv.h) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(m[] mVarArr, C2955r c2955r, pv.h hVar, pv.h hVar2) {
        x value;
        x value2;
        for (m mVar : mVarArr) {
            e expr = mVar.getExpr();
            z30.l<pv.r, AbstractC2949n> lVarC = expr.c(c2955r);
            kotlin.jvm.internal.s.g(hVar, "null cannot be cast to non-null type com.google.firebase.firestore.model.MutableDocument");
            AbstractC2949n abstractC2949nInvoke = lVarC.invoke((pv.r) hVar);
            z30.l<pv.r, AbstractC2949n> lVarC2 = expr.c(c2955r);
            kotlin.jvm.internal.s.g(hVar2, "null cannot be cast to non-null type com.google.firebase.firestore.model.MutableDocument");
            AbstractC2949n abstractC2949nInvoke2 = lVarC2.invoke((pv.r) hVar2);
            if (abstractC2949nInvoke.getIsError() || abstractC2949nInvoke.getIsUnset()) {
                value = w.NULL_VALUE;
            } else {
                value = abstractC2949nInvoke.getValue();
                kotlin.jvm.internal.s.f(value);
            }
            if (abstractC2949nInvoke2.getIsError() || abstractC2949nInvoke2.getIsUnset()) {
                value2 = w.NULL_VALUE;
            } else {
                value2 = abstractC2949nInvoke2.getValue();
                kotlin.jvm.internal.s.f(value2);
            }
            int iJ = w.j(value, value2);
            if (iJ != 0) {
                return mVar.getDir() == m.b.ASCENDING ? iJ : -iJ;
            }
        }
        return 0;
    }
}
