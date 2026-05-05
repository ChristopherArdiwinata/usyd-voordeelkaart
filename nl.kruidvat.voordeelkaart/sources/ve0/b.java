package ve0;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Authenticator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lve0/b;", "", "Lve0/f0;", "route", "Lve0/d0;", "response", "Lve0/b0;", "authenticate", "(Lve0/f0;Lve0/d0;)Lve0/b0;", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f80644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f80642b = new Companion.C1190a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f80643c = new xe0.a(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: ve0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Authenticator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001¨\u0006\t"}, d2 = {"Lve0/b$a;", "", "<init>", "()V", "Lve0/b;", "JAVA_NET_AUTHENTICATOR", "Lve0/b;", "NONE", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f80644a = new Companion();

        /* JADX INFO: renamed from: ve0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Authenticator.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lve0/b$a$a;", "Lve0/b;", "<init>", "()V", "Lve0/f0;", "route", "Lve0/d0;", "response", "Lve0/b0;", "authenticate", "(Lve0/f0;Lve0/d0;)Lve0/b0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        private static final class C1190a implements b {
            @Override // ve0.b
            public b0 authenticate(f0 route, d0 response) {
                kotlin.jvm.internal.s.i(response, "response");
                return null;
            }
        }

        private Companion() {
        }
    }

    b0 authenticate(f0 route, d0 response) throws IOException;
}
