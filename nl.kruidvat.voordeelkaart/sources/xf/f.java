package xf;

import com.adyen.threeds2.R;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Sha256.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, d2 = {"Lxf/f;", "", "<init>", "()V", "", "byteArray", "a", "([B)[B", "", "string", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/security/MessageDigest;", "kotlin.jvm.PlatformType", "Ljava/security/MessageDigest;", "digest", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f87351a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final MessageDigest digest = MessageDigest.getInstance("SHA-256");

    private f() {
    }

    private final byte[] a(byte[] byteArray) {
        MessageDigest messageDigest = digest;
        messageDigest.reset();
        messageDigest.update(byteArray);
        byte[] bArrDigest = messageDigest.digest();
        s.h(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    public final String b(String string) {
        s.i(string, "string");
        Charset charset = x60.d.UTF_8;
        byte[] bytes = string.getBytes(charset);
        s.h(bytes, "getBytes(...)");
        return new String(a(bytes), charset);
    }
}
