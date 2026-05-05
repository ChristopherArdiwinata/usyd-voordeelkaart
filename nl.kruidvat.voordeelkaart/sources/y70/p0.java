package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lx70/b;", "", "discriminator", "Lx70/b0;", "element", "Ls70/a;", "deserializer", "a", "(Lx70/b;Ljava/lang/String;Lx70/b0;Ls70/a;)Ljava/lang/Object;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {
    public static final <T> T a(x70.b bVar, String discriminator, x70.b0 element, s70.a<? extends T> deserializer) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        kotlin.jvm.internal.s.i(discriminator, "discriminator");
        kotlin.jvm.internal.s.i(element, "element");
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) new d0(bVar, element, discriminator, deserializer.getDescriptor()).u(deserializer);
    }
}
