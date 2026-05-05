package k70;

import com.adyen.threeds2.R;
import f70.k2;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lk70/s;", "", "<init>", "()V", "Lf70/k2;", "a", "()Lf70/k2;", "b", "Lf70/k2;", "dispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f43425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final k2 dispatcher;

    static {
        s sVar = new s();
        f43425a = sVar;
        f0.f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = sVar.a();
    }

    private s() {
    }

    private final k2 a() {
        Object next;
        k2 k2VarE;
        try {
            List listZ = w60.k.Z(w60.k.g(ServiceLoader.load(r.class, r.class.getClassLoader()).iterator()));
            Iterator it = listZ.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((r) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((r) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            r rVar = (r) next;
            if (rVar != null && (k2VarE = t.e(rVar, listZ)) != null) {
                return k2VarE;
            }
            return t.b(null, null, 3, null);
        } catch (Throwable th2) {
            return t.b(th2, null, 2, null);
        }
    }
}
