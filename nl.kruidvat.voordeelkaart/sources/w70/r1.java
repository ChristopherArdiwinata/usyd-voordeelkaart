package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Lw70/r1;", "", "T", "Ls70/b;", "serializer", "<init>", "(Ls70/b;)V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/e;", "decoder", "d", "(Lv70/e;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ls70/b;", "Lu70/f;", "b", "Lu70/f;", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r1<T> implements s70.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s70.b<T> serializer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u70.f descriptor;

    public r1(s70.b<T> serializer) {
        kotlin.jvm.internal.s.i(serializer, "serializer");
        this.serializer = serializer;
        this.descriptor = new p2(serializer.getDescriptor());
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public u70.f getDescriptor() {
        return this.descriptor;
    }

    @Override // s70.a
    public T d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return decoder.E() ? (T) decoder.u(this.serializer) : (T) decoder.h();
    }

    @Override // s70.i
    public void e(v70.f encoder, T value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        if (value == null) {
            encoder.t();
        } else {
            encoder.z();
            encoder.l(this.serializer, value);
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && r1.class == other.getClass() && kotlin.jvm.internal.s.e(this.serializer, ((r1) other).serializer);
    }

    public int hashCode() {
        return this.serializer.hashCode();
    }
}
