package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u70.e;

/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lw70/p3;", "Ls70/b;", "Lz60/b;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lz60/b;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lz60/b;", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p3 implements s70.b<z60.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p3 f83382a = new p3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final u70.f descriptor = new PrimitiveDescriptor("kotlin.uuid.Uuid", e.i.f75350a);

    private p3() {
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return descriptor;
    }

    @Override // s70.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public z60.b d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return z60.b.INSTANCE.e(decoder.A());
    }

    @Override // s70.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, z60.b value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        encoder.F(value.toString());
    }
}
