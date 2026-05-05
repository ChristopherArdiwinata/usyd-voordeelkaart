package x70;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lx70/y;", "Lx70/e0;", "<init>", "()V", "Ls70/b;", "serializer", "()Ls70/b;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "content", "", "c", "()Z", "isString", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h(with = z.class)
public final class y extends e0 {
    public static final y INSTANCE = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static final String content = Address.ADDRESS_NULL_PLACEHOLDER;

    private y() {
        super(null);
    }

    @Override // x70.e0
    /* JADX INFO: renamed from: b */
    public String getContent() {
        return content;
    }

    @Override // x70.e0
    /* JADX INFO: renamed from: c */
    public boolean getIsString() {
        return false;
    }

    public final s70.b<y> serializer() {
        return z.f86269a;
    }
}
