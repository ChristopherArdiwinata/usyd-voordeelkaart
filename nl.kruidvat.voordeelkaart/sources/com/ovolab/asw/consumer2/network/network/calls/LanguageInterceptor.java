package com.ovolab.asw.consumer2.network.network.calls;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.d0;
import ve0.v;
import ve0.w;
import x60.r;

/* JADX INFO: compiled from: LanguageInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/calls/LanguageInterceptor;", "Lve0/w;", "<init>", "()V", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "", "language", "Ljava/lang/String;", "getLanguage", "()Ljava/lang/String;", "setLanguage", "(Ljava/lang/String;)V", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LanguageInterceptor implements w {
    private String language;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = LanguageInterceptor.class.getSimpleName();
    private static final String LANG_QUERYSTRING = "lang";

    /* JADX INFO: compiled from: LanguageInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/calls/LanguageInterceptor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "LANG_QUERYSTRING", "getLANG_QUERYSTRING", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getLANG_QUERYSTRING() {
            return LanguageInterceptor.LANG_QUERYSTRING;
        }

        public final String getTAG() {
            return LanguageInterceptor.TAG;
        }

        private Companion() {
        }
    }

    public final String getLanguage() {
        return this.language;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws IOException {
        s.i(chain, "chain");
        String str = this.language;
        if (str != null) {
            b0 b0VarF = chain.f();
            v url = b0VarF.getUrl();
            String str2 = LANG_QUERYSTRING;
            String strQ = url.q(str2);
            if (strQ == null || r.q0(strQ)) {
                url = url.k().b(str2, str).c();
            }
            d0 d0VarA = chain.a(b0VarF.h().l(url).b());
            if (d0VarA != null) {
                return d0VarA;
            }
        }
        return chain.a(chain.f());
    }

    public final void setLanguage(String str) {
        this.language = str;
    }
}
