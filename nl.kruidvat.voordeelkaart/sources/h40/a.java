package h40;

import com.adyen.threeds2.R;
import g40.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KCallables.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\"(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\"$\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\b\u0010\t\"(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0006\u001a\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lg40/c;", "", "Lg40/k;", "a", "(Lg40/c;)Ljava/util/List;", "getContextParameters$annotations", "(Lg40/c;)V", "contextParameters", "b", "(Lg40/c;)Lg40/k;", "getExtensionReceiverParameter$annotations", "extensionReceiverParameter", "c", "getValueParameters$annotations", "valueParameters", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final List<k> a(g40.c<?> cVar) {
        s.i(cVar, "<this>");
        List<k> parameters = cVar.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((k) obj).getKind() == k.a.CONTEXT) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final k b(g40.c<?> cVar) {
        s.i(cVar, "<this>");
        Iterator<T> it = cVar.getParameters().iterator();
        Object obj = null;
        boolean z11 = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((k) next).getKind() == k.a.EXTENSION_RECEIVER) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj2 = next;
                }
            } else if (z11) {
                obj = obj2;
            }
        }
        return (k) obj;
    }

    public static final List<k> c(g40.c<?> cVar) {
        s.i(cVar, "<this>");
        List<k> parameters = cVar.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((k) obj).getKind() == k.a.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
