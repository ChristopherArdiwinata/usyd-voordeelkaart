package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lw70/h;", "Ls70/b;", "", "Lw70/l2;", "", "Lw70/g;", "<init>", "()V", "", "B", "([Z)I", "E", "([Z)Lw70/g;", "C", "()[Z", "Lv70/c;", "decoder", "index", "builder", "checkIndex", "Ll30/j0;", m20.a.f49006c, "(Lv70/c;ILw70/g;Z)V", "Lv70/d;", "encoder", "content", "size", "F", "(Lv70/d;[ZI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends l2<Boolean, boolean[], g> implements s70.b<boolean[]> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f83318c = new h();

    private h() {
        super(t70.a.u(kotlin.jvm.internal.d.f45109a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int k(boolean[] zArr) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        return zArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.l2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean[] x() {
        return new boolean[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.v, w70.a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void n(v70.c decoder, int index, g builder, boolean checkIndex) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        kotlin.jvm.internal.s.i(builder, "builder");
        builder.e(decoder.q(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public g q(boolean[] zArr) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        return new g(zArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w70.l2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void A(v70.d encoder, boolean[] content, int size) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(content, "content");
        for (int i11 = 0; i11 < size; i11++) {
            encoder.s(getDescriptor(), i11, content[i11]);
        }
    }
}
