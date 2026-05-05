package k4;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: ListSaver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aa\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00022\u001a\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Original", "Saveable", "Lkotlin/Function2;", "Lk4/z;", "", "save", "Lkotlin/Function1;", "restore", "Lk4/v;", "", "b", "(Lz30/p;Lz30/l;)Lk4/v;", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final <Original, Saveable> v<Original, Object> b(final z30.p<? super z, ? super Original, ? extends List<? extends Saveable>> pVar, z30.l<? super List<? extends Saveable>, ? extends Original> lVar) {
        z30.p pVar2 = new z30.p() { // from class: k4.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return b.c(pVar, (z) obj, obj2);
            }
        };
        kotlin.jvm.internal.s.g(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        return y.e(pVar2, (z30.l) u0.f(lVar, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(z30.p pVar, z zVar, Object obj) {
        List list = (List) pVar.invoke(zVar, obj);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = list.get(i11);
            if (obj2 != null && !zVar.a(obj2)) {
                throw new IllegalArgumentException(("item at index " + i11 + " can't be saved: " + obj2).toString());
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        return new ArrayList(list);
    }
}
