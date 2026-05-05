package a70;

import a70.f;
import a70.g;
import b70.m;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: extensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"E", "La70/f;", "", "elements", "c", "(La70/f;Ljava/lang/Iterable;)La70/f;", "a", "()La70/f;", "K", "V", "La70/g;", "b", "()La70/g;", "T", "La70/c;", "d", "(Ljava/lang/Iterable;)La70/c;", "f", "(Ljava/lang/Iterable;)La70/f;", "", "La70/d;", "e", "(Ljava/util/Map;)La70/d;", "kotlinx-collections-immutable"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final <E> f<E> a() {
        return m.b();
    }

    public static final <K, V> g<K, V> b() {
        return d70.c.INSTANCE.a();
    }

    public static final <E> f<E> c(f<? extends E> fVar, Iterable<? extends E> elements) {
        s.i(fVar, "<this>");
        s.i(elements, "elements");
        if (elements instanceof Collection) {
            return fVar.addAll((Collection<? extends Object>) elements);
        }
        f.a<? extends E> aVarBuilder = fVar.builder();
        u.D(aVarBuilder, elements);
        return aVarBuilder.build();
    }

    public static final <T> c<T> d(Iterable<? extends T> iterable) {
        s.i(iterable, "<this>");
        c<T> cVar = iterable instanceof c ? (c) iterable : null;
        return cVar == null ? f(iterable) : cVar;
    }

    public static final <K, V> d<K, V> e(Map<K, ? extends V> map) {
        s.i(map, "<this>");
        d<K, V> dVar = map instanceof d ? (d) map : null;
        if (dVar != null) {
            return dVar;
        }
        g.a aVar = map instanceof g.a ? (g.a) map : null;
        g<K, V> gVarBuild = aVar != null ? aVar.build() : null;
        return gVarBuild != null ? gVarBuild : b().putAll((Map) map);
    }

    public static final <T> f<T> f(Iterable<? extends T> iterable) {
        s.i(iterable, "<this>");
        f<T> fVar = iterable instanceof f ? (f) iterable : null;
        if (fVar != null) {
            return fVar;
        }
        f.a aVar = iterable instanceof f.a ? (f.a) iterable : null;
        f<T> fVarBuild = aVar != null ? aVar.build() : null;
        return fVarBuild == null ? c(a(), iterable) : fVarBuild;
    }
}
