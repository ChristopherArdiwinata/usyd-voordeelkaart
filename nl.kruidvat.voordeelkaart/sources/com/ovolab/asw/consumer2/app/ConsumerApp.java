package com.ovolab.asw.consumer2.app;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.adyen.threeds2.R;
import com.google.gson.TypeAdapterFactory;
import com.ovolab.asw.consumer2.ConfigKey;
import com.ovolab.asw.consumer2.FormManager;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConsumerApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0087\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016*\u0001d\b'\u0018\u0000 Ì\u00012\u00020\u0001:\u0002Ì\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n\"\u000e\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u0015\u001a\u00028\u0001¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0015\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u000fJ\u001f\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001d\u0010\rJ%\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J+\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0006J\u0015\u0010,\u001a\u00020&2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020&2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020&H\u0016¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020&H\u0016¢\u0006\u0004\b0\u0010\u0003J#\u00104\u001a\u00020&2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020&2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\u0006R\u001a\u0010;\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u0006R\u001a\u0010>\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\tR8\u0010E\u001a \u0012\u0004\u0012\u00020B\u0012\u0006\u0012\u0004\u0018\u00010C\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020&\u0018\u00010A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HRN\u0010J\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"0I\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010HRN\u0010L\u001a6\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"0I\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010HR<\u0010R\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0Q\u0018\u00010O\u0012\u0004\u0012\u00020&\u0018\u00010N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR<\u0010V\u001a$\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0Q\u0018\u00010O\u0012\u0004\u0012\u00020&\u0018\u00010N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010S\u001a\u0004\bW\u0010UR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010<\u001a\u0004\bX\u0010\u0006R\u001a\u0010Y\u001a\u00020\u00048\u0014X\u0094D¢\u0006\f\n\u0004\bY\u0010<\u001a\u0004\bZ\u0010\u0006R\"\u0010]\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010[8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R \u0010b\u001a\b\u0012\u0004\u0012\u00020a0[8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bb\u0010^\u001a\u0004\bc\u0010`R\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR#\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0j8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010f\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bq\u0010f\u001a\u0004\br\u0010sR\u001b\u0010w\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bu\u0010f\u001a\u0004\bv\u0010sR\u001b\u0010|\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010f\u001a\u0004\bz\u0010{R\u001b\u0010\u007f\u001a\u00020x8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b}\u0010f\u001a\u0004\b~\u0010{R*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008b\u0001\u001a\u00030\u0087\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u0010f\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\"\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010f\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R+\u0010\u0098\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010P\u0012\u0004\u0012\u00020&0N8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010S\u001a\u0005\b\u0099\u0001\u0010UR+\u0010\u009a\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010P\u0012\u0004\u0012\u00020&0N8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010S\u001a\u0005\b\u009b\u0001\u0010UR&\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020&0\u009c\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R&\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020&0\u009c\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u009e\u0001\u001a\u0006\b¢\u0001\u0010 \u0001R,\u0010¤\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010£\u0001\u0012\u0004\u0012\u00020&0N8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b¤\u0001\u0010S\u001a\u0005\b¥\u0001\u0010UR,\u0010§\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010¦\u0001\u0012\u0004\u0012\u00020&0N8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b§\u0001\u0010S\u001a\u0005\b¨\u0001\u0010UR+\u0010©\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010k\u0012\u0004\u0012\u00020&0N8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b©\u0001\u0010S\u001a\u0005\bª\u0001\u0010UR\u0016\u0010¬\u0001\u001a\u00020\u00078&X¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\tR\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0016\u0010²\u0001\u001a\u00020\u00078&X¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\tR\u0016\u0010´\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0006R\u0016\u0010¶\u0001\u001a\u00020\u00078&X¦\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010\tR,\u0010½\u0001\u001a\u00030·\u00012\b\u0010¸\u0001\u001a\u00030·\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R)\u0010Á\u0001\u001a\u00020\u00072\u0007\u0010¸\u0001\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b¾\u0001\u0010\t\"\u0006\b¿\u0001\u0010À\u0001R-\u0010Å\u0001\u001a\u0004\u0018\u0001062\t\u0010¸\u0001\u001a\u0004\u0018\u0001068F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0005\bÄ\u0001\u00109R)\u0010É\u0001\u001a\u00020\u00042\u0007\u0010¸\u0001\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÆ\u0001\u0010\u0006\"\u0006\bÇ\u0001\u0010È\u0001R\u001c\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u0002060[8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010`¨\u0006Í\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "Landroid/app/Application;", "<init>", "()V", "", "getSandbox", "()Z", "", "getConfigPrefixKey", "()Ljava/lang/String;", "T", "key", "getConfigurationValue", "(Ljava/lang/String;)Ljava/lang/Object;", "getConfigurationString", "(Ljava/lang/String;)Ljava/lang/String;", "treeName", "getConfigurationStringFromTree", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "E", "configKey", "getConfigValue", "(Ljava/lang/Enum;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/ConfigKey;", "useLang", "requireConfigValue", "(Lcom/ovolab/asw/consumer2/ConfigKey;Z)Ljava/lang/Object;", "getLangConfigurationString", "getLangConfigurationValue", "(Lcom/ovolab/asw/consumer2/ConfigKey;)Ljava/lang/Object;", "node", "getGenericConfigurationValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "", "", "getGenericConfigurationMap", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Ll30/j0;", "onConfigurationReadable", "onConfigurationLoadCompleted", "areServicesInitialized", "Lcom/ovolab/asw/consumer2/app/ConsumerAppEvents;", "listener", "registerListener", "(Lcom/ovolab/asw/consumer2/app/ConsumerAppEvents;)V", "unRegisterListener", "onCreate", "onVersionConfigurationLoadCompleted", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "events", "refresh", "checkVersion", "(Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;Z)V", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "supportedEnvironment", "onEnvironmentChanged", "(Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;)V", "isConfigurationReady", "loggingEnabled", "Z", "getLoggingEnabled", "localConfigPath", "Ljava/lang/String;", "getLocalConfigPath", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "onApiCallError", "Lz30/q;", "getOnApiCallError", "()Lz30/q;", "Lkotlin/coroutines/Continuation;", "requestOAuthAppHeaders", "getRequestOAuthAppHeaders", "requestApiAppHeaders", "getRequestApiAppHeaders", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "Lgk0/y;", "onLoginWithCredentials", "Lz30/l;", "getOnLoginWithCredentials", "()Lz30/l;", "onLoginWithSocialCredentials", "getOnLoginWithSocialCredentials", "getUseLang", "getPersistedEnvironment", "getGetPersistedEnvironment", "", "Lcom/google/gson/TypeAdapterFactory;", "applicationTypeAdapters", "Ljava/util/List;", "getApplicationTypeAdapters", "()Ljava/util/List;", "Lve0/w;", "customNetworkInterceptors", "getCustomNetworkInterceptors", "com/ovolab/asw/consumer2/app/ConsumerApp$consumer$2$1", "consumer$delegate", "Ll30/m;", "getConsumer", "()Lcom/ovolab/asw/consumer2/app/ConsumerApp$consumer$2$1;", "consumer", "Landroidx/lifecycle/k0;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user$delegate", "getUser", "()Landroidx/lifecycle/k0;", "user", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oauthManager$delegate", "getOauthManager", "()Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oauthManager", "guestOauthManager$delegate", "getGuestOauthManager", "guestOauthManager", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiServices$delegate", "getApiServices", "()Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiServices", "guestApiServices$delegate", "getGuestApiServices", "guestApiServices", "Ljava/util/Locale;", "deviceDefaultLocale", "Ljava/util/Locale;", "getDeviceDefaultLocale", "()Ljava/util/Locale;", "setDeviceDefaultLocale", "(Ljava/util/Locale;)V", "Lm00/a;", "configuration$delegate", "getConfiguration", "()Lm00/a;", "configuration", "Landroid/content/Context;", "contextLang", "Landroid/content/Context;", "getContextLang", "()Landroid/content/Context;", "setContextLang", "(Landroid/content/Context;)V", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "versionChecker$delegate", "getVersionChecker", "()Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "versionChecker", "onTokenChanged", "getOnTokenChanged", "onGuestTokenChanged", "getOnGuestTokenChanged", "Lkotlin/Function0;", "onInvalidateToken", "Lz30/a;", "getOnInvalidateToken", "()Lz30/a;", "onInvalidateGuestToken", "getOnInvalidateGuestToken", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "onCredentials", "getOnCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "onSocialCredentials", "getOnSocialCredentials", "onUserUpdated", "getOnUserUpdated", "getEncryptedKey", "encryptedKey", "", "getBuildVersion", "()I", "buildVersion", "getBuildName", "buildName", "getEnableAppCheck", "enableAppCheck", "getUserAgent", "userAgent", "Lcom/ovolab/asw/consumer2/FormManager;", "value", "getFormManager", "()Lcom/ovolab/asw/consumer2/FormManager;", "setFormManager", "(Lcom/ovolab/asw/consumer2/FormManager;)V", "formManager", "getFormsFolder", "setFormsFolder", "(Ljava/lang/String;)V", "formsFolder", "getCurrentEnvironment", "()Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "setCurrentEnvironment", "currentEnvironment", "getServicesCreated", "setServicesCreated", "(Z)V", "servicesCreated", "getSupportedLanguage", "supportedLanguage", "Companion", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public abstract class ConsumerApp extends Application {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "ConsumerApp";
    public static ConsumerApp instance;
    private final List<TypeAdapterFactory> applicationTypeAdapters;

    /* JADX INFO: renamed from: configuration$delegate, reason: from kotlin metadata */
    private final l30.m configuration;
    private Context contextLang;
    private Locale deviceDefaultLocale;
    private final boolean loggingEnabled;
    private final z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> onApiCallError;
    private final z30.l<Credentials, l30.j0> onCredentials;
    private final z30.l<Token, l30.j0> onGuestTokenChanged;
    private final z30.a<l30.j0> onInvalidateGuestToken;
    private final z30.a<l30.j0> onInvalidateToken;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithCredentials;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithSocialCredentials;
    private final z30.l<SocialCredentials, l30.j0> onSocialCredentials;
    private final z30.l<Token, l30.j0> onTokenChanged;
    private final z30.l<User, l30.j0> onUserUpdated;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestApiAppHeaders;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestOAuthAppHeaders;
    private final boolean useLang;

    /* JADX INFO: renamed from: versionChecker$delegate, reason: from kotlin metadata */
    private final l30.m versionChecker;
    private final String localConfigPath = "config.json";
    private final boolean getPersistedEnvironment = true;
    private final List<ve0.w> customNetworkInterceptors = kotlin.collections.u.n();

    /* JADX INFO: renamed from: consumer$delegate, reason: from kotlin metadata */
    private final l30.m consumer = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.x
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.consumer_delegate$lambda$0(this.f21338a);
        }
    });

    /* JADX INFO: renamed from: user$delegate, reason: from kotlin metadata */
    private final l30.m user = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.i0
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.user_delegate$lambda$1(this.f21298a);
        }
    });

    /* JADX INFO: renamed from: oauthManager$delegate, reason: from kotlin metadata */
    private final l30.m oauthManager = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.j0
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.oauthManager_delegate$lambda$2(this.f21300a);
        }
    });

    /* JADX INFO: renamed from: guestOauthManager$delegate, reason: from kotlin metadata */
    private final l30.m guestOauthManager = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.k0
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.guestOauthManager_delegate$lambda$3(this.f21302a);
        }
    });

    /* JADX INFO: renamed from: apiServices$delegate, reason: from kotlin metadata */
    private final l30.m apiServices = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.l0
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.apiServices_delegate$lambda$4(this.f21304a);
        }
    });

    /* JADX INFO: renamed from: guestApiServices$delegate, reason: from kotlin metadata */
    private final l30.m guestApiServices = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.y
        @Override // z30.a
        public final Object invoke() {
            return ConsumerApp.guestApiServices_delegate$lambda$5(this.f21339a);
        }
    });

    /* JADX INFO: compiled from: ConsumerApp.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/app/ConsumerApp$Companion;", "Lcom/ovolab/asw/consumer2/app/ConsumerAppCompanion;", "Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "<init>", "()V", "TAG", "", "instance", "getInstance", "()Lcom/ovolab/asw/consumer2/app/ConsumerApp;", "setInstance", "(Lcom/ovolab/asw/consumer2/app/ConsumerApp;)V", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion extends ConsumerAppCompanion<ConsumerApp> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConsumerApp getInstance() {
            ConsumerApp consumerApp = ConsumerApp.instance;
            if (consumerApp != null) {
                return consumerApp;
            }
            kotlin.jvm.internal.s.y("instance");
            return null;
        }

        public final void setInstance(ConsumerApp consumerApp) {
            kotlin.jvm.internal.s.i(consumerApp, "<set-?>");
            ConsumerApp.instance = consumerApp;
        }

        private Companion() {
        }
    }

    public ConsumerApp() {
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.s.h(locale, "getDefault(...)");
        this.deviceDefaultLocale = locale;
        this.configuration = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.z
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp.configuration_delegate$lambda$6(this.f21340a);
            }
        });
        this.versionChecker = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.a0
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp.versionChecker_delegate$lambda$7(this.f21287a);
            }
        });
        this.onTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.b0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp.onTokenChanged$lambda$8((Token) obj);
            }
        };
        this.onGuestTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.c0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp.onGuestTokenChanged$lambda$9((Token) obj);
            }
        };
        this.onInvalidateToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.d0
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp.onInvalidateToken$lambda$10(this.f21291a);
            }
        };
        this.onInvalidateGuestToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.e0
            @Override // z30.a
            public final Object invoke() {
                return ConsumerApp.onInvalidateGuestToken$lambda$11(this.f21293a);
            }
        };
        this.onCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.f0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp.onCredentials$lambda$12((Credentials) obj);
            }
        };
        this.onSocialCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.g0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp.onSocialCredentials$lambda$13((SocialCredentials) obj);
            }
        };
        this.onUserUpdated = new z30.l() { // from class: com.ovolab.asw.consumer2.app.h0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return ConsumerApp.onUserUpdated$lambda$14((User) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiManager apiServices_delegate$lambda$4(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getApiServices();
    }

    public static /* synthetic */ void checkVersion$default(ConsumerApp consumerApp, VersionChecker.Events events, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkVersion");
        }
        if ((i11 & 1) != 0) {
            events = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        consumerApp.checkVersion(events, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m00.a configuration_delegate$lambda$6(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getConfiguration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConsumerApp$consumer$2$1 consumer_delegate$lambda$0(ConsumerApp consumerApp) {
        return new ConsumerApp$consumer$2$1(consumerApp);
    }

    private final ConsumerApp$consumer$2$1 getConsumer() {
        return (ConsumerApp$consumer$2$1) this.consumer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiManager guestApiServices_delegate$lambda$5(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getGuestApiServices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthManager guestOauthManager_delegate$lambda$3(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getGuestOauthManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthManager oauthManager_delegate$lambda$2(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getOauthManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onCredentials$lambda$12(Credentials credentials) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onGuestTokenChanged$lambda$9(Token token) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateGuestToken$lambda$11(ConsumerApp consumerApp) {
        consumerApp.getGuestApiServices().invalidateToken();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateToken$lambda$10(ConsumerApp consumerApp) {
        consumerApp.getApiServices().invalidateToken();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onSocialCredentials$lambda$13(SocialCredentials socialCredentials) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onTokenChanged$lambda$8(Token token) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onUserUpdated$lambda$14(User user) {
        return l30.j0.f45804a;
    }

    public static /* synthetic */ Object requireConfigValue$default(ConsumerApp consumerApp, ConfigKey configKey, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requireConfigValue");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return consumerApp.requireConfigValue(configKey, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.view.k0 user_delegate$lambda$1(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VersionChecker versionChecker_delegate$lambda$7(ConsumerApp consumerApp) {
        return consumerApp.getConsumer().getVersionChecker();
    }

    public final boolean areServicesInitialized() {
        return isConfigurationReady();
    }

    public final void checkVersion(VersionChecker.Events events, boolean refresh) {
        getConsumer().checkVersion(events, refresh);
    }

    public final ApiManager getApiServices() {
        return (ApiManager) this.apiServices.getValue();
    }

    protected List<TypeAdapterFactory> getApplicationTypeAdapters() {
        return this.applicationTypeAdapters;
    }

    public abstract String getBuildName();

    public abstract int getBuildVersion();

    public String getConfigPrefixKey() {
        if (getSandbox()) {
            return "Sandbox";
        }
        return null;
    }

    public final <T, E extends Enum<E>> T getConfigValue(E configKey) {
        kotlin.jvm.internal.s.i(configKey, "configKey");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + configKey.name());
        }
        return (T) m00.a.v(getConfiguration(), configKey.name(), null, 2, null);
    }

    public final m00.a getConfiguration() {
        return (m00.a) this.configuration.getValue();
    }

    public final String getConfigurationString(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return m00.a.s(getConfiguration(), key, null, 2, null);
    }

    public final String getConfigurationStringFromTree(String key, String treeName) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(treeName, "treeName");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return getConfiguration().r(key, treeName);
    }

    public final <T> T getConfigurationValue(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return (T) m00.a.v(getConfiguration(), key, null, 2, null);
    }

    protected final Context getContextLang() {
        return this.contextLang;
    }

    public final SupportedEnvironment getCurrentEnvironment() {
        return getConsumer().getCurrentEnvironment();
    }

    protected List<ve0.w> getCustomNetworkInterceptors() {
        return this.customNetworkInterceptors;
    }

    public final Locale getDeviceDefaultLocale() {
        return this.deviceDefaultLocale;
    }

    public abstract boolean getEnableAppCheck();

    public abstract String getEncryptedKey();

    public final FormManager getFormManager() {
        return getConsumer().getFormManager();
    }

    public final String getFormsFolder() {
        return getConsumer().getFormsFolder();
    }

    public final Map<String, Object> getGenericConfigurationMap(String key, String node) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(node, "node");
        return getConfiguration().p(key, node);
    }

    public final <T> T getGenericConfigurationValue(String key, String node) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(node, "node");
        return (T) getConfiguration().u(key, node);
    }

    protected boolean getGetPersistedEnvironment() {
        return this.getPersistedEnvironment;
    }

    public final ApiManager getGuestApiServices() {
        return (ApiManager) this.guestApiServices.getValue();
    }

    public final OAuthManager getGuestOauthManager() {
        return (OAuthManager) this.guestOauthManager.getValue();
    }

    public final String getLangConfigurationString(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment currentEnvironment = getCurrentEnvironment();
        String configKey = currentEnvironment != null ? currentEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return getConfiguration().r(key, configKey);
    }

    protected final <T> T getLangConfigurationValue(ConfigKey key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment currentEnvironment = getCurrentEnvironment();
        String configKey = currentEnvironment != null ? currentEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getLangConfigurationValue [" + configKey + "] - " + key.name());
        }
        return (T) getConfiguration().u(key.name(), configKey);
    }

    public String getLocalConfigPath() {
        return this.localConfigPath;
    }

    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    public final OAuthManager getOauthManager() {
        return (OAuthManager) this.oauthManager.getValue();
    }

    public z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> getOnApiCallError() {
        return this.onApiCallError;
    }

    public z30.l<Credentials, l30.j0> getOnCredentials() {
        return this.onCredentials;
    }

    public z30.l<Token, l30.j0> getOnGuestTokenChanged() {
        return this.onGuestTokenChanged;
    }

    public z30.a<l30.j0> getOnInvalidateGuestToken() {
        return this.onInvalidateGuestToken;
    }

    public z30.a<l30.j0> getOnInvalidateToken() {
        return this.onInvalidateToken;
    }

    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithCredentials() {
        return this.onLoginWithCredentials;
    }

    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithSocialCredentials() {
        return this.onLoginWithSocialCredentials;
    }

    public z30.l<SocialCredentials, l30.j0> getOnSocialCredentials() {
        return this.onSocialCredentials;
    }

    public z30.l<Token, l30.j0> getOnTokenChanged() {
        return this.onTokenChanged;
    }

    public z30.l<User, l30.j0> getOnUserUpdated() {
        return this.onUserUpdated;
    }

    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestApiAppHeaders() {
        return this.requestApiAppHeaders;
    }

    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestOAuthAppHeaders() {
        return this.requestOAuthAppHeaders;
    }

    public boolean getSandbox() {
        return false;
    }

    public final boolean getServicesCreated() {
        return getConsumer().getServicesCreated();
    }

    public abstract List<SupportedEnvironment> getSupportedLanguage();

    public boolean getUseLang() {
        return this.useLang;
    }

    public final androidx.view.k0<User> getUser() {
        return (androidx.view.k0) this.user.getValue();
    }

    public abstract String getUserAgent();

    public final VersionChecker getVersionChecker() {
        return (VersionChecker) this.versionChecker.getValue();
    }

    public final boolean isConfigurationReady() {
        return getConsumer().isConfigurationReady();
    }

    public void onConfigurationLoadCompleted() {
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "onConfigurationLoadCompleted");
        }
    }

    public void onConfigurationReadable() {
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "onConfigurationReadable");
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        INSTANCE.setInstance(this);
        getConsumer().onCreate();
    }

    public void onEnvironmentChanged(SupportedEnvironment supportedEnvironment) {
        kotlin.jvm.internal.s.i(supportedEnvironment, "supportedEnvironment");
    }

    public final void registerListener(ConsumerAppEvents listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        getConsumer().registerListener(listener);
    }

    public final <T> T requireConfigValue(ConfigKey configKey, boolean useLang) {
        kotlin.jvm.internal.s.i(configKey, "configKey");
        if (useLang) {
            T t11 = (T) getLangConfigurationValue(configKey);
            kotlin.jvm.internal.s.f(t11);
            return t11;
        }
        T t12 = (T) getConfiguration().t(configKey);
        kotlin.jvm.internal.s.f(t12);
        return t12;
    }

    protected final void setContextLang(Context context) {
        this.contextLang = context;
    }

    public final void setCurrentEnvironment(SupportedEnvironment supportedEnvironment) {
        getConsumer().setCurrentEnvironment(supportedEnvironment);
    }

    public final void setDeviceDefaultLocale(Locale locale) {
        kotlin.jvm.internal.s.i(locale, "<set-?>");
        this.deviceDefaultLocale = locale;
    }

    public final void setFormManager(FormManager value) {
        kotlin.jvm.internal.s.i(value, "value");
        getConsumer().setFormManager(value);
    }

    public final void setFormsFolder(String value) {
        kotlin.jvm.internal.s.i(value, "value");
        getConsumer().setFormsFolder(value);
    }

    public final void setServicesCreated(boolean z11) {
        getConsumer().setServicesCreated(z11);
    }

    public final void unRegisterListener(ConsumerAppEvents listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        getConsumer().unRegisterListener(listener);
    }

    protected final <T> T getLangConfigurationValue(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment currentEnvironment = getCurrentEnvironment();
        String configKey = currentEnvironment != null ? currentEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getLangConfigurationValue [" + configKey + "] - " + key);
        }
        return (T) getConfiguration().u(key, configKey);
    }

    public void onVersionConfigurationLoadCompleted() {
    }
}
