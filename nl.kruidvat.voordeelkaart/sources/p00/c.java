package p00;

import com.adyen.threeds2.R;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import w30.a;
import x60.r;

/* JADX INFO: compiled from: CryptoUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lp00/c;", "", "", "keyString", "algorithm", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "cipherText", "Ljavax/crypto/spec/SecretKeySpec;", "key", "Ljavax/crypto/spec/IvParameterSpec;", "iv", "a", "(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;Ljavax/crypto/spec/IvParameterSpec;)Ljava/lang/String;", "inputText", "c", "Ljava/lang/String;", "b", "Ljavax/crypto/spec/SecretKeySpec;", "_key", "d", "Ljavax/crypto/spec/IvParameterSpec;", "_vector", "", "e", "()[B", "keyValue", "lib"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String keyString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String algorithm;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SecretKeySpec _key;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final IvParameterSpec _vector;

    public c(String keyString, String algorithm) {
        s.i(keyString, "keyString");
        s.i(algorithm, "algorithm");
        this.keyString = keyString;
        this.algorithm = algorithm;
        this._key = new SecretKeySpec(e(), "AES");
        byte[] bArr = new byte[16];
        Arrays.fill(bArr, (byte) 0);
        this._vector = new IvParameterSpec(bArr);
    }

    public static /* synthetic */ String b(c cVar, String str, SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            secretKeySpec = cVar._key;
        }
        if ((i11 & 4) != 0) {
            ivParameterSpec = cVar._vector;
        }
        return cVar.a(str, secretKeySpec, ivParameterSpec);
    }

    public static /* synthetic */ String d(c cVar, String str, SecretKeySpec secretKeySpec, IvParameterSpec ivParameterSpec, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            secretKeySpec = cVar._key;
        }
        if ((i11 & 4) != 0) {
            ivParameterSpec = cVar._vector;
        }
        return cVar.c(str, secretKeySpec, ivParameterSpec);
    }

    private final byte[] e() {
        byte[] bytes = this.keyString.getBytes(x60.d.UTF_8);
        s.h(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 16);
        s.h(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final String a(String cipherText, SecretKeySpec key, IvParameterSpec iv2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrH;
        s.i(cipherText, "cipherText");
        s.i(key, "key");
        s.i(iv2, "iv");
        Cipher cipher = Cipher.getInstance(this.algorithm);
        cipher.init(2, key, iv2);
        try {
            bArrH = w30.a.h(w30.a.INSTANCE, cipherText, 0, 0, 6, null);
        } catch (Throwable unused) {
            bArrH = w30.a.h(w30.a.INSTANCE, r.m1(r.P(r.P(cipherText, "\n", "", false, 4, null), "&#10;", "", false, 4, null)).toString(), 0, 0, 6, null);
        }
        byte[] bArrDoFinal = cipher.doFinal(bArrH);
        s.f(bArrDoFinal);
        return new String(bArrDoFinal, x60.d.UTF_8);
    }

    public final String c(String inputText, SecretKeySpec key, IvParameterSpec iv2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        s.i(inputText, "inputText");
        s.i(key, "key");
        s.i(iv2, "iv");
        Cipher cipher = Cipher.getInstance(this.algorithm);
        cipher.init(1, key, iv2);
        byte[] bytes = inputText.getBytes(x60.d.UTF_8);
        s.h(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        a.Companion companion = w30.a.INSTANCE;
        s.f(bArrDoFinal);
        return w30.a.m(companion, bArrDoFinal, 0, 0, 6, null);
    }
}
