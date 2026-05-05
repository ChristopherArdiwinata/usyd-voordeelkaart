package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\n\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lw70/w1;", "K", "V", "Lw70/y0;", "Ll30/s;", "Ls70/b;", "keySerializer", "valueSerializer", "<init>", "(Ls70/b;Ls70/b;)V", "key", "value", "p", "(Ljava/lang/Object;Ljava/lang/Object;)Ll30/s;", "Lu70/f;", "c", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "n", "(Ll30/s;)Ljava/lang/Object;", "o", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w1<K, V> extends y0<K, V, l30.s<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u70.f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(final s70.b<K> keySerializer, final s70.b<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        kotlin.jvm.internal.s.i(keySerializer, "keySerializer");
        kotlin.jvm.internal.s.i(valueSerializer, "valueSerializer");
        this.descriptor = u70.k.c("kotlin.Pair", new u70.f[0], new z30.l() { // from class: w70.v1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return w1.m(keySerializer, valueSerializer, (u70.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(s70.b bVar, s70.b bVar2, u70.a buildClassSerialDescriptor) {
        kotlin.jvm.internal.s.i(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        u70.a.b(buildClassSerialDescriptor, "first", bVar.getDescriptor(), null, false, 12, null);
        u70.a.b(buildClassSerialDescriptor, "second", bVar2.getDescriptor(), null, false, 12, null);
        return l30.j0.f45804a;
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public u70.f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public K g(l30.s<? extends K, ? extends V> sVar) {
        kotlin.jvm.internal.s.i(sVar, "<this>");
        return sVar.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y0
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public V i(l30.s<? extends K, ? extends V> sVar) {
        kotlin.jvm.internal.s.i(sVar, "<this>");
        return sVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.y0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public l30.s<K, V> k(K key, V value) {
        return l30.z.a(key, value);
    }
}
