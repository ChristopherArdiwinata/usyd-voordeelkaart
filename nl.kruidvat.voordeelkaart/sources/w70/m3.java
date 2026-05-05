package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lw70/m3;", "Ls70/b;", "Ll30/i0;", "Lw70/l2;", "Ll30/h0;", "Lw70/l3;", "<init>", "()V", "", "B", "([S)I", "E", "([S)Lw70/l3;", "C", "()[S", "Lv70/c;", "decoder", "index", "builder", "", "checkIndex", "Ll30/j0;", m20.a.f49006c, "(Lv70/c;ILw70/l3;Z)V", "Lv70/d;", "encoder", "content", "size", "F", "(Lv70/d;[SI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m3 extends l2<l30.h0, l30.i0, l3> implements s70.b<l30.i0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m3 f83361c = new m3();

    private m3() {
        super(t70.a.G(l30.h0.INSTANCE));
    }

    @Override // w70.l2
    public /* bridge */ /* synthetic */ void A(v70.d dVar, l30.i0 i0Var, int i11) {
        F(dVar, i0Var.getStorage(), i11);
    }

    protected int B(short[] collectionSize) {
        kotlin.jvm.internal.s.i(collectionSize, "$this$collectionSize");
        return l30.i0.n(collectionSize);
    }

    protected short[] C() {
        return l30.i0.c(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.v, w70.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void n(v70.c decoder, int index, l3 builder, boolean checkIndex) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        kotlin.jvm.internal.s.i(builder, "builder");
        builder.e(l30.h0.b(decoder.y(getDescriptor(), index).r()));
    }

    protected l3 E(short[] toBuilder) {
        kotlin.jvm.internal.s.i(toBuilder, "$this$toBuilder");
        return new l3(toBuilder, null);
    }

    protected void F(v70.d encoder, short[] content, int size) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(content, "content");
        for (int i11 = 0; i11 < size; i11++) {
            encoder.p(getDescriptor(), i11).u(l30.i0.l(content, i11));
        }
    }

    @Override // w70.a
    public /* bridge */ /* synthetic */ int k(Object obj) {
        return B(((l30.i0) obj).getStorage());
    }

    @Override // w70.a
    public /* bridge */ /* synthetic */ Object q(Object obj) {
        return E(((l30.i0) obj).getStorage());
    }

    @Override // w70.l2
    public /* bridge */ /* synthetic */ l30.i0 x() {
        return l30.i0.b(C());
    }
}
