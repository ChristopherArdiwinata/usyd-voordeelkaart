package ve0;

import com.adjust.sdk.Constants;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HttpUrl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\"\u0018\u0000 \u001f2\u00020\u0001:\u0002*-Bc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b\u0004\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010(R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0007¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001e\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00105R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b\f\u0010\u001aR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010+R\u0017\u0010=\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0011\u0010>\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b8\u0010\u001aR\u0011\u0010?\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b.\u0010\u001aR\u0011\u0010@\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b/\u0010\u001aR\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\t8G¢\u0006\u0006\u001a\u0004\b1\u00107R\u0013\u0010B\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b4\u0010\u001aR\u0013\u0010D\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\bC\u0010\u001aR\u0013\u0010E\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b-\u0010\u001a¨\u0006F"}, d2 = {"Lve0/v;", "", "", CardPaymentMethod.PAYMENT_METHOD_TYPE, "username", "password", "host", "", "port", "", "pathSegments", "queryNamesAndValues", "fragment", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/net/URL;", "v", "()Ljava/net/URL;", "Ljava/net/URI;", "u", "()Ljava/net/URI;", "name", "q", "(Ljava/lang/String;)Ljava/lang/String;", "r", "()Ljava/lang/String;", "link", "s", "(Ljava/lang/String;)Lve0/v;", "Lve0/v$a;", "k", "()Lve0/v$a;", "l", "(Ljava/lang/String;)Lve0/v$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "a", "Ljava/lang/String;", "t", "b", "c", "d", "i", "e", "I", "o", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "g", "h", "j", "Z", "()Z", "isHttps", "encodedUsername", "encodedPassword", "encodedPath", "encodedPathSegments", "encodedQuery", "p", "query", "encodedFragment", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f80875l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String scheme;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String username;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String password;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String host;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int port;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<String> pathSegments;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<String> queryNamesAndValues;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String fragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String url;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isHttps;

    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\f\u0018\u0000  2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001aJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001aJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u001aJ\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b'\u0010\u001aJ\u0017\u0010)\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b)\u0010\u001aJ\u001f\u0010,\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b0\u0010-J\u0017\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b2\u0010\u001aJ\u000f\u00103\u001a\u00020\u0000H\u0000¢\u0006\u0004\b3\u00104J\r\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u0001052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b;\u0010<R$\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010=\u001a\u0004\b>\u00109\"\u0004\b?\u0010@R\"\u0010C\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010=\u001a\u0004\bA\u00109\"\u0004\bB\u0010@R\"\u0010F\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u0010=\u001a\u0004\bD\u00109\"\u0004\bE\u0010@R$\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010=\u001a\u0004\bG\u00109\"\u0004\bH\u0010@R\"\u0010!\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010I\u001a\u0004\bJ\u0010\u0006\"\u0004\bK\u0010LR \u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00070M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010N\u001a\u0004\bO\u0010PR,\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010M8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010N\u001a\u0004\bR\u0010P\"\u0004\bS\u0010TR$\u0010X\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010=\u001a\u0004\bV\u00109\"\u0004\bW\u0010@¨\u0006Y"}, d2 = {"Lve0/v$a;", "", "<init>", "()V", "", "d", "()I", "", "input", "startPos", "limit", "Ll30/j0;", "s", "(Ljava/lang/String;II)V", "pos", "", "addTrailingSlash", "alreadyEncoded", "p", "(Ljava/lang/String;IIZZ)V", "j", "(Ljava/lang/String;)Z", "k", "n", CardPaymentMethod.PAYMENT_METHOD_TYPE, "t", "(Ljava/lang/String;)Lve0/v$a;", "username", "A", "password", "m", "host", "i", "port", "o", "(I)Lve0/v$a;", "encodedPath", "e", "query", "q", "encodedQuery", "f", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lve0/v$a;", "encodedName", "encodedValue", "a", "fragment", "g", "r", "()Lve0/v$a;", "Lve0/v;", "c", "()Lve0/v;", "toString", "()Ljava/lang/String;", "base", "l", "(Lve0/v;Ljava/lang/String;)Lve0/v$a;", "Ljava/lang/String;", "getScheme$okhttp", "z", "(Ljava/lang/String;)V", "getEncodedUsername$okhttp", "w", "encodedUsername", "getEncodedPassword$okhttp", "v", "encodedPassword", "getHost$okhttp", "x", "I", "getPort$okhttp", "y", "(I)V", "", "Ljava/util/List;", "h", "()Ljava/util/List;", "encodedPathSegments", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedQueryNamesAndValues", "getEncodedFragment$okhttp", "u", "encodedFragment", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String scheme;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private String host;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final List<String> encodedPathSegments;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private List<String> encodedQueryNamesAndValues;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private String encodedFragment;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String encodedUsername = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String encodedPassword = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int port = -1;

        /* JADX INFO: renamed from: ve0.v$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: HttpUrl.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lve0/v$a$a;", "", "<init>", "()V", "", "input", "", "pos", "limit", "g", "(Ljava/lang/String;II)I", "h", "f", "e", "INVALID_HOST", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String input, int pos, int limit) {
                int i11;
                try {
                    i11 = Integer.parseInt(Companion.b(v.INSTANCE, input, pos, limit, "", false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 > i11 || i11 >= 65536) {
                    return -1;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String input, int pos, int limit) {
                while (pos < limit) {
                    char cCharAt = input.charAt(pos);
                    if (cCharAt == '[') {
                        do {
                            pos++;
                            if (pos < limit) {
                            }
                        } while (input.charAt(pos) != ']');
                    } else if (cCharAt == ':') {
                        return pos;
                    }
                    pos++;
                }
                return limit;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String input, int pos, int limit) {
                if (limit - pos < 2) {
                    return -1;
                }
                char cCharAt = input.charAt(pos);
                if ((kotlin.jvm.internal.s.k(cCharAt, 97) >= 0 && kotlin.jvm.internal.s.k(cCharAt, R.styleable.AppCompatTheme_windowFixedWidthMajor) <= 0) || (kotlin.jvm.internal.s.k(cCharAt, 65) >= 0 && kotlin.jvm.internal.s.k(cCharAt, 90) <= 0)) {
                    while (true) {
                        pos++;
                        if (pos >= limit) {
                            break;
                        }
                        char cCharAt2 = input.charAt(pos);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return pos;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i11, int i12) {
                int i13 = 0;
                while (i11 < i12) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i13++;
                    i11++;
                }
                return i13;
            }

            private Companion() {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        private final int d() {
            int i11 = this.port;
            if (i11 != -1) {
                return i11;
            }
            Companion companion = v.INSTANCE;
            String str = this.scheme;
            kotlin.jvm.internal.s.f(str);
            return companion.c(str);
        }

        private final boolean j(String input) {
            return kotlin.jvm.internal.s.e(input, ".") || x60.r.H(input, "%2e", true);
        }

        private final boolean k(String input) {
            return kotlin.jvm.internal.s.e(input, "..") || x60.r.H(input, "%2e.", true) || x60.r.H(input, ".%2e", true) || x60.r.H(input, "%2e%2e", true);
        }

        private final void n() {
            if (this.encodedPathSegments.remove(r0.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            } else {
                this.encodedPathSegments.set(r0.size() - 1, "");
            }
        }

        private final void p(String input, int pos, int limit, boolean addTrailingSlash, boolean alreadyEncoded) {
            String strB = Companion.b(v.INSTANCE, input, pos, limit, " \"<>^`{}|/\\?#", alreadyEncoded, false, false, false, null, 240, null);
            if (j(strB)) {
                return;
            }
            if (k(strB)) {
                n();
                return;
            }
            if (this.encodedPathSegments.get(r14.size() - 1).length() == 0) {
                this.encodedPathSegments.set(r14.size() - 1, strB);
            } else {
                this.encodedPathSegments.add(strB);
            }
            if (addTrailingSlash) {
                this.encodedPathSegments.add("");
            }
        }

        private final void s(String input, int startPos, int limit) {
            if (startPos == limit) {
                return;
            }
            char cCharAt = input.charAt(startPos);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add("");
                startPos++;
            } else {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, "");
            }
            int i11 = startPos;
            while (i11 < limit) {
                int iQ = we0.d.q(input, "/\\", i11, limit);
                boolean z11 = iQ < limit;
                String str = input;
                p(str, i11, iQ, z11, true);
                if (z11) {
                    i11 = iQ + 1;
                    input = str;
                } else {
                    input = str;
                    i11 = iQ;
                }
            }
        }

        public final a A(String username) {
            kotlin.jvm.internal.s.i(username, "username");
            this.encodedUsername = Companion.b(v.INSTANCE, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a a(String encodedName, String encodedValue) {
            kotlin.jvm.internal.s.i(encodedName, "encodedName");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            kotlin.jvm.internal.s.f(list);
            Companion companion = v.INSTANCE;
            list.add(Companion.b(companion, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            kotlin.jvm.internal.s.f(list2);
            list2.add(encodedValue != null ? Companion.b(companion, encodedValue, 0, 0, " \"'<>#&=", true, false, true, false, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, null) : null);
            return this;
        }

        public final a b(String name, String value) {
            kotlin.jvm.internal.s.i(name, "name");
            if (this.encodedQueryNamesAndValues == null) {
                this.encodedQueryNamesAndValues = new ArrayList();
            }
            List<String> list = this.encodedQueryNamesAndValues;
            kotlin.jvm.internal.s.f(list);
            Companion companion = v.INSTANCE;
            list.add(Companion.b(companion, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = this.encodedQueryNamesAndValues;
            kotlin.jvm.internal.s.f(list2);
            list2.add(value != null ? Companion.b(companion, value, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        public final v c() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = v.INSTANCE;
            String strH = Companion.h(companion, this.encodedUsername, 0, 0, false, 7, null);
            String strH2 = Companion.h(companion, this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iD = d();
            List<String> list = this.encodedPathSegments;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Companion.h(v.INSTANCE, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? Companion.h(v.INSTANCE, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.encodedFragment;
            return new v(str, strH, strH2, str2, iD, arrayList2, arrayList, str4 != null ? Companion.h(v.INSTANCE, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a e(String encodedPath) {
            kotlin.jvm.internal.s.i(encodedPath, "encodedPath");
            if (x60.r.V(encodedPath, "/", false, 2, null)) {
                s(encodedPath, 0, encodedPath.length());
                return this;
            }
            throw new IllegalArgumentException(("unexpected encodedPath: " + encodedPath).toString());
        }

        public final a f(String encodedQuery) {
            Companion companion;
            String strB;
            this.encodedQueryNamesAndValues = (encodedQuery == null || (strB = Companion.b((companion = v.INSTANCE), encodedQuery, 0, 0, " \"'<>#", true, false, true, false, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, null)) == null) ? null : companion.j(strB);
            return this;
        }

        public final a g(String fragment) {
            this.encodedFragment = fragment != null ? Companion.b(v.INSTANCE, fragment, 0, 0, "", false, false, false, true, null, 187, null) : null;
            return this;
        }

        public final List<String> h() {
            return this.encodedPathSegments;
        }

        public final a i(String host) {
            kotlin.jvm.internal.s.i(host, "host");
            String strE = we0.a.e(Companion.h(v.INSTANCE, host, 0, 0, false, 7, null));
            if (strE != null) {
                this.host = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        public final a l(v base, String input) {
            String str;
            int iQ;
            int i11;
            String str2;
            int i12;
            String str3;
            boolean z11;
            int i13;
            int i14;
            int i15;
            char c11;
            int i16;
            String input2 = input;
            kotlin.jvm.internal.s.i(input2, "input");
            int iA = we0.d.A(input2, 0, 0, 3, null);
            int iC = we0.d.C(input2, iA, 0, 2, null);
            Companion companion = INSTANCE;
            int iG = companion.g(input2, iA, iC);
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            boolean z12 = true;
            int i17 = -1;
            if (iG != -1) {
                if (x60.r.S(input2, "https:", iA, true)) {
                    this.scheme = Constants.SCHEME;
                    iA += 6;
                } else {
                    if (!x60.r.S(input2, "http:", iA, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input2.substring(0, iG);
                        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.scheme = "http";
                    iA += 5;
                }
            } else {
                if (base == null) {
                    if (input2.length() > 6) {
                        str = x60.r.r1(input2, 6) + "...";
                    } else {
                        str = input2;
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str);
                }
                this.scheme = base.getScheme();
            }
            int iH = companion.h(input2, iA, iC);
            int i18 = 63;
            int i19 = 35;
            if (iH >= 2 || base == null || !kotlin.jvm.internal.s.e(base.getScheme(), this.scheme)) {
                int i21 = iA + iH;
                boolean z13 = false;
                boolean z14 = false;
                while (true) {
                    iQ = we0.d.q(input2, "@/\\?#", i21, iC);
                    int iCharAt = iQ != iC ? input2.charAt(iQ) : i17;
                    if (iCharAt == i17 || iCharAt == i19 || iCharAt == 47 || iCharAt == 92 || iCharAt == i18) {
                        break;
                    }
                    if (iCharAt == 64) {
                        if (z13) {
                            i12 = iC;
                            str3 = str4;
                            z11 = z12;
                            i13 = i17;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.encodedPassword);
                            sb3.append("%40");
                            input2 = input;
                            i14 = iQ;
                            sb3.append(Companion.b(v.INSTANCE, input2, i21, iQ, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.encodedPassword = sb3.toString();
                        } else {
                            int iP = we0.d.p(input2, ':', i21, iQ);
                            Companion companion2 = v.INSTANCE;
                            str3 = str4;
                            i13 = i17;
                            i12 = iC;
                            z11 = z12;
                            String strB = Companion.b(companion2, input2, i21, iP, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z14) {
                                strB = this.encodedUsername + "%40" + strB;
                            }
                            this.encodedUsername = strB;
                            if (iP != iQ) {
                                i15 = iQ;
                                this.encodedPassword = Companion.b(companion2, input, iP + 1, i15, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z13 = z11;
                            } else {
                                i15 = iQ;
                            }
                            input2 = input;
                            i14 = i15;
                            z14 = z11;
                        }
                        i21 = i14 + 1;
                        i17 = i13;
                        iC = i12;
                        str4 = str3;
                        z12 = z11;
                        i18 = 63;
                        i19 = 35;
                    }
                }
                i11 = iC;
                String str5 = str4;
                int i22 = i17;
                Companion companion3 = INSTANCE;
                int iF = companion3.f(input2, i21, iQ);
                int i23 = iF + 1;
                if (i23 < iQ) {
                    this.host = we0.a.e(Companion.h(v.INSTANCE, input2, i21, iF, false, 4, null));
                    int iE = companion3.e(input2, i23, iQ);
                    this.port = iE;
                    if (iE == i22) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = input2.substring(i23, iQ);
                        kotlin.jvm.internal.s.h(strSubstring2, str5);
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                    str2 = str5;
                } else {
                    str2 = str5;
                    Companion companion4 = v.INSTANCE;
                    this.host = we0.a.e(Companion.h(companion4, input2, i21, iF, false, 4, null));
                    String str6 = this.scheme;
                    kotlin.jvm.internal.s.f(str6);
                    this.port = companion4.c(str6);
                }
                if (this.host == null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = input2.substring(i21, iF);
                    kotlin.jvm.internal.s.h(strSubstring3, str2);
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iA = iQ;
            } else {
                this.encodedUsername = base.g();
                this.encodedPassword = base.c();
                this.host = base.getHost();
                this.port = base.getPort();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(base.e());
                if (iA == iC || input2.charAt(iA) == '#') {
                    f(base.f());
                }
                i11 = iC;
            }
            int i24 = i11;
            int iQ2 = we0.d.q(input2, "?#", iA, i24);
            s(input2, iA, iQ2);
            if (iQ2 >= i24 || input2.charAt(iQ2) != '?') {
                c11 = '#';
                i16 = iQ2;
            } else {
                c11 = '#';
                int iP2 = we0.d.p(input2, '#', iQ2, i24);
                Companion companion5 = v.INSTANCE;
                this.encodedQueryNamesAndValues = companion5.j(Companion.b(companion5, input2, iQ2 + 1, iP2, " \"'<>#", true, false, true, false, null, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null));
                i16 = iP2;
            }
            if (i16 < i24 && input2.charAt(i16) == c11) {
                this.encodedFragment = Companion.b(v.INSTANCE, input2, i16 + 1, i24, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a m(String password) {
            kotlin.jvm.internal.s.i(password, "password");
            this.encodedPassword = Companion.b(v.INSTANCE, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a o(int port) {
            if (1 <= port && port < 65536) {
                this.port = port;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + port).toString());
        }

        public final a q(String query) {
            Companion companion;
            String strB;
            this.encodedQueryNamesAndValues = (query == null || (strB = Companion.b((companion = v.INSTANCE), query, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : companion.j(strB);
            return this;
        }

        public final a r() {
            String str = this.host;
            this.host = str != null ? new x60.o("[\"<>^`{|}]").k(str, "") : null;
            int size = this.encodedPathSegments.size();
            for (int i11 = 0; i11 < size; i11++) {
                List<String> list = this.encodedPathSegments;
                list.set(i11, Companion.b(v.INSTANCE, list.get(i11), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    String str2 = list2.get(i12);
                    list2.set(i12, str2 != null ? Companion.b(v.INSTANCE, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.encodedFragment;
            this.encodedFragment = str3 != null ? Companion.b(v.INSTANCE, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a t(String scheme) {
            kotlin.jvm.internal.s.i(scheme, "scheme");
            if (x60.r.H(scheme, "http", true)) {
                this.scheme = "http";
                return this;
            }
            if (x60.r.H(scheme, Constants.SCHEME, true)) {
                this.scheme = Constants.SCHEME;
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.scheme
                if (r1 == 0) goto L12
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L17
            L12:
                java.lang.String r1 = "//"
                r0.append(r1)
            L17:
                java.lang.String r1 = r6.encodedUsername
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L22
                goto L2a
            L22:
                java.lang.String r1 = r6.encodedPassword
                int r1 = r1.length()
                if (r1 <= 0) goto L44
            L2a:
                java.lang.String r1 = r6.encodedUsername
                r0.append(r1)
                java.lang.String r1 = r6.encodedPassword
                int r1 = r1.length()
                if (r1 <= 0) goto L3f
                r0.append(r2)
                java.lang.String r1 = r6.encodedPassword
                r0.append(r1)
            L3f:
                r1 = 64
                r0.append(r1)
            L44:
                java.lang.String r1 = r6.host
                if (r1 == 0) goto L69
                kotlin.jvm.internal.s.f(r1)
                r3 = 2
                r4 = 0
                r5 = 0
                boolean r1 = x60.r.a0(r1, r2, r5, r3, r4)
                if (r1 == 0) goto L64
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.host
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L69
            L64:
                java.lang.String r1 = r6.host
                r0.append(r1)
            L69:
                int r1 = r6.port
                r3 = -1
                if (r1 != r3) goto L72
                java.lang.String r1 = r6.scheme
                if (r1 == 0) goto L8b
            L72:
                int r1 = r6.d()
                java.lang.String r3 = r6.scheme
                if (r3 == 0) goto L85
                ve0.v$b r4 = ve0.v.INSTANCE
                kotlin.jvm.internal.s.f(r3)
                int r3 = r4.c(r3)
                if (r1 == r3) goto L8b
            L85:
                r0.append(r2)
                r0.append(r1)
            L8b:
                ve0.v$b r1 = ve0.v.INSTANCE
                java.util.List<java.lang.String> r2 = r6.encodedPathSegments
                r1.i(r2, r0)
                java.util.List<java.lang.String> r2 = r6.encodedQueryNamesAndValues
                if (r2 == 0) goto La3
                r2 = 63
                r0.append(r2)
                java.util.List<java.lang.String> r2 = r6.encodedQueryNamesAndValues
                kotlin.jvm.internal.s.f(r2)
                r1.k(r2, r0)
            La3:
                java.lang.String r1 = r6.encodedFragment
                if (r1 == 0) goto Lb1
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.encodedFragment
                r0.append(r1)
            Lb1:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.s.h(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ve0.v.a.toString():java.lang.String");
        }

        public final void u(String str) {
            this.encodedFragment = str;
        }

        public final void v(String str) {
            kotlin.jvm.internal.s.i(str, "<set-?>");
            this.encodedPassword = str;
        }

        public final void w(String str) {
            kotlin.jvm.internal.s.i(str, "<set-?>");
            this.encodedUsername = str;
        }

        public final void x(String str) {
            this.host = str;
        }

        public final void y(int i11) {
            this.port = i11;
        }

        public final void z(String str) {
            this.scheme = str;
        }
    }

    /* JADX INFO: renamed from: ve0.v$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0019\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\n*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J]\u0010\u0018\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00050\u001d2\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0000¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0000¢\u0006\u0004\b#\u0010\"J\u001b\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050$*\u00020\u0005H\u0000¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020'*\u00020\u0005H\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u0004\u0018\u00010'*\u00020\u0005H\u0007¢\u0006\u0004\b*\u0010)J1\u0010+\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b+\u0010,Jc\u0010-\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00102\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b6\u00100R\u0014\u00107\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u00108\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b8\u00100R\u0014\u00109\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u00100R\u0014\u0010:\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b:\u00100R\u0014\u0010;\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u00100R\u0014\u0010<\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b<\u00100R\u0014\u0010=\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u00100¨\u0006>"}, d2 = {"Lve0/v$b;", "", "<init>", "()V", "Ljf0/e;", "", "encoded", "", "pos", "limit", "", "plusIsSpace", "Ll30/j0;", "m", "(Ljf0/e;Ljava/lang/String;IIZ)V", "e", "(Ljava/lang/String;II)Z", "input", "encodeSet", "alreadyEncoded", "strict", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", "l", "(Ljf0/e;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", CardPaymentMethod.PAYMENT_METHOD_TYPE, "c", "(Ljava/lang/String;)I", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", "i", "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "k", "", "j", "(Ljava/lang/String;)Ljava/util/List;", "Lve0/v;", "d", "(Ljava/lang/String;)Lve0/v;", "f", "g", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "a", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "FORM_ENCODE_SET", "Ljava/lang/String;", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "", "HEX_DIGITS", "[C", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String b(Companion companion, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 8) != 0) {
                z11 = false;
            }
            if ((i13 & 16) != 0) {
                z12 = false;
            }
            if ((i13 & 32) != 0) {
                z13 = false;
            }
            if ((i13 & 64) != 0) {
                z14 = false;
            }
            if ((i13 & 128) != 0) {
                charset = null;
            }
            return companion.a(str, i11, i12, str2, z11, z12, z13, z14, charset);
        }

        private final boolean e(String str, int i11, int i12) {
            int i13 = i11 + 2;
            return i13 < i12 && str.charAt(i11) == '%' && we0.d.H(str.charAt(i11 + 1)) != -1 && we0.d.H(str.charAt(i13)) != -1;
        }

        public static /* synthetic */ String h(Companion companion, String str, int i11, int i12, boolean z11, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 4) != 0) {
                z11 = false;
            }
            return companion.g(str, i11, i12, z11);
        }

        private final void l(jf0.e eVar, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset) throws EOFException {
            int iCharCount = i11;
            jf0.e eVar2 = null;
            while (iCharCount < i12) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z13) {
                        eVar.f0(z11 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z14)) {
                            if (!x60.r.a0(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z11 && (!z12 || e(str, iCharCount, i12))))) {
                                eVar.j2(iCodePointAt);
                            }
                        }
                        if (eVar2 == null) {
                            eVar2 = new jf0.e();
                        }
                        if (charset == null || kotlin.jvm.internal.s.e(charset, StandardCharsets.UTF_8)) {
                            eVar2.j2(iCodePointAt);
                        } else {
                            eVar2.d2(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!eVar2.a1()) {
                            byte b11 = eVar2.readByte();
                            eVar.writeByte(37);
                            eVar.writeByte(v.f80875l[((b11 & 255) >> 4) & 15]);
                            eVar.writeByte(v.f80875l[b11 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void m(jf0.e eVar, String str, int i11, int i12, boolean z11) {
            int i13;
            while (i11 < i12) {
                int iCodePointAt = str.codePointAt(i11);
                if (iCodePointAt == 37 && (i13 = i11 + 2) < i12) {
                    int iH = we0.d.H(str.charAt(i11 + 1));
                    int iH2 = we0.d.H(str.charAt(i13));
                    if (iH == -1 || iH2 == -1) {
                        eVar.j2(iCodePointAt);
                        i11 += Character.charCount(iCodePointAt);
                    } else {
                        eVar.writeByte((iH << 4) + iH2);
                        i11 = Character.charCount(iCodePointAt) + i13;
                    }
                } else if (iCodePointAt == 43 && z11) {
                    eVar.writeByte(32);
                    i11++;
                } else {
                    eVar.j2(iCodePointAt);
                    i11 += Character.charCount(iCodePointAt);
                }
            }
        }

        public final String a(String str, int i11, int i12, String encodeSet, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset) throws EOFException {
            kotlin.jvm.internal.s.i(str, "<this>");
            kotlin.jvm.internal.s.i(encodeSet, "encodeSet");
            int iCharCount = i11;
            while (iCharCount < i12) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z14) || x60.r.a0(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z11 || (z12 && !e(str, iCharCount, i12)))) || (iCodePointAt == 43 && z13)))) {
                    jf0.e eVar = new jf0.e();
                    eVar.l0(str, i11, iCharCount);
                    l(eVar, str, iCharCount, i12, encodeSet, z11, z12, z13, z14, charset);
                    return eVar.c1();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i11, i12);
            kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int c(String scheme) {
            kotlin.jvm.internal.s.i(scheme, "scheme");
            if (kotlin.jvm.internal.s.e(scheme, "http")) {
                return 80;
            }
            return kotlin.jvm.internal.s.e(scheme, Constants.SCHEME) ? 443 : -1;
        }

        public final v d(String str) {
            kotlin.jvm.internal.s.i(str, "<this>");
            return new a().l(null, str).c();
        }

        public final v f(String str) {
            kotlin.jvm.internal.s.i(str, "<this>");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i11, int i12, boolean z11) {
            kotlin.jvm.internal.s.i(str, "<this>");
            for (int i13 = i11; i13 < i12; i13++) {
                char cCharAt = str.charAt(i13);
                if (cCharAt == '%' || (cCharAt == '+' && z11)) {
                    jf0.e eVar = new jf0.e();
                    eVar.l0(str, i11, i13);
                    m(eVar, str, i13, i12, z11);
                    return eVar.c1();
                }
            }
            String strSubstring = str.substring(i11, i12);
            kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void i(List<String> list, StringBuilder out) {
            kotlin.jvm.internal.s.i(list, "<this>");
            kotlin.jvm.internal.s.i(out, "out");
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                out.append('/');
                out.append(list.get(i11));
            }
        }

        public final List<String> j(String str) {
            kotlin.jvm.internal.s.i(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 <= str.length()) {
                String str2 = str;
                int iN0 = x60.r.n0(str2, '&', i11, false, 4, null);
                if (iN0 == -1) {
                    iN0 = str2.length();
                }
                int iN02 = x60.r.n0(str2, '=', i11, false, 4, null);
                if (iN02 == -1 || iN02 > iN0) {
                    String strSubstring = str2.substring(i11, iN0);
                    kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i11, iN02);
                    kotlin.jvm.internal.s.h(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iN02 + 1, iN0);
                    kotlin.jvm.internal.s.h(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i11 = iN0 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(List<String> list, StringBuilder out) {
            kotlin.jvm.internal.s.i(list, "<this>");
            kotlin.jvm.internal.s.i(out, "out");
            f40.e eVarV = f40.k.v(f40.k.w(0, list.size()), 2);
            int iF = eVarV.getFirst();
            int iG = eVarV.getLast();
            int iH = eVarV.getStep();
            if ((iH <= 0 || iF > iG) && (iH >= 0 || iG > iF)) {
                return;
            }
            while (true) {
                String str = list.get(iF);
                String str2 = list.get(iF + 1);
                if (iF > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (iF == iG) {
                    return;
                } else {
                    iF += iH;
                }
            }
        }

        private Companion() {
        }
    }

    public v(String scheme, String username, String password, String host, int i11, List<String> pathSegments, List<String> list, String str, String url) {
        kotlin.jvm.internal.s.i(scheme, "scheme");
        kotlin.jvm.internal.s.i(username, "username");
        kotlin.jvm.internal.s.i(password, "password");
        kotlin.jvm.internal.s.i(host, "host");
        kotlin.jvm.internal.s.i(pathSegments, "pathSegments");
        kotlin.jvm.internal.s.i(url, "url");
        this.scheme = scheme;
        this.username = username;
        this.password = password;
        this.host = host;
        this.port = i11;
        this.pathSegments = pathSegments;
        this.queryNamesAndValues = list;
        this.fragment = str;
        this.url = url;
        this.isHttps = kotlin.jvm.internal.s.e(scheme, Constants.SCHEME);
    }

    public static final v h(String str) {
        return INSTANCE.d(str);
    }

    public static final v m(String str) {
        return INSTANCE.f(str);
    }

    public final String b() {
        if (this.fragment == null) {
            return null;
        }
        String strSubstring = this.url.substring(x60.r.n0(this.url, '#', 0, false, 6, null) + 1);
        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.password.length() == 0) {
            return "";
        }
        String strSubstring = this.url.substring(x60.r.n0(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1, x60.r.n0(this.url, '@', 0, false, 6, null));
        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iN0 = x60.r.n0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        String strSubstring = this.url.substring(iN0, we0.d.q(str, "?#", iN0, str.length()));
        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List<String> e() {
        int iN0 = x60.r.n0(this.url, '/', this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        int iQ = we0.d.q(str, "?#", iN0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iN0 < iQ) {
            int i11 = iN0 + 1;
            int iP = we0.d.p(this.url, '/', i11, iQ);
            String strSubstring = this.url.substring(i11, iP);
            kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iN0 = iP;
        }
        return arrayList;
    }

    public boolean equals(Object other) {
        return (other instanceof v) && kotlin.jvm.internal.s.e(((v) other).url, this.url);
    }

    public final String f() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iN0 = x60.r.n0(this.url, '?', 0, false, 6, null) + 1;
        String str = this.url;
        String strSubstring = this.url.substring(iN0, we0.d.p(str, '#', iN0, str.length()));
        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String strSubstring = this.url.substring(length, we0.d.q(str, ":@", length, str.length()));
        kotlin.jvm.internal.s.h(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsHttps() {
        return this.isHttps;
    }

    public final a k() {
        a aVar = new a();
        aVar.z(this.scheme);
        aVar.w(g());
        aVar.v(c());
        aVar.x(this.host);
        aVar.y(this.port != INSTANCE.c(this.scheme) ? this.port : -1);
        aVar.h().clear();
        aVar.h().addAll(e());
        aVar.f(f());
        aVar.u(b());
        return aVar;
    }

    public final a l(String link) {
        kotlin.jvm.internal.s.i(link, "link");
        try {
            return new a().l(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List<String> n() {
        return this.pathSegments;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    public final String p() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        INSTANCE.k(this.queryNamesAndValues, sb2);
        return sb2.toString();
    }

    public final String q(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        f40.e eVarV = f40.k.v(f40.k.w(0, list.size()), 2);
        int iF = eVarV.getFirst();
        int iG = eVarV.getLast();
        int iH = eVarV.getStep();
        if ((iH > 0 && iF <= iG) || (iH < 0 && iG <= iF)) {
            while (!kotlin.jvm.internal.s.e(name, this.queryNamesAndValues.get(iF))) {
                if (iF != iG) {
                    iF += iH;
                }
            }
            return this.queryNamesAndValues.get(iF + 1);
        }
        return null;
    }

    public final String r() {
        a aVarL = l("/...");
        kotlin.jvm.internal.s.f(aVarL);
        return aVarL.A("").m("").c().getUrl();
    }

    public final v s(String link) {
        kotlin.jvm.internal.s.i(link, "link");
        a aVarL = l(link);
        if (aVarL != null) {
            return aVarL.c();
        }
        return null;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public final URI u() {
        String string = k().r().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e11) {
            try {
                URI uriCreate = URI.create(new x60.o("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").k(string, ""));
                kotlin.jvm.internal.s.h(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e11);
            }
        }
    }

    public final URL v() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e11) {
            throw new RuntimeException(e11);
        }
    }
}
