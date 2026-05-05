package w70;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00050\u0002B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u0014*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0018\u001a\u00020\u0014*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lw70/f;", "E", "Lw70/w;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ls70/b;", "element", "<init>", "(Ls70/b;)V", "w", "()Ljava/util/ArrayList;", "", "x", "(Ljava/util/ArrayList;)I", "B", "(Ljava/util/ArrayList;)Ljava/util/List;", "A", "(Ljava/util/List;)Ljava/util/ArrayList;", "size", "Ll30/j0;", "y", "(Ljava/util/ArrayList;I)V", "index", "z", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f<E> extends w<E, List<? extends E>, ArrayList<E>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u70.f descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(s70.b<E> element) {
        super(element);
        kotlin.jvm.internal.s.i(element, "element");
        this.descriptor = new e(element.getDescriptor());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> q(List<? extends E> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<E> r(ArrayList<E> arrayList) {
        kotlin.jvm.internal.s.i(arrayList, "<this>");
        return arrayList;
    }

    @Override // w70.v, s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public u70.f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> g() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int h(ArrayList<E> arrayList) {
        kotlin.jvm.internal.s.i(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(ArrayList<E> arrayList, int i11) {
        kotlin.jvm.internal.s.i(arrayList, "<this>");
        arrayList.ensureCapacity(i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.v
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void t(ArrayList<E> arrayList, int i11, E e11) {
        kotlin.jvm.internal.s.i(arrayList, "<this>");
        arrayList.add(i11, e11);
    }
}
