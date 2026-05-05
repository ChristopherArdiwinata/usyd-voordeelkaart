package w70;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R:\u0010\t\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lw70/t;", "T", "Lw70/y1;", "Lkotlin/Function2;", "Lg40/d;", "", "", "Lg40/p;", "Ls70/b;", "compute", "<init>", "(Lz30/p;)V", "key", "types", "Ll30/u;", "a", "(Lg40/d;Ljava/util/List;)Ljava/lang/Object;", "Lz30/p;", "Lw70/u;", "Lw70/x1;", "b", "Lw70/u;", "classValue", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t<T> implements y1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.p<g40.d<Object>, List<? extends g40.p>, s70.b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u<x1<T>> classValue;

    /* JADX INFO: compiled from: Caching.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<T> {
        @Override // z30.a
        public final T invoke() {
            return (T) new x1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(z30.p<? super g40.d<Object>, ? super List<? extends g40.p>, ? extends s70.b<T>> compute) {
        kotlin.jvm.internal.s.i(compute, "compute");
        this.compute = compute;
        this.classValue = new u<>();
    }

    @Override // w70.y1
    public Object a(g40.d<Object> key, List<? extends g40.p> types) {
        Object objB;
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(types, "types");
        x1<T> x1Var = this.classValue.get(y30.a.b(key));
        kotlin.jvm.internal.s.h(x1Var, "get(...)");
        l1 l1Var = (l1) x1Var;
        T t11 = l1Var.reference.get();
        if (t11 == null) {
            t11 = (T) l1Var.a(new a());
        }
        x1 x1Var2 = t11;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new x0((g40.p) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = x1Var2.serializers;
        Object obj = concurrentHashMap.get(arrayList);
        if (obj == null) {
            try {
                u.Companion companion = l30.u.INSTANCE;
                objB = l30.u.b(this.compute.invoke(key, types));
            } catch (Throwable th2) {
                u.Companion companion2 = l30.u.INSTANCE;
                objB = l30.u.b(l30.v.a(th2));
            }
            l30.u uVarA = l30.u.a(objB);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, uVarA);
            obj = objPutIfAbsent == null ? uVarA : objPutIfAbsent;
        }
        kotlin.jvm.internal.s.h(obj, "getOrPut(...)");
        return ((l30.u) obj).getValue();
    }
}
