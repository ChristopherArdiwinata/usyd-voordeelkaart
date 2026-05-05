package r60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e<K, T> extends a<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c<T> f64737a;

    protected e(c<T> arrayMap) {
        kotlin.jvm.internal.s.i(arrayMap, "arrayMap");
        this.f64737a = arrayMap;
    }

    private final String g(c<T> cVar, int i11, String str) {
        T next;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i11 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Type: ");
        sb3.append(cVar.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        Map<String, Integer> mapB = c().b();
        sb4.append("[");
        sb4.append('\n');
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(cVar, 10));
        int i12 = 0;
        for (T t11 : cVar) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.u.x();
            }
            Iterator<T> it = mapB.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Number) ((Map.Entry) next).getValue()).intValue() == i12) {
                    break;
                }
            }
            sb4.append("  " + ((Map.Entry) next) + '[' + i12 + "]: " + t11);
            sb4.append('\n');
            arrayList.add(sb4);
            i12 = i13;
        }
        sb4.append("]");
        sb4.append('\n');
        sb2.append("Content: " + sb4.toString());
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // r60.a
    protected final c<T> b() {
        return this.f64737a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r60.a
    protected final void f(String keyQualifiedName, T value) {
        kotlin.jvm.internal.s.i(keyQualifiedName, "keyQualifiedName");
        kotlin.jvm.internal.s.i(value, "value");
        int iF = c().f(keyQualifiedName);
        int iB = this.f64737a.b();
        if (iB == 0) {
            c<T> cVar = this.f64737a;
            if (!(cVar instanceof i)) {
                throw new IllegalStateException(g(cVar, 0, "EmptyArrayMap"));
            }
            this.f64737a = new o(value, iF);
            return;
        }
        if (iB == 1) {
            c<T> cVar2 = this.f64737a;
            try {
                kotlin.jvm.internal.s.g(cVar2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                o oVar = (o) cVar2;
                if (oVar.d() == iF) {
                    this.f64737a = new o(value, iF);
                    return;
                } else {
                    d dVar = new d();
                    dVar.c(oVar.d(), oVar.f());
                    this.f64737a = dVar;
                }
            } catch (ClassCastException e11) {
                throw new IllegalStateException(g(cVar2, 1, "OneElementArrayMap"), e11);
            }
        }
        this.f64737a.c(iF, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        i iVar = i.f64750a;
        kotlin.jvm.internal.s.g(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(iVar);
    }
}
