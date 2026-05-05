package w70;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lw70/i3;", "Lw70/j2;", "Ll30/f0;", "bufferWithData", "<init>", "([JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "Ll30/j0;", "b", "(I)V", "Ll30/e0;", "c", "e", "(J)V", "f", "()[J", "a", "[J", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 extends j2<l30.f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long[] buffer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int position;

    public /* synthetic */ i3(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // w70.j2
    public /* bridge */ /* synthetic */ l30.f0 a() {
        return l30.f0.b(f());
    }

    @Override // w70.j2
    public void b(int requiredCapacity) {
        if (l30.f0.n(this.buffer) < requiredCapacity) {
            long[] jArr = this.buffer;
            long[] jArrCopyOf = Arrays.copyOf(jArr, f40.k.f(requiredCapacity, l30.f0.n(jArr) * 2));
            kotlin.jvm.internal.s.h(jArrCopyOf, "copyOf(...)");
            this.buffer = l30.f0.d(jArrCopyOf);
        }
    }

    @Override // w70.j2
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    public final void e(long c11) {
        j2.c(this, 0, 1, null);
        long[] jArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        l30.f0.r(jArr, position, c11);
    }

    public long[] f() {
        long[] jArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        kotlin.jvm.internal.s.h(jArrCopyOf, "copyOf(...)");
        return l30.f0.d(jArrCopyOf);
    }

    private i3(long[] bufferWithData) {
        kotlin.jvm.internal.s.i(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = l30.f0.n(bufferWithData);
        b(10);
    }
}
