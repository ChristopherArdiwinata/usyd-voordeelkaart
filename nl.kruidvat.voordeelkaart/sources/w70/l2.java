package w70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import w70.j2;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00028\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013*\u00028\u0001H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00028\u0001H$¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\nH$¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010$\u001a\u00028\u0001¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00028\u00012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lw70/l2;", "Element", "Array", "Lw70/j2;", "Builder", "Lw70/v;", "Ls70/b;", "primitiveSerializer", "<init>", "(Ls70/b;)V", "", "v", "(Lw70/j2;)I", "z", "(Lw70/j2;)Ljava/lang/Object;", "size", "Ll30/j0;", "w", "(Lw70/j2;I)V", "", "j", "(Ljava/lang/Object;)Ljava/util/Iterator;", "index", "element", "y", "(Lw70/j2;ILjava/lang/Object;)V", "u", "()Lw70/j2;", "x", "()Ljava/lang/Object;", "Lv70/d;", "encoder", "content", "A", "(Lv70/d;Ljava/lang/Object;I)V", "Lv70/f;", "value", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/e;", "decoder", "d", "(Lv70/e;)Ljava/lang/Object;", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class l2<Element, Array, Builder extends j2<Array>> extends v<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u70.f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(s70.b<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        kotlin.jvm.internal.s.i(primitiveSerializer, "primitiveSerializer");
        this.descriptor = new k2(primitiveSerializer.getDescriptor());
    }

    protected abstract void A(v70.d encoder, Array content, int size);

    @Override // w70.v, s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final u70.f getDescriptor() {
        return this.descriptor;
    }

    @Override // w70.a, s70.a
    public final Array d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return l(decoder, null);
    }

    @Override // w70.v, s70.i
    public final void e(v70.f encoder, Array value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        int iK = k(value);
        u70.f fVar = this.descriptor;
        v70.d dVarE = encoder.E(fVar, iK);
        A(dVarE, value, iK);
        dVarE.a(fVar);
    }

    @Override // w70.a
    protected final Iterator<Element> j(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final Builder g() {
        return q(x());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final int h(Builder builder) {
        kotlin.jvm.internal.s.i(builder, "<this>");
        return builder.getPosition();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final void i(Builder builder, int i11) {
        kotlin.jvm.internal.s.i(builder, "<this>");
        builder.b(i11);
    }

    protected abstract Array x();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.v
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void t(Builder builder, int i11, Element element) {
        kotlin.jvm.internal.s.i(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final Array r(Builder builder) {
        kotlin.jvm.internal.s.i(builder, "<this>");
        return (Array) builder.a();
    }
}
