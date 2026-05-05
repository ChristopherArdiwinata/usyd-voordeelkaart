package kotlin;

import android.net.Uri;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavUri.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le9/b2;", "", "<init>", "()V", "", "s", "allow", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "uriString", "Landroid/net/Uri;", "d", "(Ljava/lang/String;)Landroid/net/Uri;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1809b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1809b2 f25062a = new C1809b2();

    private C1809b2() {
    }

    public static /* synthetic */ String c(C1809b2 c1809b2, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return c1809b2.b(str, str2);
    }

    public final String a(String s11) {
        s.i(s11, "s");
        String strDecode = Uri.decode(s11);
        s.h(strDecode, "decode(...)");
        return strDecode;
    }

    public final String b(String s11, String allow) {
        s.i(s11, "s");
        String strEncode = Uri.encode(s11, allow);
        s.h(strEncode, "encode(...)");
        return strEncode;
    }

    public final Uri d(String uriString) {
        s.i(uriString, "uriString");
        Uri uri = Uri.parse(uriString);
        s.h(uri, "parse(...)");
        return uri;
    }
}
