package w70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f*\u00028\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H$¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"\u0082\u0001\u0003$%&¨\u0006'"}, d2 = {"Lw70/v;", "Element", "Collection", "Builder", "Lw70/a;", "Ls70/b;", "elementSerializer", "<init>", "(Ls70/b;)V", "", "index", "element", "Ll30/j0;", "t", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lv70/f;", "encoder", "value", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/c;", "decoder", "builder", "startIndex", "size", "m", "(Lv70/c;Ljava/lang/Object;II)V", "", "checkIndex", "n", "(Lv70/c;ILjava/lang/Object;Z)V", "a", "Ls70/b;", "Lu70/f;", "()Lu70/f;", "descriptor", "Lw70/w;", "Lw70/l2;", "Lw70/o2;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class v<Element, Collection, Builder> extends a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<Element> elementSerializer;

    public /* synthetic */ v(s70.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // s70.b, s70.i, s70.a
    public abstract u70.f a();

    @Override // s70.i
    public void e(v70.f encoder, Collection value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        int iK = k(value);
        u70.f fVarA = a();
        v70.d dVarE = encoder.E(fVarA, iK);
        Iterator<Element> itJ = j(value);
        for (int i11 = 0; i11 < iK; i11++) {
            dVarE.e(a(), i11, this.elementSerializer, itJ.next());
        }
        dVarE.a(fVarA);
    }

    @Override // w70.a
    protected final void m(v70.c decoder, Builder builder, int startIndex, int size) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        if (size < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i11 = 0; i11 < size; i11++) {
            n(decoder, startIndex + i11, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w70.a
    protected void n(v70.c decoder, int index, Builder builder, boolean checkIndex) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        t(builder, index, v70.c.B(decoder, a(), index, this.elementSerializer, null, 8, null));
    }

    protected abstract void t(Builder builder, int i11, Element element);

    private v(s70.b<Element> bVar) {
        super(null);
        this.elementSerializer = bVar;
    }
}
