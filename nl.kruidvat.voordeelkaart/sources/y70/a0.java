package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ly70/a0;", "Ly70/c;", "Lx70/b;", "json", "Lx70/h;", "value", "", "polymorphicDiscriminator", "<init>", "(Lx70/b;Lx70/h;Ljava/lang/String;)V", "Lu70/f;", "descriptor", "", "C", "(Lu70/f;)I", "tag", "m0", "(Ljava/lang/String;)Lx70/h;", "h", "Lx70/h;", "A0", "()Lx70/h;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final x70.h value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(x70.b json, x70.h value, String str) {
        super(json, value, str, null);
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(value, "value");
        this.value = value;
        d0("primitive");
    }

    @Override // y70.c
    /* JADX INFO: renamed from: A0, reason: from getter */
    public x70.h getValue() {
        return this.value;
    }

    @Override // v70.c
    public int C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y70.c
    public x70.h m0(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        if (tag == "primitive") {
            return getValue();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }
}
