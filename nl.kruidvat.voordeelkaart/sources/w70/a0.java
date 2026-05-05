package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lw70/a0;", "Ls70/b;", "", "Lw70/l2;", "", "Lw70/z;", "<init>", "()V", "", "B", "([D)I", "E", "([D)Lw70/z;", "C", "()[D", "Lv70/c;", "decoder", "index", "builder", "", "checkIndex", "Ll30/j0;", m20.a.f49006c, "(Lv70/c;ILw70/z;Z)V", "Lv70/d;", "encoder", "content", "size", "F", "(Lv70/d;[DI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 extends l2<Double, double[], z> implements s70.b<double[]> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f83258c = new a0();

    private a0() {
        super(t70.a.x(kotlin.jvm.internal.k.f45118a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int k(double[] dArr) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        return dArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.l2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double[] x() {
        return new double[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.v, w70.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void n(v70.c decoder, int index, z builder, boolean checkIndex) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        kotlin.jvm.internal.s.i(builder, "builder");
        builder.e(decoder.p(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public z q(double[] dArr) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        return new z(dArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.l2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(v70.d encoder, double[] content, int size) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(content, "content");
        for (int i11 = 0; i11 < size; i11++) {
            encoder.m(getDescriptor(), i11, content[i11]);
        }
    }
}
