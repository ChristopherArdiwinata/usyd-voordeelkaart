package com.ovolab.asw.consumer2.network.network.services;

import android.util.Log;
import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import com.ovolab.asw.consumer2.network.model.GsonNullableTypeAdapterFactory;
import com.ovolab.asw.consumer2.network.network.services.Services;
import gk0.z;
import if0.a;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.w;
import ve0.z;
import z30.l;

/* JADX INFO: compiled from: ApiFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jg\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00070\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/services/ApiFactory;", "", "<init>", "()V", "Lve0/z;", "getUnsafeOkHttpClient", "()Lve0/z;", "", "baseUrl", "", "Lcom/ovolab/asw/consumer2/network/network/services/Services$ServiceType;", "serviceClass", "Lkotlin/Function1;", "Lve0/z$a;", "Ll30/j0;", "addOptions", "Lcom/google/gson/TypeAdapterFactory;", "applicationTypeAdapters", "Lve0/w;", "customNetworkInterceptors", "", "loggingEnabled", "Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "createServices", "(Ljava/lang/String;Ljava/util/List;Lz30/l;Ljava/util/List;Ljava/util/List;Z)Lcom/ovolab/asw/consumer2/network/network/services/ApiContainer;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ApiFactory {
    public static final ApiFactory INSTANCE = new ApiFactory();
    private static final String TAG = ApiFactory.class.getSimpleName();

    private ApiFactory() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiContainer createServices$default(ApiFactory apiFactory, String str, List list, l lVar, List list2, List list3, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        return apiFactory.createServices(str, list, lVar, list2, list3, z11);
    }

    private final z getUnsafeOkHttpClient() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.ovolab.asw.consumer2.network.network.services.ApiFactory$getUnsafeOkHttpClient$trustAllCerts$1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] chain, String authType) {
                Log.d("check", "");
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] chain, String authType) {
                Log.d("check", "");
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        z.a aVar = new z.a();
        s.f(socketFactory);
        TrustManager trustManager = trustManagerArr[0];
        s.g(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return aVar.N(socketFactory, (X509TrustManager) trustManager).J(new HostnameVerifier() { // from class: com.ovolab.asw.consumer2.network.network.services.a
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return ApiFactory.getUnsafeOkHttpClient$lambda$5(str, sSLSession);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getUnsafeOkHttpClient$lambda$5(String str, SSLSession sSLSession) {
        return true;
    }

    public final ApiContainer createServices(String baseUrl, List<? extends Services.ServiceType<?>> serviceClass, l<? super z.a, j0> addOptions, List<? extends TypeAdapterFactory> applicationTypeAdapters, List<? extends w> customNetworkInterceptors, boolean loggingEnabled) {
        s.i(baseUrl, "baseUrl");
        s.i(serviceClass, "serviceClass");
        s.i(customNetworkInterceptors, "customNetworkInterceptors");
        HashMap map = new HashMap();
        z.a aVar = new z.a();
        if0.a aVar2 = new if0.a(null, 1, null);
        aVar2.b(loggingEnabled ? a.EnumC0547a.BODY : a.EnumC0547a.NONE);
        new CookieManager().setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        aVar.L().add(aVar2);
        aVar.L().addAll(customNetworkInterceptors);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.e(30L, timeUnit);
        aVar.M(60L, timeUnit);
        aVar.O(60L, timeUnit);
        if (addOptions != null) {
            addOptions.invoke(aVar);
        }
        GsonBuilder gsonBuilderAddDeserializationExclusionStrategy = new GsonBuilder().registerTypeAdapterFactory(new GsonNullableTypeAdapterFactory()).addSerializationExclusionStrategy(new AnnotationSerializationExclusionStrategy()).addDeserializationExclusionStrategy(new AnnotationDeserializationExclusionStrategy());
        if (applicationTypeAdapters != null) {
            Iterator<T> it = applicationTypeAdapters.iterator();
            while (it.hasNext()) {
                gsonBuilderAddDeserializationExclusionStrategy.registerTypeAdapterFactory((TypeAdapterFactory) it.next());
            }
        }
        gk0.z zVarD = new z.b().f(aVar.c()).b(baseUrl).a(hk0.a.f(gsonBuilderAddDeserializationExclusionStrategy.create())).d();
        Iterator<T> it2 = serviceClass.iterator();
        while (it2.hasNext()) {
            Services.ServiceType serviceType = (Services.ServiceType) it2.next();
            Object objB = zVarD.b(serviceType.getServiceClass());
            if (objB != null) {
                map.put(serviceType, objB);
            }
        }
        return new ApiContainer(map);
    }

    public final String getTAG() {
        return TAG;
    }
}
