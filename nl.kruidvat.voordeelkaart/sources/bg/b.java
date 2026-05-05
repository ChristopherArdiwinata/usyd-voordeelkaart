package bg;

import ag.EncryptedCard;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseCardEncryptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lbg/b;", "", "Lag/b;", "unencryptedCard", "", "publicKey", "Lag/a;", "a", "(Lag/b;Ljava/lang/String;)Lag/a;", "bin", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cse_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {
    EncryptedCard a(ag.b unencryptedCard, String publicKey);

    String b(String bin, String publicKey);
}
