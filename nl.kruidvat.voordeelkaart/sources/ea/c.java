package ea;

import android.content.Context;
import com.adyen.threeds2.R;
import ea.b;
import kotlin.Metadata;
import l30.e;

/* JADX INFO: compiled from: MasterKey.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/content/Context;", "context", "", "keyAlias", "Lea/b$b;", "keyScheme", "", "authenticationRequired", "", "userAuthenticationValidityDurationSeconds", "requestStrongBoxBacked", "Lea/b;", "a", "(Landroid/content/Context;Ljava/lang/String;Lea/b$b;ZIZ)Lea/b;", "security-crypto-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    @e
    public static final b a(Context context, String str, b.EnumC0365b enumC0365b, boolean z11, int i11, boolean z12) {
        return new b.a(context, str).b(enumC0365b).d(z11, i11).c(z12).a();
    }

    public static /* synthetic */ b b(Context context, String str, b.EnumC0365b enumC0365b, boolean z11, int i11, boolean z12, int i12, Object obj) {
        boolean z13;
        int i13;
        b.EnumC0365b enumC0365b2;
        boolean z14;
        Context context2;
        String str2;
        if ((i12 & 2) != 0) {
            str = "_androidx_security_master_key_";
        }
        if ((i12 & 4) != 0) {
            enumC0365b = b.EnumC0365b.AES256_GCM;
        }
        if ((i12 & 8) != 0) {
            z11 = false;
        }
        if ((i12 & 16) != 0) {
            i11 = b.a();
        }
        if ((i12 & 32) != 0) {
            z13 = false;
            z14 = z11;
            i13 = i11;
            str2 = str;
            enumC0365b2 = enumC0365b;
            context2 = context;
        } else {
            z13 = z12;
            i13 = i11;
            enumC0365b2 = enumC0365b;
            z14 = z11;
            context2 = context;
            str2 = str;
        }
        return a(context2, str2, enumC0365b2, z14, i13, z13);
    }
}
