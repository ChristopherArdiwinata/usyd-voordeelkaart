package w70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010'\u0082\u0001\u0002)*¨\u0006+"}, d2 = {"Lw70/k1;", "Key", "Value", "Collection", "", "Builder", "Lw70/a;", "", "Ls70/b;", "keySerializer", "valueSerializer", "<init>", "(Ls70/b;Ls70/b;)V", "Lv70/c;", "decoder", "builder", "", "startIndex", "size", "Ll30/j0;", "u", "(Lv70/c;Ljava/util/Map;II)V", "index", "", "checkIndex", "v", "(Lv70/c;ILjava/util/Map;Z)V", "Lv70/f;", "encoder", "value", "e", "(Lv70/f;Ljava/lang/Object;)V", "a", "Ls70/b;", "s", "()Ls70/b;", "b", "t", "Lu70/f;", "()Lu70/f;", "descriptor", "Lw70/n0;", "Lw70/a1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<Key> keySerializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s70.b<Value> valueSerializer;

    public /* synthetic */ k1(s70.b bVar, s70.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public abstract u70.f getDescriptor();

    @Override // s70.i
    public void e(v70.f encoder, Collection value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        int iK = k(value);
        u70.f descriptor = getDescriptor();
        v70.d dVarE = encoder.E(descriptor, iK);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itJ = j(value);
        int i11 = 0;
        while (itJ.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itJ.next();
            Key key = next.getKey();
            Value value2 = next.getValue();
            int i12 = i11 + 1;
            dVarE.e(getDescriptor(), i11, s(), key);
            i11 += 2;
            dVarE.e(getDescriptor(), i12, t(), value2);
        }
        dVarE.a(descriptor);
    }

    public final s70.b<Key> s() {
        return this.keySerializer;
    }

    public final s70.b<Value> t() {
        return this.valueSerializer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m(v70.c decoder, Builder builder, int startIndex, int size) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        kotlin.jvm.internal.s.i(builder, "builder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        f40.e eVarV = f40.k.v(f40.k.w(0, size * 2), 2);
        int first = eVarV.getFirst();
        int last = eVarV.getLast();
        int step = eVarV.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            n(decoder, startIndex + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final void n(v70.c decoder, int index, Builder builder, boolean checkIndex) {
        int iC;
        kotlin.jvm.internal.s.i(decoder, "decoder");
        kotlin.jvm.internal.s.i(builder, "builder");
        Object objB = v70.c.B(decoder, getDescriptor(), index, this.keySerializer, null, 8, null);
        if (checkIndex) {
            iC = decoder.C(getDescriptor());
            if (iC != index + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + index + ", returned index for value: " + iC).toString());
            }
        } else {
            iC = index + 1;
        }
        int i11 = iC;
        builder.put(objB, (!builder.containsKey(objB) || (this.valueSerializer.getDescriptor().getKind() instanceof u70.e)) ? v70.c.B(decoder, getDescriptor(), i11, this.valueSerializer, null, 8, null) : decoder.l(getDescriptor(), i11, this.valueSerializer, kotlin.collections.r0.j(builder, objB)));
    }

    private k1(s70.b<Key> bVar, s70.b<Value> bVar2) {
        super(null);
        this.keySerializer = bVar;
        this.valueSerializer = bVar2;
    }
}
