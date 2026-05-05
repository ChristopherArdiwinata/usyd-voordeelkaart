package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "", "name", "Ls70/b;", "primitiveSerializer", "Lu70/f;", "a", "(Ljava/lang/String;Ls70/b;)Lu70/f;", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: InlineClassDescriptor.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"w70/r0$a", "Lw70/l0;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lv70/f;", "encoder", "value", "Ll30/j0;", "e", "(Lv70/f;Ljava/lang/Object;)V", "Lv70/e;", "decoder", "d", "(Lv70/e;)Ljava/lang/Object;", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements l0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s70.b<T> f83390a;

        a(s70.b<T> bVar) {
            this.f83390a = bVar;
        }

        @Override // s70.b, s70.i, s70.a
        /* JADX INFO: renamed from: a */
        public u70.f getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // w70.l0
        public /* bridge */ s70.b<?>[] c() {
            return super.c();
        }

        @Override // s70.a
        public T d(v70.e decoder) {
            kotlin.jvm.internal.s.i(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // s70.i
        public void e(v70.f encoder, T value) {
            kotlin.jvm.internal.s.i(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // w70.l0
        public s70.b<?>[] f() {
            return new s70.b[]{this.f83390a};
        }
    }

    public static final <T> u70.f a(String name, s70.b<T> primitiveSerializer) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(primitiveSerializer, "primitiveSerializer");
        return new q0(name, new a(primitiveSerializer));
    }
}
