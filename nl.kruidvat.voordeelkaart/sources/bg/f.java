package bg;

import ag.EncryptedCard;
import com.adyen.checkout.cse.EncryptionException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DefaultCardEncryptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lbg/f;", "Lbg/b;", "Lbg/c;", "genericEncryptor", "<init>", "(Lbg/c;)V", "Lag/b;", "unencryptedCard", "", "publicKey", "Lag/a;", "a", "(Lag/b;Ljava/lang/String;)Lag/a;", "bin", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lbg/c;", "cse_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c genericEncryptor;

    public f(c genericEncryptor) {
        s.i(genericEncryptor, "genericEncryptor");
        this.genericEncryptor = genericEncryptor;
    }

    @Override // bg.b
    public EncryptedCard a(ag.b unencryptedCard, String publicKey) {
        String strA;
        String strA2;
        s.i(unencryptedCard, "unencryptedCard");
        s.i(publicKey, "publicKey");
        try {
            String number = unencryptedCard.getNumber();
            String strA3 = number != null ? this.genericEncryptor.a("number", number, publicKey) : null;
            if (unencryptedCard.getExpiryMonth() != null && unencryptedCard.getExpiryYear() != null) {
                strA = this.genericEncryptor.a("expiryMonth", unencryptedCard.getExpiryMonth(), publicKey);
                strA2 = this.genericEncryptor.a("expiryYear", unencryptedCard.getExpiryYear(), publicKey);
            } else {
                if (unencryptedCard.getExpiryMonth() != null || unencryptedCard.getExpiryYear() != null) {
                    throw new EncryptionException("Both expiryMonth and expiryYear need to be set for encryption.", null);
                }
                strA = null;
                strA2 = null;
            }
            String cvc = unencryptedCard.getCvc();
            return new EncryptedCard(strA3, strA, strA2, cvc != null ? this.genericEncryptor.a("cvc", cvc, publicKey) : null);
        } catch (IllegalStateException e11) {
            String message = e11.getMessage();
            if (message == null) {
                message = "No message.";
            }
            throw new EncryptionException(message, e11);
        }
    }

    @Override // bg.b
    public String b(String bin, String publicKey) {
        s.i(bin, "bin");
        s.i(publicKey, "publicKey");
        return this.genericEncryptor.a("binValue", bin, publicKey);
    }
}
