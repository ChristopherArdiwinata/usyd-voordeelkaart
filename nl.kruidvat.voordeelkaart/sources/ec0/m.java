package ec0;

import android.util.Base64;
import com.adyen.threeds2.R;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: EngagementAuthToken.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0010\u0010\u0006\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "b", "(Lcom/ovolab/asw/consumer2/network/model/user/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "jsonData", "c", "([B)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: EngagementAuthToken.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementAuthTokenKt", f = "EngagementAuthToken.kt", l = {50}, m = "createAuthToken", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f25441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25442g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25441f = obj;
            this.f25442g |= Integer.MIN_VALUE;
            return m.b(null, this);
        }
    }

    /* JADX INFO: compiled from: EngagementAuthToken.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.engagement.EngagementAuthTokenKt", f = "EngagementAuthToken.kt", l = {70}, m = "getCustomerConsent", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25444b;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25443a = obj;
            this.f25444b |= Integer.MIN_VALUE;
            return m.d(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.ovolab.asw.consumer2.network.model.user.User r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            boolean r0 = r8 instanceof ec0.m.a
            if (r0 == 0) goto L13
            r0 = r8
            ec0.m$a r0 = (ec0.m.a) r0
            int r1 = r0.f25442g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25442g = r1
            goto L18
        L13:
            ec0.m$a r0 = new ec0.m$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f25441f
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f25442g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3c
            int r7 = r0.f25440e
            java.lang.Object r1 = r0.f25439d
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r0.f25438c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f25437b
            nl.kruidvat.customer.app.core.KVApp r5 = (nl.kruidvat.customer.app.core.KVApp) r5
            java.lang.Object r0 = r0.f25436a
            com.ovolab.asw.consumer2.network.model.user.User r0 = (com.ovolab.asw.consumer2.network.model.user.User) r0
            l30.v.b(r8)
            goto L8a
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            l30.v.b(r8)
            nl.kruidvat.customer.app.core.KVApp$a r8 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r8 = r8.get()
            nl.kruidvat.customer.app.core.KVApp r8 = (nl.kruidvat.customer.app.core.KVApp) r8
            java.lang.String r2 = nl.kruidvat.customer.app.core.b.b()
            if (r7 == 0) goto L5a
            java.lang.String r5 = r7.getCustomerId()
            goto L5b
        L5a:
            r5 = 0
        L5b:
            if (r5 != 0) goto L5f
            java.lang.String r5 = ""
        L5f:
            if (r7 == 0) goto L6c
            java.lang.Boolean r6 = r7.getLoyalty()
            if (r6 == 0) goto L6c
            boolean r6 = r6.booleanValue()
            goto L6d
        L6c:
            r6 = r3
        L6d:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r7)
            r0.f25436a = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.l.a(r8)
            r0.f25437b = r7
            r0.f25438c = r2
            r0.f25439d = r5
            r0.f25440e = r6
            r0.f25442g = r4
            java.lang.Object r8 = d(r0)
            if (r8 != r1) goto L88
            return r1
        L88:
            r1 = r5
            r7 = r6
        L8a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            ec0.l r0 = new ec0.l
            if (r7 == 0) goto L95
            r3 = r4
        L95:
            r0.<init>(r2, r1, r3, r8)
            com.google.gson.Gson r7 = new com.google.gson.Gson
            r7.<init>()
            java.lang.String r7 = r7.toJson(r0)
            java.lang.String r8 = "toJson(...)"
            kotlin.jvm.internal.s.h(r7, r8)
            java.nio.charset.Charset r8 = x60.d.UTF_8
            byte[] r7 = r7.getBytes(r8)
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.s.h(r7, r8)
            java.lang.String r7 = c(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ec0.m.b(com.ovolab.asw.consumer2.network.model.user.User, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final String c(byte[] jsonData) {
        kotlin.jvm.internal.s.i(jsonData, "jsonData");
        try {
            String str = (String) KVApp.INSTANCE.get().E(aa0.a.EngagementModulus);
            if (str == null) {
                str = "";
            }
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(str, 16), new BigInteger("010001", 16)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return Base64.encodeToString(cipher.doFinal(jsonData), 2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof ec0.m.b
            if (r0 == 0) goto L14
            r0 = r8
            ec0.m$b r0 = (ec0.m.b) r0
            int r1 = r0.f25444b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f25444b = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            ec0.m$b r0 = new ec0.m$b
            r0.<init>(r8)
            goto L12
        L1a:
            java.lang.Object r8 = r4.f25443a
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f25444b
            r2 = 1
            r7 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            l30.v.b(r8)     // Catch: java.lang.Throwable -> Laf
            goto L4f
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            l30.v.b(r8)
            nl.kruidvat.customer.app.core.KVApp$a r8 = nl.kruidvat.customer.app.core.KVApp.INSTANCE     // Catch: java.lang.Throwable -> Laf
            com.ovolab.asw.consumer2.network.network.ApiManager r8 = r8.getApis()     // Catch: java.lang.Throwable -> Laf
            com.ovolab.asw.consumer2.network.network.controller.ConsentController r1 = r8.getConsentController()     // Catch: java.lang.Throwable -> Laf
            com.ovolab.asw.consumer2.network.services.FieldsRequested r3 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL     // Catch: java.lang.Throwable -> Laf
            r4.f25444b = r2     // Catch: java.lang.Throwable -> Laf
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r8 = com.ovolab.asw.consumer2.network.network.controller.ConsentController.getConsentTemplates$default(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Laf
            if (r8 != r0) goto L4f
            return r0
        L4f:
            com.ovolab.asw.consumer2.network.network.ResponseApi r8 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r8     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r8 = r8.getBody()     // Catch: java.lang.Throwable -> Laf
            com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper r8 = (com.ovolab.asw.consumer2.network.model.consent.ConsentTemplatesWrapper) r8     // Catch: java.lang.Throwable -> Laf
            nl.kruidvat.customer.app.core.KVApp$a r0 = nl.kruidvat.customer.app.core.KVApp.INSTANCE     // Catch: java.lang.Throwable -> Laf
            com.ovolab.asw.consumer2.app.ConsumerApp r1 = r0.get()     // Catch: java.lang.Throwable -> Laf
            aa0.a r2 = aa0.a.EngagementCampaignConsentId     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r0 = r0.a(r1, r2)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Laf
            if (r0 != 0) goto L69
            java.lang.String r0 = "PERSONALIZED_RECOMMENDATIONS"
        L69:
            if (r8 == 0) goto Laa
            java.util.List r8 = r8.getConsentTemplates()     // Catch: java.lang.Throwable -> Laf
            if (r8 == 0) goto Laa
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Laf
        L75:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> Laf
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> Laf
            r2 = r1
            com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate r2 = (com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate) r2     // Catch: java.lang.Throwable -> Laf
            java.lang.String r2 = r2.getId()     // Catch: java.lang.Throwable -> Laf
            boolean r2 = kotlin.jvm.internal.s.e(r2, r0)     // Catch: java.lang.Throwable -> Laf
            if (r2 == 0) goto L75
            goto L8e
        L8d:
            r1 = 0
        L8e:
            com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate r1 = (com.ovolab.asw.consumer2.network.model.consent.ConsentTemplate) r1     // Catch: java.lang.Throwable -> Laf
            if (r1 != 0) goto L93
            goto Laa
        L93:
            com.ovolab.asw.consumer2.network.model.consent.Consent r8 = r1.getCurrentConsent()     // Catch: java.lang.Throwable -> Laf
            if (r8 == 0) goto La4
            java.lang.Boolean r8 = r8.getActive()     // Catch: java.lang.Throwable -> Laf
            if (r8 == 0) goto La4
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> Laf
            goto La5
        La4:
            r8 = r7
        La5:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r8)     // Catch: java.lang.Throwable -> Laf
            return r8
        Laa:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r7)     // Catch: java.lang.Throwable -> Laf
            return r8
        Laf:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ec0.m.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
