package kotlin;

import b4.c;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3666m;
import kotlin.Metadata;
import l30.j0;
import s2.e;
import z30.l;

/* JADX INFO: renamed from: x2.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntervalList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u00100\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\tR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 ¨\u0006\""}, d2 = {"Lx2/n2;", "T", "Lx2/m;", "<init>", "()V", "", "itemIndex", "Lx2/m$a;", "e", "(I)Lx2/m$a;", "index", "", "d", "(Lx2/m$a;I)Z", "size", "value", "Ll30/j0;", "c", "(ILjava/lang/Object;)V", "fromIndex", "toIndex", "Lkotlin/Function1;", "block", "b", "(IILz30/l;)V", "get", "Lb4/c;", "a", "Lb4/c;", "intervals", "I", "()I", "Lx2/m$a;", "lastInterval", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3673n2<T> implements InterfaceC3666m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c<InterfaceC3666m.a<T>> intervals = new c<>(new InterfaceC3666m.a[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3666m.a<? extends T> lastInterval;

    private final boolean d(InterfaceC3666m.a<? extends T> aVar, int i11) {
        return i11 < aVar.getStartIndex() + aVar.getSize() && aVar.getStartIndex() <= i11;
    }

    private final InterfaceC3666m.a<T> e(int itemIndex) {
        InterfaceC3666m.a<? extends T> aVar = this.lastInterval;
        if (aVar != null && d(aVar, itemIndex)) {
            return aVar;
        }
        c<InterfaceC3666m.a<T>> cVar = this.intervals;
        InterfaceC3666m.a aVar2 = (InterfaceC3666m.a<? extends T>) cVar.content[C3670n.b(cVar, itemIndex)];
        this.lastInterval = aVar2;
        return aVar2;
    }

    @Override // kotlin.InterfaceC3666m
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.InterfaceC3666m
    public void b(int fromIndex, int toIndex, l<? super InterfaceC3666m.a<? extends T>, j0> block) {
        if (fromIndex < 0 || fromIndex >= getSize()) {
            e.e("Index " + fromIndex + ", size " + getSize());
        }
        if (toIndex < 0 || toIndex >= getSize()) {
            e.e("Index " + toIndex + ", size " + getSize());
        }
        if (!(toIndex >= fromIndex)) {
            e.a("toIndex (" + toIndex + ") should be not smaller than fromIndex (" + fromIndex + ')');
        }
        int iB = C3670n.b(this.intervals, fromIndex);
        int startIndex = this.intervals.content[iB].getStartIndex();
        while (startIndex <= toIndex) {
            InterfaceC3666m.a<T> aVar = this.intervals.content[iB];
            block.invoke(aVar);
            startIndex += aVar.getSize();
            iB++;
        }
    }

    public final void c(int size, T value) {
        if (!(size >= 0)) {
            e.a("size should be >=0");
        }
        if (size == 0) {
            return;
        }
        InterfaceC3666m.a<T> aVar = new InterfaceC3666m.a<>(getSize(), size, value);
        this.size = getSize() + size;
        this.intervals.b(aVar);
    }

    @Override // kotlin.InterfaceC3666m
    public InterfaceC3666m.a<T> get(int index) {
        if (index < 0 || index >= getSize()) {
            e.e("Index " + index + ", size " + getSize());
        }
        return e(index);
    }
}
