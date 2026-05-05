package a70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ImmutableList.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"La70/c;", "E", "", "La70/b;", "b", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c<E> extends List<E>, a70.b<E>, a40.a {

    /* JADX INFO: compiled from: ImmutableList.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <E> c<E> a(c<? extends E> cVar, int i11, int i12) {
            return new b(cVar, i11, i12);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, d2 = {"La70/c$b;", "E", "La70/c;", "Lkotlin/collections/d;", "source", "", "fromIndex", "toIndex", "<init>", "(La70/c;II)V", "index", "get", "(I)Ljava/lang/Object;", "f", "(II)La70/c;", "b", "La70/c;", "c", "I", "d", "e", "_size", "()I", "size", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b<E> extends kotlin.collections.d<E> implements c<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final c<E> source;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int fromIndex;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int toIndex;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int _size;

        /* JADX WARN: Multi-variable type inference failed */
        public b(c<? extends E> source, int i11, int i12) {
            s.i(source, "source");
            this.source = source;
            this.fromIndex = i11;
            this.toIndex = i12;
            e70.d.c(i11, i12, source.size());
            this._size = i12 - i11;
        }

        @Override // kotlin.collections.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public int get_size() {
            return this._size;
        }

        @Override // kotlin.collections.d, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c<E> subList(int fromIndex, int toIndex) {
            e70.d.c(fromIndex, toIndex, this._size);
            c<E> cVar = this.source;
            int i11 = this.fromIndex;
            return new b(cVar, fromIndex + i11, i11 + toIndex);
        }

        @Override // kotlin.collections.d, java.util.List
        public E get(int index) {
            e70.d.a(index, this._size);
            return this.source.get(this.fromIndex + index);
        }
    }
}
