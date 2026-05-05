package bg;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: DefaultGenericEncryptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2.\u0010\u0011\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00100\u000f\"\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, d2 = {"Lbg/g;", "Lbg/c;", "Lbg/e;", "dateGenerator", "Lbg/j;", "jweEncryptor", "<init>", "(Lbg/e;Lbg/j;)V", "", "fieldKeyToEncrypt", "", "fieldValueToEncrypt", "publicKey", "a", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "", "Ll30/s;", "fieldsToEncrypt", "b", "(Ljava/lang/String;[Ll30/s;)Ljava/lang/String;", "Lbg/e;", "Lbg/j;", "cse_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e dateGenerator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j jweEncryptor;

    public g(e dateGenerator, j jweEncryptor) {
        s.i(dateGenerator, "dateGenerator");
        s.i(jweEncryptor, "jweEncryptor");
        this.dateGenerator = dateGenerator;
        this.jweEncryptor = jweEncryptor;
    }

    @Override // bg.c
    public String a(String fieldKeyToEncrypt, Object fieldValueToEncrypt, String publicKey) {
        s.i(fieldKeyToEncrypt, "fieldKeyToEncrypt");
        s.i(publicKey, "publicKey");
        return b(publicKey, z.a(fieldKeyToEncrypt, fieldValueToEncrypt));
    }

    public String b(String publicKey, l30.s<String, ? extends Object>... fieldsToEncrypt) {
        s.i(publicKey, "publicKey");
        s.i(fieldsToEncrypt, "fieldsToEncrypt");
        return this.jweEncryptor.b(publicKey, h.f10355a.a(this.dateGenerator.a(), r0.l((l30.s[]) Arrays.copyOf(fieldsToEncrypt, fieldsToEncrypt.length))));
    }
}
