package p10;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import p10.f;

/* JADX INFO: compiled from: MapJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
final class p<K, V> extends f<Map<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f.a f59329c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<K> f59330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<V> f59331b;

    /* JADX INFO: compiled from: MapJsonAdapter.java */
    class a implements f.a {
        a() {
        }

        @Override // p10.f.a
        public f<?> a(Type type, Set<? extends Annotation> set, q qVar) {
            Class<?> clsG;
            if (!set.isEmpty() || (clsG = t.g(type)) != Map.class) {
                return null;
            }
            Type[] typeArrI = t.i(type, clsG);
            return new p(qVar, typeArrI[0], typeArrI[1]).e();
        }
    }

    p(q qVar, Type type, Type type2) {
        this.f59330a = qVar.d(type);
        this.f59331b = qVar.d(type2);
    }

    @Override // p10.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Map<K, V> b(i iVar) throws IOException {
        o oVar = new o();
        iVar.f();
        while (iVar.s()) {
            iVar.h0();
            K kB = this.f59330a.b(iVar);
            V vB = this.f59331b.b(iVar);
            V vPut = oVar.put(kB, vB);
            if (vPut != null) {
                throw new JsonDataException("Map key '" + kB + "' has multiple values at path " + iVar.getPath() + ": " + vPut + " and " + vB);
            }
        }
        iVar.k();
        return oVar;
    }

    @Override // p10.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(n nVar, Map<K, V> map) throws IOException {
        nVar.f();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                throw new JsonDataException("Map key is null at " + nVar.getPath());
            }
            nVar.I();
            this.f59330a.h(nVar, entry.getKey());
            this.f59331b.h(nVar, entry.getValue());
        }
        nVar.s();
    }

    public String toString() {
        return "JsonAdapter(" + this.f59330a + "=" + this.f59331b + ")";
    }
}
