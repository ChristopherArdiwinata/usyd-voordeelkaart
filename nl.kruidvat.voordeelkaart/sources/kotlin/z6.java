package kotlin;

import c6.i0;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ValidatingOffsetMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lc3/z6;", "Lc6/i0;", "delegate", "", "originalLength", "transformedLength", "<init>", "(Lc6/i0;II)V", "offset", "b", "(I)I", "a", "Lc6/i0;", "c", "I", "d", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class z6 implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i0 delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int originalLength;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int transformedLength;

    public z6(i0 i0Var, int i11, int i12) {
        this.delegate = i0Var;
        this.originalLength = i11;
        this.transformedLength = i12;
    }

    @Override // c6.i0
    public int a(int offset) {
        int iA = this.delegate.a(offset);
        if (offset >= 0 && offset <= this.transformedLength) {
            a7.h(iA, this.originalLength, offset);
        }
        return iA;
    }

    @Override // c6.i0
    public int b(int offset) {
        int iB = this.delegate.b(offset);
        if (offset >= 0 && offset <= this.originalLength) {
            a7.g(iB, this.transformedLength, offset);
        }
        return iB;
    }
}
