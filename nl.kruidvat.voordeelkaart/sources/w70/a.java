package w70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00028\u0001H$¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u0001H$¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\n*\u00028\u0002H$¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0015\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u0019*\u00028\u00022\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00022\b\b\u0002\u0010$\u001a\u00020#H$¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b(\u0010)\u0082\u0001\u0002*+¨\u0006,"}, d2 = {"Lw70/a;", "Element", "Collection", "Builder", "Ls70/b;", "<init>", "()V", "Lv70/c;", "decoder", "builder", "", "p", "(Lv70/c;Ljava/lang/Object;)I", "k", "(Ljava/lang/Object;)I", "", "j", "(Ljava/lang/Object;)Ljava/util/Iterator;", "g", "()Ljava/lang/Object;", "h", "r", "(Ljava/lang/Object;)Ljava/lang/Object;", "q", "size", "Ll30/j0;", "i", "(Ljava/lang/Object;I)V", "Lv70/e;", "previous", "l", "(Lv70/e;Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Lv70/e;)Ljava/lang/Object;", "index", "", "checkIndex", "n", "(Lv70/c;ILjava/lang/Object;Z)V", "startIndex", "m", "(Lv70/c;Ljava/lang/Object;II)V", "Lw70/v;", "Lw70/k1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<Element, Collection, Builder> implements s70.b<Collection> {
    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void o(a aVar, v70.c cVar, int i11, Object obj, boolean z11, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        aVar.n(cVar, i11, obj, z11);
    }

    private final int p(v70.c decoder, Builder builder) {
        int I = decoder.I(a());
        i(builder, I);
        return I;
    }

    @Override // s70.a
    public Collection d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return l(decoder, null);
    }

    protected abstract Builder g();

    protected abstract int h(Builder builder);

    protected abstract void i(Builder builder, int i11);

    protected abstract Iterator<Element> j(Collection collection);

    protected abstract int k(Collection collection);

    public final Collection l(v70.e decoder, Collection previous) {
        Builder builderG;
        kotlin.jvm.internal.s.i(decoder, "decoder");
        if (previous == null || (builderG = q(previous)) == null) {
            builderG = g();
        }
        Builder builder = builderG;
        int iH = h(builder);
        v70.c cVarD = decoder.d(a());
        if (!cVarD.k()) {
            while (true) {
                int iC = cVarD.C(a());
                if (iC == -1) {
                    break;
                }
                o(this, cVarD, iH + iC, builder, false, 8, null);
            }
        } else {
            m(cVarD, builder, iH, p(cVarD, builder));
        }
        cVarD.a(a());
        return r(builder);
    }

    protected abstract void m(v70.c decoder, Builder builder, int startIndex, int size);

    protected abstract void n(v70.c decoder, int index, Builder builder, boolean checkIndex);

    protected abstract Builder q(Collection collection);

    protected abstract Collection r(Builder builder);

    private a() {
    }
}
