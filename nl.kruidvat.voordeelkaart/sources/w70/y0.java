package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001d\u0082\u0001\u0002\u001f ¨\u0006!"}, d2 = {"Lw70/y0;", "K", "V", "R", "Ls70/b;", "keySerializer", "valueSerializer", "<init>", "(Ls70/b;Ls70/b;)V", "key", "value", "k", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lv70/f;", "encoder", "Ll30/j0;", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/e;", "decoder", "d", "(Lv70/e;)Ljava/lang/Object;", "a", "Ls70/b;", "h", "()Ls70/b;", "b", "j", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "i", "Lw70/i1;", "Lw70/w1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class y0<K, V, R> implements s70.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<K> keySerializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s70.b<V> valueSerializer;

    public /* synthetic */ y0(s70.b bVar, s70.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s70.a
    public R d(v70.e decoder) {
        R r11;
        kotlin.jvm.internal.s.i(decoder, "decoder");
        u70.f descriptor = getDescriptor();
        v70.c cVarD = decoder.d(descriptor);
        if (cVarD.k()) {
            r11 = (R) k(v70.c.B(cVarD, getDescriptor(), 0, h(), null, 8, null), v70.c.B(cVarD, getDescriptor(), 1, j(), null, 8, null));
        } else {
            Object objB = b3.f83267a;
            Object objB2 = b3.f83267a;
            while (true) {
                int iC = cVarD.C(getDescriptor());
                if (iC != -1) {
                    if (iC == 0) {
                        objB = v70.c.B(cVarD, getDescriptor(), 0, h(), null, 8, null);
                    } else {
                        if (iC != 1) {
                            throw new SerializationException("Invalid index: " + iC);
                        }
                        objB2 = v70.c.B(cVarD, getDescriptor(), 1, j(), null, 8, null);
                    }
                } else {
                    if (objB == b3.f83267a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objB2 == b3.f83267a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    r11 = (R) k(objB, objB2);
                }
            }
        }
        cVarD.a(descriptor);
        return r11;
    }

    @Override // s70.i
    public void e(v70.f encoder, R value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        v70.d dVarD = encoder.d(getDescriptor());
        dVarD.e(getDescriptor(), 0, this.keySerializer, g(value));
        dVarD.e(getDescriptor(), 1, this.valueSerializer, i(value));
        dVarD.a(getDescriptor());
    }

    protected abstract K g(R r11);

    protected final s70.b<K> h() {
        return this.keySerializer;
    }

    protected abstract V i(R r11);

    protected final s70.b<V> j() {
        return this.valueSerializer;
    }

    protected abstract R k(K key, V value);

    private y0(s70.b<K> bVar, s70.b<V> bVar2) {
        this.keySerializer = bVar;
        this.valueSerializer = bVar2;
    }
}
