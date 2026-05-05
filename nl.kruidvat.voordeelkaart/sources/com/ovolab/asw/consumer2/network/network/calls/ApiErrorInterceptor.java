package com.ovolab.asw.consumer2.network.network.calls;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.b0;
import ve0.d0;
import ve0.w;
import z30.q;

/* JADX INFO: compiled from: ApiErrorInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012&\b\u0002\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor;", "Lve0/w;", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "Ll30/j0;", "onApiCallError", "<init>", "(Lz30/q;)V", "Lve0/w$a;", "chain", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lz30/q;", "", "language", "Ljava/lang/String;", "getLanguage", "()Ljava/lang/String;", "setLanguage", "(Ljava/lang/String;)V", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiErrorInterceptor implements w {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = ApiErrorInterceptor.class.getSimpleName();
    private String language;
    private final q<b0, d0, Throwable, j0> onApiCallError;

    /* JADX INFO: compiled from: ApiErrorInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/calls/ApiErrorInterceptor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return ApiErrorInterceptor.TAG;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApiErrorInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final String getLanguage() {
        return this.language;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws Exception {
        q<b0, d0, Throwable, j0> qVar;
        s.i(chain, "chain");
        try {
            chain.f().h();
            d0 d0VarA = chain.a(chain.f());
            if (d0VarA.x0() || (qVar = this.onApiCallError) == null) {
                return d0VarA;
            }
            qVar.invoke(chain.f(), d0VarA, null);
            return d0VarA;
        } catch (Exception e11) {
            q<b0, d0, Throwable, j0> qVar2 = this.onApiCallError;
            if (qVar2 != null) {
                qVar2.invoke(chain.f(), null, e11);
            }
            throw e11;
        }
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApiErrorInterceptor(q<? super b0, ? super d0, ? super Throwable, j0> qVar) {
        this.onApiCallError = qVar;
    }

    public /* synthetic */ ApiErrorInterceptor(q qVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : qVar);
    }
}
