package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: ConfigurationsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0013j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lna0/k;", "", "<init>", "()V", "", "forced", "Ll30/j0;", "e", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Laa0/a;", "hybrisKey", "a", "(Laa0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Laa0/a;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "configurations", "Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "c", "()Lcom/ovolab/asw/consumer2/network/network/controller/ConfigurationsController;", "configurationController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, String> configurations = new HashMap<>();

    /* JADX INFO: compiled from: ConfigurationsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ConfigurationsRepository", f = "ConfigurationsRepository.kt", l = {28}, m = "getConfiguration", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f51917b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51919d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51917b = obj;
            this.f51919d |= Integer.MIN_VALUE;
            return k.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: ConfigurationsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ConfigurationsRepository", f = "ConfigurationsRepository.kt", l = {18}, m = "getHybrisConfigurations", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f51920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f51921b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51923d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51921b = obj;
            this.f51923d |= Integer.MIN_VALUE;
            return k.this.e(false, this);
        }
    }

    private final ConfigurationsController c() {
        return KVApp.INSTANCE.getApis().getConfigurationsController();
    }

    public static /* synthetic */ Object f(k kVar, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return kVar.e(z11, continuation);
    }

    public final Object a(aa0.a aVar, Continuation<? super String> continuation) {
        String configurationString = KVApp.INSTANCE.get().getConfigurationString(aVar.name());
        if (configurationString == null) {
            return null;
        }
        Object objB = b(configurationString, continuation);
        return objB == q30.b.f() ? objB : (String) objB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof na0.k.a
            if (r0 == 0) goto L13
            r0 = r6
            na0.k$a r0 = (na0.k.a) r0
            int r1 = r0.f51919d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51919d = r1
            goto L18
        L13:
            na0.k$a r0 = new na0.k$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f51917b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f51919d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f51916a
            java.lang.String r5 = (java.lang.String) r5
            l30.v.b(r6)
            goto L51
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r6)
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r4.configurations
            java.lang.Object r6 = r6.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L76
            com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController r6 = r4.c()
            r0.f51916a = r5
            r0.f51919d = r3
            java.lang.Object r6 = r6.getConfigurationsValue(r5, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r6
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            boolean r0 = r0.isSuccessful()
            r1 = 0
            if (r0 == 0) goto L5c
            goto L5d
        L5c:
            r6 = r1
        L5d:
            com.ovolab.asw.consumer2.network.network.ResponseApi r6 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r6
            if (r6 == 0) goto L75
            java.lang.Object r6 = r6.getBody()
            com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue r6 = (com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue) r6
            if (r6 == 0) goto L75
            java.lang.String r6 = r6.getValue()
            if (r6 == 0) goto L75
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r4.configurations
            r0.put(r5, r6)
            return r6
        L75:
            return r1
        L76:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.k.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String d(aa0.a hybrisKey) {
        kotlin.jvm.internal.s.i(hybrisKey, "hybrisKey");
        String configurationString = KVApp.INSTANCE.get().getConfigurationString(hybrisKey.name());
        if (configurationString != null) {
            return this.configurations.get(configurationString);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(boolean r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof na0.k.b
            if (r0 == 0) goto L13
            r0 = r6
            na0.k$b r0 = (na0.k.b) r0
            int r1 = r0.f51923d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51923d = r1
            goto L18
        L13:
            na0.k$b r0 = new na0.k$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f51921b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f51923d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)
            goto L50
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r6)
            if (r5 != 0) goto L41
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r4.configurations
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L41
            l30.j0 r5 = l30.j0.f45804a
            return r5
        L41:
            com.ovolab.asw.consumer2.network.network.controller.ConfigurationsController r6 = r4.c()
            r0.f51920a = r5
            r0.f51923d = r3
            java.lang.Object r6 = r6.getConfigurations(r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r5 = r6
            com.ovolab.asw.consumer2.network.network.ResponseApi r5 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r5
            boolean r5 = r5.isSuccessful()
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            r6 = 0
        L5b:
            com.ovolab.asw.consumer2.network.network.ResponseApi r6 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r6
            if (r6 == 0) goto L89
            java.lang.Object r5 = r6.getBody()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L89
            java.util.Iterator r5 = r5.iterator()
        L6b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L89
            java.lang.Object r6 = r5.next()
            com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue r6 = (com.ovolab.asw.consumer2.network.model.configuration.ConfigurationValue) r6
            java.lang.String r0 = r6.getKey()
            java.lang.String r6 = r6.getValue()
            if (r0 == 0) goto L6b
            if (r6 == 0) goto L6b
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r4.configurations
            r1.put(r0, r6)
            goto L6b
        L89:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.k.e(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
